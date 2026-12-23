// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e4.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e4;

import ax.k3.g0;
import ax.k3.o;
import ax.m2.a0;
import ax.mf.r;
import ax.z3.b;
import java.util.List;

final class o {

    private static final r d;
    private static final r e;
    private final List a;
    private int b;
    private int c;

    static {
        r var1 = r.d(58);
        o.d = var1;
        r var3 = r.d(42);
        o.e = var3;
        return;
    }

    public o() {
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        new Object().b = 0;
        return;
    }

    private void a(o p0, g0 p1) {
        new a0(8);
        byte[] var2 = new a0(8).f();
        p0.readFully(var2, 0, 8);
        int var4 = new a0(8).z();
        this.c = var4;
        int var6 = new a0(8).v();
        if (var6 == 1397048916) {
            // jump to target [offset 7]
        }
        p1.a = 0L;
        return;
        long var12 = p0.getPosition();
        p1.a = var12;
        this.b = 2;
        return;
    }

    private static int b(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("Super_SlowMotion_BGM");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = var3.equals("Super_SlowMotion_Deflickering_On");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("Super_SlowMotion_Data");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = var11.equals("Super_SlowMotion_Edit_Data");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        boolean var19 = var15.equals("SlowMotion_Data");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        a0 var23 = a0.a("Invalid SEF name", 0);
        throw var23;
        return 2817;
        return 2820;
        return 2816;
        return 2819;
        return 2192;
    }

    private void d(o p0, g0 p1) {
        long var1 = p0.getLength();
        new a0(this.c);
        byte[] var3 = new a0(this.c).f();
        p0.readFully(var3, 0, this.c);
        if (0 >= var3) {
            // jump to target [offset 64]
        }
        new a0(this.c).c0(2);
        short var9 = new a0(this.c).B();
        if (var9 == 2192) {
            // jump to target [offset 24]
        }
        if (var9 == 2816) {
            // jump to target [offset 20]
        }
        if (var9 == 2817) {
            // jump to target [offset 16]
        }
        if (var9 == 2819) {
            // jump to target [offset 12]
        }
        if (var9 == 2820) {
            // jump to target [offset 8]
        }
        new a0(this.c).c0(8);
        int var26 = new a0(this.c).z();
        int var27 = new a0(this.c).z();
        new o$a(8, this.c, r7, var27);
        boolean var29 = this.a.add(new o$a(8, this.c, r7, var27));
        boolean var30 = this.a.isEmpty();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 7]
        }
        p1.a = 0L;
        return;
        this.b = 3;
        Object var37 = this.a.get(0);
        p1.a = var37.b;
        return;
    }

    private void e(o p0, List p1) {
        long var1 = p0.getPosition();
        long var2 = p0.getLength();
        long var3 = p0.getPosition();
        new a0(r3);
        byte[] var5 = new a0(r3).f();
        p0.readFully(var5, 0, r3);
        int var7 = this.a.size();
        if (0 >= var7) {
            // jump to target [offset 73]
        }
        Object var11 = this.a.get(0);
        new a0(r3).b0(var5);
        new a0(r3).c0(4);
        int var14 = new a0(r3).z();
        String var15 = new a0(r3).J(var14);
        int var16 = o.b(var15);
        if (var16 == 2192) {
            // jump to target [offset 23]
        }
        if (var16 == 2816) {
            // jump to target [offset 26]
        }
        if (var16 == 2817) {
            // jump to target [offset 22]
        }
        if (var16 == 2819) {
            // jump to target [offset 18]
        }
        if (var16 != 2820) {
            // jump to target [offset 3]
        }
        u.k();
        return;
        b var34 = o.f(new a0(r3), 2820);
        boolean var35 = p1.add(var34);
        return;
    }

    private static b f(a0 p0, int p1) {
        new ArrayList();
        String var2 = p0.J(p1);
        List var3 = o.e.f(var2);
        int var4 = var3.size();
        if (0 >= var4) {
            // jump to target [offset 80]
        }
        Object var8 = var3.get(0);
        List var9 = o.d.f(var8);
        int var10 = var9.size();
        if (var10 != 3) {
            // jump to target [offset 55]
        }
        Object var14 = var9.get(0);
        long var15 = Long.parseLong(var14);
        Object var16 = var9.get(1);
        long var17 = Long.parseLong(var16);
        Object var18 = var9.get(2);
        int var19 = Integer.parseInt(var18);
        new b$a(var15, r8, var17, r10, r11);
        boolean var21 = new ArrayList().add(new b$a(var15, r8, var17, r10, r11));
        a0 var22 = a0.a(0, new ArrayList());
        throw var22;
        a0 var24 = a0.a(0, 0);
        throw var24;
        new b(new ArrayList());
        return new b(new ArrayList());
    }

    public int c(o p0, g0 p1, List p2) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 29]
        }
        if (this.b == 1) {
            // jump to target [offset 23]
        }
        if (this.b == 2) {
            // jump to target [offset 16]
        }
        if (this.b != 3) {
            // jump to target [offset 8]
        }
        this.e(p0, p2);
        p1.a = 0L;
        u.k();
        return 0;
        this.d(0, p1);
        this.a(0, p1);
        long var19 = 0.getLength();
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        if (0 >= 0) {
            // jump to target [offset 3]
        }
        p1.a = 0L;
        this.b = 1;
        return 1;
    }

    public void g() {
        this.a.clear();
        this.b = 0;
        return;
    }
}
