package com.grama.waste.firebase

import com.grama.waste.models.TractorLocation
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class TractorRepository(private val firebaseManager: FirebaseManager) {

    fun getTractorLocationUpdates(tractorId: String): Flow<TractorLocation?> = callbackFlow {
        val reference = firebaseManager.getTractorsReference().child(tractorId)

        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val location = snapshot.getValue(TractorLocation::class.java)
                trySend(location)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        reference.addValueEventListener(listener)

        awaitClose {
            reference.removeEventListener(listener)
        }
    }

    fun getAllTractorsLocations(): Flow<List<TractorLocation>> = callbackFlow {
        val reference = firebaseManager.getTractorsReference()

        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val tractors = mutableListOf<TractorLocation>()
                snapshot.children.forEach { child ->
                    val tractor = child.getValue(TractorLocation::class.java)
                    if (tractor != null) {
                        tractors.add(tractor)
                    }
                }
                trySend(tractors)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        reference.addValueEventListener(listener)

        awaitClose {
            reference.removeEventListener(listener)
        }
    }

    suspend fun updateTractorLocation(tractorId: String, location: TractorLocation): Result<Unit> = try {
        firebaseManager.getTractorsReference().child(tractorId).setValue(location).addOnCompleteListener { task ->
            if (!task.isSuccessful) {
                throw task.exception ?: Exception("Failed to update location")
            }
        }
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
}
