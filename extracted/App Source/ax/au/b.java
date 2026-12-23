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
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append("serialized size must be non-negative, was ");
        StringBuilder var3 = new StringBuilder(p0).append(p1);
        String var4 = new StringBuilder(p0).toString();
        new IllegalStateException(var4);
        throw new IllegalStateException(var4);
    }

    public static void k(int p0, long p1) {
        new StringBuilder("Content-Length (");
        StringBuilder var2 = new StringBuilder("Content-Length (").append(p1, r5);
        StringBuilder var3 = new StringBuilder("Content-Length (").append(") and stream length (");
        StringBuilder var4 = new StringBuilder("Content-Length (").append(p0);
        StringBuilder var5 = new StringBuilder("Content-Length (").append(") disagree");
        String var6 = new StringBuilder("Content-Length (").toString();
        new IOException(var6);
        throw new IOException(var6);
    }

    public static void l(int p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        new IllegalArgumentException(var3);
        throw new IllegalArgumentException(var3);
    }

    public static void m(Object p0, int p1, String p2) {
        new StringBuilder(p2);
        StringBuilder var2 = new StringBuilder(p2).append(p1);
        StringBuilder var3 = new StringBuilder(p2).append(p0);
        String var4 = new StringBuilder(p2).toString();
        new IllegalArgumentException(var4);
        throw new IllegalArgumentException(var4);
    }

    public static void n(Object p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        new IllegalStateException(var3);
        throw new IllegalStateException(var3);
    }

    public static void o(String p0) {
        new z0(p0);
        throw new z0(p0);
    }

    public static void p(String p0, Throwable p1) {
        new IOException(p0, p1);
        throw new IOException(p0, p1);
    }

    public static void q(StringBuilder p0, int p1) {
        StringBuilder var1 = p0.append(p1);
        String var2 = p0.toString();
        new IndexOutOfBoundsException(var2);
        throw new IndexOutOfBoundsException(var2);
    }

    public static void r(StringBuilder p0, Object p1, Object p2) {
        StringBuilder var1 = p0.append(p1);
        StringBuilder var2 = p0.append(p2);
        String var3 = p0.toString();
        new IllegalArgumentException(var3);
        throw new IllegalArgumentException(var3);
    }

    public static void s(String p0, Throwable p1) {
        new RuntimeException(p0, p1);
        throw new RuntimeException(p0, p1);
    }

    public r a(q$a p0) {
        return this;
    }

    public r b(int p0) {
        return this;
    }

    public Object c(i p0) {
        boolean var1 = p0.l();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 87]
        }
        Object var5 = p0.i();
        new StringBuilder("Crashlytics report successfully enqueued to DataTransport: ");
        String var7 = var5.c();
        StringBuilder var8 = new StringBuilder("Crashlytics report successfully enqueued to DataTransport: ").append(var7);
        String var9 = new StringBuilder("Crashlytics report successfully enqueued to DataTransport: ").toString();
        f.a.b(var9);
        File var11 = var5.b();
        boolean var12 = var11.delete();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 24]
        }
        new StringBuilder("Deleted report file: ");
        String var17 = var11.getPath();
        StringBuilder var18 = new StringBuilder("Deleted report file: ").append(var17);
        String var19 = new StringBuilder("Deleted report file: ").toString();
        f.a.b(var19);
        new StringBuilder("Crashlytics could not delete report file: ");
        String var22 = var19.getPath();
        StringBuilder var23 = new StringBuilder("Crashlytics could not delete report file: ").append(var22);
        String var24 = new StringBuilder("Crashlytics could not delete report file: ").toString();
        f.a.d(var24, 0);
        Exception var26 = 1.h();
        int var27 = Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", var26);
        Boolean var28 = Boolean.valueOf(0);
        return var28;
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
