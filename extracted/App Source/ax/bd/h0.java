// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.h0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.jc.a;

public final class h0 extends a {

    public static final Parcelable$Creator CREATOR;
    public final f0 X;
    public final String Y;
    public final long Z;
    public final String q;

    static {
        Object var1 = new Object();
        h0.CREATOR = var1;
        return;
    }

    public h0(h0 p0, long p1) {
        super();
        k.g(p0);
        this.q = p0.q;
        this.X = p0.X;
        this.Y = p0.Y;
        this.Z = p1;
        return;
    }

    public h0(String p0, f0 p1, String p2, long p3) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        return;
    }

    public final String toString() {
        String var1 = String.valueOf(this.X);
        String var2 = String.valueOf(this.Y);
        int var3 = var2.length();
        String var4 = String.valueOf(this.q);
        int var5 = var4.length();
        int var6 = var1.length();
        StringBuilder var7 = new StringBuilder(((((var3 + var3) + var5) + ((var3 + var3) + var5)) + var6));
        a0.m(var7, "origin=", this.Y, ",name=", this.q);
        String var8 = d.e(var7, ",params=", var1);
        return var8;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        i0.a(this, p0, p1);
        return;
    }
}
