// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.shizuku.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

public abstract class a$a extends Binder implements a {

    public a$a() {
        super();
        this.attachInterface(this, "com.alphainventor.filemanager.shizuku.IShizukuUserService");
        return;
    }

    public static a n(IBinder p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        IInterface var5 = 0.queryLocalInterface("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        if ((var5 instanceof a) == null || (var5 instanceof a) == 0) {
            // jump to target [offset 5]
        }
        return var5;
        a$a$a var13 = new a$a$a(0);
        return var13;
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (p0 < 1) {
            // jump to target [offset 10]
        }
        if (p0 > 16777215) {
            // jump to target [offset 5]
        }
        p1.enforceInterface("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        if (p0 != 1598968902) {
            // jump to target [offset 6]
        }
        p2.writeString("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        return 1;
        if (p0 == 3) {
            // jump to target [offset 235]
        }
        if (p0 == 23) {
            // jump to target [offset 216]
        }
        if (p0 == 16777115) {
            // jump to target [offset 204]
        }
        boolean var22 = super.onTransact(p0, p1, p2, p3);
        return var22;
        String var24 = p1.readString();
        ParcelFileDescriptor var25 = this.t0(var24);
        p2.writeNoException();
        a$b.b(p2, var25, 1);
        String var28 = p1.readString();
        int var29 = p1.readInt();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        ParcelFileDescriptor var33 = this.p1(var28, 1);
        p2.writeNoException();
        a$b.b(p2, var33, 1);
        String var36 = var29.readString();
        String var37 = var29.readString();
        boolean var38 = this.I0(var36, var37);
        p2.writeNoException();
        p2.writeInt(var38);
        String var41 = var37.readString();
        long var42 = var37.readLong();
        boolean var43 = this.c0(var41, var42, r3);
        p2.writeNoException();
        p2.writeInt(var43);
        String var46 = var37.readString();
        boolean var47 = this.delete(var46);
        p2.writeNoException();
        p2.writeInt(var47);
        String var50 = var37.readString();
        boolean var51 = this.y1(var50);
        p2.writeNoException();
        p2.writeInt(var51);
        String var54 = var37.readString();
        boolean var55 = this.g1(var54);
        p2.writeNoException();
        p2.writeInt(var55);
        String var58 = var37.readString();
        int var59 = var37.readInt();
        if (var59 == null || var59 == 0) {
            // jump to target [offset 3]
        }
        int var63 = this.r1(var58, 1);
        p2.writeNoException();
        p2.writeInt(var63);
        String var66 = var59.readString();
        a var67 = this.B0(var66);
        p2.writeNoException();
        a$b.b(p2, var67, 1);
        String var70 = var59.readString();
        a var71 = this.A(var70);
        p2.writeNoException();
        a$b.b(p2, var71, 1);
        String var74 = var59.readString();
        List var75 = this.M0(var74);
        p2.writeNoException();
        a$b.a(p2, var75, 1);
        this.destroy();
        p2.writeNoException();
        String var80 = var59.readString();
        ParcelFileDescriptor var81 = this.q0(var80);
        p2.writeNoException();
        a$b.b(p2, var81, 1);
        String var84 = var59.readString();
        long var85 = var59.readLong();
        List var86 = this.u0(var84, var85, r3);
        p2.writeNoException();
        p2.writeStringList(var86);
        return 1;
    }
}
