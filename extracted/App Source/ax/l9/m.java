// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.o9.a;
import java.util.Locale;

public class m {

    private final String a;
    private final String b;
    private final a c;
    private final int d;

    private m(String p0, String p1, a p2, int p3) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 31]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 23]
        }
        if (p3 < 0) {
            // jump to target [offset 15]
        }
        new Object().a = p0;
        String var12 = m.f(p1);
        new Object().b = var12;
        new Object().c = p2;
        new Object().d = p3;
        return;
        g.l("maxRetries");
        throw 0;
        g.i("httpRequestor");
        throw 0;
        g.i("clientIdentifier");
        throw 0;
    }

    public m(String p0, String p1, a p2, int p3, m$a p4) {
        new m(p0, p1, p2, p3);
        return;
    }

    public static m$b e(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        new m$b(p0, 0);
        return new m$b(p0, 0);
        g.i("clientIdentifier");
        return 0;
    }

    private static String f(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = 0.contains("_");
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        boolean var9 = 0.startsWith("_");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String[] var14 = 0.split("_", 3);
        if (r3 != 3) {
            // jump to target [offset 6]
        }
        new Locale(var14[idx], var14[idx], "");
        String var19 = m.g(new Locale(var14[idx], var14[idx], ""));
        return var19;
    }

    private static String g(Locale p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        new StringBuilder();
        String var6 = 0.getLanguage();
        String var7 = var6.toLowerCase();
        StringBuilder var8 = new StringBuilder().append(var7);
        String var9 = 0.getCountry();
        boolean var10 = var9.isEmpty();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 18]
        }
        StringBuilder var14 = new StringBuilder().append("-");
        String var15 = 0.getCountry();
        String var16 = var15.toUpperCase();
        StringBuilder var17 = new StringBuilder().append(var16);
        String var18 = new StringBuilder().toString();
        return var18;
    }

    public String a() {
        return this.a;
    }

    public a b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return this.b;
    }
}
