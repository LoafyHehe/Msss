// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b9.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b9;

import ax.i8.l;
import java.util.List;

public class f {

    final List a;

    public f() {
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        return;
    }

    public void a(Class p0, l p1) {
        new f$a(p0, p1);
        boolean var2 = this.a.add(new f$a(p0, p1));
        return;
        throw p0;
    }

    public l b(Class p0) {
        int var1 = this.a.size();
        if (0 >= var1) {
            // jump to target [offset 25]
        }
        Object var5 = this.a.get(0);
        boolean var6 = var5.a(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 8]
        }
        return var5.b;
        return 0;
        throw 0;
    }
}
