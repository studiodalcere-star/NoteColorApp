package com.notecolor.app

import java.io.Serializable

data class Note(
    val id: String = System.currentTimeMillis().toString(),
    var title: String = "",
    var body: String = "",
    var color: Int = 0xFFFFD166.toInt(),
    var timestamp: Long = System.currentTimeMillis()
) : Serializable
