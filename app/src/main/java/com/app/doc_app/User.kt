// User.kt
package com.app.doc_app

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val id: Int,
    val name: String,
    val gender: String
) : Parcelable
