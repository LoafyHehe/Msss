// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import android.os.IBinder;

public final class e implements f {

    public IBinder e;

    public final void U(String[] p0) {
        Parcel var1 = Parcel.obtain();
        var1.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
        var1.writeStringArray(p0);
        boolean var4 = this.e.transact(1, var1, 0, 1);
        var1.recycle();
        return;
        var1.recycle();
        throw this.e;
    }

    public final IBinder asBinder() {
        return this.e;
    }
}
