// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import java.util.List;

class b {

    private b$f a;
    private b$u b;
    private boolean c;

    public b(b$f p0, b$u p1) {
        new Object();
        new Object().c = 0;
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    private static int a(List p0, int p1, g$l0 p2) {
        if (p1 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        Object var5 = p0.get(p1);
        if (var5 == p2.b) {
            // jump to target [offset 3]
        }
        return -1;
        List var10 = p2.b.b();
        Iterator var11 = var10.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 14]
        }
        Object var16 = var11.next();
        if (var16 != p2) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public static boolean b(String p0, b$f p1) {
        new b$d(p0);
        new b$d(p0).A();
        List var3 = b.h(new b$d(p0));
        boolean var4 = b.c(var3, p1);
        return var4;
    }

    private static boolean c(List p0, b$f p1) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        Object var6 = var1.next();
        if (var6 == b$f.q) {
            // jump to target [offset 4]
        }
        if (var6 != p1) {
            // jump to target [offset -16]
        }
        return 1;
        return 0;
    }

    private void e(b$r p0, b$d p1) {
        String var1 = p1.H();
        p1.A();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 164]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 77]
        }
        boolean var9 = var1.equals("media");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 69]
        }
        List var13 = b.h(p1);
        boolean var14 = p1.f(123);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 49]
        }
        p1.A();
        boolean var19 = b.c(var13, this.a);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 14]
        }
        this.c = 1;
        b$r var24 = this.j(p1);
        p0.b(var24);
        this.c = 0;
        b$r var27 = this.j(p1);
        boolean var28 = p1.h();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 100]
        }
        boolean var32 = p1.f(125);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 3]
        }
        new a("Invalid @media rule: expected '}' at end of rule set");
        throw new a("Invalid @media rule: expected '}' at end of rule set");
        new a("Invalid @media rule: missing rule set");
        throw new a("Invalid @media rule: missing rule set");
        if (this.c != null && this.c != 0) {
            // jump to target [offset 61]
        }
        boolean var43 = var24.equals("import");
        if (var43 == null || var43 == 0) {
            // jump to target [offset 53]
        }
        String var47 = "Invalid @media rule: missing rule set".N();
        if (var47 != null && var47 != 0) {
            // jump to target [offset 6]
        }
        String var51 = "Invalid @media rule: missing rule set".F();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 33]
        }
        "Invalid @media rule: missing rule set".A();
        List var56 = b.h("Invalid @media rule: missing rule set");
        boolean var57 = "Invalid @media rule: missing rule set".h();
        if (var57 != null && var57 != 0) {
            // jump to target [offset 17]
        }
        boolean var61 = "Invalid @media rule: missing rule set".f(59);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 3]
        }
        new a("Invalid @media rule: expected '}' at end of rule set");
        throw new a("Invalid @media rule: expected '}' at end of rule set");
        i var67 = g.k();
        new a("Invalid @import rule: expected string or url()");
        throw new a("Invalid @import rule: expected string or url()");
        array[idx] = var24;
        b.p("Ignoring @%s rule", new Object[1]);
        this.o("Invalid @import rule: expected string or url()");
        "Invalid @import rule: expected string or url()".A();
        return;
        new a("Invalid '@' rule");
        throw new a("Invalid '@' rule");
    }

    public static List f(String p0) {
        new b$d(p0);
        boolean var2 = new b$d(p0).h();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 23]
        }
        String var6 = new b$d(p0).r();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        boolean var14 = new ArrayList().add(var6);
        new b$d(p0).A();
        return new ArrayList();
    }

    private g$e0 g(b$d p0) {
        new g$e0();
        String var2 = p0.H();
        p0.A();
        boolean var4 = p0.f(58);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 79]
        }
        p0.A();
        String var9 = p0.J();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 62]
        }
        p0.A();
        boolean var14 = p0.f(33);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 25]
        }
        p0.A();
        boolean var19 = p0.g("important");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 6]
        }
        p0.A();
        new a("Malformed rule set: found unexpected '!'");
        throw new a("Malformed rule set: found unexpected '!'");
        boolean var26 = new a("Malformed rule set: found unexpected '!'").f(59);
        k.S0("Malformed rule set: found unexpected '!'", var2, var9);
        new a("Malformed rule set: found unexpected '!'").A();
        boolean var29 = new a("Malformed rule set: found unexpected '!'").h();
        if (var29 != null && var29 != 0) {
            // jump to target [offset 10]
        }
        boolean var33 = new a("Malformed rule set: found unexpected '!'").f(125);
        if (var33 == null || var33 == 0) {
            // jump to target [offset -81]
        }
        return "Malformed rule set: found unexpected '!'";
        new a("Expected property value");
        throw new a("Expected property value");
        new a("Expected ':'");
        throw new a("Expected ':'");
    }

    private static List h(b$d p0) {
        new ArrayList();
        boolean var2 = p0.h();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 24]
        }
        String var6 = p0.w();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        b$f var10 = b$f.valueOf(var6);
        boolean var11 = new ArrayList().add(var10);
        boolean var12 = p0.z();
        if (var12 != null && var12 != 0) {
            // jump to target [offset -26]
        }
        return new ArrayList();
    }

    private boolean i(b$r p0, b$d p1) {
        List var1 = b$d.B(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 63]
        }
        boolean var5 = var1.isEmpty();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 57]
        }
        boolean var9 = p1.f(123);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 41]
        }
        p1.A();
        g$e0 var14 = this.g(p1);
        p1.A();
        Iterator var16 = var1.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 19]
        }
        Object var21 = var16.next();
        new b$p(var21, var14, this.b);
        p0.a(new b$p(var21, var14, this.b));
        return 1;
        new a("Malformed rule block: expected '{'");
        throw new a("Malformed rule block: expected '{'");
        return 0;
    }

    private b$r j(b$d p0) {
        new b$r();
        boolean var2 = p0.h();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 41]
        }
        boolean var6 = p0.g("<!--");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        boolean var10 = p0.g("-->");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        boolean var14 = p0.f(64);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 8]
        }
        this.e(new b$r(), p0);
        boolean var19 = this.i(new b$r(), p0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        return new b$r();
        new StringBuilder("CSS parser terminated early due to error: ");
        String var25 = p0.getMessage();
        StringBuilder var26 = new StringBuilder("CSS parser terminated early due to error: ").append(var25);
        String var27 = new StringBuilder("CSS parser terminated early due to error: ").toString();
        int var28 = Log.e("CSSParser", var27);
        return new b$r();
    }

    private static boolean k(b$q p0, b$s p1, int p2, List p3, int p4, g$l0 p5) {
        b$t var1 = p1.e(p2);
        boolean var2 = b.n(p0, var1, p3, p4, p5);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (var1.a != b$e.q) {
            // jump to target [offset 20]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p4 < 0) {
            // jump to target [offset 14]
        }
        boolean var17 = b.m(p0, p1, p5, p3, p4);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (var1.a != b$e.X) {
            // jump to target [offset 8]
        }
        boolean var26 = b.m(p0, p1, p2, p3, p4);
        return var26;
        int var28 = b.a(p3, p4, var17);
        if (var28 > 0) {
            // jump to target [offset 3]
        }
        return 0;
        List var33 = var17.b.b();
        Object var34 = var33.get(var28);
        boolean var35 = b.k(var26, p1, r6, p3, p4, var34);
        return var35;
    }

    public static boolean l(b$q p0, b$s p1, g$l0 p2) {
        new ArrayList();
        if (p2.b == null || p2.b == 0) {
            // jump to target [offset 10]
        }
        new ArrayList().add(0, p2.b);
        int var6 = new ArrayList().size();
        int var7 = p1.g();
        if (var7 != 1) {
            // jump to target [offset 11]
        }
        b$t var11 = p1.e(0);
        boolean var12 = b.n(p0, var11, new ArrayList(), r4, p2);
        return var12;
        int var14 = var11.g();
        boolean var15 = b.k(var12, var11, 1, new ArrayList(), r4, p2);
        return var15;
    }

    private static boolean m(b$q p0, b$s p1, int p2, List p3, int p4) {
        b$t var1 = p1.e(p2);
        Object var2 = p3.get(p4);
        boolean var3 = b.n(p0, var1, p3, p4, var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (var1.a != b$e.q) {
            // jump to target [offset 19]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p4 <= 0) {
            // jump to target [offset 13]
        }
        boolean var18 = b.m(p0, p1, var1.a, p3, p4);
        if (var18 == null || var18 == 0) {
            // jump to target [offset -10]
        }
        return 1;
        return 0;
        if (var18 != b$e.X) {
            // jump to target [offset 9]
        }
        boolean var27 = b.m(p0, p1, p2, p3, p4);
        return var27;
        int var29 = b.a(p3, p4, var2);
        if (var29 > 0) {
            // jump to target [offset 3]
        }
        return 0;
        List var34 = var2.b.b();
        Object var35 = var34.get(var29);
        boolean var36 = b.k(var27, p1, r7, p3, p4, var35);
        return var36;
    }

    private static boolean n(b$q p0, b$t p1, List p2, int p3, g$l0 p4) {
        if (p1.b == null || p1.b == 0) {
            // jump to target [offset 19]
        }
        String var4 = p4.o();
        String var5 = var4.toLowerCase(Locale.US);
        boolean var6 = p1.b.equals(var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p1.c == null || p1.c == 0) {
            // jump to target [offset 65]
        }
        Iterator var14 = p1.c.iterator();
        boolean var15 = var14.hasNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 55]
        }
        Object var19 = var14.next();
        Class var20 = var19.a.getClass();
        boolean var21 = var19.a.equals("id");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 25]
        }
        boolean var25 = var19.a.equals("class");
        if (var25 != null && var25 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p4.g != null && p4.g != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var34 = p4.g.contains(var19.c);
        if (var34 != null && var34 != 0) {
            // jump to target [offset -45]
        }
        return 0;
        boolean var39 = var34.c.equals(p4.c);
        if (var39 != null && var39 != 0) {
            // jump to target [offset -56]
        }
        return 0;
        if (p1.d == null || p1.d == 0) {
            // jump to target [offset 25]
        }
        Iterator var47 = p1.d.iterator();
        boolean var48 = var47.hasNext();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 15]
        }
        Object var52 = var47.next();
        boolean var53 = var52.a(p0, p4);
        if (var53 != null && var53 != 0) {
            // jump to target [offset -16]
        }
        return 0;
        return 1;
    }

    private void o(b$d p0) {
        boolean var1 = p0.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 34]
        }
        Integer var5 = p0.l();
        int var6 = var5.intValue();
        if (var6 != 59) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        if (var6 != 123) {
            // jump to target [offset 5]
        }
        if (var6 != 125) {
            // jump to target [offset -30]
        }
        if (0 <= 0) {
            // jump to target [offset -32]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset -36]
        }
        return;
    }

    private static void p(String p0, Object[] p1) {
        String var1 = String.format(p0, p1);
        int var2 = Log.w("CSSParser", var1);
        return;
    }

    public b$r d(String p0) {
        new b$d(p0);
        new b$d(p0).A();
        b$r var3 = this.j(new b$d(p0));
        return var3;
    }
}
