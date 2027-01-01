// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import com.unity3d.player.AudioVolumeHandler;

public final class h extends ContentObserver {

    public final AudioVolumeHandler a;
    public final AudioManager b;
    public final int c;
    public int d;

    public h(Handler p0, AudioManager p1, AudioVolumeHandler p2) {
        super(p0);
        this.b = p1;
        this.c = 3;
        this.a = p2;
        int var1 = p1.getStreamVolume(3);
        this.d = var1;
        return;
    }

    public final void onChange(boolean p0, Uri p1) {
        if (this.b != null) {
            if (this.a != null) {
                int var1 = this.b.getStreamVolume(this.c);
                if (var1 != this.d) {
                    this.d = var1;
                    this.a.onAudioVolumeChanged(var1);
                }
            }
        }
        return;
    }
}
