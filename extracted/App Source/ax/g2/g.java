// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Bundle;

public final class g extends c$l {

    public final c$m e;
    public final Bundle f;
    public final c$j g;

    public g(c$j p0, String p1, c$m p2, Bundle p3) {
        this.g = p0;
        this.e = p2;
        this.f = p3;
        new c$l(p1);
        return;
    }

    public final void c(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        this.e.a(0);
        return;
        if (this.d == null || this.d == 0) {
            // jump to target [offset 12]
        }
        List var9 = this.g.f.g(0, this.f);
        int var10 = var9.size();
        new ArrayList(var10);
        Iterator var12 = var9.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 20]
        }
        Object var17 = var12.next();
        Parcel var18 = Parcel.obtain();
        var17.writeToParcel(var18, 0);
        boolean var20 = new ArrayList(var10).add(var18);
        this.e.a(new ArrayList(var10));
        return;
    }
}
