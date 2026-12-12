package me.blf.myshoppinglist.util

import androidx.room3.ColumnTypeConverter
import me.blf.myshoppinglist.model.FulfilmentState

class FulfilmentStateConverters {
    @ColumnTypeConverter
    fun fromFulfilmentState(value: FulfilmentState?): String? {
        return value?.name
    }

    @ColumnTypeConverter
    fun toFulfilmentState(value: String?): FulfilmentState? {
        return value?.let { FulfilmentState.valueOf(it) }
    }
}