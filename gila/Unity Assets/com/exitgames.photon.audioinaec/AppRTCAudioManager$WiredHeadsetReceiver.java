// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCAudioManager$WiredHeadsetReceiver (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class AppRTCAudioManager$WiredHeadsetReceiver extends BroadcastReceiver {

    private static final int HAS_MIC = 1;
    private static final int HAS_NO_MIC = 0;
    private static final int STATE_PLUGGED = 1;
    private static final int STATE_UNPLUGGED;
    final AppRTCAudioManager this$0;

    private AppRTCAudioManager$WiredHeadsetReceiver(AppRTCAudioManager p0) {
        this.this$0 = p0;
        super();
        return;
    }

    AppRTCAudioManager$WiredHeadsetReceiver(AppRTCAudioManager p0, AppRTCAudioManager$1 p1) {
        this(p0);
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        int var1 = p1.getIntExtra("state", 0);
        int var2 = p1.getIntExtra("microphone", 0);
        String var3 = p1.getStringExtra("name");
        StringBuilder var4 = new StringBuilder("WiredHeadsetReceiver.onReceive");
        String var5 = AppRTCUtils.getThreadInfo();
        var4.append(var5);
        var4.append(": a=");
        String var6 = p1.getAction();
        var4.append(var6);
        var4.append(", s=");
        if (var1 != 0) {
        }
        var4.append("plugged");
        var4.append(", m=");
        if (var2 != 1) {
        }
        var4.append("no mic");
        var4.append(", n=");
        var4.append(var3);
        var4.append(", sb=");
        boolean var7 = this.isInitialStickyBroadcast();
        var4.append(var7);
        String var8 = var4.toString();
        int var9 = Log.d("[PV] [AI] AppRTCAudioManager", var8);
        if (var1 == 1) {
        }
        boolean var10 = AppRTCAudioManager.access$002(this.this$0, true);
        this.this$0.updateAudioDeviceState();
        return;
    }
}
