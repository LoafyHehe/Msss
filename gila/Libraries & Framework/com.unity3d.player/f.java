// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import com.google.android.play.core.assetpacks.AssetPackStateUpdateListener;
import java.util.HashSet;

public final class f implements AssetPackStateUpdateListener {

    public final HashSet a;
    public final UnityPlayer b;
    public final j c;

    public f(j p0, UnityPlayer p1, IAssetPackManagerDownloadStatusCallback p2) {
        this.c = p0;
        super();
        this.b = p1;
        HashSet var1 = new HashSet();
        this.a = var1;
        boolean var2 = var1.add(p2);
        return;
    }

    public final void a(IAssetPackManagerDownloadStatusCallback p0) {
        boolean var1 = this.a.add(p0);
        return;
        throw var2;
    }

    public final void onStateUpdate(Object p0) {
        int var1 = p0.status();
        if (var1 != 4) {
            int var2 = p0.status();
            if (var2 != 5) {
                int var3 = p0.status();
                if (var3 != 0) { break; }
            }
        }
        String var4 = p0.name();
        boolean var5 = this.c.c.remove(var4);
        boolean var6 = this.c.c.isEmpty();
        if (var6) {
            if ((this.c.d instanceof f)) {
                this.c.b.unregisterListener(this.c.d);
            }
            this.c.d = null;
        }
        int var7 = this.a.size();
        if (var7 == 0) {
            return;
        }
        Object var8 = this.a.clone();
        String var9 = p0.name();
        int var10 = p0.status();
        long var11 = p0.totalBytesToDownload();
        long var12 = p0.bytesDownloaded();
        int var13 = p0.transferProgressPercentage();
        int var14 = p0.errorCode();
        e var15 = new e(var8, var9, var10, var11, var12, var13, var14);
        this.b.invokeOnMainThread(var15);
        return;
        throw var16;
        throw var17;
    }
}
