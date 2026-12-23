// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.d$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

public final class d$a$a {

    private final CopyOnWriteArrayList a;

    public d$a$a() {
        new Object();
        new CopyOnWriteArrayList();
        new Object().a = new CopyOnWriteArrayList();
        return;
    }

    public static void a(d$a$a$a p0, int p1, long p2, long p3) {
        d$a$a.d(p0, p1, p2, r3, p3, r5);
        return;
    }

    private static void d(d$a$a$a p0, int p1, long p2, long p3) {
        d$a var1 = d$a$a$a.a(p0);
        var1.R(p1, p2, r3, p3, r5);
        return;
    }

    public void b(Handler p0, d$a p1) {
        Object var1 = a.e(p0);
        Object var2 = a.e(p1);
        this.e(p1);
        new d$a$a$a(p0, p1);
        boolean var5 = this.a.add(new d$a$a$a(p0, p1));
        return;
    }

    public void c(int p0, long p1, long p2) {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 38]
        }
        Object var6 = var1.next();
        boolean var7 = d$a$a$a.b(var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 18]
        }
        Handler var11 = d$a$a$a.c(var6);
        new c(var6, p0, p1, r6, p2, r8);
        boolean var13 = var11.post(new c(var6, p0, p1, r6, p2, r8));
        return;
    }

    public void e(d$a p0) {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 23]
        }
        Object var6 = var1.next();
        d$a var7 = d$a$a$a.a(var6);
        if (var7 != p0) {
            // jump to target [offset -16]
        }
        var6.d();
        boolean var12 = this.a.remove(var6);
        return;
    }
}
