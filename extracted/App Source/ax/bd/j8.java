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
        Object var1 = new Object();
        j8.CREATOR = var1;
        return;
    }

    public j8(ArrayList p0) {
        super();
        this.q = p0;
        return;
    }

    public static j8 k(i6[] p0) {
        ArrayList var1 = new ArrayList(1);
        Integer var2 = Integer.valueOf(p0[0].q);
        boolean var3 = var1.add(var2);
        j8 var4 = new j8(var1);
        return var4;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        if (this.q == null) {
        } else {
            int var2 = m0.q(p0, 1);
            int var3 = this.q.size();
            p0.writeInt(var3);
            if (0 < var3) {
                Object var4 = this.q.get(0);
                int var5 = var4.intValue();
                p0.writeInt(var5);
                continue;
            }
            m0.s(p0, var2);
        }
        m0.s(p0, var1);
        return;
    }
}
