// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.kc.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.kc;

import ax.hc.i;

public final class b implements i {

    public final Object X;
    public final byte q;

    public b(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public void accept(Object p0, Object p1) {
        IInterface var1 = p0.w();
        Parcel var2 = Parcel.obtain();
        var2.writeInterfaceToken(var1.f);
        if (this.X != null && this.X != 0) {
            // jump to target [offset 6]
        }
        var2.writeInt(0);
        var2.writeInt(1);
        this.X.writeToParcel(var2, 0);
        boolean var10 = var1.e.transact(1, var2, 0, 1);
        var2.recycle();
        p1.a.o(0);
        return;
        var2.recycle();
        throw p1.a;
    }

    public String toString() {
        String var1 = super.toString();
        return var1;
        new StringBuilder("<");
        StringBuilder var4 = new StringBuilder("<").append(this.X);
        StringBuilder var5 = new StringBuilder("<").append(62);
        String var6 = new StringBuilder("<").toString();
        return var6;
    }
}
