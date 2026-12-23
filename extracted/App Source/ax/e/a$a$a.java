// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e.a$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e;

import android.app.Notification;
import android.os.IBinder;

class a$a$a implements a {

    private IBinder e;

    public a$a$a(IBinder p0) {
        new Object();
        new Object().e = p0;
        return;
    }

    public IBinder asBinder() {
        return this.e;
    }

    public void u1(String p0, int p1, String p2, Notification p3) {
        Parcel var1 = Parcel.obtain();
        var1.writeInterfaceToken(a.c);
        var1.writeString(p0);
        var1.writeInt(p1);
        var1.writeString(p2);
        a$b.a(var1, p3, 0);
        boolean var7 = this.e.transact(1, var1, 0, 1);
        var1.recycle();
        return;
        var1.recycle();
        throw this.e;
    }
}
