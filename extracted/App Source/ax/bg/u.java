// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bg.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bg;

import android.net.Uri;
import ax.ag.b0;
import ax.k3.n;
import ax.k3.r;
import ax.pa.g;
import ax.r9.c;
import ax.rh.l;
import ax.v2.j;
import java.util.Map;

public final class u implements ax.ag.f, g$a, r {

    public final byte q;

    public u(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static float c(float p0, float p1, float p2, float p3) {
        return (((p0 - p1) * p2) + p3);
    }

    public static c e(String p0, g p1) {
        p1.C(p0);
        c var1 = d.f();
        c var2 = d.d(var1);
        return var2;
    }

    public static Object f(l p0, String p1, ax.vk.f p2, Class p3) {
        i var1 = p0.s(p1);
        String var2 = var1.toString();
        Object var3 = p2.b(var2, p3);
        return var3;
    }

    public static String j(String p0, int p1, String p2) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        var1.append(p2);
        String var2 = var1.toString();
        return var2;
    }

    public static void k() {
        IllegalStateException var1 = new IllegalStateException();
        throw var1;
    }

    public static void l(int p0, int p1) {
        StringBuilder var1 = new StringBuilder("DEF length ");
        var1.append(p0);
        var1.append(" object truncated by ");
        var1.append(p1);
        String var2 = var1.toString();
        EOFException var3 = new EOFException(var2);
        throw var3;
    }

    public static void m(int p0, int p1, String p2) {
        StringBuilder var1 = new StringBuilder(p2);
        var1.append(p0);
        var1.append(p1);
        String var2 = var1.toString();
        String var3 = var2.toString();
        IllegalArgumentException var4 = new IllegalArgumentException(var3);
        throw var4;
    }

    public static void n(int p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        var1.append(p0);
        String var2 = var1.toString();
        String var3 = var2.toString();
        IllegalStateException var4 = new IllegalStateException(var3);
        throw var4;
    }

    public static void o(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        var1.append(p0);
        String var2 = var1.toString();
        IllegalArgumentException var3 = new IllegalArgumentException(var2);
        throw var3;
    }

    public static void p(String p0) {
        RuntimeException var1 = new RuntimeException(p0);
        throw var1;
    }

    public static void q() {
        NoSuchElementException var1 = new NoSuchElementException();
        throw var1;
    }

    public static void r(j p0, j p1) {
        if (p0 == p1) {
        } else {
            if (p1 != null) {
                p1.c(null);
            }
            if (p0 != null) {
                p0.e(null);
            }
        }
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
        switch (this.q) { /* cases omitted */ }
        n[] var1 = b.e();
        return var1;
        n[] var2 = b.e();
        return var2;
    }

    public boolean i(int p0, int p1, int p2, int p3, int p4) {
        boolean var1 = d.f(p0, p1, p2, p3, p4);
        return var1;
    }
}
