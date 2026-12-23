// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import ax.an.a;
import ax.l6.i;
import ax.u6.k;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import com.alphainventor.filemanager.service.b;
import java.util.Map;
import java.util.logging.Logger;

public class b extends a {

    private static final Logger n;
    private final boolean l;
    private b m;

    static {
        Logger var1 = j.a(b.class);
        b.n = var1;
        return;
    }

    public b(b p0, int p1) {
        new a("127.0.0.1", p1);
        new a("127.0.0.1", p1).l = 1;
        new b$a(new a("127.0.0.1", p1));
        new a("127.0.0.1", p1).u(new b$a(new a("127.0.0.1", p1)));
        new a("127.0.0.1", p1).m = p0;
        return;
    }

    public static b A(b p0) {
        return p0.m;
    }

    private static String B(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.indexOf("/");
        if (var5 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var10 = p0.substring(0, var5);
        int var11 = p0.indexOf("/", var5);
        if (var11 >= 0) {
            // jump to target [offset 7]
        }
        String var15 = p0.substring(var5);
        String var16 = var15.substring(var5, var11);
        String var17 = var15.substring(var11);
        int var18 = Integer.parseInt(var16);
        new Uri$Builder();
        Uri$Builder var20 = new Uri$Builder().scheme(var10);
        Uri$Builder var21 = new Uri$Builder().authority(var16);
        Uri$Builder var22 = new Uri$Builder().path(var17);
        Uri var23 = new Uri$Builder().build();
        String var24 = var23.toString();
        return var24;
        return new Uri$Builder();
    }

    public static k C(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var5 = TextUtils.isEmpty(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 37]
        }
        int var9 = p0.length();
        if (var9 <= 0) {
            // jump to target [offset 31]
        }
        boolean var13 = p0.startsWith("/");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 23]
        }
        String var17 = p0.substring(1);
        String var18 = b.B(var17);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Uri var23 = Uri.parse(var18);
        k var24 = k.a(var23);
        return var24;
        b var26 = c.h();
        b var27 = var26.f();
        b var28 = var27.d("INVALID URI 2");
        b var29 = var28.g(var24);
        var29.h();
        return 0;
        b var32 = c.h();
        b var33 = var32.f();
        b var34 = var33.d("INVALID URI 3");
        b var35 = var34.g(var24);
        var35.h();
        return 0;
    }

    private static String E(i p0, int p1, String p2) {
        new StringBuilder("/");
        String var2 = p0.A();
        StringBuilder var3 = new StringBuilder("/").append(var2);
        StringBuilder var4 = new StringBuilder("/").append("/");
        StringBuilder var5 = new StringBuilder("/").append(p1);
        StringBuilder var6 = new StringBuilder("/").append(p2);
        String var7 = new StringBuilder("/").toString();
        return var7;
    }

    public static String F(k p0) {
        i var1 = p0.c();
        int var2 = p0.d();
        String var3 = p0.f();
        String var4 = b.E(var1, var2, var3);
        return var4;
    }

    public static String G(j p0) {
        i var1 = p0.G();
        int var2 = p0.C();
        String var3 = p0.v();
        String var4 = b.E(var1, var2, var3);
        return var4;
    }

    private k J(i p0, int p1) {
        k var1 = this.m.k(p0, p1);
        return var1;
    }

    private a$n K(Map p0, a$l p1, String p2) {
        String var1 = p2.trim();
        int var2 = var1.indexOf(63);
        if (var2 < 0) {
            // jump to target [offset 11]
        }
        int var6 = var1.indexOf(63);
        String var7 = var1.substring(0, var6);
        k var8 = b.C(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 7]
        }
        a$n var12 = this.I();
        return var12;
        i var14 = var8.c();
        int var15 = var8.d();
        k var16 = this.J(var14, var15);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 9]
        }
        a$n var20 = this.H("Internal Error : Invalid Location");
        return var20;
        String var22 = var8.toString();
        boolean var23 = this.m.n(var22);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 9]
        }
        a$n var27 = this.D("");
        return var27;
        String var29 = var8.f();
        boolean var30 = TextUtils.isEmpty(var29);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 26]
        }
        b var34 = a.d("HTTP SERVER EMPTY PATH");
        String var35 = "uri:".concat(var7);
        b var36 = var34.g(var35);
        var36.h();
        a$n var38 = this.I();
        return var38;
        boolean var40 = h1.C(var35);
        if (var40 != null && var40 != 0) {
            // jump to target [offset 6]
        }
        String var44 = h1.V(var35);
        boolean var45 = var16.a();
        if (var45 != null && var45 != 0) {
            // jump to target [offset 65]
        }
        String var49 = h1.f(var44);
        boolean var50 = var16.i(0L, r1);
        if (var50 != null && var50 != 0) {
            // jump to target [offset 53]
        }
        b var54 = l.d("HTTP SERVER NOT CONNECTED");
        new StringBuilder("loc:");
        i var56 = var16.S();
        String var57 = var56.A();
        StringBuilder var58 = new StringBuilder("loc:").append(var57);
        StringBuilder var59 = new StringBuilder("loc:").append(",ext:");
        StringBuilder var60 = new StringBuilder("loc:").append(var49);
        StringBuilder var61 = new StringBuilder("loc:").append(",connected:");
        StringBuilder var62 = new StringBuilder("loc:").append(var50);
        String var63 = new StringBuilder("loc:").toString();
        b var64 = var54.g(var63);
        var64.h();
        j var66 = var16.A(var44);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 40]
        }
        boolean var70 = var66.h();
        if (var70 != null && var70 != 0) {
            // jump to target [offset 3]
        }
        boolean var74 = var66.isDirectory();
        if (var74 == null || var74 == 0) {
            // jump to target [offset 9]
        }
        a$n var78 = this.D("No directory listing.");
        return var78;
        String var80 = var66.m();
        a$n var81 = this.L(var16, var7, var78, var66, var80);
        if (var81 == null || var81 == 0) {
            // jump to target [offset 3]
        }
        return var81;
        a$n var86 = this.I();
        return var86;
        a$n var88 = this.I();
        return var88;
        new StringBuilder("Internal Error : ");
        String var91 = var50.getMessage();
        StringBuilder var92 = new StringBuilder("Internal Error : ").append(var91);
        String var93 = new StringBuilder("Internal Error : ").toString();
        a$n var94 = this.H(var93);
        return var94;
    }

    public static a$n q(a$n$c p0, String p1, String p2) {
        a$n var1 = a.q(p0, p1, p2);
        var1.b("Accept-Ranges", "bytes");
        return var1;
    }

    public a$n D(String p0) {
        new StringBuilder("FORBIDDEN: ");
        StringBuilder var2 = new StringBuilder("FORBIDDEN: ").append(p0);
        String var3 = new StringBuilder("FORBIDDEN: ").toString();
        a$n var4 = a.q(a$n$d.z0, "text/plain", var3);
        return var4;
    }

    public a$n H(String p0) {
        new StringBuilder("INTERNAL ERROR: ");
        StringBuilder var2 = new StringBuilder("INTERNAL ERROR: ").append(p0);
        String var3 = new StringBuilder("INTERNAL ERROR: ").toString();
        a$n var4 = a.q(a$n$d.N0, "text/plain", var3);
        return var4;
    }

    public a$n I() {
        a$n var1 = a.q(a$n$d.A0, "text/plain", "Error 404, file not found.");
        return var1;
    }

    public a$n L(k p0, String p1, Map p2, j p3, String p4) {
        boolean var1 = p3.T();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        p0.r(p3);
        long var6 = p3.i();
        new StringBuilder();
        String var8 = p3.v();
        StringBuilder var9 = new StringBuilder().append(var8);
        long var10 = p3.j();
        StringBuilder var11 = new StringBuilder().append(var10, r11);
        StringBuilder var12 = new StringBuilder().append("");
        StringBuilder var13 = new StringBuilder().append(var6, r8);
        String var14 = new StringBuilder().toString();
        int var15 = var14.hashCode();
        String var16 = Integer.toHexString(var15);
        Object var17 = p2.get("range");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 54]
        }
        boolean var21 = var17.startsWith("bytes=");
        if (var21 == null || var21 == 0) {
            // jump to target [offset 46]
        }
        String var25 = var17.substring(6);
        int var26 = var25.indexOf(45);
        if (var26 <= 0) {
            // jump to target [offset 24]
        }
        String var30 = var25.substring(0, var26);
        long var31 = Long.parseLong(var30);
        String var32 = var25.substring(var26);
        long var33 = Long.parseLong(var32);
        Object var34 = p2.get("if-range");
        if (var34 == null || var34 == 0) {
            // jump to target [offset 11]
        }
        boolean var38 = var16.equals(var34);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 3]
        }
        Object var42 = p2.get("if-none-match");
        if (var42 == null || var42 == 0) {
            // jump to target [offset 18]
        }
        boolean var46 = "*".equals(var42);
        if (var46 != null && var46 != 0) {
            // jump to target [offset 8]
        }
        boolean var50 = var42.equals(var16);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 4]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 125]
        }
        if (var25 == null || var25 == 0) {
            // jump to target [offset 123]
        }
        if (r16 < 0) {
            // jump to target [offset 119]
        }
        if (r16 >= 0) {
            // jump to target [offset 115]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 13]
        }
        a$n var69 = b.q(a$n$d.v0, p4, "");
        var69.b("ETag", var16);
        if ("bytes */" >= 0) {
            // jump to target [offset 9]
        }
        if ("bytes */" >= 0) {
            // jump to target [offset 5]
        }
        InputStream var77 = var69.H(p3, 0L, r13);
        a$n var78 = a.p(a$n$d.q0, p4, var77, 1, r8);
        var78.b("Accept-Ranges", "bytes");
        new StringBuilder("");
        StringBuilder var81 = new StringBuilder("").append(1, r8);
        String var82 = new StringBuilder("").toString();
        var78.b("Content-Length", var82);
        new StringBuilder("bytes ");
        StringBuilder var85 = new StringBuilder("bytes ").append(0L, r13);
        StringBuilder var86 = new StringBuilder("bytes ").append("-");
        StringBuilder var87 = new StringBuilder("bytes ").append(var33, "");
        StringBuilder var88 = new StringBuilder("bytes ").append("/");
        StringBuilder var89 = new StringBuilder("bytes ").append(1, 1);
        String var90 = new StringBuilder("bytes ").toString();
        var78.b("Content-Range", var90);
        var78.b("ETag", var16);
        if (1 == null || 1 == 0) {
            // jump to target [offset 42]
        }
        if (var33 == null || var33 == 0) {
            // jump to target [offset 40]
        }
        if (r8 < 0) {
            // jump to target [offset 36]
        }
        a$n var102 = b.q(a$n$d.K0, "text/plain", "");
        new StringBuilder("bytes */");
        StringBuilder var104 = new StringBuilder("bytes */").append(1, 1);
        String var105 = new StringBuilder("bytes */").toString();
        var102.b("Content-Range", var105);
        var102.b("ETag", var16);
        b.n.fine("HTTP response : Range not satisfiable");
        if (var33 != null && var33 != 0) {
            // jump to target [offset 19]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 17]
        }
        a$n var115 = b.q(a$n$d.v0, "/", "");
        var115.b("ETag", var16);
        b.n.fine("HTTP response : Not modified");
        if (1 != null && 1 != 0) {
            // jump to target [offset 19]
        }
        // ... (36 additional opcodes)
    }

    public a$n s(a$l p0) {
        Map var1 = p0.a();
        Map var2 = p0.c();
        String var3 = p0.getUri();
        Map var4 = DesugarCollections.unmodifiableMap(var1);
        a$n var5 = this.K(var4, p0, var3);
        return var5;
    }
}
