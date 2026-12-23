// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import ax.f6.p;
import java.util.HashMap;

public final class y {

    public static final String e;
    public final h a;
    public final HashMap b;
    public final HashMap c;
    public final Object d;

    static {
        String var1 = g.g("WorkTimer");
        y.e = var1;
        return;
    }

    public y(h p0) {
        new Object();
        new HashMap();
        new Object().b = new HashMap();
        new HashMap();
        new Object().c = new HashMap();
        new Object();
        new Object().d = new Object();
        new Object().a = p0;
        return;
    }

    public final void a(p p0) {
        Object var1 = this.b.remove(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 31]
        }
        g var5 = g.e();
        new StringBuilder("Stopping timer for ");
        StringBuilder var7 = new StringBuilder("Stopping timer for ").append(p0);
        String var8 = new StringBuilder("Stopping timer for ").toString();
        var5.a(y.e, var8);
        Object var10 = this.c.remove(p0);
        return;
        throw p0;
    }
}
