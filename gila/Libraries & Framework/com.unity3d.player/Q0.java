// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.Q0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import java.util.concurrent.Semaphore;

public final class Q0 implements Runnable {

    public final UnityPlayerForActivityOrService a;
    public final String b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final Semaphore l;
    public final UnityPlayerForActivityOrService m;

    public Q0(UnityPlayerForActivityOrService p0, UnityPlayerForActivityOrService p1, String p2, int p3, boolean p4, boolean p5, boolean p6, boolean p7, String p8, int p9, boolean p10, boolean p11, Semaphore p12) {
        this.m = p0;
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        this.k = p11;
        this.l = p12;
        super();
        return;
    }

    public final void run() {
        r var1 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.m);
        if (var1 != null) {
            UnityPlayerForActivityOrService.-$$Nest$mdismissSoftInput(this.m);
        }
        int var2 = SoftInputProvider.a();
        int var3 = k.a(var2);
        if (var3 != 2) {
            if (var3 != 3) {
                J var4 = new J(this.m.mContext, this.a);
            } else {
                t.Log(6, "When using URS, all soft input events are forwarded to the client. This code path should not be used.");
                F var5 = new F(this.m.mContext, this.a);
            }
        }
        UnityPlayerForActivityOrService.-$$Nest$fputmSoftInput(this.m, var5);
        r var6 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.m);
        var6.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
        r var7 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.m);
        P0 var8 = new P0(this);
        var7.a(var8);
        r var9 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.m);
        var9.a();
        UnityPlayerForActivityOrService.-$$Nest$mnativeReportKeyboardConfigChanged(this.m);
        this.l.release();
        return;
        StringBuilder var12 = new StringBuilder("Exception when opening Softinput ");
        var12.append(var11);
        String var13 = var12.toString();
        t.Log(6, var13);
        continue;
        this.l.l.release();
        throw var10;
    }
}
