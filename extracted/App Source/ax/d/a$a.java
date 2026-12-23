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
        super();
        this.attachInterface(this, a.a);
        return;
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (p0 >= 1) {
            if (p0 <= 16777215) {
                p1.enforceInterface(a.a);
            }
        }
        if (p0 == 1598968902) {
            p2.writeString(a.a);
            return true;
        }
        switch (p0) { /* cases omitted */ }
        boolean var1 = super.onTransact(p0, p1, p2, p3);
        return var1;
        Object var2 = a$b.a(p1, Bundle.CREATOR);
        Object var3 = a$b.a(p1, Bundle.CREATOR);
        int var4 = p1.readInt();
        int var5 = p1.readInt();
        int var6 = p1.readInt();
        int var7 = p1.readInt();
        int var8 = p1.readInt();
        Object var9 = a$b.a(p1, Bundle.CREATOR);
        Object var10 = a$b.a(p1, Bundle.CREATOR);
        int var11 = p1.readInt();
        int var12 = p1.readInt();
        Object var13 = a$b.a(p1, Bundle.CREATOR);
        String var14 = p1.readString();
        Object var15 = a$b.a(p1, Bundle.CREATOR);
        p2.writeNoException();
        a$b.b(p2, null, 1);
        int var16 = p1.readInt();
        Object var17 = a$b.a(p1, Uri.CREATOR);
        int var18 = p1.readInt();
        Object var19 = a$b.a(p1, Bundle.CREATOR);
        String var20 = p1.readString();
        Object var21 = a$b.a(p1, Bundle.CREATOR);
        p2.writeNoException();
        Object var22 = a$b.a(p1, Bundle.CREATOR);
        p2.writeNoException();
        String var23 = p1.readString();
        Object var24 = a$b.a(p1, Bundle.CREATOR);
        int var25 = p1.readInt();
        Object var26 = a$b.a(p1, Bundle.CREATOR);
        return true;
    }
}
