// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h.a$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h;

import android.os.Bundle;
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

    public void z1(int p0, Bundle p1) {
        Parcel var1 = Parcel.obtain();
        var1.writeInterfaceToken(a.d);
        var1.writeInt(p0);
        a$b.b(var1, p1, 0);
        boolean var5 = this.e.transact(1, var1, 0, 1);
        var1.recycle();
        return;
        var1.recycle();
        throw this.e;
    }
}
