// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.HFPStatus (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.media.AudioManager;

public class HFPStatus {

    public final Context a;
    public BroadcastReceiver b;
    public boolean c;
    public final AudioManager d;
    public boolean e;
    public int f;

    public HFPStatus(Context p0) {
        super();
        this.b = null;
        this.c = false;
        this.d = null;
        this.e = false;
        this.f = 1;
        this.a = p0;
        Object var1 = p0.getSystemService("audio");
        this.d = var1;
        this.initHFPStatusJni();
        return;
    }

    private final void deinitHFPStatusJni() /* native */;

    private final void initHFPStatusJni() /* native */;

    public final void a() {
        if (this.e) {
            this.e = false;
            this.d.stopBluetoothSco();
        }
        return;
    }

    public final void b() {
        this.clearHFPStat();
        this.deinitHFPStatusJni();
        return;
    }

    public void clearHFPStat() {
        if (this.b != null) {
            this.a.unregisterReceiver(this.b);
            this.b = null;
        }
        this.f = 1;
        this.a();
        return;
    }

    public boolean getHFPStat() {
        if (this.f == 2) {
            return true;
        }
        return false;
    }

    public void requestHFPStat() {
        this.clearHFPStat();
        HFPStatus$1 var1 = new HFPStatus$1(this);
        this.b = var1;
        IntentFilter var2 = new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        Intent var3 = this.a.registerReceiver(var1, var2);
        this.e = true;
        this.d.startBluetoothSco();
        return;
        t.Log(5, "startBluetoothSco() failed. no bluetooth device connected.");
        return;
    }

    public void setHFPRecordingStat(boolean p0) {
        this.c = p0;
        if (!p0) {
            this.d.setMode(0);
        }
        return;
    }
}
