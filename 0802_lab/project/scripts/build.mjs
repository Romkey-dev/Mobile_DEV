import { createHash } from 'node:crypto';
import { cp, readFile, writeFile } from 'node:fs/promises';
import { build } from 'esbuild';

await cp('web', 'www', { recursive: true, filter: source => !source.endsWith('app.js') });
await build({ entryPoints: ['web/app.js'], outfile: 'www/app.js', bundle: true, format: 'esm', target: 'chrome100' });

// Include each precached resource and the worker itself in the cache version.
const hash = createHash('sha256');
for (const path of ['index.html', 'app.js', 'styles.css', 'manifest.json', 'sw.js', 'icons/icon-192.png', 'icons/icon-512.png']) {
  hash.update(await readFile(`www/${path}`));
}
const worker = await readFile('www/sw.js', 'utf8');
await writeFile('www/sw.js', worker.replace('__CACHE_VERSION__', hash.digest('hex').slice(0, 12)));
