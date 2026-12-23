// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.Picture;
import android.graphics.RectF;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class g {

    private static boolean g = true;
    private g$f0 a;
    private String b;
    private String c;
    private float d;
    private b$r e;
    private Map f;

    public g() {
        new Object();
        new Object().a = 0;
        new Object().b = "";
        new Object().c = "";
        new Object().d = 1119879168;
        new b$r();
        new Object().e = new b$r();
        new HashMap();
        new Object().f = new HashMap();
        return;
    }

    private String c(String p0) {
        boolean var1 = p0.startsWith("\"");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        boolean var5 = p0.endsWith("\"");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 18]
        }
        int var9 = p0.length();
        String var10 = p0.substring(1, var9);
        String var11 = var10.replace("\\\"", "\"");
        boolean var12 = var11.startsWith("'");
        if (var12 == null || var12 == 0) {
            // jump to target [offset 23]
        }
        boolean var16 = var11.endsWith("'");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 17]
        }
        int var20 = var11.length();
        String var21 = var11.substring(1, var20);
        String var22 = var21.replace("\\'", "'");
        String var23 = var22.replace("\\\n", "");
        String var24 = var23.replace("\\A", "\n");
        return var24;
    }

    private g$b e(float p0) {
        if (this.a.s == null || this.a.s == 0) {
            // jump to target [offset 78]
        }
        boolean var4 = this.a.s.h();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 72]
        }
        if (this.a.s.X == g$d1.r0) {
            // jump to target [offset 66]
        }
        if (this.a.s.X == g$d1.X) {
            // jump to target [offset 62]
        }
        if (this.a.s.X != g$d1.Y) {
            // jump to target [offset 3]
        }
        float var17 = this.a.s.b(p0);
        if (this.a.t == null || this.a.t == 0) {
            // jump to target [offset 28]
        }
        boolean var21 = this.a.t.h();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 16]
        }
        if (this.a.t.X == g$d1.r0) {
            // jump to target [offset 12]
        }
        if (this.a.t.X == g$d1.X) {
            // jump to target [offset 10]
        }
        if (this.a.t.X != g$d1.Y) {
            // jump to target [offset 3]
        }
        float var34 = this.a.t.b(p0);
        new g$b(-1082130432, -1082130432, -1082130432, -1082130432);
        return new g$b(-1082130432, -1082130432, -1082130432, -1082130432);
        if (this.a.p == null || this.a.p == 0) {
            // jump to target [offset 11]
        }
        new g$b(0, 0, var17, var17);
        return new g$b(0, 0, var17, var17);
        new g$b(0, 0, 0, 0);
        return new g$b(0, 0, 0, 0);
    }

    private g$l0 i(g$j0 p0, String p1) {
        boolean var1 = p1.equals(p0.c);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return p0;
        List var6 = p0.b();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 38]
        }
        Object var12 = var7.next();
        if ((var12 instanceof g$l0) != null && (var12 instanceof g$l0) != 0) {
            // jump to target [offset 3]
        }
        boolean var16 = p1.equals(var12.c);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return var12;
        if ((var12 instanceof g$j0) == null || (var12 instanceof g$j0) == 0) {
            // jump to target [offset -31]
        }
        g$l0 var24 = this.i(var12, p1);
        if (var24 == null || var24 == 0) {
            // jump to target [offset -39]
        }
        return var24;
        return 0;
    }

    public static i k() {
        return 0;
    }

    public static g l(InputStream p0) {
        new k();
        g var2 = new k().z(p0, g.g);
        return var2;
    }

    public void a(b$r p0) {
        this.e.b(p0);
        return;
    }

    public void b() {
        this.e.e(b$u.X);
        return;
    }

    public List d() {
        List var1 = this.e.c();
        return var1;
    }

    public float f() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        g$b var4 = this.e(this.d);
        return var4.d;
        g.l("SVG document is empty");
        return 0;
    }

    public RectF g() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 13]
        }
        if (this.a.p != null && this.a.p != 0) {
            // jump to target [offset 4]
        }
        return 0;
        RectF var8 = 0.d();
        return var8;
        g.l("SVG document is empty");
        return 0;
    }

    public float h() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        g$b var4 = this.e(this.d);
        return var4.c;
        g.l("SVG document is empty");
        return 0;
    }

    public g$l0 j(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 51]
        }
        int var4 = p0.length();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        boolean var8 = p0.equals(this.a.c);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        return this.a;
        boolean var13 = this.f.containsKey(this.a);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        Object var17 = this.f.get(this.a);
        return var17;
        g$l0 var19 = this.i(this.a, var17);
        Object var20 = this.f.put(var17, var19);
        return var19;
        return 0;
    }

    public g$f0 m() {
        return this.a;
    }

    public boolean n() {
        boolean var1 = this.e.d();
        return var1;
    }

    public Picture o() {
        Picture var1 = this.q(0);
        return var1;
    }

    public Picture p(int p0, int p1, f p2) {
        new Picture();
        Canvas var2 = new Picture().beginRecording(p0, p1);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 6]
        }
        if (p2.f != null && p2.f != 0) {
            // jump to target [offset 22]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 8]
        }
        new f();
        new f(new f());
        f var14 = new f(new f()).g(0, 0, p0, p1);
        new h(var2, this.d);
        new h(var2, this.d).G0(this, new f(new f()));
        new Picture().endRecording();
        return new Picture();
    }

    public Picture q(f p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = p0.e();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 37]
        }
        boolean var11 = p0.f();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 31]
        }
        float var15 = p0.f.b();
        float var16 = p0.f.c();
        double var17 = Math.ceil(r2, r3);
        double var18 = Math.ceil(var16, var17);
        Picture var19 = this.p(var15, var18, p0);
        return var19;
        if (this.a.s == null || this.a.s == 0) {
            // jump to target [offset 49]
        }
        if (this.a.s.X == g$d1.r0) {
            // jump to target [offset 43]
        }
        if (this.a.t == null || this.a.t == 0) {
            // jump to target [offset 39]
        }
        if (this.a.t.X == g$d1.r0) {
            // jump to target [offset 35]
        }
        float var33 = this.a.s.b(this.d);
        float var34 = this.a.t.b(this.d);
        double var35 = Math.ceil(this.d, this.a.t.X);
        double var36 = Math.ceil(var34, var35);
        Picture var37 = this.p(var33, var36, var19);
        return var37;
        if (var35 == null || var35 == 0) {
            // jump to target [offset 34]
        }
        if (var33 == null || var33 == 0) {
            // jump to target [offset 32]
        }
        float var45 = var35.b(this.d);
        double var46 = Math.ceil(var33.c, var45);
        double var47 = Math.ceil(var45, var33.d);
        Picture var48 = this.p(var46, var47, var37);
        return var48;
        if (var47.t == null || var47.t == 0) {
            // jump to target [offset 34]
        }
        if (var46 == null || var46 == 0) {
            // jump to target [offset 32]
        }
        float var56 = var47.t.b(this.d);
        double var57 = Math.ceil(var46.c, this.a.t.X);
        double var58 = Math.ceil(var56, var57);
        Picture var59 = this.p(var46.d, var58, var48);
        return var59;
        Picture var61 = this.p(512, 512, var59);
        return var61;
    }

    public g$n0 r(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var5 = this.c(p0);
        int var6 = var5.length();
        if (var6 <= 1) {
            // jump to target [offset 19]
        }
        boolean var10 = var5.startsWith("#");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        String var14 = var5.substring(1);
        g$l0 var15 = this.j(var14);
        return var15;
        return 0;
    }

    public void s(String p0) {
        this.c = p0;
        return;
    }

    public void t(g$f0 p0) {
        this.a = p0;
        return;
    }

    public void u(String p0) {
        this.b = p0;
        return;
    }
}
