// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.x0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;

public final class x0 implements Parcelable$Creator {

    public static void a(e p0, Parcel p1, int p2) {
        int var1 = m0.q(p1, 20293);
        m0.t(p1, 1, 4);
        p1.writeInt(p0.q);
        m0.t(p1, 2, 4);
        p1.writeInt(p0.X);
        m0.t(p1, 3, 4);
        p1.writeInt(p0.Y);
        m0.m(p1, 4, p0.Z);
        m0.k(p1, 5, p0.n0);
        m0.o(p1, 6, p0.o0, p2);
        m0.j(p1, 7, p0.p0);
        m0.l(p1, 8, p0.q0, p2);
        m0.o(p1, 10, p0.r0, p2);
        m0.o(p1, 11, p0.s0, p2);
        m0.t(p1, 12, 4);
        p1.writeInt(p0.t0);
        m0.t(p1, 13, 4);
        p1.writeInt(p0.u0);
        m0.t(p1, 14, 4);
        p1.writeInt(p0.v0);
        m0.m(p1, 15, p0.w0);
        m0.s(p1, var1);
        return;
    }

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        new Bundle();
        int var3 = p0.dataPosition();
        if (var3 >= var1) {
            // jump to target [offset 106]
        }
        int var7 = p0.readInt();
        b.m(p0, var7);
        String var9 = b.c(p0, var7);
        boolean var10 = b.h(p0, var7);
        int var11 = b.j(p0, var7);
        boolean var12 = b.h(p0, var7);
        Object[] var13 = b.e(p0, var7, e.CREATOR);
        Object[] var14 = b.e(p0, var13, e.CREATOR);
        Parcelable var15 = b.b(p0, var14, Account.CREATOR);
        Bundle var16 = b.a(p0, var15);
        Object[] var17 = b.e(p0, var15, Scope.CREATOR);
        IBinder var18 = b.i(p0, var17);
        String var19 = b.c(p0, var17);
        int var20 = b.j(p0, var17);
        int var21 = b.j(p0, var17);
        int var22 = b.j(p0, var17);
        b.g(p0, var1);
        new e(var22, var21, var20, var19, var18, var17, var16, var15, var14, var13, var12, var11, var10, var9);
        return new e(var22, var21, var20, var19, var18, var17, var16, var15, var14, var13, var12, var11, var10, var9);
    }

    public final Object[] newArray(int p0) {
        return new e[p0];
    }
}
