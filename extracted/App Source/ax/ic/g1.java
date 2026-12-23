// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.g1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import ax.pc.a;
import ax.vc.a;

public final class g1 extends a implements f0 {

    public final int d() {
        Parcel var1 = this.r();
        Parcel var2 = this.n(var1, 2);
        int var3 = var2.readInt();
        var2.recycle();
        return var3;
    }

    public final a e() {
        Parcel var1 = this.r();
        Parcel var2 = this.n(var1, 1);
        IBinder var3 = var2.readStrongBinder();
        a var4 = a$a.r(var3);
        var2.recycle();
        return var4;
    }
}
