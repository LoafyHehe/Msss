// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.jc.a;
import java.util.ArrayList;
import java.util.List;

public final class j8 extends a {

    public static final Parcelable$Creator CREATOR;
    public final List q;

    static {
        new Object();
        j8.CREATOR = new Object();
        return;
    }

    public j8(ArrayList p0) {
        new a();
        new a().q = p0;
        return;
    }

    public static j8 k(i6[] p0) {
        new ArrayList(1);
        Integer var2 = Integer.valueOf(p0[idx].q);
        boolean var3 = new ArrayList(1).add(var2);
        new j8(new ArrayList(1));
        return new j8(new ArrayList(1));
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        if (this.q != null && this.q != 0) {
            // jump to target [offset 3]
        }
        int var5 = m0.q(p0, 1);
        int var6 = this.q.size();
        p0.writeInt(var6);
        if (0 >= var6) {
            // jump to target [offset 18]
        }
        Object var11 = this.q.get(0);
        int var12 = var11.intValue();
        p0.writeInt(var12);
        m0.s(p0, var5);
        m0.s(p0, var1);
        return;
    }
}
