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
        new Object();
        h0.CREATOR = new Object();
        return;
    }

    public h0(h0 p0, long p1) {
        new a();
        k.g(p0);
        new a().q = p0.q;
        new a().X = p0.X;
        new a().Y = p0.Y;
        new a().Z = p1;
        return;
    }

    public h0(String p0, f0 p1, String p2, long p3) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        return;
    }

    public final String toString() {
        String var1 = String.valueOf(this.X);
        String var2 = String.valueOf(this.Y);
        int var3 = var2.length();
        String var4 = String.valueOf(this.q);
        int var5 = var4.length();
        int var6 = var1.length();
        new StringBuilder(var3);
        a0.m(new StringBuilder(var3), "origin=", this.Y, ",name=", this.q);
        String var9 = d.e(new StringBuilder(var3), ",params=", var1);
        return var9;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        i0.a(this, p0, p1);
        return;
    }
}
