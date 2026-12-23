// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

public abstract class a$a extends Binder implements a {

    public a$a() {
        new Binder();
        new Binder().attachInterface(new Binder(), a.a);
        return;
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
        p1.enforceInterface(a.a);
        if (p0 != 1598968902) {
            // jump to target [offset 6]
        }
        p2.writeString(a.a);
        return 1;
        boolean var13 = super.onTransact(p0, p1, p2, p3);
        return var13;
        Object var15 = a$b.a(p1, Bundle.CREATOR);
        Object var16 = a$b.a(p1, Bundle.CREATOR);
        int var17 = p1.readInt();
        int var18 = p1.readInt();
        int var19 = p1.readInt();
        int var20 = p1.readInt();
        int var21 = p1.readInt();
        Object var22 = a$b.a(p1, Bundle.CREATOR);
        Object var23 = a$b.a(p1, Bundle.CREATOR);
        int var24 = p1.readInt();
        int var25 = p1.readInt();
        Object var26 = a$b.a(p1, Bundle.CREATOR);
        String var27 = p1.readString();
        Object var28 = a$b.a(p1, Bundle.CREATOR);
        p2.writeNoException();
        a$b.b(p2, 0, 1);
        int var31 = p1.readInt();
        Object var32 = a$b.a(p1, Uri.CREATOR);
        int var33 = p1.readInt();
        Object var34 = a$b.a(p1, Bundle.CREATOR);
        String var35 = p1.readString();
        Object var36 = a$b.a(p1, Bundle.CREATOR);
        p2.writeNoException();
        Object var38 = a$b.a(p1, Bundle.CREATOR);
        p2.writeNoException();
        String var40 = p1.readString();
        Object var41 = a$b.a(p1, Bundle.CREATOR);
        int var42 = p1.readInt();
        Object var43 = a$b.a(p1, Bundle.CREATOR);
        return 1;
    }
}
