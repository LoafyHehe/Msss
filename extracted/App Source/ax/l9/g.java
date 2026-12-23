// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.b;
import ax.s9.a;
import ax.s9.b;

public class g extends b {

    public static final b d;
    public static final b e;
    public static final b f;
    private final String a;
    private final String b;
    private final k c;

    static {
        new g$a();
        g.d = new g$a();
        new g$b();
        g.e = new g$b();
        new g$c();
        g.f = new g$c();
        return;
    }

    public g(String p0, String p1, k p2) {
        new b();
        g.d(p0);
        g.e(p1);
        new b().a = p0;
        new b().b = p1;
        new b().c = p2;
        return;
    }

    public static void d(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        String var4 = g.g("can't be null");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var9 = "Bad 'key': ".concat(var4);
        g.l(var9);
        return;
    }

    public static void e(String p0) {
        String var1 = g.g(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var6 = "Bad 'secret': ".concat(var1);
        g.l(var6);
        return;
    }

    public static String f(String p0) {
        String var1 = g.g(p0);
        return var1;
    }

    public static String g(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.length();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 5]
        }
        return "can't be empty";
        int var10 = "can't be empty".length();
        if (0 >= var10) {
            // jump to target [offset 52]
        }
        char var14 = "can't be empty".charAt(0);
        if (var14 < 33) {
            // jump to target [offset 10]
        }
        if (var14 <= 126) {
            // jump to target [offset 3]
        }
        StringBuilder var21 = d.i("invalid character at index ", 0, ": ");
        new StringBuilder("");
        StringBuilder var23 = new StringBuilder("").append(var14);
        String var24 = new StringBuilder("").toString();
        String var25 = f.f(var24);
        StringBuilder var26 = var21.append(var25);
        String var27 = var21.toString();
        return var27;
        return var25;
    }

    public void a(a p0) {
        a var1 = p0.a("key");
        a var2 = var1.e(this.a);
        a var3 = p0.a("secret");
        a var4 = var3.e(this.b);
        return;
    }
}
