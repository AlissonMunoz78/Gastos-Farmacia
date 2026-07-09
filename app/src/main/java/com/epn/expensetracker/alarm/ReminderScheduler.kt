package com.epn.expensetracker.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.epn.expensetracker.data.local.AppDatabase
import com.epn.expensetracker.data.local.MedicationEntity
import java.util.Calendar

object ReminderScheduler {

    private const val BASE_REQUEST_CODE = 2000

    fun programarMedicamento(context: Context, medicamento: MedicationEntity) {
        if (!medicamento.activo) return

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val intent = Intent(context, AlarmReceiver::class.java).apply {
            putExtra(AlarmReceiver.EXTRA_NOMBRE, medicamento.nombre)
            putExtra(AlarmReceiver.EXTRA_DOSIS, medicamento.dosis)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            BASE_REQUEST_CODE + medicamento.id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val calendario = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, medicamento.hora)
            set(Calendar.MINUTE, medicamento.minuto)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        if (calendario.timeInMillis <= System.currentTimeMillis()) {
            calendario.add(Calendar.DAY_OF_MONTH, 1)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                calendario.timeInMillis,
                pendingIntent
            )
        } else {
            alarmManager.setExact(
                AlarmManager.RTC_WAKEUP,
                calendario.timeInMillis,
                pendingIntent
            )
        }
    }

    fun cancelarMedicamento(context: Context, medicamento: MedicationEntity) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val intent = Intent(context, AlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            BASE_REQUEST_CODE + medicamento.id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.cancel(pendingIntent)
    }

    fun reprogramarTodos(context: Context) {
        cancelarTodos(context)

        val db = AppDatabase.getInstance(context)
        kotlinx.coroutines.runBlocking {
            val activos = db.medicationDao().obtenerActivosSync()
            activos.forEach { medicamento ->
                programarMedicamento(context, medicamento)
            }
        }
    }

    fun programarProximo(context: Context) {
        reprogramarTodos(context)
    }

    private fun cancelarTodos(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val intent = Intent(context, AlarmReceiver::class.java)
        for (i in 0..100) {
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                BASE_REQUEST_CODE + i,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            alarmManager.cancel(pendingIntent)
        }
    }
}
