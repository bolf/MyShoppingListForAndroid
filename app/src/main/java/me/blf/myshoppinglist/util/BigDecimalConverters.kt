package me.blf.myshoppinglist.util

import androidx.room3.ColumnTypeConverter
import java.math.BigDecimal

class BigDecimalConverters {
    @ColumnTypeConverter
    fun fromBigDecimal(value: BigDecimal?): String? {
        return value?.toPlainString()
    }

    @ColumnTypeConverter
    fun toBigDecimal(value: String?): BigDecimal? {
        return value?.let { BigDecimal(it) }
    }
}