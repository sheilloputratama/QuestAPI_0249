package com.example.pertemuan12.apiservice

import com.example.pertemuan12.modeldata.DataSiswa
import kotlinx.serialization.json.JsonElement
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {
    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa): Response<Void>

    @GET("bacateman1.php")
    suspend fun getSatuSiswa(
        @Query("id") id: Int,
        @Query("id_teman") idTeman: Int = id,
        @Query("idSiswa") idSiswa: Int = id,
        @Query("id_siswa") idSiswaAlt: Int = id
    ): JsonElement

    @PUT("editTM.php")
    suspend fun editSatuSiswa(
        @Body dataSiswa: DataSiswa,
        @Query("id") id: Int,
        @Query("id_teman") idTeman: Int = id,
        @Query("idSiswa") idSiswa: Int = id,
        @Query("id_siswa") idSiswaAlt: Int = id
    ): Response<Void>

    @DELETE("deleteTM.php")
    suspend fun hapusSatuSiswa(
        @Query("id") id: Int,
        @Query("id_teman") idTeman: Int = id,
        @Query("idSiswa") idSiswa: Int = id,
        @Query("id_siswa") idSiswaAlt: Int = id
    ): Response<Void>
}
