package com.example.secretlab.debug

import android.util.Log

class SecurityLogger {
    fun reportGateOpen(openSecret: String, travelCard: String) {
        val secretMask = if (openSecret.length > 2) openSecret.take(2) + "***" else "***"
        val cardMask = if (travelCard.length > 4) travelCard.take(4) + "..." else "..."
        Log.d("NorthGate", "gate=open secret=$secretMask card=$cardMask")
    }
}
