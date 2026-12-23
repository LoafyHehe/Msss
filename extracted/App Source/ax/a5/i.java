// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a5.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a5;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.media.metrics.LogSessionId;
import android.system.StructStat;
import android.system.StructTimespec;
import ax.j2.i;
import ax.jm.b;
import ax.ls.g;

public final class i implements i, g {

    public static int a(int p0, int p1, int p2, int p3) {
        int var1 = n8.f(p0);
        return var1;
    }

    public static int b(Configuration p0) {
        return p0.colorMode;
    }

    public static int c(Insets p0) {
        return p0.bottom;
    }

    public static int d(String p0, int p1, SharedPreferences p2, int p3) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        String var3 = new StringBuilder(p0).toString();
        int var4 = p2.getInt(var3, p3);
        return var4;
    }

    public static LogSessionId e() {
        return LogSessionId.LOG_SESSION_ID_NONE;
    }

    public static StructTimespec f(StructStat p0) {
        return p0.st_mtim;
    }

    public static b g(String p0) {
        b var1 = c.h();
        b var2 = var1.f();
        b var3 = var2.d(p0);
        b var4 = var3.j();
        return var4;
    }

    public static StringBuilder h(long p0, String p1, String p2) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0, r2);
        StringBuilder var3 = new StringBuilder(p1).append(p2);
        return new StringBuilder(p1);
    }

    public static void i(Object p0) {
        String var1 = p0.toString();
        new IllegalArgumentException(var1);
        throw new IllegalArgumentException(var1);
    }

    public static void j(String p0) {
        new j(p0);
        throw new j(p0);
    }

    public static void k(String p0, int p1, int p2, Object p3) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p3);
        StringBuilder var4 = new StringBuilder(p0).append(p2);
        String var5 = new StringBuilder(p0).toString();
        new IllegalStateException(var5);
        throw new IllegalStateException(var5);
    }

    public static void l(String p0, Object p1, Object p2, Object p3, Object p4) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        StringBuilder var4 = new StringBuilder(p0).append(p3);
        StringBuilder var5 = new StringBuilder(p0).append(p4);
        String var6 = new StringBuilder(p0).toString();
        String var7 = var6.toString();
        new IllegalStateException(var7);
        throw new IllegalStateException(var7);
    }

    public static void m(StringBuilder p0, Object p1) {
        StringBuilder var1 = p0.append(p1);
        String var2 = p0.toString();
        new IllegalArgumentException(var2);
        throw new IllegalArgumentException(var2);
    }

    public static void n(Throwable p0) {
        String var1 = p0.toString();
        new SftpException(4, var1, p0);
        throw new SftpException(4, var1, p0);
    }

    public void accept(Object p0) {
        return;
    }
}
