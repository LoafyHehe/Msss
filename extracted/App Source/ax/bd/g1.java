// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.xc.l0;

public abstract class g1 extends l0 implements h1 {

    public final boolean n(int p0, Parcel p1, Parcel p2) {
        if (p0 == 2) {
            ArrayList var1 = p1.createTypedArrayList(c8.CREATOR);
            m0.d(p1);
            this.k1(var1);
            return true;
        }
        return false;
    }
}
