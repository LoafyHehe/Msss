// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.b;
import ax.y9.a;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class n {

    private static final Random a;

    static {
        new Random();
        n.a = new Random();
        return;
    }

    public static j A(a$b p0) {
        j var1 = n.B(p0, 0);
        return var1;
    }

    public static j B(a$b p0, String p1) {
        String var1 = n.q(p0);
        int var2 = p0.d();
        if (var2 == 400) {
            // jump to target [offset 368]
        }
        if (var2 == 401) {
            // jump to target [offset 293]
        }
        if (var2 == 403) {
            // jump to target [offset 210]
        }
        if (var2 == 422) {
            // jump to target [offset 128]
        }
        if (var2 == 429) {
            // jump to target [offset 96]
        }
        if (var2 == 500) {
            // jump to target [offset 85]
        }
        if (var2 == 503) {
            // jump to target [offset 36]
        }
        new StringBuilder("unexpected HTTP status code: ");
        int var25 = p0.d();
        StringBuilder var26 = new StringBuilder("unexpected HTTP status code: ").append(var25);
        StringBuilder var27 = new StringBuilder("unexpected HTTP status code: ").append(": null");
        String var28 = new StringBuilder("unexpected HTTP status code: ").toString();
        int var29 = p0.d();
        new d(var1, var28, var29);
        String var31 = n.p(var29, "Retry-After");
        if (var31 == null || var31 == 0) {
            // jump to target [offset 27]
        }
        String var35 = var31.trim();
        boolean var36 = var35.isEmpty();
        if (var36 != null && var36 != 0) {
            // jump to target [offset 17]
        }
        int var40 = Integer.parseInt(var31);
        new x(var1, ": null", "Retry-After", r4, TimeUnit.SECONDS);
        new x(var1, ": null");
        new e(var1, "Invalid value for HTTP header: \"Retry-After\"");
        new y(var1, ": null");
        String var45 = n.o(var40, "Retry-After");
        int var46 = Integer.parseInt(var45);
        new w(var1, ": null", "Retry-After", r4, TimeUnit.SECONDS);
        new e(var1, "Invalid value for HTTP header: \"Retry-After\"");
        new b$a(b$b.b);
        InputStream var50 = var46.b();
        Object var51 = new b$a(b$b.b).b(var50);
        s var52 = var51.b();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 14]
        }
        s var56 = var51.b();
        String var57 = var56.toString();
        Object var58 = b$b.b.a();
        new u(var1, var57, var58);
        new t(b$b.b);
        throw new t(b$b.b);
        String var62 = b$b.b.getMessage();
        new StringBuilder("Retry-After");
        StringBuilder var64 = new StringBuilder("Retry-After").append(var62);
        String var65 = new StringBuilder("Retry-After").toString();
        new e(var1, var65, b$b.b);
        throw new e(var1, var65, b$b.b);
        new b$a(a$b.b);
        InputStream var69 = b$b.b.b();
        Object var70 = new b$a(a$b.b).b(var69);
        s var71 = var70.b();
        if (var71 == null || var71 == 0) {
            // jump to target [offset 14]
        }
        s var75 = var70.b();
        String var76 = var75.toString();
        Object var77 = a$b.b.a();
        new a(var1, var76, var77);
        new t(a$b.b);
        throw new t(a$b.b);
        String var81 = a$b.b.getMessage();
        new StringBuilder("Retry-After");
        StringBuilder var83 = new StringBuilder("Retry-After").append(var81);
        String var84 = new StringBuilder("Retry-After").toString();
        new e(var1, var84, a$b.b);
        throw new e(var1, var84, a$b.b);
        String var87 = n.s(a$b.b, var1);
        boolean var88 = var87.isEmpty();
        if (var88 == null || var88 == 0) {
            // jump to target [offset 10]
        }
        new r(var1, var87, b.c);
        new b$a(b$b.b);
        Object var94 = new b$a(b$b.b).c(var87);
        Object var95 = var94.a();
        new r(var1, var87, var95);
        String var97 = new r(var1, var87, var95).getMessage();
        new StringBuilder(new StringBuilder("Retry-After"));
        StringBuilder var99 = new StringBuilder(new StringBuilder("Retry-After")).append(var97);
        String var100 = new StringBuilder(new StringBuilder("Retry-After")).toString();
        new e(var1, var100, new r(var1, var87, var95));
        throw new e(var1, var100, new r(var1, var87, var95));
        String var103 = n.s(new r(var1, var87, var95), var1);
        new c(var1, var103);
        return new c(var1, var103);
    }

    public static List a(List p0, String p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 26]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        String var8 = "Bearer ".concat(p1);
        new a$a("Authorization", var8);
        boolean var10 = new ArrayList().add(new a$a("Authorization", var8));
        return new ArrayList();
        g.i("accessToken");
        return 0;
    }

    public static List b(List p0, String p1, String p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 59]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 51]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        new StringBuilder(p1);
        StringBuilder var12 = new StringBuilder(p1).append(":");
        StringBuilder var13 = new StringBuilder(p1).append(p2);
        String var14 = new StringBuilder(p1).toString();
        byte[] var15 = f.g(var14);
        String var16 = f.a(var15);
        String var17 = e.a("Basic ", var16);
        new a$a("Authorization", var17);
        boolean var19 = new ArrayList().add(new a$a("Authorization", var17));
        return new ArrayList();
        g.i("password");
        return "Authorization";
        g.i("username");
        return "Authorization";
    }

    public static List c(List p0, a p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return p0;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        String var9 = p1.toString();
        new a$a("Dropbox-API-Path-Root", var9);
        boolean var11 = new ArrayList().add(new a$a("Dropbox-API-Path-Root", var9));
        return new ArrayList();
    }

    public static List d(List p0, m p1, String p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        a$a var5 = n.h(p1, p2);
        boolean var6 = new ArrayList().add(var5);
        return new ArrayList();
    }

    public static List e(List p0, m p1) {
        String var1 = p1.d();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return p0;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        String var10 = p1.d();
        new a$a("Dropbox-API-User-Locale", var10);
        boolean var12 = new ArrayList().add(new a$a("Dropbox-API-User-Locale", var10));
        return new ArrayList();
    }

    public static String f(String p0, String p1) {
        new StringBuilder("/");
        StringBuilder var2 = new StringBuilder("/").append(p1);
        String var3 = new StringBuilder("/").toString();
        new URI("https", p0, var3, 0);
        String var5 = new URI("https", p0, var3, 0).toASCIIString();
        return var5;
        new StringBuilder("URI creation failed, host=");
        String var8 = f.f(var5);
        StringBuilder var9 = new StringBuilder("URI creation failed, host=").append(var8);
        StringBuilder var10 = new StringBuilder("URI creation failed, host=").append(", path=");
        String var11 = f.f(p1);
        StringBuilder var12 = new StringBuilder("URI creation failed, host=").append(var11);
        String var13 = new StringBuilder("URI creation failed, host=").toString();
        RuntimeException var14 = d.a(var13, var3);
        throw var14;
    }

    public static String g(String p0, String p1, String p2, String[] p3) {
        new StringBuilder();
        String var2 = n.f(p1, p2);
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append("?");
        String var5 = n.l(p0, p3);
        StringBuilder var6 = new StringBuilder().append(var5);
        String var7 = new StringBuilder().toString();
        return var7;
    }

    public static a$a h(m p0, String p1) {
        new StringBuilder();
        String var2 = p0.a();
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append(" ");
        StringBuilder var5 = new StringBuilder().append(p1);
        StringBuilder var6 = new StringBuilder().append("/7.0.0");
        String var7 = new StringBuilder().toString();
        new a$a("User-Agent", var7);
        return new a$a("User-Agent", var7);
    }

    private static List i(List p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        new ArrayList();
        return new ArrayList();
        new ArrayList(new ArrayList());
        return new ArrayList(new ArrayList());
    }

    public static Object j(m p0, String p1, String p2, String p3, String[] p4, List p5, n$c p6) {
        int var1 = p0.c();
        new n$a(p0, p1, p2, p3, p4, p5, p6);
        Object var3 = n.w(var1, new n$a(p0, p1, p2, p3, p4, p5, p6));
        return var3;
    }

    public static String k(String p0) {
        String var1 = URLEncoder.encode(p0, "UTF-8");
        return var1;
        RuntimeException var3 = d.a("UTF-8 should always be supported", var1);
        throw var3;
    }

    private static String l(String p0, String[] p1) {
        new StringBuilder();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 16]
        }
        StringBuilder var5 = new StringBuilder().append("locale=");
        String var6 = n.k(p0);
        StringBuilder var7 = new StringBuilder().append(var6);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 78]
        }
        if ("locale=" != null && "locale=" != 0) {
            // jump to target [offset 54]
        }
        if (0 >= r4) {
            // jump to target [offset 68]
        }
        if (p1[idx] == null || p1[idx] == 0) {
            // jump to target [offset 30]
        }
        if (p1[idx] == null || p1[idx] == 0) {
            // jump to target [offset 25]
        }
        StringBuilder var23 = new StringBuilder().append("");
        String var24 = n.k(p1[idx]);
        StringBuilder var25 = new StringBuilder().append(var24);
        StringBuilder var26 = new StringBuilder().append("=");
        String var27 = n.k(p1[idx]);
        StringBuilder var28 = new StringBuilder().append(var27);
        String var29 = u.j("params[", 0, "] is null");
        g.l(var29);
        return 0;
        new StringBuilder("'params.length' is ");
        String var33 = y5.l(new StringBuilder("'params.length' is "), "] is null", "; expecting a multiple of two");
        g.l(var33);
        return 0;
        String var36 = "; expecting a multiple of two".toString();
        return var36;
    }

    public static Object m(a$b p0, n$c p1) {
        Object var1 = p1.a(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        InputStream var5 = p0.b();
        c.a(var5);
        return var1;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        InputStream var11 = var5.b();
        c.a(var11);
        throw var1;
    }

    public static String n(a$b p0) {
        String var1 = n.p(p0, "Content-Type");
        return var1;
    }

    public static String o(a$b p0, String p1) {
        Map var1 = p0.c();
        Object var2 = var1.get(p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        boolean var6 = var2.isEmpty();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 10]
        }
        Object var10 = var2.get(0);
        return var10;
        String var12 = n.q(var10);
        String var13 = e.b("missing HTTP header \"", p1, "\"");
        new e(var12, var13);
        throw new e(var12, var13);
    }

    public static String p(a$b p0, String p1) {
        Map var1 = p0.c();
        Object var2 = var1.get(p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 17]
        }
        boolean var6 = var2.isEmpty();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        Object var10 = var2.get(0);
        return var10;
        return 0;
    }

    public static String q(a$b p0) {
        String var1 = n.p(p0, "X-Dropbox-Request-Id");
        return var1;
    }

    public static byte[] r(a$b p0) {
        InputStream var1 = p0.b();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        return new byte[0];
        InputStream var6 = new byte[0].b();
        byte[] var7 = c.g(var6, 4096);
        return var7;
        new t(var7);
        throw new t(var7);
    }

    private static String s(a$b p0, String p1) {
        byte[] var1 = n.r(p0);
        int var2 = p0.d();
        String var3 = n.t(p1, var2, var1);
        return var3;
    }

    public static String t(String p0, int p1, byte[] p2) {
        String var1 = f.i(p2);
        return var1;
        StringBuilder var3 = d.i("Got non-UTF8 response body: ", p1, ": ");
        String var4 = p2.getMessage();
        StringBuilder var5 = var3.append(var4);
        String var6 = var3.toString();
        new e(var1, var6);
        throw new e(var1, var6);
    }

    public static Object u(b p0, a$b p1) {
        InputStream var1 = p1.b();
        Object var2 = p0.h(var1);
        return var2;
        new t(var2);
        throw new t(var2);
        String var6 = n.q(new t(var2));
        String var7 = var2.getMessage();
        new StringBuilder("error in response JSON: ");
        StringBuilder var9 = new StringBuilder("error in response JSON: ").append(var7);
        String var10 = new StringBuilder("error in response JSON: ").toString();
        new e(var6, var10, var2);
        throw new e(var6, var10, var2);
    }

    public static List v(List p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        new ArrayList();
        return new ArrayList();
        new ArrayList();
        Iterator var7 = new ArrayList().iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 24]
        }
        Object var12 = var7.next();
        String var13 = var12.a();
        boolean var14 = "Authorization".equals(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset -22]
        }
        boolean var18 = new ArrayList().add(var12);
        boolean var19 = new ArrayList().removeAll(new ArrayList());
        return new ArrayList();
    }

    public static Object w(int p0, n$b p1) {
        Object var1 = p1.a();
        return var1;
        long var3 = r3.a();
        if (0 >= var1) {
            // jump to target [offset 30]
        }
        int var7 = n.a.nextInt(1000);
        if (var7 <= 0) {
            // jump to target [offset 13]
        }
        Thread.sleep(var3, r5);
        Thread var12 = Thread.currentThread();
        var12.interrupt();
        throw var7;
    }

    public static a$b x(m p0, String p1, String p2, String p3, String[] p4, List p5) {
        String var1 = p0.d();
        String var2 = n.l(var1, p4);
        byte[] var3 = f.g(var2);
        List var4 = n.i(p5);
        new a$a("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        boolean var6 = var4.add(new a$a("Content-Type", "application/x-www-form-urlencoded; charset=utf-8"));
        a$b var7 = n.y(p0, p1, p2, p3, var3, var4);
        return var7;
    }

    public static a$b y(m p0, String p1, String p2, String p3, byte[] p4, List p5) {
        String var1 = n.f(p2, p3);
        List var2 = n.i(p5);
        List var3 = n.d(var2, p0, p1);
        String var4 = Integer.toString(p5);
        new a$a("Content-Length", var4);
        boolean var6 = var3.add(new a$a("Content-Length", var4));
        a var7 = p0.b();
        a$c var8 = var7.a(var1, var3);
        var8.f(p4);
        a$b var10 = var8.b();
        var8.a();
        return var10;
        var8.a();
        throw var10;
        new t(var8);
        throw new t(var8);
    }

    public static String[] z(Map p0) {
        int var1 = p0.size();
        Set var2 = p0.entrySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 29]
        }
        Object var8 = var3.next();
        Object var9 = var8.getKey();
        array[idx] = var9;
        Object var11 = var8.getValue();
        array[idx] = var11;
        return new String[var1];
    }
}
