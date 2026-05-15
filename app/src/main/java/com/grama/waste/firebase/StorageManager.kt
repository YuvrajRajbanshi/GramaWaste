package com.grama.waste.firebase

import android.net.Uri
import kotlinx.coroutines.tasks.await

class StorageManager(private val firebaseManager: FirebaseManager) {

    suspend fun uploadBlackspotImage(imageUri: Uri, reportId: String): Result<String> = try {
        val storageRef = firebaseManager.getBlackspotImagesReference().child("$reportId/${System.currentTimeMillis()}.jpg")
        val uploadTask = storageRef.putFile(imageUri).await()
        val downloadUrl = storageRef.downloadUrl.await().toString()
        Result.success(downloadUrl)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun uploadProfileImage(imageUri: Uri, userId: String): Result<String> = try {
        val storageRef = firebaseManager.getProfileImagesReference().child("$userId/profile.jpg")
        val uploadTask = storageRef.putFile(imageUri).await()
        val downloadUrl = storageRef.downloadUrl.await().toString()
        Result.success(downloadUrl)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun deleteImage(imageUrl: String): Result<Unit> = try {
        firebaseManager.firebaseStorage.getReferenceFromUrl(imageUrl).delete().await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
}
