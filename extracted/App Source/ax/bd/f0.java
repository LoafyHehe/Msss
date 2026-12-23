// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import android.os.Parcel;
import ax.jc.a;
import java.util.Iterator;

public final class f0 extends a implements Iterable {

    public static final Parcelable$Creator CREATOR;
    public final Bundle q;

    static {
        Object var1 = new Object();
        f0.CREATOR = var1;
        return;
    }

    public f0(Bundle p0) {
        super();
        this.q = p0;
        return;
    }

    public final Iterator iterator() {
        e0 var1 = new e0(this);
        return var1;
    }

    public final Object k(String p0) {
        Object var1 = this.q.get(p0);
        return var1;
    }

    public final Double l() {
        double var1 = this.q.getDouble("value");
        Double var2 = Double.valueOf(var1, "value");
        return var2;
    }

    public final String m() {
        String var1 = this.q.getString("currency");
        return var1;
    }

    public final String toString() {
        String var1 = this.q.toString();
        return var1;
    }

    public final Bundle u() {
        Bundle var1 = new Bundle(this.q);
        return var1;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        Bundle var2 = this.u();
        m0.j(p0, 2, var2);
        m0.s(p0, var1);
        return;
    }
}
