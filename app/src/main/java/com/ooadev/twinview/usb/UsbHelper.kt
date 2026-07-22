package com.ooadev.twinview.usb

import android.content.Context
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager

class UsbHelper (private val context: Context) {

    private val usbManager= context.getSystemService(Context.USB_SERVICE) as UsbManager
    
    fun getConnectedDevices(): Collection<UsbDevice> {
        
        //val usbManager = context.getSystemService(Context.USB_SERVICE) as UsbManager
        
        return usbManager.deviceList.values
    }
    
    fun getDeviceCount(): Int {
        return usbManager.deviceList.size
    }
}
