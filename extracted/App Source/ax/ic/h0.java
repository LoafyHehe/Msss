// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.h0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.IBinder;
import android.os.IInterface;

public final class h0 implements IInterface {

    public final IBinder e;

    public h0(IBinder p0) {
        new Object();
        new Object().e = p0;
        return;
    }

    public final IBinder asBinder() {
        return this.e;
    }

    public final void n(q0 p0, e p1) {
        Parcel var1 = Parcel.obtain();
        Parcel var2 = Parcel.obtain();
        var1.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
        var1.writeStrongBinder(p0);
        var1.writeInt(1);
        x0.a(p1, var1, 0);
        boolean var7 = this.e.transact(46, var1, var2, 0);
        var2.readException();
        var2.recycle();
        var1.recycle();
        return;
        var2.recycle();
        var1.recycle();
        throw 0;
    }
}
