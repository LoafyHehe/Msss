// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d.b$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import java.util.List;

class b$a$a implements b {

    private IBinder e;

    public b$a$a(IBinder p0) {
        super();
        this.e = p0;
        return;
    }

    public IBinder asBinder() {
        return this.e;
    }

    public boolean j1(a p0, Uri p1, Bundle p2, List p3) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken(b.b);
        var1.writeStrongInterface(p0);
        b$b.a(var1, p1, 0);
        b$b.a(var1, p2, 0);
        b$b.b(var1, p3, 0);
        boolean var3 = this.e.transact(4, var1, var2, 0);
        var2.readException();
        int var4 = var2.readInt();
        if (var4 != 0) {
        }
        var2.recycle();
        var1.recycle();
        return true;
        var2.recycle();
        var1.recycle();
        throw var5;
    }

    public boolean t1(a p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken(b.b);
        var1.writeStrongInterface(p0);
        boolean var3 = this.e.transact(3, var1, var2, 0);
        var2.readException();
        int var4 = var2.readInt();
        if (var4 != 0) {
        }
        var2.recycle();
        var1.recycle();
        return true;
        var2.recycle();
        var1.recycle();
        throw var5;
    }

    public boolean z0(long p0) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken(b.b);
        var1.writeLong(p0, r5);
        boolean var3 = this.e.transact(2, var1, var2, 0);
        var2.readException();
        int var4 = var2.readInt();
        if (var4 != 0) {
        }
        var2.recycle();
        var1.recycle();
        return true;
        var2.recycle();
        var1.recycle();
        throw var5;
    }
}
