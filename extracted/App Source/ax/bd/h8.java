// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.h8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import android.os.Parcel;
import ax.jc.a;

public final class h8 extends a {

    public static final Parcelable$Creator CREATOR;
    public byte[] X;
    public final String Y;
    public final Bundle Z;
    public final int n0;
    public final long o0;
    public String p0;
    public final long q;

    static {
        new Object();
        h8.CREATOR = new Object();
        return;
    }

    public h8(long p0, byte[] p1, String p2, Bundle p3, int p4, long p5, String p6) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        new a().n0 = p4;
        new a().o0 = p5;
        new a().p0 = p6;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 8);
        p0.writeLong(this.q, r3);
        if (this.X != null && this.X != 0) {
            // jump to target [offset 3]
        }
        int var7 = m0.q(p0, 2);
        p0.writeByteArray(this.X);
        m0.s(p0, var7);
        m0.m(p0, 3, this.Y);
        m0.j(p0, 4, this.Z);
        m0.t(p0, 5, 4);
        p0.writeInt(this.n0);
        m0.t(p0, 6, 8);
        p0.writeLong(this.o0, 8);
        m0.m(p0, 7, this.p0);
        m0.s(p0, var1);
        return;
    }
}
