// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.os.Parcel;
import ax.jc.a;

public final class c0 extends a {

    public static final Parcelable$Creator CREATOR;
    public final String X;
    public final int Y;
    public final int Z;
    public final boolean q;

    static {
        new Object();
        c0.CREATOR = new Object();
        return;
    }

    public c0(String p0, int p1, int p2, boolean p3) {
        new a();
        new a().q = p3;
        new a().X = p0;
        int var4 = j.b(p1);
        new a().Y = var4;
        int var6 = k0.h(p2);
        new a().Z = var6;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.m(p0, 2, this.X);
        m0.t(p0, 3, 4);
        p0.writeInt(this.Y);
        m0.t(p0, 4, 4);
        p0.writeInt(this.Z);
        m0.s(p0, var1);
        return;
    }
}
