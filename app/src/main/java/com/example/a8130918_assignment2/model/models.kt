package com.example.a8130918_assignment2.model
import android.R
import android.os.Parcelable
import kotlinx.parcelize.Parcelize
// already have these two:
data class LoginRequest(val username: String, val password: String)
data class LoginResponse(val keypass: String)

// one item on the dashboard (adjust field names to what your UI uses)


@Parcelize
data class DashboardEntity(
    val itemName: String?,
    val category: String?,
    val designer: String?,
    val year: String?,
    val material: String?,
    val description: String?
) : Parcelable
// wrapper returned by /dashboard/{keypass}
data class EntitiesResponse(
    val entities: List<DashboardEntity>,
    val entityTotal: Int
)

