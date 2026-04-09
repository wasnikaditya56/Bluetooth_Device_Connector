package com.aditya.a.wasnik.bluetoothdeviceconnector.bluetooth

import android.Manifest
import android.app.Activity
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import android.content.Context
import android.content.Intent
import androidx.annotation.RequiresPermission
import java.util.UUID

class BluetoothRepository(private val context: Context) {

    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()

    fun isBluetoothEnabled():Boolean {
        return bluetoothAdapter?.isEnabled == true
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    fun enableBluetooth(activity:Activity){
        val intent = Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE)
        activity.startActivity(intent)
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    fun getPairedDevices(): Set<BluetoothDevice>?{
        return bluetoothAdapter?.bondedDevices
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    fun connectToDevice(device: BluetoothDevice): BluetoothSocket? {
            val uuid:UUID = device.uuids[0].uuid
            val socket = device.createRfcommSocketToServiceRecord(uuid)
            socket.connect()
            return socket
    }

}