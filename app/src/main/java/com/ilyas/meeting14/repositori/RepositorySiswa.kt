package com.ilyas.meeting14.repositori

import com.ilyas.meeting14.modeldata.Siswa
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSatuSiswa(id: Long): Siswa?
    suspend fun editSiswa(id: Long, siswa: Siswa)
    suspend fun deleteSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")
    private val localList = mutableListOf<Siswa>()

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            val docs = collection.get().await().documents
            if (docs.isNotEmpty()) {
                docs.map { doc ->
                    val docIdHash = Math.abs(doc.id.hashCode().toLong())
                    Siswa(
                        id = doc.getLong("id")?.toLong()?.takeIf { it != 0L } ?: docIdHash,
                        nama = doc.getString("nama") ?: "",
                        alamat = doc.getString("alamat") ?: "",
                        telpon = doc.getString("telpon") ?: ""
                    )
                }
            } else {
                localList.toList()
            }
        } catch (e: Exception) {
            localList.toList()
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val newId = if (siswa.id == 0L) System.currentTimeMillis() else siswa.id
        val newSiswa = siswa.copy(id = newId)
        localList.add(newSiswa)
        try {
            val docRef = collection.document(newId.toString())
            val data = hashMapOf(
                "id" to newId,
                "nama" to newSiswa.nama,
                "alamat" to newSiswa.alamat,
                "telpon" to newSiswa.telpon
            )
            docRef.set(data)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun getSatuSiswa(id: Long): Siswa? {
        return try {
            val query = collection.whereEqualTo("id", id).get().await()
            val doc = query.documents.firstOrNull()
            if (doc != null && doc.exists()) {
                Siswa(
                    id = doc.getLong("id")?.toLong() ?: id,
                    nama = doc.getString("nama") ?: "",
                    alamat = doc.getString("alamat") ?: "",
                    telpon = doc.getString("telpon") ?: ""
                )
            } else {
                localList.find { it.id == id }
            }
        } catch (e: Exception) {
            localList.find { it.id == id }
        }
    }

    override suspend fun editSiswa(id: Long, siswa: Siswa) {
        val index = localList.indexOfFirst { it.id == id }
        if (index != -1) {
            localList[index] = siswa.copy(id = id)
        } else {
            localList.add(siswa.copy(id = id))
        }
        try {
            val query = collection.whereEqualTo("id", id).get().await()
            val doc = query.documents.firstOrNull()
            val data = hashMapOf<String, Any>(
                "id" to id,
                "nama" to siswa.nama,
                "alamat" to siswa.alamat,
                "telpon" to siswa.telpon
            )
            if (doc != null) {
                doc.reference.set(data)
            } else {
                collection.document(id.toString()).set(data)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun deleteSiswa(id: Long) {
        localList.removeAll { it.id == id }
        try {
            val query = collection.whereEqualTo("id", id).get().await()
            val doc = query.documents.firstOrNull()
            if (doc != null) {
                doc.reference.delete()
            } else {
                collection.document(id.toString()).delete()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
