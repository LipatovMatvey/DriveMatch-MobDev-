package com.example.drivematch.component

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun formatRentalDate(millis: Long): String =
    DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
        .withZone(ZoneId.systemDefault())
        .format(Instant.ofEpochMilli(millis))