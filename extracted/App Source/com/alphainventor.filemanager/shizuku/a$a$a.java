// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.shizuku.a$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import ax.l7.a;
import java.util.List;

class a$a$a implements a {

    private IBinder e;

    public a$a$a(IBinder p0) {
        super();
        this.e = p0;
        return;
    }

    public a A(String p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        boolean var5 = this.e.transact(12, var1, var2, 0);
        var2.readException();
        Object var7 = a$b.c(var2, a.CREATOR);
        var2.recycle();
        var1.recycle();
        return var7;
        var2.recycle();
        var1.recycle();
        throw var7;
    }

    public a B0(String p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        boolean var5 = this.e.transact(13, var1, var2, 0);
        var2.readException();
        Object var7 = a$b.c(var2, a.CREATOR);
        var2.recycle();
        var1.recycle();
        return var7;
        var2.recycle();
        var1.recycle();
        throw var7;
    }

    public boolean I0(String p0, String p1) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        var1.writeString(p1);
        boolean var6 = this.e.transact(19, var1, var2, 0);
        var2.readException();
        int var8 = var2.readInt();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        var2.recycle();
        var1.recycle();
        return 1;
        var2.recycle();
        var1.recycle();
        throw var8;
    }

    public List M0(String p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        boolean var5 = this.e.transact(11, var1, var2, 0);
        var2.readException();
        ArrayList var7 = var2.createTypedArrayList(a.CREATOR);
        var2.recycle();
        var1.recycle();
        return var7;
        var2.recycle();
        var1.recycle();
        throw var7;
    }

    public IBinder asBinder() {
        return this.e;
    }

    public boolean c0(String p0, long p1) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        var1.writeLong(p1, r6);
        boolean var6 = this.e.transact(18, var1, var2, 0);
        var2.readException();
        int var8 = var2.readInt();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        var2.recycle();
        var1.recycle();
        return 1;
        var2.recycle();
        var1.recycle();
        throw var8;
    }

    public boolean delete(String p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        boolean var5 = this.e.transact(17, var1, var2, 0);
        var2.readException();
        int var7 = var2.readInt();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        var2.recycle();
        var1.recycle();
        return 1;
        var2.recycle();
        var1.recycle();
        throw var7;
    }

    public boolean g1(String p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        boolean var5 = this.e.transact(15, var1, var2, 0);
        var2.readException();
        int var7 = var2.readInt();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        var2.recycle();
        var1.recycle();
        return 1;
        var2.recycle();
        var1.recycle();
        throw var7;
    }

    public ParcelFileDescriptor p1(String p0, boolean p1) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        var1.writeInt(p1);
        boolean var6 = this.e.transact(20, var1, var2, 0);
        var2.readException();
        Object var8 = a$b.c(var2, ParcelFileDescriptor.CREATOR);
        var2.recycle();
        var1.recycle();
        return var8;
        var2.recycle();
        var1.recycle();
        throw var8;
    }

    public ParcelFileDescriptor q0(String p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        boolean var5 = this.e.transact(23, var1, var2, 0);
        var2.readException();
        Object var7 = a$b.c(var2, ParcelFileDescriptor.CREATOR);
        var2.recycle();
        var1.recycle();
        return var7;
        var2.recycle();
        var1.recycle();
        throw var7;
    }

    public int r1(String p0, boolean p1) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        var1.writeInt(p1);
        boolean var6 = this.e.transact(14, var1, var2, 0);
        var2.readException();
        int var8 = var2.readInt();
        var2.recycle();
        var1.recycle();
        return var8;
        var2.recycle();
        var1.recycle();
        throw var8;
    }

    public ParcelFileDescriptor t0(String p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        boolean var5 = this.e.transact(21, var1, var2, 0);
        var2.readException();
        Object var7 = a$b.c(var2, ParcelFileDescriptor.CREATOR);
        var2.recycle();
        var1.recycle();
        return var7;
        var2.recycle();
        var1.recycle();
        throw var7;
    }

    public boolean y1(String p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.alphainventor.filemanager.shizuku.IShizukuUserService");
        var1.writeString(p0);
        boolean var5 = this.e.transact(16, var1, var2, 0);
        var2.readException();
        int var7 = var2.readInt();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        var2.recycle();
        var1.recycle();
        return 1;
        var2.recycle();
        var1.recycle();
        throw var7;
    }
}
