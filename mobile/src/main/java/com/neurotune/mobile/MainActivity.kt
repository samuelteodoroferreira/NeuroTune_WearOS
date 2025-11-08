package com.neurotune.mobile

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import com.neurotune.mobile.data.datalayer.MobileDataLayerService
import com.neurotune.mobile.ui.navigation.MobileNavigation
import com.neurotune.mobile.ui.theme.NeuroTuneTheme
import com.neurotune.mobile.ui.viewmodel.MobileViewModel

class MainActivity : ComponentActivity() {
    private lateinit var dataLayerService: MobileDataLayerService
    private lateinit var viewModel: MobileViewModel
    
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        // Verificar se todas as permissões foram concedidas
        val allGranted = permissions.all { it.value }
        if (allGranted) {
            // Permissões concedidas, inicializar serviços
            initializeServices()
        } else {
            // Algumas permissões foram negadas, continuar mesmo assim
            initializeServices()
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Solicitar permissões antes de inicializar
        requestPermissions()
    }
    
    private fun requestPermissions() {
        val permissionsToRequest = mutableListOf<String>()
        
        // Para o mobile, as permissões são principalmente para notificações
        // INTERNET e VIBRATE não precisam de solicitação em runtime
        
        // Se precisar de localização no futuro, adicionar aqui
        // if (ContextCompat.checkSelfPermission(
        //         this,
        //         Manifest.permission.ACCESS_FINE_LOCATION
        //     ) != PackageManager.PERMISSION_GRANTED
        // ) {
        //     permissionsToRequest.add(Manifest.permission.ACCESS_FINE_LOCATION)
        // }
        
        if (permissionsToRequest.isNotEmpty()) {
            // Solicitar permissões
            requestPermissionLauncher.launch(permissionsToRequest.toTypedArray())
        } else {
            // Todas as permissões já foram concedidas ou não são necessárias
            initializeServices()
        }
    }
    
    private fun initializeServices() {
        dataLayerService = MobileDataLayerService(this)
        viewModel = MobileViewModel(dataLayerService)
        
        setContent {
            NeuroTuneTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MobileNavigation(viewModel = viewModel)
                }
            }
        }
    }
}

