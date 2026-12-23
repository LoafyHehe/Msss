// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ak.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ak;

import android.net.Uri;
import ax.jm.b;
import ax.k3.n;
import ax.k3.r;
import java.util.Map;

public final class a implements r {

    public static Bitmap$Config c() {
        return Bitmap$Config.HARDWARE;
    }

    public static b d(String p0) {
        b var1 = c.h();
        b var2 = var1.f();
        b var3 = var2.c(p0);
        return var3;
    }

    public static IntStream e(CharSequence p0) {
        IntStream var1 = p0.chars();
        IntStream var2 = IntStream$VivifiedWrapper.convert(var1);
        return var2;
    }

    public static void f(Object p0) {
        String var1 = p0.toString();
        IllegalStateException var2 = new IllegalStateException(var1);
        throw var2;
    }

    public static void i(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        StringBuilder var2 = var1.append(p0);
        String var3 = var1.toString();
        RuntimeException var4 = new RuntimeException(var3);
        throw var4;
    }

    public static void j(String p0) {
        UnsupportedOperationException var1 = new UnsupportedOperationException(p0);
        throw var1;
    }

    public static void k(StringBuilder p0, Object p1) {
        StringBuilder var1 = p0.append(p1);
        String var2 = p0.toString();
        IllegalStateException var3 = new IllegalStateException(var2);
        throw var3;
    }

    public static void l(Throwable p0) {
        IllegalStateException var1 = new IllegalStateException(p0);
        throw var1;
    }

    public static void m(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        StringBuilder var2 = var1.append(p0);
        String var3 = var1.toString();
        String var4 = var3.toString();
        IllegalStateException var5 = new IllegalStateException(var4);
        throw var5;
    }

    public static void n(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        StringBuilder var2 = var1.append(p0);
        String var3 = var1.toString();
        j var4 = new j(var3);
        throw var4;
    }

    public r a(q$a p0) {
        return this;
    }

    public r b(int p0) {
        return this;
    }

    public r g(boolean p0) {
        return this;
    }

    public n[] h(Uri p0, Map p1) {
        n[] var1 = d.e();
        return var1;
    }
}
