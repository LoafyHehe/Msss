// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.t1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.l9.o;
import ax.t9.e;
import java.util.Date;

public class t1 extends e {

    private final f a;
    private final s1$a b;

    public t1(f p0, s1$a p1) {
        new e();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 15]
        }
        new e().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        new e().b = p1;
        return;
        g.i("_builder");
        throw 0;
        g.i("_client");
        throw 0;
    }

    public o a() {
        n2 var1 = this.d();
        return var1;
    }

    public n2 d() {
        s1 var1 = this.b.e();
        n2 var2 = this.a.u(var1);
        return var2;
    }

    public t1 e(Boolean p0) {
        s1$a var1 = this.b.f(p0);
        return this;
    }

    public t1 f(Date p0) {
        s1$a var1 = this.b.g(p0);
        return this;
    }

    public t1 g(s2 p0) {
        s1$a var1 = this.b.h(p0);
        return this;
    }
}
