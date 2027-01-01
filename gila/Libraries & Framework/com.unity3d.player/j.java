// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import com.google.android.play.core.assetpacks.AssetPackManager;
import java.util.HashSet;

public final class j {

    public static j e;
    public final UnityPlayer a;
    public final AssetPackManager b;
    public final HashSet c;
    public f d;

    public j(UnityPlayer p0, Context p1) {
        super();
        if (j.e == null) {
            this.a = p0;
            AssetPackManager var1 = AssetPackManagerFactory.getInstance(p1);
            this.b = var1;
            HashSet var2 = new HashSet();
            this.c = var2;
            return;
        }
        RuntimeException var3 = new RuntimeException("AssetPackManagerWrapper should be created only once. Use getInstance() instead.");
        throw var3;
    }
}
