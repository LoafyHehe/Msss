// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

import java.io.Reader;

class e {

    private final Reader a;
    private final char[] b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private StringBuilder i;
    private int j;

    public e(Reader p0) {
        new e(p0, 1024);
        return;
    }

    public e(Reader p0, int p1) {
        new Object();
        new Object().a = p0;
        new Object().b = new char[p1];
        new Object().f = 1;
        new Object().j = -1;
        return;
    }

    public e(String p0) {
        new StringReader(p0);
        int var2 = p0.length();
        int var3 = Math.min(1024, var2);
        int var4 = Math.max(10, var3);
        new e(new StringReader(p0), var4);
        return;
    }

    private void A() {
        boolean var1 = this.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        this.j();
        return;
    }

    private void B() {
        if (this.i != null && this.i != 0) {
            // jump to target [offset 9]
        }
        new StringBuilder();
        this.i = new StringBuilder();
        this.j = this.d;
        return;
    }

    private String a() {
        if (this.h != -1) {
            // jump to target [offset 3]
        }
        int var4 = this.i.length();
        if (var4 <= 0) {
            // jump to target [offset 25]
        }
        StringBuilder var8 = this.i.append(this.b, this.j, this.d);
        String var9 = this.i.toString();
        this.i.setLength(0);
        new String(this.b, this.j, this.i);
        this.j = -1;
        return new String(this.b, this.j, this.i);
    }

    private i b(String p0) {
        boolean var1 = this.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        new i(p0, this.c, this.f, this.g);
        return new i(p0, this.c, this.f, this.g);
    }

    private i c(String p0) {
        boolean var1 = this.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        i var5 = this.b("Unexpected end of input");
        return var5;
        String var7 = e.a("Expected ", var5);
        i var8 = this.b(var7);
        return var8;
    }

