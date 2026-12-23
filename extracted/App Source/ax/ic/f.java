// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import java.util.Set;

public abstract class f extends b implements a$f {

    public final Account A;
    public final c y;
    public final Set z;

    public f(Context p0, Looper p1, int p2, c p3, d$a p4, d$b p5) {
        b1 var1 = g.a(p0);
        k.g(p4);
        k.g(p5);
        new v(p4);
        new w(p5);
        new b(p0, p1, var1, f.d, p2, new v(p4), new w(p5), p3.f);
        this.y = p3;
        this.A = p3.a;
        Iterator var9 = p3.c.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 22]
        }
        Object var14 = var9.next();
        boolean var15 = p3.c.contains(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        d.u("Expanding scopes is not permitted, use implied scopes instead");
        throw 0;
        this.z = 0;
        return;
    }

    public final Set c() {
        boolean var1 = this.o();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return this.z;
        return Collections.EMPTY_SET;
    }

    public final Account s() {
        return this.A;
    }

    public final Set v() {
        return this.z;
    }
}
