package com.example.networktodo.network

import okhttp3.ResponseBody
import retrofit2.http.*

/** Контракт HTTP-запросов к JSONPlaceholder. */
interface ApiService {
    /** Загружает [page] с числом записей до [limit]. */
    @GET("todos")
    suspend fun getTasks(@Query("_page") page: Int, @Query("_limit") limit: Int): List<TaskDTO>

    /** Отправляет демонстрационный запрос создания [task]. */
    @POST("todos")
    suspend fun createTask(@Body task: NewTaskDTO): CreatedTaskDTO

    /** Отправляет демонстрационный запрос удаления записи с [id]. */
    @DELETE("todos/{id}")
    suspend fun deleteTask(@Path("id") id: Int): ResponseBody
}