    private boolean d() {
        if (this.h < 48) {
            // jump to target [offset 8]
        }
        if (this.h > 57) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean e() {
        if (this.h != -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean f() {
        if (this.h < 48) {
            // jump to target [offset 6]
        }
        if (this.h <= 57) {
            // jump to target [offset 18]
        }
        if (this.h < 97) {
            // jump to target [offset 6]
        }
        if (this.h <= 102) {
            // jump to target [offset 10]
        }
        if (this.h < 65) {
            // jump to target [offset 8]
        }
        if (this.h > 70) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean g() {
        if (this.h == 32) {
            // jump to target [offset 17]
        }
        if (this.h == 9) {
            // jump to target [offset 13]
        }
        if (this.h == 10) {
            // jump to target [offset 9]
        }
        if (this.h != 13) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void i() {
        if (this.h != -1) {
            // jump to target [offset 3]
        }
        StringBuilder var4 = this.i.append(this.b, this.j, this.d);
        this.j = -1;
        return;
    }

    private void j() {
        boolean var1 = this.e();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 78]
        }
        if (this.d != this.e) {
            // jump to target [offset 44]
        }
        if (this.j == -1) {
            // jump to target [offset 12]
        }
        StringBuilder var11 = this.i.append(this.b, this.j, this.e);
        this.j = 0;
        this.c = this.c;
        int var14 = this.a.read(this.b, 0, this.i);
        this.e = var14;
        this.d = 0;
        if (var14 != -1) {
            // jump to target [offset 5]
        }
        this.h = -1;
        return;
        if (this.h != 10) {
            // jump to target [offset 13]
        }
        this.f = this.f;
        this.g = this.c;
        this.d = 10;
        this.h = this.b[idx];
        return;
        i var30 = this.b("Unexpected end of input");
        throw var30;
    }

    private a k() {
        this.j();
        new a();
        this.A();
        boolean var4 = this.l(93);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        this.A();
        g var9 = this.z();
        a var10 = new a().B(var9);
        this.A();
        boolean var12 = this.l(44);
        if (var12 != null && var12 != 0) {
            // jump to target [offset -19]
        }
        boolean var16 = this.l(93);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return new a();
        i var21 = this.c("',' or ']'");
        throw var21;
    }

    private boolean l(char p0) {
        if (this.h == p0) {
            // jump to target [offset 4]
        }
        return 0;
        this.j();
        return 1;
    }

    private boolean m() {
        boolean var1 = this.d();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        this.j();
        return 1;
    }

    private void n() {
        this.j();
        if (this.h == 34) {
            // jump to target [offset 128]
        }
        if (this.h == 47) {
            // jump to target [offset 124]
        }
        if (this.h == 92) {
            // jump to target [offset 120]
        }
        if (this.h == 98) {
            // jump to target [offset 108]
        }
        if (this.h == 102) {
            // jump to target [offset 96]
        }
        if (this.h == 110) {
            // jump to target [offset 84]
        }
        if (this.h == 114) {
            // jump to target [offset 72]
        }
        if (this.h == 116) {
            // jump to target [offset 60]
        }
        if (this.h != 117) {
            // jump to target [offset 49]
        }
        if (0 >= 4) {
            // jump to target [offset 26]
        }
        this.j();
        boolean var33 = this.f();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 10]
        }
        array[idx] = this.h;
        i var38 = this.c("hexadecimal digit");
        throw var38;
        String var40 = String.valueOf(new char[4]);
        int var41 = Integer.parseInt(var40, 16);
        StringBuilder var42 = this.i.append(var41);
        i var43 = this.c("valid escape sequence");
        throw var43;
        StringBuilder var45 = this.i.append(9);
        StringBuilder var46 = this.i.append(13);
        StringBuilder var47 = this.i.append(10);
        StringBuilder var48 = this.i.append(12);
        StringBuilder var49 = this.i.append(8);
        StringBuilder var50 = this.i.append(this.i);
        this.j();
        return;
    }

    private boolean o() {
        boolean var1 = this.l(101);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        boolean var5 = this.l(69);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var10 = this.l(43);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 7]
        }
        boolean var14 = this.l(45);
        boolean var15 = this.m();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 11]
        }
        boolean var19 = this.m();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        i var24 = this.c("digit");
        throw var24;
    }

    private g p() {
        this.j();
        this.v(97);
        this.v(108);
        this.v(115);
        this.v(101);
        return g.X;
    }

    private boolean q() {
        boolean var1 = this.l(46);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var6 = this.m();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        boolean var10 = this.m();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        i var15 = this.c("digit");
        throw var15;
    }

    private String r() {
        if (this.h != 34) {
            // jump to target [offset 7]
        }
        String var4 = this.x();
        return var4;
        i var6 = this.c("name");
        throw var6;
    }

    private g s() {
        this.j();
        this.v(117);
        this.v(108);
        this.v(108);
        return g.Y;
    }

    private g t() {
        this.B();
        boolean var2 = this.l(45);
        boolean var3 = this.m();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 29]
        }
        if (this.h == 48) {
            // jump to target [offset 9]
        }
        boolean var10 = this.m();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        boolean var14 = this.q();
        boolean var15 = this.o();
        String var16 = this.a();
        new c(var16);
        return new c(var16);
        i var19 = this.c("digit");
        throw var19;
    }

    private d u() {
        this.j();
        new d();
        this.A();
        boolean var4 = this.l(125);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        this.A();
        String var9 = this.r();
        this.A();
        boolean var11 = this.l(58);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 37]
        }
        this.A();
        g var16 = this.z();
        d var17 = new d().B(var9, var16);
        this.A();
        boolean var19 = this.l(44);
        if (var19 != null && var19 != 0) {
            // jump to target [offset -37]
        }
        boolean var23 = this.l(125);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        return new d();
        i var28 = this.c("',' or '}'");
        throw var28;
        i var30 = this.c("':'");
        throw var30;
    }

    private void v(char p0) {
        boolean var1 = this.l(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        new StringBuilder("'");
        StringBuilder var7 = new StringBuilder("'").append(p0);
        StringBuilder var8 = new StringBuilder("'").append("'");
        String var9 = new StringBuilder("'").toString();
        i var10 = this.c(var9);
        throw var10;
    }

    private g w() {
        String var1 = this.x();
        new f(var1);
        return new f(var1);
    }

    private String x() {
        this.j();
        this.B();
        if (this.h == 34) {
            // jump to target [offset 31]
        }
        if (this.h != 92) {
            // jump to target [offset 12]
        }
        this.i();
        this.n();
        this.B();
        if (this.h < 32) {
            // jump to target [offset 6]
        }
        this.j();
        i var16 = this.c("valid string character");
        throw var16;
        String var18 = this.a();
        this.j();
        return var18;
    }

    private g y() {
        this.j();
        this.v(114);
        this.v(117);
        this.v(101);
        return g.q;
    }

    private g z() {
        if (this.h == 34) {
            // jump to target [offset 66]
        }
        if (this.h == 45) {
            // jump to target [offset 57]
        }
        if (this.h == 91) {
            // jump to target [offset 48]
        }
        if (this.h == 102) {
            // jump to target [offset 39]
        }
        if (this.h == 110) {
            // jump to target [offset 30]
        }
        if (this.h == 116) {
            // jump to target [offset 21]
        }
        if (this.h == 123) {
            // jump to target [offset 12]
        }
        i var22 = this.c("value");
        throw var22;
        d var24 = this.u();
        return var24;
        g var26 = this.y();
        return var26;
        g var28 = this.s();
        return var28;
        g var30 = this.p();
        return var30;
        a var32 = this.k();
        return var32;
        g var34 = this.t();
        return var34;
        g var36 = this.w();
        return var36;
    }

    public g h() {
        this.j();
        this.A();
        g var3 = this.z();
        this.A();
        boolean var5 = this.e();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return var3;
        i var10 = this.b("Unexpected character");
        throw var10;
    }
}
