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
        super();
        ArrayList var1 = new ArrayList();
        this.a = var1;
        return;
    }

    public void a(Class p0, l p1) {
        f$a var1 = new f$a(p0, p1);
        boolean var2 = this.a.add(var1);
        return;
        throw var3;
    }

    public l b(Class p0) {
        int var1 = this.a.size();
        if (0 < var1) {
            Object var2 = this.a.get(0);
            boolean var3 = var2.a(p0);
            if (var3) {
                return var2.b;
            } else {
                continue;
                return null;
            }
        }
        throw var4;
    }
}
