// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.b;
import ax.p9.c;

public final class k {

    public static final k e;
    public static final b f;
    public static final c g;
    private final String a;
    private final String b;
    private final String c;
    private final String d;

    static {
        new k("api.dropboxapi.com", "content.dropboxapi.com", "www.dropbox.com", "notify.dropboxapi.com");
        k.e = new k("api.dropboxapi.com", "content.dropboxapi.com", "www.dropbox.com", "notify.dropboxapi.com");
        new k$a();
        k.f = new k$a();
        new k$b();
        k.g = new k$b();
        return;
    }

    public k(String p0, String p1, String p2, String p3) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        return;
    }

    public static k a(String p0) {
        k var1 = k.g(p0);
        return var1;
    }

    public static String b(k p0) {
        String var1 = p0.l();
        return var1;
    }

    public static String c(k p0) {
        return p0.a;
    }

    public static String d(k p0) {
        return p0.b;
    }

    public static String e(k p0) {
        return p0.c;
    }

    public static String f(k p0) {
        return p0.d;
    }

    private static k g(String p0) {
        String var1 = e.a("api-", p0);
        String var2 = e.a("api-content-", p0);
        String var3 = e.a("meta-", p0);
        String var4 = e.a("api-notify-", p0);
        new k(var1, var2, var3, var4);
        return new k(var1, var2, var3, var4);
    }

    private String l() {
        boolean var1 = this.c.startsWith("meta-");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 81]
        }
        boolean var5 = this.a.startsWith("api-");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 71]
        }
        boolean var9 = this.b.startsWith("api-content-");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 61]
        }
        boolean var13 = this.d.startsWith("api-notify-");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 51]
        }
        String var17 = this.c.substring(5);
        String var18 = this.a.substring(4);
        String var19 = this.b.substring(12);
        String var20 = this.d.substring(11);
        boolean var21 = var17.equals(var18);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 15]
        }
        boolean var25 = var17.equals(var19);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 9]
        }
        boolean var29 = var17.equals(var20);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        return var17;
        return 0;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof k) == null || (p0 instanceof k) == 0) {
            // jump to target [offset 45]
        }
        boolean var8 = p0.a.equals(this.a);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 33]
        }
        boolean var12 = p0.b.equals(this.b);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 23]
        }
        boolean var16 = p0.c.equals(this.c);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 13]
        }
        boolean var20 = p0.d.equals(this.d);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public String h() {
        return this.a;
    }

    public int hashCode() {
        int var1 = Arrays.hashCode(tmp);
        return var1;
    }

    public String i() {
        return this.b;
    }

    public String j() {
        return this.d;
    }

    public String k() {
        return this.c;
    }
}
