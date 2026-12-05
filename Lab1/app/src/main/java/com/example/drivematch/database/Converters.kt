package com.example.drivematch.database

import androidx.room3.ColumnTypeConverter
import kotlinx.serialization.json.Json

class Converters {
    @ColumnTypeConverter
    fun convertListToString(list: List<String>) : String {
        return Json.encodeToString(list)
    }

    @ColumnTypeConverter
    fun convertStringToList(string: String) : List<String> {
        return Json.decodeFromString(string)
    }

}