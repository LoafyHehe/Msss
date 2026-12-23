// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bg.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bg;

import android.net.Uri;
import ax.ag.b0;
import ax.ag.f;
import ax.k3.n;
import ax.k3.r;
import ax.pa.g;
import ax.r9.c;
import ax.rh.l;
import ax.v2.j;
import ax.vk.f;
import java.util.Map;

public final class u implements f, g$a, r {

    public final byte q;

    public u(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static float c(float p0, float p1, float p2, float p3) {
        return p0;
    }

    public static c e(String p0, g p1) {
        p1.C(p0);
        c var2 = d.f();
        c var3 = d.d(var2);
        return var3;
    }

    public static Object f(l p0, String p1, f p2, Class p3) {
        i var1 = p0.s(p1);
        String var2 = var1.toString();
        Object var3 = p2.b(var2, p3);
        return var3;
    }

    public static String j(String p0, int p1, String p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        String var4 = new StringBuilder(p0).toString();
        return var4;
    }

    public static void k() {
        new IllegalStateException();
        throw new IllegalStateException();
    }

    public static void l(int p0, int p1) {
        new StringBuilder("DEF length ");
        StringBuilder var2 = new StringBuilder("DEF length ").append(p0);
        StringBuilder var3 = new StringBuilder("DEF length ").append(" object truncated by ");
        StringBuilder var4 = new StringBuilder("DEF length ").append(p1);
        String var5 = new StringBuilder("DEF length ").toString();
        new EOFException(var5);
        throw new EOFException(var5);
    }

    public static void m(int p0, int p1, String p2) {
        new StringBuilder(p2);
        StringBuilder var2 = new StringBuilder(p2).append(p0);
        StringBuilder var3 = new StringBuilder(p2).append(p1);
        String var4 = new StringBuilder(p2).toString();
        String var5 = var4.toString();
        new IllegalArgumentException(var5);
        throw new IllegalArgumentException(var5);
    }

    public static void n(int p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        String var4 = var3.toString();
        new IllegalStateException(var4);
        throw new IllegalStateException(var4);
    }

    public static void o(Object p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        new IllegalArgumentException(var3);
        throw new IllegalArgumentException(var3);
    }

    public static void p(String p0) {
        new RuntimeException(p0);
        throw new RuntimeException(p0);
    }

    public static void q() {
        new NoSuchElementException();
        throw new NoSuchElementException();
    }

    public static void r(j p0, j p1) {
        if (p0 != p1) {
            // jump to target [offset 3]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        p1.c(0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        p0.e(0);
        return;
    }

    public r a(q$a p0) {
        return this;
    }

    public r b(int p0) {
        return this;
    }

    public Object d(b0 p0) {
        Object var1 = ExecutorsRegistrar.a.get();
        return var1;
    }

    public r g(boolean p0) {
        return this;
    }

    public n[] h(Uri p0, Map p1) {
        n[] var1 = b.e();
        return var1;
        n[] var3 = b.e();
        return var3;
    }

    public boolean i(int p0, int p1, int p2, int p3, int p4) {
        boolean var1 = d.f(p0, p1, p2, p3, p4);
        return var1;
    }
}
