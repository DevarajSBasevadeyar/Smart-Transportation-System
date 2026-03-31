package com.college.smarttransport.data.repository

import com.college.smarttransport.data.models.OperationAlert
import com.college.smarttransport.data.models.AlertType
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class OperationAlertsRepository {
    fun getAlertsRealtime(): Flow<List<OperationAlert>> = flow {
        delay(1000)
        emit(emptyList())
    }

    suspend fun getAlertsByBus(busNo: String): List<OperationAlert> {
        delay(300)
        return emptyList()
    }

    suspend fun getAlertsByType(alertType: AlertType): List<OperationAlert> {
        delay(300)
        return emptyList()
    }

    suspend fun getAlertsByBusAndType(busNo: String, alertType: AlertType): List<OperationAlert> {
        delay(300)
        return emptyList()
    }
}