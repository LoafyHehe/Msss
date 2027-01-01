// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.HFPStatus$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class HFPStatus$1 extends BroadcastReceiver {

    final HFPStatus a;

    HFPStatus$1(HFPStatus p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        int var1 = p1.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
        if (var1 == 1) {
            this.a.f = 2;
            this.a.a();
            if (this.a.c) {
                this.a.d.setMode(3);
            }
        }
        return;
    }
}
