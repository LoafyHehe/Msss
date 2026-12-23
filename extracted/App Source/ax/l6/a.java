// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.content.Context;
import ax.r7.a;
import java.util.logging.Logger;

public class a {

    private static final Logger c;
    private static a d;
    private Context a;
    private a b;

    static {
        Logger var1 = j.a(a.class);
        a.c = var1;
        return;
    }

    public a() {
        new Object();
        return;
    }

    public static Context a(a p0) {
        return p0.a;
    }

    public static a b(a p0) {
        return p0.b;
    }

    public static Logger c() {
        return a.c;
    }

    public static void d(a p0, String p1, String p2, String p3, Long p4) {
        p0.r(p1, p2, p3, p4);
        return;
    }

    public static String e(String[] p0) {
        new StringBuffer();
        if (0 >= r2) {
            // jump to target [offset 17]
        }
        if (0 <= 0) {
            // jump to target [offset 7]
        }
        StringBuffer var8 = new StringBuffer().append(" : ");
        StringBuffer var9 = new StringBuffer().append(p0[idx]);
        String var10 = new StringBuffer().toString();
        return var10;
    }

    public static String g() {
        Thread var1 = Thread.currentThread();
        StackTraceElement[] var2 = var1.getStackTrace();
        String var3 = a.h(var2, 1);
        return var3;
        return "none";
    }

    private static String h(StackTraceElement[] p0, int p1) {
        if (r1 > p1) {
            // jump to target [offset 3]
        }
        return "none";
        String var5 = p0[idx].getClassName();
        int var6 = var5.lastIndexOf(46);
        String var7 = var5.substring(var6);
        int var8 = var5.lastIndexOf(46);
        String var9 = var5.substring(0, var8);
        int var10 = var9.lastIndexOf(46);
        String var11 = var9.substring(var10);
        new StringBuilder();
        StringBuilder var13 = new StringBuilder().append(var11);
        StringBuilder var14 = new StringBuilder().append(".");
        StringBuilder var15 = new StringBuilder().append(var7);
        StringBuilder var16 = new StringBuilder().append(":");
        int var17 = p0[idx].getLineNumber();
        StringBuilder var18 = new StringBuilder().append(var17);
        String var19 = new StringBuilder().toString();
        return var19;
        return "none";
    }

    public static a i() {
        if (a.d != null && a.d != 0) {
            // jump to target [offset 9]
        }
        new a();
        a.d = new a();
        return new a();
    }

    private void k() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 14]
        }
        new a();
        this.b = new a();
        new a().b(this.a);
        return;
    }

    private void l() {
        return;
    }

    private void r(String p0, String p1, String p2, Long p3) {
        return;
    }

    public void f(boolean p0) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 5]
        }
        this.b.a(p0);
        return;
    }

    public void j(Context p0) {
        this.a = p0;
        this.l();
        this.k();
        return;
        throw p0;
    }

    public a$b m(String p0, String p1) {
        new a$b(this, p0, p1);
        return new a$b(this, p0, p1);
    }

    public a$b n(String p0, String p1) {
        new a$b(this, p0, p1, 1);
        return new a$b(this, p0, p1, 1);
    }

    public a$d o(String p0) {
        new a$d(this, p0, 0);
        return new a$d(this, p0, 0);
    }

    public a$d p(String p0) {
        new a$d(this, p0, 1);
        return new a$d(this, p0, 1);
    }

    public void q(String p0) {
        boolean var1 = c.a();
        return;
    }
}
