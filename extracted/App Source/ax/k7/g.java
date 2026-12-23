// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.content.Context;
import java.net.InetAddress;
import java.util.Map;

public class g {

    private final String a;
    private final InetAddress b;
    private final int c;
    private String d;
    private String e;
    private int f;
    private Map g;

    private g(String p0, InetAddress p1, int p2, Map p3) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().g = p3;
        new Object().l();
        return;
    }

    public static String a(Context p0, int p1) {
        Object var1 = p0.getSystemService("uimode");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        int var5 = var1.getCurrentModeType();
        if (var5 != 4) {
            // jump to target [offset 5]
        }
        Resources var9 = "tv".getResources();
        boolean var10 = var9.getBoolean(2131034128);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 5]
        }
        new StringBuilder("ph");
        StringBuilder var15 = new StringBuilder("ph").append("-");
        StringBuilder var16 = new StringBuilder("ph").append(p1);
        StringBuilder var17 = new StringBuilder("ph").append("-");
        StringBuilder var18 = new StringBuilder("ph").append(Build.MODEL);
        String var19 = new StringBuilder("ph").toString();
        return var19;
    }

    public static g b(String p0, InetAddress p1, int p2, Map p3) {
        new g(p0, p1, p2, p3);
        return new g(p0, p1, p2, p3);
        return 0;
    }

    public static String c(Context p0) {
        return Build.MODEL;
    }

    private void l() {
        boolean var1 = this.a.startsWith("ta");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        this.f = 2;
        boolean var6 = this.a.startsWith("tv");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        this.f = 4;
        boolean var11 = this.a.startsWith("la");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        this.f = 3;
        this.f = 1;
        int var17 = this.a.length();
        if (var17 < 5) {
            // jump to target [offset 41]
        }
        String var21 = this.a.substring(3);
        int var22 = var21.indexOf(45);
        if (var22 < 0) {
            // jump to target [offset 23]
        }
        int var26 = var21.length();
        if (var22 == var26) {
            // jump to target [offset 17]
        }
        String var30 = var21.substring(0, var22);
        this.e = var30;
        String var32 = var21.substring(var22);
        this.d = var32;
        return;
        a0.o(this.a, "invalid service name : ");
        return;
        String var37 = e.a("invalid service name : ", var30);
        g.l(var37);
        return;
    }

    public boolean d(Object p0, Object p1) {
        if (p0 == p1) {
            // jump to target [offset 13]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        boolean var7 = p0.equals(p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public String e() {
        return this.d;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 42]
        }
        Class var8 = this.getClass();
        Class var9 = p0.getClass();
        if (var8 == var9) {
            // jump to target [offset 3]
        }
        if (this.c != p0.c) {
            // jump to target [offset 23]
        }
        boolean var16 = this.d(this.a, p0.a);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 13]
        }
        boolean var20 = this.d(this.b, p0.b);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int f() {
        return this.f;
    }

    public InetAddress g() {
        return this.b;
    }

    public String h() {
        return this.e;
    }

    public int hashCode() {
        Integer var1 = Integer.valueOf(this.c);
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = var1;
        int var5 = Arrays.hashCode(new Object[3]);
        return var5;
    }

    public int i() {
        return this.c;
    }

    public String j() {
        return this.a;
    }

    public boolean k(String p0) {
        boolean var1 = this.d(this.a, p0);
        return var1;
    }

    public boolean m() {
        if (this.g == null || this.g == 0) {
            // jump to target [offset 29]
        }
        Object var4 = this.g.get("PROTOCOL");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 19]
        }
        new String(var4, StandardCharsets.UTF_8);
        boolean var9 = "FTPS".equals(new String(var4, StandardCharsets.UTF_8));
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
