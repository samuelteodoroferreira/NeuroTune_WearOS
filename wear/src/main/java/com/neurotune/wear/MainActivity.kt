package com.neurotune.wear

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Scaffold
import com.neurotune.wear.data.datalayer.DataLayerService
import com.neurotune.wear.data.repository.QuoteRepository
import com.neurotune.wear.data.repository.WeatherRepository
import com.neurotune.wear.data.sensor.SimpleSensorService
import com.neurotune.wear.ui.navigation.NeuroTuneNavigation
import com.neurotune.wear.ui.viewmodel.BreathingViewModel
import com.neurotune.wear.ui.viewmodel.MainViewModel
import com.neurotune.wear.util.PermissionHelper

class MainActivity : ComponentActivity() {
    private lateinit var sensorService: SimpleSensorService
    private lateinit var dataLayerService: DataLayerService
    private lateinit var weatherRepository: WeatherRepository
    private lateinit var quoteRepository: QuoteRepository
    private lateinit var mainViewModel: MainViewModel
    private lateinit var breathingViewModel: BreathingViewModel
    
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        // Verificar se todas as permissões foram concedidas
        val allGranted = permissions.all { it.value }
        if (allGranted) {
            // Permissões concedidas, inicializar serviços
            initializeServices()
        } else {
            // Algumas permissões foram negadas
            // Continuar mesmo assim (algumas funcionalidades podem não funcionar)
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
        
        // BODY_SENSORS - Android 12+ (API 31+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.BODY_SENSORS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permissionsToRequest.add(Manifest.permission.BODY_SENSORS)
            }
        }
        
        // ACTIVITY_RECOGNITION - Android 10+ (API 29+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACTIVITY_RECOGNITION
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permissionsToRequest.add(Manifest.permission.ACTIVITY_RECOGNITION)
            }
        }
        
        // Location permissions
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionsToRequest.add(Manifest.permission.ACCESS_FINE_LOCATION)
        }
        
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionsToRequest.add(Manifest.permission.ACCESS_COARSE_LOCATION)
        }
        
        if (permissionsToRequest.isNotEmpty()) {
            // Solicitar permissões
            requestPermissionLauncher.launch(permissionsToRequest.toTypedArray())
        } else {
            // Todas as permissões já foram concedidas
            initializeServices()
        }
    }
    
    private fun initializeServices() {
        // Inicializar serviços
        sensorService = SimpleSensorService(this)
        dataLayerService = DataLayerService(this)
        weatherRepository = WeatherRepository(this) // Passar context para verificar permissões
        quoteRepository = QuoteRepository()
        
        // Inicializar ViewModels
        mainViewModel = MainViewModel(
            sensorService = sensorService,
            dataLayerService = dataLayerService,
            weatherRepository = weatherRepository,
            quoteRepository = quoteRepository
        )
        
        breathingViewModel = BreathingViewModel(
            sensorService = sensorService,
            dataLayerService = dataLayerService
        )
        
        setContent {
            WearApp(
                mainViewModel = mainViewModel,
                breathingViewModel = breathingViewModel
            )
        }
    }
}

@Composable
fun WearApp(
    mainViewModel: MainViewModel,
    breathingViewModel: BreathingViewModel
) {
    MaterialTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) {
            NeuroTuneNavigation(
                mainViewModel = mainViewModel,
                breathingViewModel = breathingViewModel
            )
        }
    }
}