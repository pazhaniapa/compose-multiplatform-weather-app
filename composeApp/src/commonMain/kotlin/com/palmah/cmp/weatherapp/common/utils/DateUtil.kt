package com.palmah.composeweatherapp.common.utils

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.DateTimeFormat
import kotlinx.datetime.format.DateTimeFormatBuilder
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

object DateUtil {
    @OptIn(ExperimentalTime::class)
    fun formatDate(timestampMillis: Long, dateTimeFormat: DateTimeFormat<LocalDateTime>): String {
        val instant = Instant.fromEpochMilliseconds(timestampMillis)
        val dateTime = instant.toLocalDateTime(TimeZone.currentSystemDefault()).format(dateTimeFormat)
        return dateTime
    }

    fun getMMDDYYDateFormat() : DateTimeFormat<LocalDateTime> {
        return LocalDateTime.Format {
            day()
            char('/')
            monthNumber()
            char('/')
            yearTwoDigits(1960)
        }
    }
}