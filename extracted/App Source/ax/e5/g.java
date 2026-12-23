// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class g extends Binder implements IInterface {

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (p0 < 1) {
            // jump to target [offset 10]
        }
        if (p0 > 16777215) {
            // jump to target [offset 5]
        }
        p1.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        if (p0 == 1598968902) {
            // jump to target [offset 149]
        }
        if (p0 == 1) {
            // jump to target [offset 98]
        }
        if (p0 == 2) {
            // jump to target [offset 25]
        }
        if (p0 == 3) {
            // jump to target [offset 7]
        }
        boolean var20 = super.onTransact(p0, p1, p2, p3);
        return var20;
        int var22 = p1.readInt();
        String[] var23 = p1.createStringArray();
        this.n(var22, var23);
        return 1;
        IBinder var26 = var23.readStrongBinder();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        IInterface var30 = var26.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 10]
        }
        if ((var30 instanceof f) == null || (var30 instanceof f) == 0) {
            // jump to target [offset 6]
        }
        new Object();
        new Object().e = var26;
        int var39 = var23.readInt();
        Class var40 = new Object().getClass();
        boolean var41 = this.e.Y.unregister(new Object());
        Integer var42 = Integer.valueOf(var39);
        Object var43 = this.e.X.remove(var42);
        this.writeNoException();
        return 1;
        throw var43;
        IBinder var47 = this.e.X.readStrongBinder();
        if (var47 != null && var47 != 0) {
            // jump to target [offset 3]
        }
        IInterface var51 = var47.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
        if (var51 == null || var51 == 0) {
            // jump to target [offset 10]
        }
        if ((var51 instanceof f) == null || (var51 instanceof f) == 0) {
            // jump to target [offset 6]
        }
        new Object();
        new Object().e = var47;
        String var60 = this.e.X.readString();
        int var61 = this.r(new Object(), var60);
        this.writeNoException();
        this.writeInt(var61);
        return 1;
        this.writeString(new Object());
        return 1;
    }
}
