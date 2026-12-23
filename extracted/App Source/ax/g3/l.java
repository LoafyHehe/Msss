// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

import android.content.SharedPreferences;
import android.graphics.Insets;
import android.net.Uri;
import android.util.JsonReader;
import ax.ag.b0;
import ax.ag.f;
import ax.fd.h;
import ax.fd.i;
import ax.k3.n;
import ax.k3.r;
import ax.ls.m;
import ax.m2.j;
import ax.p5.j;
import java.util.Map;

public final class l implements j, h, a$a, f, m, j$e, r, l$b {

    public static int i(Insets p0) {
        return p0.top;
    }

    public static long k(String p0, int p1, SharedPreferences p2, long p3) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        String var3 = new StringBuilder(p0).toString();
        long var4 = p2.getLong(var3, p3, r5);
        return var4;
    }

    public static String l(String p0, String p1) {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(p0);
        StringBuilder var3 = new StringBuilder().append(p1);
        String var4 = new StringBuilder().toString();
        return var4;
    }

    public static StringBuilder m(String p0, String p1, String p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        return new StringBuilder(p0);
    }

    public static void n() {
        new IllegalArgumentException();
        throw new IllegalArgumentException();
    }

    public static void o(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.i("null reference");
        return;
    }

    public static void p(int p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        new IllegalStateException(var3);
        throw new IllegalStateException(var3);
    }

    public r a(q$a p0) {
        return this;
    }

    public void accept(Object p0) {
        p0.shutdown();
        return;
    }

    public r b(int p0) {
        return this;
    }

    public void c() {
        return;
    }

    public Object d(b0 p0) {
        p var1 = FirebaseSessionsRegistrar.b(p0);
        return var1;
    }

    public Object e(JsonReader p0) {
        s var1 = a.f(p0);
        return var1;
    }

    public i f(Object p0) {
        c0 var1 = l.e(0);
        return var1;
    }

    public r g(boolean p0) {
        return this;
    }

    public n[] h(Uri p0, Map p1) {
        n[] var1 = a.e();
        return var1;
    }

    public void j(j$d p0, j p1) {
        p0.a();
        return;
    }
}
