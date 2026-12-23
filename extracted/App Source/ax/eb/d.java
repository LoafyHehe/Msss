// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.eb.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.eb;

import ax.bb.a;
import ax.gb.c;
import java.util.List;
import java.util.TimeZone;

public class d {

    private static List a;
    private static TimeZone b;

    static {
        new ArrayList();
        d.a = new ArrayList();
        TimeZone var3 = TimeZone.getDefault();
        d.b = var3;
        new e();
        d.c(new e());
        return;
    }

    public d() {
        new Object();
        return;
    }

    public static b a(c p0, a p1) {
        Iterator var1 = d.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        Object var6 = var1.next();
        b var7 = var6.a(p0, p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -16]
        }
        return var7;
        new d$a();
        throw new d$a();
    }

    public static TimeZone b() {
        return d.b;
    }

    public static void c(c p0) {
        boolean var1 = d.a.add(p0);
        return;
        throw p0;
    }
}
