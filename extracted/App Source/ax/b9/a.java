// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b9.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b9;

import ax.i8.d;
import java.util.List;

public class a {

    private final List a;

    public a() {
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        return;
    }

    public void a(Class p0, d p1) {
        new a$a(p0, p1);
        boolean var2 = this.a.add(new a$a(p0, p1));
        return;
        throw p0;
    }

    public d b(Class p0) {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 20]
        }
        Object var6 = var1.next();
        boolean var7 = var6.a(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -16]
        }
        return var6.b;
        return 0;
        throw 0;
    }
}
