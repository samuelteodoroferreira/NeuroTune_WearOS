package com.neurotune.wear.util

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

object PermissionHelper {
    // Permissões necessárias para o Wear OS
    val WEAR_PERMISSIONS = arrayOf(
        Manifest.permission.BODY_SENSORS,
        Manifest.permission.ACTIVITY_RECOGNITION,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    )
    
    /**
     * Verifica se todas as permissões necessárias foram concedidas
     */
    fun hasAllPermissions(context: Context): Boolean {
        return WEAR_PERMISSIONS.all { permission ->
            ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
        }
    }
    
    /**
     * Verifica se uma permissão específica foi concedida
     */
    fun hasPermission(context: Context, permission: String): Boolean {
        return ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
    }
    
    /**
     * Retorna lista de permissões que ainda não foram concedidas
     */
    fun getMissingPermissions(context: Context): Array<String> {
        return WEAR_PERMISSIONS.filter { permission ->
            !hasPermission(context, permission)
        }.toTypedArray()
    }
}

