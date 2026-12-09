import { Capacitor } from '@capacitor/core';
import { Camera, CameraResultType, CameraSource } from '@capacitor/camera';

const storageKey = 'pwa-todolist.tasks.v1';
const native = Capacitor.isNativePlatform();
const elements = Object.fromEntries([
  'task-form', 'task-title', 'task-count', 'filters', 'tasks', 'empty',
  'task-template', 'install', 'connection', 'camera-panel', 'camera', 'photo', 'feedback'
].map(id => [id, document.getElementById(id)]));

let filter = 'all';
let tasks = readTasks();
let pendingInstall;

function readTasks() {
  try {
    const saved = JSON.parse(localStorage.getItem(storageKey) ?? 'null');
    if (Array.isArray(saved)) {
      return saved.filter(task => task && typeof task.id === 'string'
        && typeof task.title === 'string' && typeof task.done === 'boolean');
    }
    return [];
  } catch {
    elements.feedback.textContent = 'Не удалось прочитать сохранённые задачи.';
    return [];
  }
}

/** Saves task changes before updating the screen. */
function saveTasks(next) {
  try {
    localStorage.setItem(storageKey, JSON.stringify(next));
    tasks = next;
    elements.feedback.textContent = '';
    render();
    return true;
  } catch {
    elements.feedback.textContent = 'Не удалось сохранить задачи на устройстве.';
    return false;
  }
}

/** Renders the active filter with safe text nodes for user input. */
function render() {
  const visible = tasks.filter(task => filter === 'all' || task.done === (filter === 'done'));
  const fragment = document.createDocumentFragment();
  for (const task of visible) {
    const row = elements['task-template'].content.cloneNode(true);
    const checkbox = row.querySelector('input');
    const remove = row.querySelector('button');
    row.querySelector('.task-title').textContent = task.title;
    checkbox.checked = task.done;
    checkbox.addEventListener('change', () => {
      const updated = tasks.map(item => item.id === task.id ? { ...item, done: checkbox.checked } : item);
      if (!saveTasks(updated)) checkbox.checked = task.done;
    });
    remove.setAttribute('aria-label', `Удалить: ${task.title}`);
    remove.addEventListener('click', () => saveTasks(tasks.filter(item => item.id !== task.id)));
    fragment.append(row);
  }
  elements.tasks.replaceChildren(fragment);
  elements.empty.hidden = visible.length > 0;
  elements['task-count'].textContent = `Выполнено: ${tasks.filter(task => task.done).length} из ${tasks.length}`;
}

elements['task-form'].addEventListener('submit', event => {
  event.preventDefault();
  const field = elements['task-title'];
  const title = field.value.trim();
  if (!title) return;
  if (saveTasks([...tasks, { id: crypto.randomUUID(), title, done: false }])) {
    field.value = '';
    field.blur();
  }
});

elements.filters.addEventListener('click', event => {
  const button = event.target.closest('button[data-filter]');
  if (!button) return;
  filter = button.dataset.filter;
  for (const item of elements.filters.querySelectorAll('button')) {
    item.setAttribute('aria-pressed', String(item === button));
  }
  render();
});

let connectionAttempt = 0;

/** Checks the origin as well as the browser's network indicator. */
async function showConnection() {
  if (native) {
    elements.connection.textContent = 'Приложение Android';
    return;
  }
  const attempt = ++connectionAttempt;
  let online = navigator.onLine;
  if (online) {
    try {
      // The query string bypasses the Service Worker's exact asset cache.
      const probe = await fetch('./manifest.json?connection=1', {
        cache: 'no-store', signal: AbortSignal.timeout(3000)
      });
      online = probe.ok;
    } catch {
      online = false;
    }
  }
  if (attempt === connectionAttempt) {
    elements.connection.textContent = online ? 'В сети' : 'Без сети · задачи доступны';
  }
}
window.addEventListener('online', showConnection);
window.addEventListener('offline', showConnection);
showConnection();
render();

if (native) {
  elements['camera-panel'].hidden = false;
  elements.camera.addEventListener('click', async () => {
    try {
      const result = await Camera.getPhoto({
        source: CameraSource.Camera,
        resultType: CameraResultType.Uri,
        quality: 70,
        saveToGallery: false
      });
      if (result.webPath) {
        elements.photo.src = result.webPath;
        elements.photo.hidden = false;
      }
    } catch (error) {
      if (!/cancel/i.test(error?.message ?? '')) {
        elements.feedback.textContent = 'Камера недоступна.';
      }
    }
  });
} else {
  window.addEventListener('beforeinstallprompt', event => {
    event.preventDefault();
    pendingInstall = event;
    elements.install.hidden = false;
  });
  elements.install.addEventListener('click', async () => {
    if (!pendingInstall) return;
    const prompt = pendingInstall;
    pendingInstall = undefined;
    elements.install.hidden = true;
    await prompt.prompt();
  });
  window.addEventListener('appinstalled', () => {
    pendingInstall = undefined;
    elements.install.hidden = true;
  });
  if ('serviceWorker' in navigator) {
    // The APK ships the same web assets and does not have to register a worker.
    navigator.serviceWorker.register('./sw.js').catch(() => {
      elements.feedback.textContent = 'Офлайн-кеш недоступен. Задачи сохраняются на устройстве.';
    });
  }
}
