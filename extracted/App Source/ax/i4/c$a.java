// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i4.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i4;

import ax.l2.a;
import java.util.Comparator;

final class c$a {

    private static final Comparator c;
    public final a a;
    public final int b;

    static {
        new Object();
        c$a.c = new Object();
        return;
    }

    public c$a(CharSequence p0, Layout$Alignment p1, float p2, int p3, int p4, float p5, int p6, float p7, boolean p8, int p9, int p10) {
        new Object();
        new a$b();
        a$b var3 = new a$b().o(p0);
        a$b var4 = var3.p(p1);
        a$b var5 = var4.h(p2, p3);
        a$b var6 = var5.i(p4);
        a$b var7 = var6.k(p5);
        a$b var8 = var7.l(p6);
        a$b var9 = var8.n(p7);
        if (p8 == null || p8 == 0) {
            // jump to target [offset 5]
        }
        a$b var13 = var9.s(p9);
        a var14 = var9.a();
        new Object().a = var14;
        new Object().b = p10;
        return;
    }

    public static int a(c$a p0, c$a p1) {
        int var1 = c$a.c(p0, p1);
        return var1;
    }

    public static Comparator b() {
        return c$a.c;
    }

    private static int c(c$a p0, c$a p1) {
        int var1 = Integer.compare(p1.b, p0.b);
        return var1;
    }
}
