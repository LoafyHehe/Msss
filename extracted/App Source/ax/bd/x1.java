// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class x1 {

    public final String a;
    public final String b;
    public final long c;
    public final Bundle d;

    public x1(long p0, Bundle p1, String p2, String p3) {
        new Object();
        new Object().a = p2;
        new Object().b = p3;
        new Object().d = p1;
        new Object().c = p0;
        return;
    }

    public static x1 a(h0 p0) {
        Bundle var1 = p0.X.u();
        new x1(p0.Z, r2, var1, p0.q, p0.Y);
        return new x1(p0.Z, r2, var1, p0.q, p0.Y);
    }

    public final h0 b() {
        new Bundle(this.d);
        new f0(new Bundle(this.d));
        new h0(this.a, new f0(new Bundle(this.d)), this.b, this.c, r5);
        return new h0(this.a, new f0(new Bundle(this.d)), this.b, this.c, r5);
    }

    public final String toString() {
        String var1 = this.d.toString();
        String var2 = String.valueOf(this.b);
        int var3 = var2.length();
        String var4 = String.valueOf(this.a);
        int var5 = var4.length();
        int var6 = var1.length();
        new StringBuilder(var3);
        a0.m(new StringBuilder(var3), "origin=", this.b, ",name=", this.a);
        String var9 = d.e(new StringBuilder(var3), ",params=", var1);
        return var9;
    }
}
