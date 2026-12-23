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
        ArrayList var1 = new ArrayList();
        this.a = var1;
        return;
    }

    public void a(k p0, Class p1, Class p2) {
        e$a var1 = new e$a(p1, p2, p0);
        boolean var2 = this.a.add(var1);
        return;
        throw var3;
    }

    public List b(Class p0, Class p1) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = this.a.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = var4.a(p0, p1);
            if (!var5) { continue; }
            boolean var6 = var1.add(var4.c);
            continue;
        } else {
            return var1;
        }
        throw var7;
    }

    public List c(Class p0, Class p1) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = this.a.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = var4.a(p0, p1);
            if (!var5) { continue; }
            boolean var6 = var1.add(var4.b);
            continue;
        } else {
            return var1;
        }
        throw var7;
    }

    public void d(k p0, Class p1, Class p2) {
        e$a var1 = new e$a(p1, p2, p0);
        this.a.add(0, var1);
        return;
        throw var2;
    }
}
