// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b9.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b9;

import ax.i8.k;
import java.util.List;

public class e {

    private final List a;

    public e() {
        super();
        ArrayList var2 = new ArrayList();
        this.a = var2;
        return;
    }

    public void a(k p0, Class p1, Class p2) {
        e$a var1 = new e$a(p1, p2, p0);
        boolean var2 = this.a.add(var1);
        return;
        throw p0;
    }

    public List b(Class p0, Class p1) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = this.a.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 22]
        }
        Object var7 = var2.next();
        boolean var8 = var7.a(p0, p1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset -16]
        }
        boolean var12 = var1.add(var7.c);
        return var1;
        throw p0;
    }

    public List c(Class p0, Class p1) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = this.a.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 22]
        }
        Object var7 = var2.next();
        boolean var8 = var7.a(p0, p1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset -16]
        }
        boolean var12 = var1.add(var7.b);
        return var1;
        throw p0;
    }

    public void d(k p0, Class p1, Class p2) {
        e$a var1 = new e$a(p1, p2, p0);
        this.a.add(0, var1);
        return;
        throw 0;
    }
}
