// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d8.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d8;

import java.util.Map;

public class c implements d {

    public c() {
        new Object();
        return;
    }

    public void a(String p0, String p1, Throwable p2) {
        boolean var1 = this.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        int var5 = Log.e(p0, p1, p2);
        return;
    }

    public void b(String p0, String p1, Throwable p2) {
        boolean var1 = this.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder("NON_FATAL");
        StringBuilder var6 = new StringBuilder("NON_FATAL").append(p0);
        String var7 = new StringBuilder("NON_FATAL").toString();
        int var8 = Log.e(var7, p1, p2);
        return;
    }

    public void c(String p0, Throwable p1) {
        boolean var1 = this.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 22]
        }
        new StringWriter();
        new PrintWriter(new StringWriter());
        p1.printStackTrace(new PrintWriter(new StringWriter()));
        String var11 = new StringWriter().toString();
        int var12 = Log.e(p0, var11);
        return;
    }

    public void d(String p0, String p1) {
        boolean var1 = this.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        int var5 = Log.e(p0, p1);
        return;
    }

    public void e(String p0, String p1, Map p2) {
        boolean var1 = this.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 56]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 54]
        }
        Set var8 = p2.entrySet();
        Iterator var9 = var8.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 40]
        }
        Object var14 = var9.next();
        Object var15 = var14.getKey();
        Object var16 = var14.getValue();
        array[idx] = p1;
        array[idx] = var15;
        array[idx] = var16;
        String var20 = String.format(Locale.ENGLISH, "%s:  %s:%s", new Object[3]);
        int var21 = Log.i(p0, var20);
        return;
    }

    public void f(String p0, String p1) {
        boolean var1 = this.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        int var5 = Log.i(p0, p1);
        return;
    }

    public boolean g() {
        if (g.a == null || g.a == 0) {
            // jump to target [offset 8]
        }
        if (g.b == null || g.b == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
