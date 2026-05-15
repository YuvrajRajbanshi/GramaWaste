package com.grama.waste.firebase

import com.grama.waste.models.BlackspotReport
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class BlackspotRepository(private val firebaseManager: FirebaseManager) {

    fun getAllBlackspots(): Flow<List<BlackspotReport>> = callbackFlow {
        val reference = firebaseManager.getBlackspotsReference()

        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val reports = mutableListOf<BlackspotReport>()
                snapshot.children.forEach { child ->
                    val report = child.getValue(BlackspotReport::class.java)
                    if (report != null) {
                        reports.add(report)
                    }
                }
                trySend(reports)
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

    suspend fun addBlackspotReport(report: BlackspotReport): Result<String> = try {
        val reference = firebaseManager.getBlackspotsReference().push()
        val reportWithId = report.copy(reportId = reference.key ?: "")
        reference.setValue(reportWithId)
        Result.success(reference.key ?: "")
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun updateBlackspotStatus(reportId: String, status: String): Result<Unit> = try {
        firebaseManager.getBlackspotsReference().child(reportId).child("status").setValue(status)
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun deleteBlackspotReport(reportId: String): Result<Unit> = try {
        firebaseManager.getBlackspotsReference().child(reportId).removeValue()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    fun getUserBlackspots(userId: String): Flow<List<BlackspotReport>> = callbackFlow {
        val reference = firebaseManager.getBlackspotsReference().orderByChild("userId").equalTo(userId)

        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val reports = mutableListOf<BlackspotReport>()
                snapshot.children.forEach { child ->
                    val report = child.getValue(BlackspotReport::class.java)
                    if (report != null) {
                        reports.add(report)
                    }
                }
                trySend(reports)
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
}
