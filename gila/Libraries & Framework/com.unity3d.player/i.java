// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

public final class i implements OnCompleteListener {

    public final IAssetPackManagerStatusQueryCallback a;
    public final UnityPlayer b;
    public final String[] c;

    public i(UnityPlayer p0, IAssetPackManagerStatusQueryCallback p1, String[] p2) {
        super();
        this.b = p0;
        this.a = p1;
        this.c = p2;
        return;
    }

    public final void onComplete(Task p0) {
        if (this.a == null) {
            return;
        }
        Object var1 = p0.getResult();
        Map var2 = var1.packStates();
        int var3 = var2.size();
        Collection var4 = var2.values();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6) {
            Object var7 = var5.next();
            String var8 = var7.name();
            new String[var3][0] = var8;
            int var9 = var7.status();
            new int[var3][0] = var9;
            int var10 = var7.errorCode();
            new int[var3][0] = var10;
            continue;
        }
        long var11 = var1.totalBytes();
        h var12 = new h(this.a, var11, new String[var3], new int[var3], new int[var3]);
        this.b.invokeOnMainThread(var12);
        return;
        String var14 = var13.getMessage();
        if (0 < this.c.length) {
            boolean var15 = var14.contains(this.c[0]);
            if (var15) {
                new String[this.b][0] = this.c[0];
                if ((var13 instanceof AssetPackException)) {
                    int var16 = var13.getErrorCode();
                } else {
                    Throwable var17 = var13.getCause();
                    if (var17 != null) { continue; }
                }
                h var18 = new h(this.a, 0L, new String[this.b], var15, var17);
                this.b.invokeOnMainThread(var18);
                return;
            }
            continue;
        }
        if (0 < this.c.length) {
            new int[this.c.length][0] = 0;
            if ((var13 instanceof AssetPackException)) {
                int var19 = var13.getErrorCode();
            } else {
                Throwable var20 = var13.getCause();
                if (var20 != null) { continue; }
            }
            new int[this.c.length][0] = -100;
            continue;
        }
        h var21 = new h(this.a, 0L, this.c, new int[this.c.length], new int[this.c.length]);
        this.b.invokeOnMainThread(var21);
        return;
    }
}
