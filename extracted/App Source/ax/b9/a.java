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
        super();
        ArrayList var1 = new ArrayList();
        this.a = var1;
        return;
    }

    public void a(Class p0, d p1) {
        a$a var1 = new a$a(p0, p1);
        boolean var2 = this.a.add(var1);
        return;
        throw var3;
    }

    public d b(Class p0) {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            boolean var4 = var3.a(p0);
            if (!var4) { continue; }
            return var3.b;
        } else {
            return null;
        }
        throw var5;
    }
}
