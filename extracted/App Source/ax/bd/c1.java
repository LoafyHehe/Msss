// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.xc.l0;

public abstract class c1 extends l0 implements e1 {

    public final boolean n(int p0, Parcel p1, Parcel p2) {
        return 0;
        Parcelable var2 = m0.a(p1, l9.CREATOR);
        Parcelable var3 = m0.a(p1, Bundle.CREATOR);
        IBinder var4 = p1.readStrongBinder();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        IInterface var8 = var4.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        if ((var8 instanceof h1) == null || (var8 instanceof h1) == 0) {
            // jump to target [offset 6]
        }
        new k0(var4, var8);
        m0.d(p1);
        this.d0(var2, var3, new k0(var4, var8));
        p2.writeNoException();
        return 1;
        Parcelable var17 = m0.a(this, l9.CREATOR);
        Parcelable var18 = m0.a(this, f.CREATOR);
        m0.d(this);
        this.k0(var17, var18);
        p2.writeNoException();
        return 1;
        Parcelable var23 = m0.a(this, l9.CREATOR);
        Parcelable var24 = m0.a(this, j8.CREATOR);
        IBinder var25 = this.readStrongBinder();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 3]
        }
        IInterface var29 = var25.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        if ((var29 instanceof k1) == null || (var29 instanceof k1) == 0) {
            // jump to target [offset 6]
        }
        new k0(var25, var29);
        m0.d(this);
        this.I(var23, var24, new k0(var25, var29));
        p2.writeNoException();
        return 1;
        Parcelable var38 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.e0(var38);
        p2.writeNoException();
        return 1;
        Parcelable var43 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.l0(var43);
        p2.writeNoException();
        return 1;
        Parcelable var48 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.Y0(var48);
        p2.writeNoException();
        return 1;
        Parcelable var53 = m0.a(this, l9.CREATOR);
        Parcelable var54 = m0.a(this, Bundle.CREATOR);
        m0.d(this);
        this.w(var53);
        k.g(var53.q);
        l var58 = this.e.e0();
        boolean var59 = var58.s(new k0(var25, var29), a1.Z0);
        if (var59 == null || var59 == 0) {
            // jump to target [offset 49]
        }
        z2 var63 = this.e.c();
        new v3(this, var53, var54);
        x2 var65 = var63.q(new v3(this, var53, var54));
        Object var66 = var65.get(10000L, var63, TimeUnit.MILLISECONDS);
        w1 var67 = this.e.b();
        v1 var68 = w1.m(var53.q);
        var67.o0.c("Failed to get trigger URIs. appId", var68, 10000L);
        z2 var70 = this.e.c();
        new w3(var67.o0, Collections.EMPTY_LIST, var68);
        x2 var72 = var70.p(new w3(var67.o0, Collections.EMPTY_LIST, var68));
        Object var73 = var72.get();
        w1 var74 = this.e.b();
        v1 var75 = w1.m(var53.q);
        var74.o0.c("Failed to get trigger URIs. appId", var75, var68);
        p2.writeNoException();
        p2.writeTypedList(Collections.EMPTY_LIST);
        Parcelable var79 = m0.a(var74.o0, l9.CREATOR);
        m0.d(var74.o0);
        o var81 = this.S0(var79);
        p2.writeNoException();
        if (var81 != null && var81 != 0) {
            // jump to target [offset 6]
        }
        p2.writeInt(var75);
        return 1;
        p2.writeInt(1);
        var81.writeToParcel(p2, 1);
        return 1;
        Parcelable var91 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.w1(var91);
        p2.writeNoException();
        return 1;
        Parcelable var96 = m0.a(this, Bundle.CREATOR);
        Parcelable var97 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.N0(var96, var97);
        p2.writeNoException();
        return 1;
        Parcelable var102 = m0.a(this, l9.CREATOR);
        m0.d(this);
        this.f0(var102);
        p2.writeNoException();
        return 1;
        String var107 = this.readString();
        String var108 = this.readString();
        String var109 = this.readString();
        m0.d(this);
        List var111 = this.i0(var107, var108, var109);
        p2.writeNoException();
        p2.writeTypedList(var111);
        return 1;
        String var115 = this.readString();
        String var116 = this.readString();
        Parcelable var117 = m0.a(this, l9.CREATOR);
        m0.d(this);
        List var119 = this.i1(var115, var116, var117);
        p2.writeNoException();
        // ... (249 additional opcodes)
    }
}
