/**
 * @author Ceren Mutlu Development
 * @version 1.0
 */
package com.cerenmutludevelopment.userdirectoryappui.api
import com.cerenmutludevelopment.userdirectoryappui.model.User

// Retrofit kütüphanesi
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface UserApiService {
    @GET("users")
    suspend fun getUsers(): Response<List<User>>

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") userId: Int): Response<User>
}