package com.example.pertemuan12.repositori

import android.util.Log
import com.example.pertemuan12.apiservice.ServiceApiSiswa
import com.example.pertemuan12.modeldata.DataSiswa
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa(): List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void>
    suspend fun getSatuSiswa(id: Int): DataSiswa
    suspend fun editSatuSiswa(id: Int,dataSiswa: DataSiswa): Response<Void>
    suspend fun hapusSatuSiswa(id: Int): Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {
    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        isLenient = true
    }

    override suspend fun getDataSiswa(): List<DataSiswa> =
        serviceApiSiswa.getSiswa()

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun getSatuSiswa(id: Int): DataSiswa {
        val element = serviceApiSiswa.getSatuSiswa(id)
        Log.d("RepositoryDataSiswa", "getSatuSiswa id=$id, element type = ${element::class.java.simpleName}, value = $element")
        
        return when (element) {
            is JsonArray -> {
                json.decodeFromJsonElement<List<DataSiswa>>(element).firstOrNull()
                    ?: throw Exception("Data siswa kosong untuk id: $id")
            }
            is JsonObject -> {
                if (element.keys.contains("error") || (element.keys.contains("status") && element["status"]?.toString() == "false")) {
                    throw Exception("Server mengembalikan error untuk id: $id")
                }
                json.decodeFromJsonElement<DataSiswa>(element)
            }
            else -> {
                throw Exception("Format respon tidak dikenal untuk id: $id, value: $element")
            }
        }
    }

    override suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): Response<Void> = serviceApiSiswa.editSatuSiswa(dataSiswa, id)

    override suspend fun hapusSatuSiswa(id: Int): Response<Void> = serviceApiSiswa.hapusSatuSiswa(id)
}
