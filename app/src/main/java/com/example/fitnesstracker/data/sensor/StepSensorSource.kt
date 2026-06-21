package com.example.fitnesstracker.data.sensor

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StepSensorSource @Inject constructor(
    private val sensorManager: SensorManager
) {

    private val stepSensor: Sensor? =
        sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

    /** False on devices/emulators with no hardware step counter. */
    val isAvailable: Boolean
        get() = stepSensor != null

    /**
     * Cold flow of the raw cumulative step count since the last device boot.
     * Registers the listener on collect, unregisters on cancel (awaitClose),
     * so it only listens while something is actively collecting.
     */
    fun stepUpdates(): Flow<Long> = callbackFlow {
        val sensor = stepSensor
        if (sensor == null) {
            close()                 // no sensor → complete immediately
            return@callbackFlow
        }

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                val raw = event.values.getOrNull(0)?.toLong() ?: return
                trySend(raw)
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
        }

        sensorManager.registerListener(
            listener,
            sensor,
            SensorManager.SENSOR_DELAY_NORMAL   // low-power; step counter is hardware-batched
        )

        awaitClose { sensorManager.unregisterListener(listener) }
    }
}