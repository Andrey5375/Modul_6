package com.example.heartratemonitor.presentation.scanner

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.heartratemonitor.data.ble.BleManager
import com.example.heartratemonitor.data.ble.ConnectionState
import com.example.heartratemonitor.domain.model.BleDevice
import kotlinx.coroutines.flow.StateFlow

class ScannerViewModel(application: Application) : AndroidViewModel(application) {
    val bleManager = BleManager(application)

    val scannedDevices: StateFlow<List<BleDevice>> = bleManager.scannedDevices
    val isScanning: StateFlow<Boolean> = bleManager.isScanning
    val connectionState: StateFlow<ConnectionState> = bleManager.connectionState
    val heartRate: StateFlow<Int?> = bleManager.heartRate

    fun startScan() = bleManager.startScan()
    fun stopScan() = bleManager.stopScan()
    fun connect(address: String) = bleManager.connect(address)
    fun disconnect() = bleManager.disconnect()

    override fun onCleared() {
        super.onCleared()
        bleManager.stopScan()
        bleManager.disconnect()
    }
}
