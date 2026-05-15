package com.grama.waste.firebase

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

class FirebaseManager {
    private val firebaseAuth = FirebaseAuth.getInstance()
    private val realtimeDatabase = FirebaseDatabase.getInstance()
    val firebaseStorage = FirebaseStorage.getInstance()

    // Authentication Methods
    suspend fun registerUser(email: String, password: String): Result<FirebaseUser?> = try {
        val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
        Result.success(result.user)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun loginUser(email: String, password: String): Result<FirebaseUser?> = try {
        val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
        Result.success(result.user)
    } catch (e: Exception) {
        Result.failure(e)
    }

    fun logoutUser() {
        firebaseAuth.signOut()
    }

    fun getCurrentUser(): FirebaseUser? = firebaseAuth.currentUser

    fun isUserLoggedIn(): Boolean = firebaseAuth.currentUser != null

    // Database Reference Methods
    fun getTractorsReference() = realtimeDatabase.getReference("tractors")
    fun getBlackspotsReference() = realtimeDatabase.getReference("blackspots")
    fun getUsersReference() = realtimeDatabase.getReference("users")
    fun getWasteItemsReference() = realtimeDatabase.getReference("waste_items")

    // Storage Reference Methods
    fun getBlackspotImagesReference() = firebaseStorage.reference.child("blackspot_reports")
    fun getProfileImagesReference() = firebaseStorage.reference.child("profiles")
}
