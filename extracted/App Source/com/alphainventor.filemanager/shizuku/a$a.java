// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0 == null) {
            return null;
        }
        IInterface var1 = p0.queryLocalInterface("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        if (var1 != null) {
            if ((var1 instanceof a)) {
                return var1;
            }
        }
        a$a$a var2 = new a$a$a(p0);
        return var2;
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (p0 >= 1) {
            if (p0 <= 16777215) {
                p1.enforceInterface("com.alphainventor.filemanager.shizuku.IShizukuUserService");
            }
        }
        if (p0 == 1598968902) {
            p2.writeString("com.alphainventor.filemanager.shizuku.IShizukuUserService");
            return true;
        }
        if (p0 != 3) {
            if (p0 != 23) {
                if (p0 != 16777115) {
                    switch (p0) { /* cases omitted */ }
                    boolean var1 = super.onTransact(p0, p1, p2, p3);
                    return var1;
                    String var2 = p1.readString();
                    ParcelFileDescriptor var3 = this.t0(var2);
                    p2.writeNoException();
                    a$b.b(p2, var3, 1);
                    String var4 = p1.readString();
                    int var5 = p1.readInt();
                    if (var5 != 0) {
                    }
                    ParcelFileDescriptor var6 = this.p1(var4, false);
                    p2.writeNoException();
                    a$b.b(p2, var6, 1);
                    String var7 = var5.readString();
                    String var8 = var5.readString();
                    boolean var9 = this.I0(var7, var8);
                    p2.writeNoException();
                    p2.writeInt(var9);
                    String var10 = var8.readString();
                    long var11 = var8.readLong();
                    boolean var12 = this.c0(var10, var11, r3);
                    p2.writeNoException();
                    p2.writeInt(var12);
                    String var13 = var8.readString();
                    boolean var14 = this.delete(var13);
                    p2.writeNoException();
                    p2.writeInt(var14);
                    String var15 = var8.readString();
                    boolean var16 = this.y1(var15);
                    p2.writeNoException();
                    p2.writeInt(var16);
                    String var17 = var8.readString();
                    boolean var18 = this.g1(var17);
                    p2.writeNoException();
                    p2.writeInt(var18);
                    String var19 = var8.readString();
                    int var20 = var8.readInt();
                    if (var20 != 0) {
                    }
                    int var21 = this.r1(var19, false);
                    p2.writeNoException();
                    p2.writeInt(var21);
                    String var22 = var20.readString();
                    a var23 = this.B0(var22);
                    p2.writeNoException();
                    a$b.b(p2, var23, 1);
                    String var24 = var20.readString();
                    a var25 = this.A(var24);
                    p2.writeNoException();
                    a$b.b(p2, var25, 1);
                    String var26 = var20.readString();
                    List var27 = this.M0(var26);
                    p2.writeNoException();
                    a$b.a(p2, var27, 1);
                } else {
                    this.destroy();
                    p2.writeNoException();
                    String var28 = p1.readString();
                    ParcelFileDescriptor var29 = this.q0(var28);
                    p2.writeNoException();
                    a$b.b(p2, var29, 1);
                    String var30 = p1.readString();
                    long var31 = p1.readLong();
                    List var32 = this.u0(var30, var31, r3);
                    p2.writeNoException();
                    p2.writeStringList(var32);
                }
            }
        }
        return true;
    }
}
