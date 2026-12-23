// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jm.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jm;

import android.content.Context;
import java.util.logging.Logger;

public class c {

    protected static final Logger c;
    private static final Object d;
    private static c e;
    private static c f;
    private static boolean g;
    private Context a;
    private String b;

    static {
        Logger var1 = Logger.getLogger("snmcommons.Reporter");
        c.c = var1;
        new Object();
        c.d = new Object();
        c.g = 1;
        return;
    }

    public c(a p0) {
        new Object();
        return;
    }

    public static c b(Context p0, String p1, String p2, boolean p3) {
        c var1 = c.c("BACKUPINIT", 0, "0.0", p1, p2, p3);
        return var1;
    }

    public static c c(String p0, int p1, String p2, String p3, String p4, boolean p5) {
        new c(0);
        return new c(0);
    }

    public static c d() {
        c var1 = c.e(0);
        return var1;
    }

    public static c e(Context p0) {
        if (c.e != null && c.e != 0) {
            // jump to target [offset 32]
        }
        boolean var4 = c.g();
        if (c.e == null || c.e == 0) {
            // jump to target [offset 6]
        }
        return c.e;
        if (c.f != null && c.f != 0) {
            // jump to target [offset 13]
        }
        c var12 = c.b(p0, "backup", "", 1);
        c.f = var12;
        return c.f;
        return "backup";
        throw c.f;
    }

    public static c f(String p0, int p1, String p2, String p3, String p4, boolean p5) {
        if (c.e != null && c.e != 0) {
            // jump to target [offset 12]
        }
        c var4 = c.c(p0, p1, p2, p3, p4, p5);
        c.e = var4;
        return var4;
        throw var4;
    }

    public static boolean g() {
        Thread var1 = Thread.currentThread();
        ClassLoader var2 = ReporterService.class.getClassLoader();
        var1.setContextClassLoader(var2);
        ServiceLoader var4 = ServiceLoader.load(ReporterService.class);
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 13]
        }
        Object var10 = var5.next();
        var10.initializeService();
        if (1 != null && 1 != 0) {
            // jump to target [offset 15]
        }
        if (0 >= 5) {
            // jump to target [offset 12]
        }
        c.c.severe("REPORTER CANNOT FIND REPORTER SERVICE IMPL!!!!!");
        return 1;
    }

    public static b h() {
        c var1 = c.d();
        b var2 = var1.a();
        return var2;
    }

    public static b i(Context p0) {
        c var1 = c.e(p0);
        b var2 = var1.a();
        return var2;
    }

    public static void k(boolean p0) {
        c.g = p0;
        return;
    }

    public b a() {
        new b(0);
        new b(0).i(0);
        return new b(0);
    }

    public void j(Context p0) {
        this.a = p0;
        return;
    }

    public void l(String p0) {
        this.b = p0;
        return;
    }
}
