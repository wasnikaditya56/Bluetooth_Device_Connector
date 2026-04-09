package com.aditya.a.wasnik.bluetoothdeviceconnector.bluetooth

import android.bluetooth.BluetoothDevice
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Collections.emptyList

class BLuetoothViewModel(private val repository: BluetoothRepository): ViewModel() {

    var deviceList by mutableStateOf(listOf<BluetoothDevice>())
        private set

    var isConnected by mutableStateOf(false)
        private set

    fun loadPairedDevices() {
        deviceList = repository.getPairedDevices()?.toList() ?: emptyList()
    }

    fun connect(device: BluetoothDevice){
        viewModelScope.launch(Dispatchers.IO){
            try {
                    repository.connectToDevice(device)
                isConnected = true
            }catch(e:Exception){
                isConnected = false
            }
        }
    }

}