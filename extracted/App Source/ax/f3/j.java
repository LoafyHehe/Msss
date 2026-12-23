// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import android.content.Context;
import android.graphics.Point;
import android.util.Pair;
import androidx.media3.exoplayer.z1;
import ax.c3.n1;
import ax.j2.c;
import ax.j2.i0;
import ax.j2.k0;
import ax.j2.m0;
import ax.j2.s;
import ax.nf.n0;
import ax.s2.t;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class j extends s implements a2$a {

    private static final n0 l;
    private final Object d;
    public final Context e;
    private final p$b f;
    private j$e g;
    private Thread h;
    private j$h i;
    private c j;
    private Boolean k;

    static {
        new i(1);
        n0 var2 = n0.b(new i(1));
        j.l = var2;
        return;
    }

    public j(Context p0) {
        new a$b();
        new j(p0, new a$b());
        return;
    }

    public j(Context p0, p$b p1) {
        new j(p0, j$e.G0, p1);
        return;
    }

    public j(Context p0, m0 p1, p$b p2) {
        new j(p1, p2, p0);
        return;
    }

    @Deprecated
    public j(m0 p0, p$b p1) {
        new j(p0, p1, 0);
        return;
    }

    private j(m0 p0, p$b p1, Context p2) {
        new s();
        new Object();
        new s().d = new Object();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 7]
        }
        Context var7 = p2.getApplicationContext();
        new s().e = 0;
        new s().f = p1;
        if ((p0 instanceof j$e) == null || (p0 instanceof j$e) == 0) {
            // jump to target [offset 7]
        }
        new s().g = p0;
        j$e$a var14 = j$e.G0.P();
        j$e$a var15 = var14.r0(p0);
        j$e var16 = var15.m0();
        new s().g = var16;
        new s().j = c.h;
        if (var16.z0 == null || var16.z0 == 0) {
            // jump to target [offset 11]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 9]
        }
        s.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context ar");
        return;
    }

    public static int A(String p0) {
        int var1 = j.N(p0);
        return var1;
    }

    public static n0 B() {
        return j.l;
    }

    public static boolean C(s p0) {
        boolean var1 = j.Q(p0);
        return var1;
    }

    public static boolean D(j$e p0, int p1, s p2) {
        boolean var1 = j.c0(p0, p1, p2);
        return var1;
    }

    public static void E(j p0) {
        p0.Z();
        return;
    }

    private static void F(s$a p0, j$e p1, p$a[] p2) {
        int var1 = p0.d();
        if (0 >= var1) {
            // jump to target [offset 46]
        }
        n1 var5 = p0.g(0);
        boolean var6 = p1.V(0, var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        j$g var10 = p1.U(0, var5);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 23]
        }
        if (var10.b == null || var10.b == 0) {
            // jump to target [offset 18]
        }
        k0 var17 = var5.c(var10.a);
        new p$a(var17, var10.b, var10.d);
        array[idx] = 0;
        return;
    }

    private static void G(s$a p0, m0 p1, p$a[] p2) {
        int var1 = p0.d();
        new HashMap();
        if (0 >= var1) {
            // jump to target [offset 12]
        }
        n1 var6 = p0.g(0);
        j.H(var6, p1, new HashMap());
        n1 var8 = p0.j();
        j.H(var8, p1, new HashMap());
        if (0 >= var1) {
            // jump to target [offset 60]
        }
        int var13 = p0.f(0);
        Integer var14 = Integer.valueOf(var13);
        Object var15 = new HashMap().get(var14);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        boolean var19 = var15.b.isEmpty();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 29]
        }
        n1 var23 = p0.g(0);
        int var24 = var23.e(var15.a);
        if (var24 == -1) {
            // jump to target [offset 16]
        }
        int[] var28 = f.o(var15.b);
        new p$a(var15.a, var28);
        array[idx] = 0;
        return;
    }

    private static void H(n1 p0, m0 p1, Map p2) {
        if (0 >= p0.a) {
            // jump to target [offset 63]
        }
        k0 var4 = p0.c(0);
        Object var5 = p1.D.get(var4);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        int var9 = var5.b();
        Integer var10 = Integer.valueOf(var9);
        Object var11 = p2.get(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 18]
        }
        boolean var15 = var11.b.isEmpty();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 21]
        }
        boolean var19 = var5.b.isEmpty();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 13]
        }
        int var23 = var5.b();
        Integer var24 = Integer.valueOf(var23);
        Object var25 = p2.put(var24, var5);
        return;
    }

    public static int I(s p0, String p1, boolean p2) {
        boolean var1 = TextUtils.isEmpty(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        boolean var5 = p1.equals(p0.d);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 4;
        String var10 = j.b0(p1);
        String var11 = j.b0(4.d);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 43]
        }
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        boolean var18 = var11.startsWith(var10);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 32]
        }
        boolean var22 = var10.startsWith(var11);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        String[] var26 = l0.A1(var11, "-");
        String[] var27 = l0.A1(var10, "-");
        boolean var28 = var26[idx].equals(var27[idx]);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 4]
        }
        return 2;
        return 0;
        return 3;
        if ("-" == null || "-" == 0) {
            // jump to target [offset 6]
        }
        if (3 != null && 3 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static int J(k0 p0, int p1, int p2, boolean p3) {
        if (p1 == 2147483647) {
            // jump to target [offset 57]
        }
        if (p2 != 2147483647) {
            // jump to target [offset 3]
        }
        if (0 >= p0.a) {
            // jump to target [offset 49]
        }
        s var10 = p0.b(0);
        if (var10.v <= 0) {
            // jump to target [offset 38]
        }
        if (var10.w <= 0) {
            // jump to target [offset 34]
        }
        Point var17 = u.d(p3, p1, p2, var10.v, var10.w);
        if (var10.v < var17.x) {
            // jump to target [offset 13]
        }
        if (var10.w < var17.y) {
            // jump to target [offset 5]
        }
        if (r5 >= 2147483647) {
            // jump to target [offset 3]
        }
        return r5;
    }

    private static String L(Context p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Object var5 = p0.getSystemService("captioning");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 21]
        }
        boolean var9 = var5.isEnabled();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        Locale var13 = var5.getLocale();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var18 = l0.f0(var13);
        return var18;
        return 0;
    }

    private static int M(int p0, int p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        if (p0 != p1) {
            // jump to target [offset 6]
        }
        return 2147483647;
        int var8 = Integer.bitCount(2147483647);
        return var8;
    }

    private static int N(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.hashCode();
        boolean var6 = p0.equals("video/x-vnd.on2.vp9");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        boolean var10 = var6.equals("video/avc");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        boolean var14 = var10.equals("video/hevc");
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        boolean var18 = var14.equals("video/av01");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        boolean var22 = var18.equals("video/dolby-vision");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 2;
        return 1;
        return 3;
        return 4;
        return 5;
    }

    private boolean O(s p0, j$e p1) {
        if (p1.z0 == null || p1.z0 == 0) {
            // jump to target [offset 85]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 8]
        }
        boolean var7 = this.k.booleanValue();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 75]
        }
        if (p0.G == -1) {
            // jump to target [offset 70]
        }
        if (p0.G <= 2) {
            // jump to target [offset 67]
        }
        boolean var17 = j.P(p0);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 16]
        }
        if (Build$VERSION.SDK_INT < 32) {
            // jump to target [offset 55]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 51]
        }
        boolean var27 = this.i.d();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 45]
        }
        if (Build$VERSION.SDK_INT < 32) {
            // jump to target [offset 39]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 35]
        }
        boolean var37 = this.i.d();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 29]
        }
        boolean var41 = this.i.b();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 21]
        }
        boolean var45 = this.i.c();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 13]
        }
        boolean var49 = this.i.a(this.j, p0);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static boolean P(s p0) {
        if (p0.o != null && p0.o != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var5 = p0.o.getClass();
        int var6 = p0.o.hashCode();
        boolean var7 = p0.o.equals("audio/eac3");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("audio/ac4");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = var11.equals("audio/ac3");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        boolean var19 = var15.equals("audio/eac3-joc");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static boolean Q(s p0) {
        if (p0.o != null && p0.o != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var5 = p0.o.getClass();
        int var6 = p0.o.hashCode();
        boolean var7 = p0.o.equals("audio/iamf");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("audio/ac4");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = var11.equals("audio/eac3-joc");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean R(j$e p0, s p1) {
        boolean var1 = this.O(p1, p0);
        return var1;
    }

    private List S(j$e p0, boolean p1, int[] p2, int p3, k0 p4, int[] p5) {
        new i(this, p0);
        x var2 = j$b.i(p3, p4, p0, p5, p1, new i(this, p0), p2[idx]);
        return var2;
    }

    private static List T(j$e p0, int p1, k0 p2, int[] p3) {
        x var1 = j$c.i(p1, p2, p0, p3);
        return var1;
    }

    private static List U(j$e p0, String p1, String p2, int p3, k0 p4, int[] p5) {
        x var1 = j$i.i(p3, p4, p0, p5, p1, p2);
        return var1;
    }

    private static List V(j$e p0, String p1, int[] p2, Point p3, int p4, k0 p5, int[] p6) {
        x var1 = j$k.m(p4, p5, p0, p6, p1, p2[idx], p3);
        return var1;
    }

    private static int W(Integer p0, Integer p1) {
        int var1 = p0.intValue();
        if (var1 != -1) {
            // jump to target [offset 11]
        }
        int var5 = p1.intValue();
        if (var5 != -1) {
            // jump to target [offset 4]
        }
        return 0;
        return -1;
        int var11 = p1.intValue();
        if (var11 != -1) {
            // jump to target [offset 4]
        }
        return 1;
        int var16 = 1.intValue();
        int var17 = p1.intValue();
        return var16;
    }

    private static void X(j$e p0, s$a p1, int[][][] p2, t[] p3, p[] p4) {
        int var1 = p1.d();
        if (0 >= var1) {
            // jump to target [offset 61]
        }
        int var5 = p1.f(0);
        if (var5 == 1) {
            // jump to target [offset 5]
        }
        if (p4[idx] == null || p4[idx] == 0) {
            // jump to target [offset 3]
        }
        return;
        if (var5 != 1) {
            // jump to target [offset 45]
        }
        if (p4[idx] == null || p4[idx] == 0) {
            // jump to target [offset 43]
        }
        int var19 = p4[idx].length();
        if (var19 != 1) {
            // jump to target [offset 37]
        }
        n1 var23 = p1.g(0);
        k0 var24 = p4[idx].b();
        int var25 = var23.e(var24);
        int var26 = p4[idx].h(0);
        s var27 = p4[idx].m();
        boolean var28 = j.c0(p0, p2[idx][idx][idx], var27);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        if (0 != var27) {
            // jump to target [offset 27]
        }
        if (p0.u.b == null || p0.u.b == 0) {
            // jump to target [offset 4]
        }
        if (p3[idx] == null || p3[idx] == 0) {
            // jump to target [offset 7]
        }
        if (p3[idx].b == null || p3[idx].b == 0) {
            // jump to target [offset 3]
        }
        new t(2, 1);
        array[idx] = new t(2, 1);
        return;
    }

    private static void Y(s$a p0, int[][][] p1, t[] p2, p[] p3) {
        int var1 = p0.d();
        if (0 >= var1) {
            // jump to target [offset 42]
        }
        int var5 = p0.f(0);
        if (var5 == 1) {
            // jump to target [offset 5]
        }
        if (var5 != 2) {
            // jump to target [offset 28]
        }
        if (p3[idx] == null || p3[idx] == 0) {
            // jump to target [offset 26]
        }
        n1 var15 = p0.g(0);
        boolean var16 = j.d0(p1[idx], var15, p3[idx]);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 14]
        }
        if (var5 != 1) {
            // jump to target [offset 8]
        }
        if (-1 == -1) {
            // jump to target [offset 4]
        }
        if (-1 == -1) {
            // jump to target [offset 3]
        }
        if (0 == -1) {
            // jump to target [offset 6]
        }
        if (0 == -1) {
            // jump to target [offset 4]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 11]
        }
        new t(0, 1);
        array[idx] = new t(0, 1);
        array[idx] = new t(0, 1);
        return;
    }

    private void Z() {
        if (this.g.z0 == null || this.g.z0 == 0) {
            // jump to target [offset 22]
        }
        if (Build$VERSION.SDK_INT < 32) {
            // jump to target [offset 16]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 12]
        }
        boolean var10 = this.i.d();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 6]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        this.f();
        return;
        throw 0;
    }

    private void a0(z1 p0) {
        if (this.g.D0 == null || this.g.D0 == 0) {
            // jump to target [offset 5]
        }
        this.g(p0);
        return;
        throw p0;
    }

    public static String b0(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        boolean var5 = TextUtils.equals(p0, "und");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return p0;
        return 0;
    }

    private static boolean c0(j$e p0, int p1, s p2) {
        if (r0 != null && r0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0.u.c == null || p0.u.c == 0) {
            // jump to target [offset 7]
        }
        if (p0.u.c != null && p0.u.c != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0.u.b == null || p0.u.b == 0) {
            // jump to target [offset 27]
        }
        if (p2.J != null && p2.J != 0) {
            // jump to target [offset 9]
        }
        if (p2.K == null || p2.K == 0) {
            // jump to target [offset 3]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static boolean d0(int[][] p0, n1 p1, p p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        k0 var5 = p2.b();
        int var6 = p1.e(var5);
        int var7 = p2.length();
        if (0 >= var7) {
            // jump to target [offset 19]
        }
        int var11 = p2.h(0);
        if (p0[idx][idx] == 32) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private Pair j0(int p0, s$a p1, int[][][] p2, j$j$a p3, Comparator p4) {
        new ArrayList();
        int var2 = p1.d();
        if (0 >= var2) {
            // jump to target [offset 153]
        }
        int var6 = p1.f(0);
        if (p0 != var6) {
            // jump to target [offset 133]
        }
        n1 var10 = p1.g(0);
        if (0 >= var10.a) {
            // jump to target [offset 124]
        }
        k0 var14 = var10.c(0);
        List var15 = p3.a(0, var14, p2[idx][idx]);
        if (0 >= var14.a) {
            // jump to target [offset 94]
        }
        Object var19 = var15.get(0);
        int var20 = var19.c();
        if (new boolean[var14.a][idx] != null && new boolean[var14.a][idx] != 0) {
            // jump to target [offset 4]
        }
        if (var20 != null && var20 != 0) {
            // jump to target [offset 5]
        }
        if (var20 != 1) {
            // jump to target [offset 9]
        }
        x var30 = x.A(var19);
        new ArrayList();
        boolean var32 = new ArrayList().add(var30);
        if (r16 >= var14.a) {
            // jump to target [offset 35]
        }
        Object var36 = var15.get(r16);
        int var37 = var36.c();
        if (var37 != 2) {
            // jump to target [offset 13]
        }
        boolean var41 = var30.f(var36);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 7]
        }
        boolean var45 = new ArrayList().add(var36);
        array[idx] = 1;
        boolean var47 = new ArrayList().add(new ArrayList());
        boolean var48 = new ArrayList().isEmpty();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object var53 = Collections.max(new ArrayList(), p4);
        int var54 = var53.size();
        int var55 = var53.size();
        if (0 >= var55) {
            // jump to target [offset 15]
        }
        Object var59 = var53.get(0);
        array[idx] = var59.Y;
        Object var61 = var53.get(0);
        new p$a(var61.X, new int[var54]);
        Integer var63 = Integer.valueOf(var61.q);
        Pair var64 = Pair.create(new p$a(var61.X, new int[var54]), var63);
        return var64;
    }

    private void l0(j$e p0) {
        Object var1 = a.e(p0);
        boolean var2 = this.g.equals(p0);
        this.g = p0;
        if (var2 != null && var2 != 0) {
            // jump to target [offset 20]
        }
        if (p0.z0 == null || p0.z0 == 0) {
            // jump to target [offset 13]
        }
        if (this.e != null && this.e != 0) {
            // jump to target [offset 9]
        }
        s.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context ar");
        this.f();
        return;
        throw "DefaultTrackSelector";
    }

    public static List s(j p0, j$e p1, boolean p2, int[] p3, int p4, k0 p5, int[] p6) {
        List var1 = p0.S(p1, p2, p3, p4, p5, p6);
        return var1;
    }

    public static List t(j$e p0, int p1, k0 p2, int[] p3) {
        List var1 = j.T(p0, p1, p2, p3);
        return var1;
    }

    public static boolean u(j p0, j$e p1, s p2) {
        boolean var1 = p0.R(p1, p2);
        return var1;
    }

    public static List v(j$e p0, String p1, int[] p2, Point p3, int p4, k0 p5, int[] p6) {
        List var1 = j.V(p0, p1, p2, p3, p4, p5, p6);
        return var1;
    }

    public static int w(Integer p0, Integer p1) {
        int var1 = j.W(p0, p1);
        return var1;
    }

    public static List x(j$e p0, String p1, String p2, int p3, k0 p4, int[] p5) {
        List var1 = j.U(p0, p1, p2, p3, p4, p5);
        return var1;
    }

    public static int y(k0 p0, int p1, int p2, boolean p3) {
        int var1 = j.J(p0, p1, p2, p3);
        return var1;
    }

    public static int z(int p0, int p1) {
        int var1 = j.M(p0, p1);
        return var1;
    }

    public j$e K() {
        return this.g;
        throw this.g;
    }

    public void a(z1 p0) {
        this.a0(p0);
        return;
    }

    public m0 c() {
        j$e var1 = this.K();
        return var1;
    }

    public a2$a d() {
        return this;
    }

    public p$a[] e0(s$a p0, int[][][] p1, int[] p2, j$e p3) {
        int var1 = p0.d();
        Pair var2 = this.f0(p0, p1, p2, p3);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        int var6 = var2.second.intValue();
        array[idx] = var2.first;
        if (var2 != null && var2 != 0) {
            // jump to target [offset 9]
        }
        s var11 = var2.first.a.b(var2.first.b[idx]);
        Pair var12 = var2.first.a.k0(p0, p1, p2, p3, var11.d);
        if (p3.A != null && p3.A != 0) {
            // jump to target [offset 4]
        }
        if (var12 != null && var12 != 0) {
            // jump to target [offset 6]
        }
        Pair var19 = this.g0(p0, p1, p3);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 17]
        }
        int var23 = var19.second.intValue();
        array[idx] = var19.first;
        if (var23 == null || var23 == 0) {
            // jump to target [offset 16]
        }
        int var28 = var23.second.intValue();
        array[idx] = var23.first;
        Pair var30 = this.i0(p0, p1, p3, var11.d);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 16]
        }
        int var34 = var30.second.intValue();
        array[idx] = var30.first;
        if (0 >= var1) {
            // jump to target [offset 33]
        }
        int var39 = p0.f(0);
        if (var39 == 2) {
            // jump to target [offset 23]
        }
        if (var39 == 1) {
            // jump to target [offset 20]
        }
        if (var39 == 3) {
            // jump to target [offset 17]
        }
        if (var39 == 4) {
            // jump to target [offset 14]
        }
        n1 var52 = p0.g(0);
        p$a var53 = this.h0(var39, var52, p1[idx], p3);
        array[idx] = var53;
        return new p$a[var1];
    }

    public Pair f0(s$a p0, int[][][] p1, int[] p2, j$e p3) {
        int var1 = p0.d();
        if (0 >= var1) {
            // jump to target [offset 22]
        }
        int var5 = p0.f(0);
        if (2 != var5) {
            // jump to target [offset 12]
        }
        n1 var9 = p0.g(0);
        if (var9.a <= 0) {
            // jump to target [offset 4]
        }
        new f(this, p3, 1, p2);
        new Object();
        Pair var15 = this.j0(1, p0, p1, new f(this, p3, 1, p2), new Object());
        return var15;
    }

    public Pair g0(s$a p0, int[][][] p1, j$e p2) {
        if (p2.u.a != 2) {
            // jump to target [offset 4]
        }
        return 0;
        new e(p2, 1);
        new Object();
        Pair var7 = this.j0(4, 0, p1, new e(p2, 1), new Object());
        return var7;
    }

    public boolean h() {
        return 1;
    }

    public p$a h0(int p0, n1 p1, int[][] p2, j$e p3) {
        if (p3.u.a != 2) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= p1.a) {
            // jump to target [offset 51]
        }
        k0 var8 = p1.c(0);
        if (0 >= var8.a) {
            // jump to target [offset 37]
        }
        boolean var12 = c.m(p2[idx][idx], p3.A0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 24]
        }
        s var16 = var8.b(0);
        new j$d(var16, p2[idx][idx]);
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        int var21 = new j$d(var16, p2[idx][idx]).c(0);
        if (var21 <= 0) {
            // jump to target [offset 5]
        }
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new p$a(var8, var21);
        return new p$a(var8, var21);
    }

    public Pair i0(s$a p0, int[][][] p1, j$e p2, String p3) {
        if (p2.u.a != 2) {
            // jump to target [offset 3]
        }
        return 0;
        if (p2.x == null || p2.x == 0) {
            // jump to target [offset 8]
        }
        String var8 = j.L(this.e);
        new j0(p2, p3, var8);
        new Object();
        Pair var11 = this.j0(3, p0, p1, new j0(p2, p3, var8), new Object());
        return var11;
    }

    public void j() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 19]
        }
        Thread var4 = Thread.currentThread();
        if (this.h != var4) {
            // jump to target [offset 4]
        }
        a.h(0, "DefaultTrackSelector is accessed on the wrong thread.");
        if (Build$VERSION.SDK_INT < 32) {
            // jump to target [offset 12]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 8]
        }
        this.i.e();
        this.i = 0;
        super.j();
        return;
        throw 32;
    }

    public Pair k0(s$a p0, int[][][] p1, int[] p2, j$e p3, String p4) {
        if (p3.u.a != 2) {
            // jump to target [offset 3]
        }
        return 0;
        if (p3.k == null || p3.k == 0) {
            // jump to target [offset 10]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 6]
        }
        Point var11 = l0.V(this.e);
        new d(p3, p4, p2, var11);
        new Object();
        Pair var14 = this.j0(2, p0, p1, new d(p3, p4, p2, var11), new Object());
        return var14;
    }

    public void l(c p0) {
        boolean var1 = this.j.equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.j = p0;
        this.Z();
        return;
    }

    public void m(m0 p0) {
        if ((p0 instanceof j$e) == null || (p0 instanceof j$e) == 0) {
            // jump to target [offset 8]
        }
        this.l0(p0);
        j$e var5 = this.K();
        new j$e$a(var5, 0);
        j$e$a var7 = new j$e$a(var5, 0).r0(p0);
        j$e var8 = var7.m0();
        this.l0(var8);
        return;
    }

    public final Pair r(s$a p0, int[][][] p1, int[] p2, d0$b p3, i0 p4) {
        Thread var1 = Thread.currentThread();
        this.h = var1;
        if (this.k != null && this.k != 0) {
            // jump to target [offset 16]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 12]
        }
        boolean var9 = l0.S0(this.e);
        Boolean var10 = Boolean.valueOf(var9);
        this.k = var10;
        if (this.g.z0 == null || this.g.z0 == 0) {
            // jump to target [offset 21]
        }
        if (Build$VERSION.SDK_INT < 32) {
            // jump to target [offset 15]
        }
        if (this.i != null && this.i != 0) {
            // jump to target [offset 11]
        }
        new j$h(this.e, this, var10);
        this.i = new j$h(this.e, this, var10);
        int var23 = p0.d();
        p$a[] var24 = this.e0(p0, p1, p2, this.g);
        j.G(p0, this.g, var24);
        j.F(p0, this.g, var24);
        if (0 >= var23) {
            // jump to target [offset 29]
        }
        int var30 = p0.f(0);
        boolean var31 = this.g.T(0);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 14]
        }
        Integer var35 = Integer.valueOf(var30);
        boolean var36 = this.g.E.contains(var35);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 4]
        }
        array[idx] = 0;
        d var41 = this.b();
        p[] var42 = this.f.a(var24, var41, p3, p4);
        if (0 >= var23) {
            // jump to target [offset 45]
        }
        int var46 = p0.f(0);
        boolean var47 = this.g.T(0);
        if (var47 != null && var47 != 0) {
            // jump to target [offset 29]
        }
        Integer var51 = Integer.valueOf(var46);
        boolean var52 = this.g.E.contains(var51);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 3]
        }
        int var56 = p0.f(0);
        if (var56 == -2) {
            // jump to target [offset 6]
        }
        if (var42[idx] == null || var42[idx] == 0) {
            // jump to target [offset 5]
        }
        array[idx] = 0;
        if (this.g.B0 == null || this.g.B0 == 0) {
            // jump to target [offset 5]
        }
        j.Y(p0, p1, new t[var23], var42);
        if (this.g.u.a == null || this.g.u.a == 0) {
            // jump to target [offset 5]
        }
        j.X(this.g, p0, p1, new t[var23], var42);
        Pair var72 = Pair.create(new t[var23], var42);
        return var72;
        throw var72;
    }
}
