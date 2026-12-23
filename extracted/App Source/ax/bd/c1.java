// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.xc.l0;

public abstract class c1 extends l0 implements e1 {

    public final boolean n(int p0, Parcel p1, Parcel p2) {
        switch (p0) { /* cases omitted */ }
        return false;
        Parcelable var1 = m0.a(p1, l9.CREATOR);
        Parcelable var2 = m0.a(p1, Bundle.CREATOR);
        IBinder var3 = p1.readStrongBinder();
        if (var3 == null) {
        } else {
            IInterface var4 = var3.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
            if ((var4 instanceof h1)) {
            } else {
                k0 var5 = new k0(var3, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
            }
        }
        m0.d(p1);
        this.d0(var1, var2, var5);
        p2.writeNoException();
        return true;
        Parcelable var6 = m0.a(this, l9.CREATOR);
        Parcelable var7 = m0.a(this, f.CREATOR);
        m0.d(this);
        this.k0(var6, var7);
        p2.writeNoException();
        return true;
        Parcelable var8 = m0.a(this, l9.CREATOR);
        Parcelable var9 = m0.a(this, j8.CREATOR);
        IBinder var10 = this.readStrongBinder();
        if (var10 == null) {
        } else {
            IInterface var11 = var10.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
            if ((var11 instanceof k1)) {
            } else {
                k0 var12 = new k0(var10, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
            }
        }
        m0.d(this);
        this.I(var8, var9, var12);
        p2.writeNoException();
        return true;
        Parcelable var13 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.e0(var13);
        p2.writeNoException();
        return true;
        Parcelable var14 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.l0(var14);
        p2.writeNoException();
        return true;
        Parcelable var15 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.Y0(var15);
        p2.writeNoException();
        return true;
        Parcelable var16 = m0.a(this, l9.CREATOR);
        Parcelable var17 = m0.a(this, Bundle.CREATOR);
        m0.d(this);
        this.w(var16);
        k.g(var16.q);
        l var18 = this.e.e0();
        boolean var19 = var18.s(var12, a1.Z0);
        if (var19) {
            z2 var20 = this.e.c();
            v3 var21 = new v3(this, var16, var17);
            x2 var22 = var20.q(var21);
            Object var23 = var22.get(10000L, var20, TimeUnit.MILLISECONDS);
            continue;
            continue;
            w1 var27 = this.e.b();
            v1 var28 = w1.m(var16.q);
            var27.o0.c("Failed to get trigger URIs. appId", var28, var24);
        } else {
            z2 var29 = this.e.c();
            w3 var30 = new w3(this, var16, var17);
            x2 var31 = var29.p(var30);
            Object var32 = var31.get();
            continue;
            w1 var35 = this.e.b();
            v1 var36 = w1.m(var16.q);
            var35.o0.c("Failed to get trigger URIs. appId", var36, var33);
        }
        p2.writeNoException();
        p2.writeTypedList(Collections.EMPTY_LIST);
        Parcelable var37 = m0.a(var35.o0, l9.CREATOR);
        m0.d(var35.o0);
        o var38 = this.S0(var37);
        p2.writeNoException();
        if (var38 == null) {
            p2.writeInt(var36);
            return true;
        }
        p2.writeInt(1);
        var38.writeToParcel(p2, 1);
        return true;
        Parcelable var39 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.w1(var39);
        p2.writeNoException();
        return true;
        Parcelable var40 = m0.a(this, Bundle.CREATOR);
        Parcelable var41 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.N0(var40, var41);
        p2.writeNoException();
        return true;
        Parcelable var42 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.f0(var42);
        p2.writeNoException();
        return true;
        String var43 = this.readString();
        String var44 = this.readString();
        String var45 = this.readString();
        m0.d(this);
        List var46 = this.i0(var43, var44, var45);
        p2.writeNoException();
        p2.writeTypedList(var46);
        return true;
        String var47 = this.readString();
        String var48 = this.readString();
        Parcelable var49 = m0.a(this, l9.CREATOR);
        m0.d(this);
        List var50 = this.i1(var47, var48, var49);
        p2.writeNoException();
        p2.writeTypedList(var50);
        return true;
        String var51 = this.readString();
        String var52 = this.readString();
        String var53 = this.readString();
        int var54 = this.readInt();
        if (var54 != 0) {
        }
        m0.d(this);
        List var55 = this.E(var51, var52, var53, var48);
        p2.writeNoException();
        p2.writeTypedList(var55);
        return true;
        String var56 = this.readString();
        String var57 = this.readString();
        int var58 = this.readInt();
        if (var58 != 0) {
        }
        Parcelable var59 = m0.a(this, l9.CREATOR);
        m0.d(this);
        List var60 = this.a1(var56, var57, var48, var59);
        p2.writeNoException();
        p2.writeTypedList(var60);
        return true;
        Parcelable var61 = m0.a(this, h.CREATOR);
        m0.d(this);
        k.g(var61);
        k.g(var61.Y);
        k.d(var61.q);
        this.B1(var61.q, true);
        h var62 = new h(var61);
        j5 var63 = new j5(this, var62, 2);
        this.C1(var63);
        p2.writeNoException();
        return true;
        Parcelable var64 = m0.a(this, h.CREATOR);
        Parcelable var65 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.Q0(var64, var65);
        p2.writeNoException();
        return true;
        Parcelable var66 = m0.a(this, l9.CREATOR);
        m0.d(this);
        String var67 = this.f1(var66);
        p2.writeNoException();
        p2.writeString(var67);
        return true;
        long var68 = this.readLong();
        String var69 = this.readString();
        String var70 = this.readString();
        String var71 = this.readString();
        m0.d(this);
        this.Y(var68, "Failed to get trigger URIs. appId", var69, var70, var71);
        p2.writeNoException();
        return true;
        Parcelable var72 = m0.a(this, h0.CREATOR);
        String var73 = this.readString();
        m0.d(this);
        byte[] var74 = this.n1(var72, var73);
        p2.writeNoException();
        p2.writeByteArray(var74);
        return true;
        Parcelable var75 = m0.a(this, l9.CREATOR);
        int var76 = this.readInt();
        if (var76 != 0) {
        }
        m0.d(this);
        this.w(var75);
        k.g(var75.q);
        z2 var77 = this.e.c();
        e3 var78 = new e3(this, var75.q);
        x2 var79 = var77.p(var78);
        Object var80 = var79.get();
        int var81 = var80.size();
        ArrayList var82 = new ArrayList(var81);
        Iterator var83 = var80.iterator();
        boolean var84 = var83.hasNext();
        if (var84) {
            Object var85 = var83.next();
            if (var73 == null) {
                boolean var86 = j9.I(var85.c);
                if (var86) { continue; }
                continue;
            }
            f9 var89 = new f9(var85);
            boolean var90 = var82.add(var89);
            continue;
        }
        w1 var91 = this.e.b();
        v1 var92 = w1.m(var75.q);
        var91.o0.c("Failed to get user properties. appId", var92, var87);
        p2.writeNoException();
        p2.writeTypedList(2);
        return true;
        Parcelable var93 = m0.a(var87, l9.CREATOR);
        m0.d(var87);
        this.j0(var93);
        // ... (60 additional opcodes)
    }
}
