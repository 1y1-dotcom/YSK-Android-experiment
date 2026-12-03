package com.example.inspectionlab4

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.inspectionSettings by preferencesDataStore(name = "inspection_settings")
private val INSPECTOR_NAME_KEY = stringPreferencesKey("inspector_name")
private val CUSTOM_DEVICE_KEY = stringPreferencesKey("custom_device_name")
private val CUSTOM_CLASSROOM_KEY = stringPreferencesKey("custom_classroom")

object InspectorNameStore {
    fun observe(context: Context): Flow<String> =
        context.inspectionSettings.data.map { preferences ->
            preferences[INSPECTOR_NAME_KEY] ?: "未设置"
        }

    suspend fun save(context: Context, name: String) {
        context.inspectionSettings.edit { preferences ->
            preferences[INSPECTOR_NAME_KEY] = name.trim()
        }
    }
}

// 加分项：用户自定义的巡检仪器与教室，下次打开时仍保留。
data class InspectionTarget(val deviceName: String, val location: String)

object InspectionTargetStore {
    fun observe(context: Context): Flow<InspectionTarget?> =
        context.inspectionSettings.data.map { preferences ->
            val device = preferences[CUSTOM_DEVICE_KEY]
            val room = preferences[CUSTOM_CLASSROOM_KEY]
            if (device.isNullOrBlank() || room.isNullOrBlank()) null
            else InspectionTarget(device, room)
        }

    suspend fun save(context: Context, target: InspectionTarget) {
        context.inspectionSettings.edit { preferences ->
            preferences[CUSTOM_DEVICE_KEY] = target.deviceName.trim()
            preferences[CUSTOM_CLASSROOM_KEY] = target.location.trim()
        }
    }
}
