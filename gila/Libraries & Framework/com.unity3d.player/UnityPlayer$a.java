// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayer$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.telephony.PhoneStateListener;

public class UnityPlayer$a extends PhoneStateListener {

    public int a;
    public final UnityPlayer b;

    public UnityPlayer$a(UnityPlayer p0) {
        this.b = p0;
        super();
        this.a = 0;
        return;
    }

    public final void onCallStateChanged(int p0, String p1) {
        this.a = p0;
        if (p0 != 1) {
        }
        this.b.nativeMuteMasterAudio(false);
        return;
    }
}
