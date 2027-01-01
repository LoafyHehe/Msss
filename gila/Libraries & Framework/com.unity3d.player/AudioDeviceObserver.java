// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.AudioDeviceObserver (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.media.AudioManager;

class AudioDeviceObserver {

    private final AudioManager a;
    private final boolean b;
    private final k c;

    static boolean -$$Nest$fgetb(AudioDeviceObserver p0) {
        return p0.b;
    }

    public AudioDeviceObserver(Context p0) {
        super();
        boolean var1 = this.AndroidAudioLoggingEnabled();
        this.b = var1;
        k var2 = new k(this);
        this.c = var2;
        Object var3 = p0.getSystemService("audio");
        this.a = var3;
        return;
    }

    public final void AndroidAudioDeviceListChanged() /* native */;

    public final boolean AndroidAudioLoggingEnabled() /* native */;

    public final void a() {
        this.a.registerAudioDeviceCallback(this.c, null);
        return;
    }

    public final void b() {
        this.a.unregisterAudioDeviceCallback(this.c);
        return;
    }
}
