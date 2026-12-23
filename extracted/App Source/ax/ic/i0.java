// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.i0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import ax.fc.a0;
import ax.fc.c0;
import ax.fc.e0;
import ax.pc.b;
import ax.vc.a;

public final class i0 extends a implements k0 {

    public final c0 V0(a0 p0) {
        Parcel var1 = this.r();
        var1.writeInt(1);
        p0.writeToParcel(var1, 0);
        Parcel var4 = this.n(var1, 6);
        Parcelable var5 = e.a(var4, c0.CREATOR);
        var4.recycle();
        return var5;
    }

    public final boolean e1(e0 p0, b p1) {
        Parcel var1 = this.r();
        var1.writeInt(1);
        p0.writeToParcel(var1, 0);
        e.c(var1, p1);
        Parcel var5 = this.n(var1, 5);
        int var6 = var5.readInt();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        var5.recycle();
        return 0;
    }

    public final boolean i() {
        Parcel var1 = this.r();
        Parcel var2 = this.n(var1, 7);
        int var3 = var2.readInt();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        var2.recycle();
        return 0;
    }
}
