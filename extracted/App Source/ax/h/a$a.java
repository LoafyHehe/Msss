// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

public abstract class a$a extends Binder implements a {

    public a$a() {
        new Binder();
        new Binder().attachInterface(new Binder(), a.d);
        return;
    }

    public static a n(IBinder p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        IInterface var5 = 0.queryLocalInterface(a.d);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        if ((var5 instanceof a) == null || (var5 instanceof a) == 0) {
            // jump to target [offset 5]
        }
        return var5;
        new a$a$a(0);
        return new a$a$a(0);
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
        p1.enforceInterface(a.d);
        if (p0 != 1598968902) {
            // jump to target [offset 6]
        }
        p2.writeString(a.d);
        return 1;
        if (p0 == 1) {
            // jump to target [offset 7]
        }
        boolean var16 = super.onTransact(p0, p1, p2, p3);
        return var16;
        int var18 = p1.readInt();
        Object var19 = a$b.a(p1, Bundle.CREATOR);
        this.z1(var18, var19);
        return 1;
    }
}
