package com.aditya.a.wasnik.bluetoothdeviceconnector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.aditya.a.wasnik.bluetoothdeviceconnector.bluetooth.BLuetoothViewModel
import com.aditya.a.wasnik.bluetoothdeviceconnector.bluetooth.BluetoothRepository
import com.aditya.a.wasnik.bluetoothdeviceconnector.bluetooth.BluetoothScreen
import com.aditya.a.wasnik.bluetoothdeviceconnector.ui.theme.BluetoothDeviceConnectorTheme

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: BLuetoothViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repo  = BluetoothRepository(this)
        viewModel = BLuetoothViewModel(repo)
        setContent {
            BluetoothDeviceConnectorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BluetoothScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BluetoothDeviceConnectorTheme {
        Greeting("Android")
    }
}