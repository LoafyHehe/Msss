// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.gb.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.gb;

import ax.bb.a;
import java.util.List;

public class d {

    private static List a;

    static {
        new ArrayList();
        d.a = new ArrayList();
        new b();
        d.b(new b());
        new b();
        d.b(new b());
        return;
    }

    public d() {
        new Object();
        return;
    }

    public static b a(a p0) {
        Iterator var1 = d.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        Object var6 = var1.next();
        b var7 = var6.a(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -16]
        }
        return var7;
        new d$b();
        throw new d$b();
    }

    public static void b(d$a p0) {
        boolean var1 = d.a.add(p0);
        return;
        throw p0;
    }
}
