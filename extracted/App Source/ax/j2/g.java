// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Bundle;

public final class g {

    public static final g h;
    public static final g i;
    private static final String j;
    private static final String k;
    private static final String l;
    private static final String m;
    private static final String n;
    private static final String o;
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;
    public final int e;
    public final int f;
    private int g;

    static {
        new g$b();
        g$b var2 = new g$b().d(1);
        g$b var3 = var2.c(2);
        g$b var4 = var3.e(3);
        g var5 = var4.a();
        g.h = var5;
        new g$b();
        g$b var8 = new g$b().d(1);
        g$b var9 = var8.c(1);
        g$b var10 = var9.e(2);
        g var11 = var10.a();
        g.i = var11;
        String var13 = l0.G0(0);
        g.j = var13;
        String var15 = l0.G0(1);
        g.k = var15;
        String var17 = l0.G0(2);
        g.l = var17;
        String var19 = l0.G0(3);
        g.m = var19;
        String var21 = l0.G0(4);
        g.n = var21;
        String var23 = l0.G0(5);
        g.o = var23;
        return;
    }

    private g(int p0, int p1, int p2, byte[] p3, int p4, int p5) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        return;
    }

    public g(int p0, int p1, int p2, byte[] p3, int p4, int p5, g$a p6) {
        new g(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static String b(int p0) {
        if (p0 == -1) {
            // jump to target [offset 20]
        }
        new StringBuilder();
        StringBuilder var5 = new StringBuilder().append(p0);
        StringBuilder var6 = new StringBuilder().append("bit Chroma");
        String var7 = new StringBuilder().toString();
        return var7;
        return "NA";
    }

    private static String c(int p0) {
        if (p0 == -1) {
            // jump to target [offset 21]
        }
        if (p0 == 1) {
            // jump to target [offset 15]
        }
        if (p0 == 2) {
            // jump to target [offset 9]
        }
        String var10 = d.c(p0, "Undefined color range ");
        return var10;
        return "Limited range";
        return "Full range";
        return "Unset color range";
    }

    private static String d(int p0) {
        if (p0 == -1) {
            // jump to target [offset 27]
        }
        if (p0 == 6) {
            // jump to target [offset 21]
        }
        if (p0 == 1) {
            // jump to target [offset 15]
        }
        if (p0 == 2) {
            // jump to target [offset 9]
        }
        String var13 = d.c(p0, "Undefined color space ");
        return var13;
        return "BT601";
        return "BT709";
        return "BT2020";
        return "Unset color space";
    }

    private static String e(int p0) {
        if (p0 == -1) {
            // jump to target [offset 46]
        }
        if (p0 == 10) {
            // jump to target [offset 39]
        }
        if (p0 == 1) {
            // jump to target [offset 33]
        }
        if (p0 == 2) {
            // jump to target [offset 27]
        }
        if (p0 == 3) {
            // jump to target [offset 21]
        }
        if (p0 == 6) {
            // jump to target [offset 15]
        }
        if (p0 == 7) {
            // jump to target [offset 9]
        }
        String var22 = d.c(p0, "Undefined color transfer ");
        return var22;
        return "HLG";
        return "ST2084 PQ";
        return "SDR SMPTE 170M";
        return "sRGB";
        return "Linear";
        return "Gamma 2.2";
        return "Unset color transfer";
    }

    public static g f(Bundle p0) {
        int var1 = p0.getInt(g.j, -1);
        int var2 = p0.getInt(g.k, -1);
        int var3 = p0.getInt(g.l, -1);
        byte[] var4 = p0.getByteArray(g.m);
        int var5 = p0.getInt(g.n, -1);
        int var6 = p0.getInt(g.o, -1);
        new g(var1, var2, var3, var4, var5, var6);
        return new g(var1, var2, var3, var4, var5, var6);
    }

    public static boolean i(g p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0.a == -1) {
            // jump to target [offset 6]
        }
        if (p0.a == 1) {
            // jump to target [offset 4]
        }
        if (p0.a != 2) {
            // jump to target [offset 34]
        }
        if (p0.b == -1) {
            // jump to target [offset 4]
        }
        if (p0.b != 2) {
            // jump to target [offset 28]
        }
        if (p0.c == -1) {
            // jump to target [offset 5]
        }
        if (p0.c != 3) {
            // jump to target [offset 21]
        }
        if (p0.d != null && p0.d != 0) {
            // jump to target [offset 17]
        }
        if (p0.f == -1) {
            // jump to target [offset 4]
        }
        if (p0.f != 8) {
            // jump to target [offset 9]
        }
        if (p0.e == -1) {
            // jump to target [offset 4]
        }
        if (p0.e != 8) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static int k(int p0) {
        if (p0 == 1) {
            // jump to target [offset 23]
        }
        if (p0 == 9) {
            // jump to target [offset 17]
        }
        if (p0 == 4) {
            // jump to target [offset 12]
        }
        if (p0 == 5) {
            // jump to target [offset 9]
        }
        if (p0 == 6) {
            // jump to target [offset 7]
        }
        if (p0 == 7) {
            // jump to target [offset 4]
        }
        return -1;
        return 2;
        return 6;
        return 7;
    }

    public static int l(int p0) {
        if (p0 == 1) {
            // jump to target [offset 32]
        }
        if (p0 == 4) {
            // jump to target [offset 26]
        }
        if (p0 == 13) {
            // jump to target [offset 20]
        }
        if (p0 == 16) {
            // jump to target [offset 14]
        }
        if (p0 == 18) {
            // jump to target [offset 8]
        }
        if (p0 == 6) {
            // jump to target [offset 13]
        }
        if (p0 == 7) {
            // jump to target [offset 11]
        }
        return -1;
        return 7;
        return 6;
        return 2;
        return 10;
        return 3;
    }

    private static String m(int p0) {
        if (p0 == -1) {
            // jump to target [offset 20]
        }
        new StringBuilder();
        StringBuilder var5 = new StringBuilder().append(p0);
        StringBuilder var6 = new StringBuilder().append("bit Luma");
        String var7 = new StringBuilder().toString();
        return var7;
        return "NA";
    }

    public g$b a() {
        new g$b(this, 0);
        return new g$b(this, 0);
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 54]
        }
        Class var8 = p0.getClass();
        if (g.class == var8) {
            // jump to target [offset 3]
        }
        if (this.a != p0.a) {
            // jump to target [offset 37]
        }
        if (this.b != p0.b) {
            // jump to target [offset 31]
        }
        if (this.c != p0.c) {
            // jump to target [offset 25]
        }
        boolean var21 = Arrays.equals(this.d, p0.d);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 15]
        }
        if (this.e != p0.e) {
            // jump to target [offset 9]
        }
        if (this.f != p0.f) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public boolean g() {
        if (this.e == -1) {
            // jump to target [offset 8]
        }
        if (this.f == -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean h() {
        if (this.a == -1) {
            // jump to target [offset 12]
        }
        if (this.b == -1) {
            // jump to target [offset 8]
        }
        if (this.c == -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        if (this.g != null && this.g != 0) {
            // jump to target [offset 39]
        }
        int var4 = Arrays.hashCode(this.d);
        this.g = var4;
        return var4;
        return this.f;
    }

    public boolean j() {
        boolean var1 = this.g();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = this.h();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public Bundle n() {
        new Bundle();
        new Bundle().putInt(g.j, this.a);
        new Bundle().putInt(g.k, this.b);
        new Bundle().putInt(g.l, this.c);
        new Bundle().putByteArray(g.m, this.d);
        new Bundle().putInt(g.n, this.e);
        new Bundle().putInt(g.o, this.f);
        return new Bundle();
    }

    public String o() {
        boolean var1 = this.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 39]
        }
        String var5 = g.d(this.a);
        String var6 = g.c(this.b);
        String var7 = g.e(this.c);
        array[idx] = var5;
        array[idx] = var6;
        array[idx] = var7;
        String var11 = l0.G("%s/%s/%s", new Object[3]);
        boolean var12 = this.g();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 25]
        }
        new StringBuilder();
        StringBuilder var17 = new StringBuilder().append(this.e);
        StringBuilder var18 = new StringBuilder().append("/");
        StringBuilder var19 = new StringBuilder().append(this.f);
        String var20 = new StringBuilder().toString();
        String var21 = d.s("NA/NA/NA", "/", "NA/NA");
        return var21;
    }

    public String toString() {
        new StringBuilder("ColorInfo(");
        String var2 = g.d(this.a);
        StringBuilder var3 = new StringBuilder("ColorInfo(").append(var2);
        StringBuilder var4 = new StringBuilder("ColorInfo(").append(", ");
        String var5 = g.c(this.b);
        StringBuilder var6 = new StringBuilder("ColorInfo(").append(var5);
        StringBuilder var7 = new StringBuilder("ColorInfo(").append(", ");
        String var8 = g.e(this.c);
        StringBuilder var9 = new StringBuilder("ColorInfo(").append(var8);
        StringBuilder var10 = new StringBuilder("ColorInfo(").append(", ");
        if (this.d == null || this.d == 0) {
            // jump to target [offset 4]
        }
        StringBuilder var14 = new StringBuilder("ColorInfo(").append(0);
        StringBuilder var15 = new StringBuilder("ColorInfo(").append(", ");
        String var16 = g.m(this.e);
        StringBuilder var17 = new StringBuilder("ColorInfo(").append(var16);
        StringBuilder var18 = new StringBuilder("ColorInfo(").append(", ");
        String var19 = g.b(this.f);
        String var20 = d.e(new StringBuilder("ColorInfo("), var19, ")");
        return var20;
    }
}
