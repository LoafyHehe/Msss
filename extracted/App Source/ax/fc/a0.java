// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import ax.jc.a;

public final class a0 extends a {

    public static final Parcelable$Creator CREATOR;
    public final boolean X;
    public final boolean Y;
    public final Context Z;
    public final boolean n0;
    public final boolean o0;
    public final String q;

    static {
        new Object();
        a0.CREATOR = new Object();
        return;
    }

    public a0(String p0, boolean p1, boolean p2, IBinder p3, boolean p4, boolean p5) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        a var5 = a$a.r(p3);
        Object var6 = b.w(var5);
        new a().Z = var6;
        new a().n0 = p4;
        new a().o0 = p5;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.m(p0, 1, this.q);
        m0.t(p0, 2, 4);
        p0.writeInt(this.X);
        m0.t(p0, 3, 4);
        p0.writeInt(this.Y);
        new b(this.Z);
        m0.k(p0, 4, new b(this.Z));
        m0.t(p0, 5, 4);
        p0.writeInt(this.n0);
        m0.t(p0, 6, 4);
        p0.writeInt(this.o0);
        m0.s(p0, var1);
        return;
    }
}
