// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import android.os.IBinder;
import ax.xc.k0;
import java.util.List;

public final class b1 extends k0 implements e1 {

    public b1(IBinder p0) {
        super(p0, "com.google.android.gms.measurement.internal.IMeasurementService");
        return;
    }

    public final List E(String p0, String p1, String p2, boolean p3) {
        Parcel var1 = this.r();
        var1.writeString(null);
        var1.writeString(p1);
        var1.writeString(p2);
        var1.writeInt(p3);
        Parcel var2 = this.n(var1, 15);
        ArrayList var3 = var2.createTypedArrayList(f9.CREATOR);
        var2.recycle();
        return var3;
    }

    public final void I(l9 p0, j8 p1, k1 p2) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        m0.b(var1, p1);
        m0.c(var1, p2);
        this.w(var1, 29);
        return;
    }

    public final void N0(Bundle p0, l9 p1) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        m0.b(var1, p1);
        this.w(var1, 19);
        return;
    }

    public final void Q0(h p0, l9 p1) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        m0.b(var1, p1);
        this.w(var1, 12);
        return;
    }

    public final void R0(f9 p0, l9 p1) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        m0.b(var1, p1);
        this.w(var1, 2);
        return;
    }

    public final o S0(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        Parcel var2 = this.n(var1, 21);
        Parcelable var3 = m0.a(var2, o.CREATOR);
        var2.recycle();
        return var3;
    }

    public final void T0(h0 p0, l9 p1) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        m0.b(var1, p1);
        this.w(var1, 1);
        return;
    }

    public final void Y(long p0, String p1, String p2, String p3) {
        Parcel var1 = this.r();
        var1.writeLong(p0, r3);
        var1.writeString(p1);
        var1.writeString(p2);
        var1.writeString(p3);
        this.w(var1, 10);
        return;
    }

    public final void Y0(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        this.w(var1, 25);
        return;
    }

    public final List a1(String p0, String p1, boolean p2, l9 p3) {
        Parcel var1 = this.r();
        var1.writeString(p0);
        var1.writeString(p1);
        var1.writeInt(p2);
        m0.b(var1, p3);
        Parcel var2 = this.n(var1, 14);
        ArrayList var3 = var2.createTypedArrayList(f9.CREATOR);
        var2.recycle();
        return var3;
    }

    public final void c1(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        this.w(var1, 4);
        return;
    }

    public final void d0(l9 p0, Bundle p1, h1 p2) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        m0.b(var1, p1);
        m0.c(var1, p2);
        this.w(var1, 31);
        return;
    }

    public final void e0(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        this.w(var1, 27);
        return;
    }

    public final void f0(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        this.w(var1, 18);
        return;
    }

    public final String f1(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        Parcel var2 = this.n(var1, 11);
        String var3 = var2.readString();
        var2.recycle();
        return var3;
    }

    public final List i0(String p0, String p1, String p2) {
        Parcel var1 = this.r();
        var1.writeString(null);
        var1.writeString(p1);
        var1.writeString(p2);
        Parcel var2 = this.n(var1, 17);
        ArrayList var3 = var2.createTypedArrayList(h.CREATOR);
        var2.recycle();
        return var3;
    }

    public final List i1(String p0, String p1, l9 p2) {
        Parcel var1 = this.r();
        var1.writeString(p0);
        var1.writeString(p1);
        m0.b(var1, p2);
        Parcel var2 = this.n(var1, 16);
        ArrayList var3 = var2.createTypedArrayList(h.CREATOR);
        var2.recycle();
        return var3;
    }

    public final void j0(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        this.w(var1, 6);
        return;
    }

    public final void k0(l9 p0, f p1) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        m0.b(var1, p1);
        this.w(var1, 30);
        return;
    }

    public final void l0(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        this.w(var1, 26);
        return;
    }

    public final byte[] n1(h0 p0, String p1) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        var1.writeString(p1);
        Parcel var2 = this.n(var1, 9);
        byte[] var3 = var2.createByteArray();
        var2.recycle();
        return var3;
    }

    public final void w1(l9 p0) {
        Parcel var1 = this.r();
        m0.b(var1, p0);
        this.w(var1, 20);
        return;
    }
}
