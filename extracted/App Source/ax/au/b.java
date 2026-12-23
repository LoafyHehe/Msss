// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.au.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.au;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;
import android.net.Uri;
import ax.ag.b0;
import ax.ag.f;
import ax.fd.a;
import ax.fd.i;
import ax.k3.n;
import ax.k3.r;
import ax.pa.j;
import java.util.Map;

public final class b implements f, r, a {

    public static NotificationChannel e(Object p0) {
        return p0;
    }

    public static AudioFocusRequest f(Object p0) {
        return p0;
    }

    public static Object i(j p0) {
        c var1 = d.f();
        c var2 = d.d(var1);
        Object var3 = var2.a(p0);
        return var3;
    }

    public static void j(int p0, int p1) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append("serialized size must be non-negative, was ");
        var1.append(p1);
        String var2 = var1.toString();
        IllegalStateException var3 = new IllegalStateException(var2);
        throw var3;
    }

    public static void k(int p0, long p1) {
        StringBuilder var1 = new StringBuilder("Content-Length (");
        var1.append(p1, r5);
        var1.append(") and stream length (");
        var1.append(p0);
        var1.append(") disagree");
        String var2 = var1.toString();
        IOException var3 = new IOException(var2);
        throw var3;
    }

    public static void l(int p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        var1.append(p0);
        String var2 = var1.toString();
        IllegalArgumentException var3 = new IllegalArgumentException(var2);
        throw var3;
    }

    public static void m(Object p0, int p1, String p2) {
        StringBuilder var1 = new StringBuilder(p2);
        var1.append(p1);
        var1.append(p0);
        String var2 = var1.toString();
        IllegalArgumentException var3 = new IllegalArgumentException(var2);
        throw var3;
    }

    public static void n(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        var1.append(p0);
        String var2 = var1.toString();
        IllegalStateException var3 = new IllegalStateException(var2);
        throw var3;
    }

    public static void o(String p0) {
        z0 var1 = new z0(p0);
        throw var1;
    }

    public static void p(String p0, Throwable p1) {
        IOException var1 = new IOException(p0, p1);
        throw var1;
    }

    public static void q(StringBuilder p0, int p1) {
        p0.append(p1);
        String var1 = p0.toString();
        IndexOutOfBoundsException var2 = new IndexOutOfBoundsException(var1);
        throw var2;
    }

    public static void r(StringBuilder p0, Object p1, Object p2) {
        p0.append(p1);
        p0.append(p2);
        String var1 = p0.toString();
        IllegalArgumentException var2 = new IllegalArgumentException(var1);
        throw var2;
    }

    public static void s(String p0, Throwable p1) {
        RuntimeException var1 = new RuntimeException(p0, p1);
        throw var1;
    }

    public r a(q$a p0) {
        return this;
    }

    public r b(int p0) {
        return this;
    }

    public Object c(i p0) {
        boolean var1 = p0.l();
        if (var1) {
            Object var2 = p0.i();
            StringBuilder var3 = new StringBuilder("Crashlytics report successfully enqueued to DataTransport: ");
            String var4 = var2.c();
            var3.append(var4);
            String var5 = var3.toString();
            f.a.b(var5);
            File var6 = var2.b();
            boolean var7 = var6.delete();
            if (var7) {
                StringBuilder var8 = new StringBuilder("Deleted report file: ");
                String var9 = var6.getPath();
                var8.append(var9);
                String var10 = var8.toString();
                f.a.b(var10);
            } else {
                StringBuilder var11 = new StringBuilder("Crashlytics could not delete report file: ");
                String var12 = var6.getPath();
                var11.append(var12);
                String var13 = var11.toString();
                f.a.d(var13, null);
            }
        } else {
            Exception var14 = p0.h();
            int var15 = Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", var14);
        }
        Boolean var16 = Boolean.valueOf(false);
        return var16;
    }

    public Object d(b0 p0) {
        Object var1 = ExecutorsRegistrar.c.get();
        return var1;
    }

    public r g(boolean p0) {
        return this;
    }

    public n[] h(Uri p0, Map p1) {
        n[] var1 = g.e();
        return var1;
    }
}
