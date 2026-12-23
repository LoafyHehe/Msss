// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import java.util.Map;

public class d {

    private static final c$a b;
    private final Map a;

    static {
        new d$a();
        d.b = new d$a();
        return;
    }

    public d() {
        new Object();
        new HashMap();
        new Object().a = new HashMap();
        return;
    }

    public c a(Object p0) {
        Object var1 = h.d(p0);
        Class var2 = p0.getClass();
        Object var3 = this.a.get(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 42]
        }
        Collection var7 = this.a.values();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 26]
        }
        Object var13 = var8.next();
        Class var14 = var13.a();
        Class var15 = p0.getClass();
        boolean var16 = var14.isAssignableFrom(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset -24]
        }
        if (var13 != null && var13 != 0) {
            // jump to target [offset 4]
        }
        c var23 = d.b.b(p0);
        return var23;
        throw var23;
    }

    public void b(c$a p0) {
        Class var1 = p0.a();
        Object var2 = this.a.put(var1, p0);
        return;
        throw p0;
    }
}
