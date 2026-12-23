// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.q1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import ax.n.e;
import com.alphainventor.filemanager.file.k;
import java.util.List;

class q1$b implements r$o {

    final List a;
    final e b;
    final k c;
    final r d;
    final List e;

    public q1$b(List p0, e p1, k p2, r p3, List p4) {
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        new Object();
        return;
    }

    public static void d(r p0, String p1, e p2) {
        q1$b.f(p0, p1, p2);
        return;
    }

    public static void e(r p0, e p1, k p2, List p3) {
        q1$b.g(p0, p1, p2, p3);
        return;
    }

    private static void f(r p0, String p1, e p2) {
        boolean var1 = p0.isShowing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        c var6 = c.h(p2);
        String var7 = var6.f();
        p0.t0(p1, var7);
        return;
    }

    private static void g(r p0, e p1, k p2, List p3) {
        boolean var1 = p0.isShowing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        p0.dismiss();
        q1.Y(p1, p2, p3);
        return;
    }

    public void a(String p0) {
        String var1 = q1.a0(this.e, p0);
        new r1(this.d, p0, this.b);
        q1.b0(this.b, p0, var1, new r1(this.d, p0, this.b));
        return;
    }

    public void b(String p0) {
        new s1(this.d, this.b, this.c, this.a);
        q1.Z(this.b, p0, new s1(this.d, this.b, this.c, this.a));
        return;
    }

    public void c(String p0) {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 6]
        }
        q1.W(this.b, p0);
        return;
        q1.X(this.b, p0, this.c, this.a, 0);
        return;
    }
}
