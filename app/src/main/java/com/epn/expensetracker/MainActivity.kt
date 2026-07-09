package com.epn.expensetracker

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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.epn.expensetracker.alarm.ReminderScheduler
import com.epn.expensetracker.data.local.AppDatabase
import com.epn.expensetracker.data.repository.MedicationRepository
import com.epn.expensetracker.ui.MedicationScreen
import com.epn.expensetracker.ui.MedicationViewModel
import com.epn.expensetracker.ui.MedicationViewModelFactory
import com.epn.expensetracker.ui.theme.MedicationTrackerTheme

class MainActivity : ComponentActivity() {

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            reprogramarAlarmas()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getInstance(applicationContext)
        val repository = MedicationRepository(database.medicationDao())
        val viewModelFactory = MedicationViewModelFactory(repository)

        solicitarPermisos()

        setContent {
            MedicationTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: MedicationViewModel = viewModel(factory = viewModelFactory)

                    MedicationScreen(
                        viewModel = viewModel,
                        onMedicamentosChange = { reprogramarAlarmas() }
                    )
                }
            }
        }
    }

    private fun solicitarPermisos() {
        val permisos = mutableListOf<String>()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permisos.add(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.SCHEDULE_EXACT_ALARM
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permisos.add(Manifest.permission.SCHEDULE_EXACT_ALARM)
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.VIBRATE
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permisos.add(Manifest.permission.VIBRATE)
            }
        }

        if (permisos.isNotEmpty()) {
            requestPermissionLauncher.launch(permisos.first())
        } else {
            reprogramarAlarmas()
        }
    }

    private fun reprogramarAlarmas() {
        ReminderScheduler.reprogramarTodos(this)
    }
}
