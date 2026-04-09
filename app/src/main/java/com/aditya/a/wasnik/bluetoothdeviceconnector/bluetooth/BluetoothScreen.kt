package com.aditya.a.wasnik.bluetoothdeviceconnector.bluetooth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun BluetoothScreen(viewModel: BLuetoothViewModel) {

    val devices = viewModel.deviceList
    val context = LocalContext.current

    Column(modifier = Modifier.padding(16.dp)) {

        Button(onClick = {viewModel.loadPairedDevices()}) {
            Text("Load Paired Devices")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(devices){ device ->
                DeviceItem(device = device){
                    viewModel.connect(device)
                }
            }
        }
    }
}