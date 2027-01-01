// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.AudioVolumeHandler (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import com.unity3d.player.a.i;
import com.unity3d.player.a.j;

public class AudioVolumeHandler implements i {

    public j a;

    public AudioVolumeHandler(Context p0) {
        super();
        j var1 = new j(p0);
        this.a = var1;
        Looper var2 = Looper.getMainLooper();
        Handler var3 = new Handler(var2);
        h var4 = new h(var3, var1.b, this);
        var1.c = var4;
        ContentResolver var5 = p0.getContentResolver();
        var5.registerContentObserver(Settings$System.CONTENT_URI, true, var1.c);
        return;
    }

    public final void onAudioVolumeChanged(int p0) /* native */;
}
