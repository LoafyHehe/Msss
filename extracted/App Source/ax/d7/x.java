// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.support.v4.media.MediaDescriptionCompat;
import ax.u6.k;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import java.io.File;

public final class x {

    public final boolean a;
    public final String b;
    public final long c;
    public final String d;
    public final long e;
    public final k f;
    public final String g;

    public x(k p0, String p1, long p2, String p3, String p4, long p5, boolean p6) {
        new Object();
        new Object().b = p1;
        new Object().c = p2;
        Object var4 = Objects.requireNonNull(p0);
        new Object().f = p0;
        new Object().g = p3;
        new Object().d = p4;
        new Object().e = p5;
        new Object().a = p6;
        return;
    }

    public static x a(File p0, x$a p1, String p2, String p3, long p4, String p5, long p6) {
        if (r4 < 0) {
            // jump to target [offset 4]
        }
        k var4 = x.g(p2, p0);
        k var5 = w.a(p1.X, p1.Y, var4, p5);
        if (1 == null || 1 == 0) {
            // jump to target [offset 10]
        }
        String var9 = e0.f0(var5, p6, r13);
        new x(var5, p3, p4, r9, 0, p5, p6, r13, 0);
        return new x(var5, p3, p4, r9, 0, p5, p6, r13, 0);
        return 0;
    }

    public static x b(MediaDescriptionCompat p0) {
        String var1 = p0.f();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 91]
        }
        boolean var5 = var1.isEmpty();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        Uri var9 = Uri.parse(var1);
        String var10 = var9.getScheme();
        boolean var11 = "file".equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 33]
        }
        String var15 = var9.getPath();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 26]
        }
        boolean var19 = var15.startsWith("/");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        k var23 = z.g(var15);
        o0 var24 = var23.T();
        new k(var24, var15);
        return 0;
        k var27 = k.a(var15);
        k var28 = k.l(var27);
        CharSequence var29 = p0.j();
        if (var29 != null && var29 != 0) {
            // jump to target [offset 4]
        }
        String var33 = var29.toString();
        new x(new k(var24, var15), var1, -1L, r8, 0, 0, -1L, r12, 0);
        return new x(new k(var24, var15), var1, -1L, r8, 0, 0, -1L, r12, 0);
        return 0;
    }

    public static x c(j p0, j0$b p1) {
        String var1 = p0.H();
        Uri var2 = Uri.parse(var1);
        k var3 = k.a(var2);
        k var4 = k.l(var3);
        i var5 = var4.c();
        boolean var6 = i.b0(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        o0 var10 = e0.r(p0);
        String var11 = 0.a(var10);
        String var12 = p0.s();
        new x(var4, var12, -1L, r5, 0, 0, -1L, r9, 0);
        return new x(var4, var12, -1L, r5, 0, 0, -1L, r9, 0);
    }

    public static String d(k p0, j p1, boolean p2) {
        String var1 = p0.F(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        if ((p1 instanceof t) == null || (p1 instanceof t) == 0) {
            // jump to target [offset 6]
        }
        String var8 = e0.b0(p1);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 16]
        }
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        Context var15 = p0.t();
        new d(var15, p0);
        new d(var15, p0).C(var8);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 23]
        }
        Uri var21 = Uri.parse(var8);
        Uri$Builder var22 = var21.buildUpon();
        Uri$Builder var23 = var22.clearQuery();
        Uri var24 = var23.build();
        String var25 = var24.toString();
        return var25;
        return var8;
    }

    public static boolean f(String p0) {
        int var1 = p0.indexOf("://");
        if (var1 > 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= var1) {
            // jump to target [offset 50]
        }
        char var9 = p0.charAt(0);
        if (var9 < 97) {
            // jump to target [offset 6]
        }
        if (var9 <= 122) {
            // jump to target [offset 34]
        }
        if (var9 < 65) {
            // jump to target [offset 7]
        }
        if (var9 > 90) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 26]
        }
        if (var9 < 48) {
            // jump to target [offset 6]
        }
        if (var9 <= 57) {
            // jump to target [offset 15]
        }
        if (var9 == 43) {
            // jump to target [offset 11]
        }
        if (var9 == 45) {
            // jump to target [offset 7]
        }
        if (var9 == 46) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static k g(String p0, File p1) {
        boolean var1 = p0.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 140]
        }
        boolean var5 = p0.startsWith("file:");
        if (var5 != null && var5 != 0) {
            // jump to target [offset 62]
        }
        boolean var9 = x.f(p0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        Uri var13 = Uri.parse(p0);
        String var14 = var13.getQuery();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 39]
        }
        String var18 = var13.getFragment();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 33]
        }
        boolean var22 = k.h(var13);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 27]
        }
        String var26 = var13.getPath();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 21]
        }
        String var30 = var13.getPath();
        boolean var31 = var30.startsWith("/");
        if (var31 == null || var31 == 0) {
            // jump to target [offset 11]
        }
        k var35 = k.a(var13);
        k var36 = k.l(var35);
        return var36;
        e.g("Unsupported playlist address");
        return 0;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        Uri var43 = Uri.parse("Unsupported playlist address");
        String var44 = var43.getPath();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 52]
        }
        boolean var48 = var44.isEmpty();
        if (var48 != null && var48 != 0) {
            // jump to target [offset 46]
        }
        boolean var52 = var44.startsWith("/");
        if (var52 == null || var52 == 0) {
            // jump to target [offset 8]
        }
        new File(var44);
        new File(new File(var44), var44);
        URI var58 = new File(new File(var44), var44).toURI();
        URI var59 = var58.normalize();
        String var60 = var59.getPath();
        k var61 = z.g(var60);
        o0 var62 = var61.T();
        new k(var62, var60);
        return new k(var62, var60);
        e.g("Invalid playlist file URI");
        return 0;
        e.g("Empty playlist address");
        return 0;
    }

    public boolean e() {
        i var1 = this.f.c();
        boolean var2 = i.b0(var1);
        return var2;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof x) != null && (p0 instanceof x) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ((p0 instanceof x) != null && (p0 instanceof x) != 0) {
            // jump to target [offset 57]
        }
        if ((p0 instanceof x) != null && (p0 instanceof x) != 0) {
            // jump to target [offset 49]
        }
        if (this.a != p0.a) {
            // jump to target [offset 43]
        }
        boolean var18 = Objects.equals(this.b, p0.b);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 33]
        }
        boolean var22 = Objects.equals(this.d, p0.d);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 23]
        }
        boolean var26 = Objects.equals(this.f, p0.f);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 13]
        }
        boolean var30 = Objects.equals(this.g, p0.g);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public x h(String p0, long p1, String p2, long p3, boolean p4) {
        new x(this.f, p0, p1, r4, p2, this.d, p3, r8, p4);
        return new x(this.f, p0, p1, r4, p2, this.d, p3, r8, p4);
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.c, r2);
        Long var2 = Long.valueOf(this.e, r4);
        Boolean var3 = Boolean.valueOf(this.a);
        array[idx] = this.b;
        array[idx] = var1;
        array[idx] = this.d;
        array[idx] = var2;
        array[idx] = this.f;
        array[idx] = this.g;
        array[idx] = var3;
        int var11 = Objects.hash(new Object[7]);
        return var11;
    }
}
