// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.Context;
import android.media.AudioManager;

public final class j {

    public final Context a;
    public final AudioManager b;
    public h c;

    public j(Context p0) {
        super();
        this.a = p0;
        Object var1 = p0.getSystemService("audio");
        this.b = var1;
        return;
    }
}
