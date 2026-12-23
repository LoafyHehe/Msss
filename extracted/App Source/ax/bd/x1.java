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
        super();
        this.a = p2;
        this.b = p3;
        this.d = p1;
        this.c = p0;
        return;
    }

    public static x1 a(h0 p0) {
        Bundle var1 = p0.X.u();
        x1 var2 = new x1(p0.Z, r2, var1, p0.q, p0.Y);
        return var2;
    }

    public final h0 b() {
        Bundle var1 = new Bundle(this.d);
        f0 var2 = new f0(var1);
        h0 var3 = new h0(this.a, var2, this.b, this.c, r5);
        return var3;
    }

    public final String toString() {
        String var1 = this.d.toString();
        String var2 = String.valueOf(this.b);
        int var3 = var2.length();
        String var4 = String.valueOf(this.a);
        int var5 = var4.length();
        int var6 = var1.length();
        StringBuilder var7 = new StringBuilder(((((var3 + var3) + var5) + ((var3 + var3) + var5)) + var6));
        a0.m(var7, "origin=", this.b, ",name=", this.a);
        String var8 = d.e(var7, ",params=", var1);
        return var8;
    }
}
