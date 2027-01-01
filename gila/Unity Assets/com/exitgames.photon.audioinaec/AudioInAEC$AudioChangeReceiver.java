// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AudioInAEC$AudioChangeReceiver (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class AudioInAEC$AudioChangeReceiver extends BroadcastReceiver {

    final AudioInAEC this$0;

    private AudioInAEC$AudioChangeReceiver(AudioInAEC p0) {
        this.this$0 = p0;
        super();
        return;
    }

    AudioInAEC$AudioChangeReceiver(AudioInAEC p0, AudioInAEC$1 p1) {
        this(p0);
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        StringBuilder var1 = new StringBuilder("updateAudioDevice: AudioChangeReceiver action: ");
        String var2 = p1.getAction();
        var1.append(var2);
        String var3 = var1.toString();
        int var4 = Log.i("[PV] [AI]", var3);
        Timer var5 = new Timer();
        AudioInAEC$AudioChangeReceiver$1 var6 = new AudioInAEC$AudioChangeReceiver$1(this);
        var5.schedule(var6, 500L);
        return;
    }
}
