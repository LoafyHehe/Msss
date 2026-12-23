// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import java.nio.ByteBuffer;
import java.util.List;

class i {

    private g a;
    private String b;

    private i() {
        new Object();
        return;
    }

    private i(g p0, String p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public static void a(i p0, i p1) {
        g var1 = p0.c();
        g var2 = p0.c();
        long var3 = var1.h();
        var2.F(var3, r1);
        long var5 = var1.k();
        var2.J(var5, r1);
        long var7 = var1.l();
        var2.K(var7, r1);
        return;
    }

    public static i b(String p0, k p1) {
        new i();
        new i().b = p0;
        g var3 = g.b();
        new i().a = var3;
        var3.L(p1);
        return new i();
    }

    public static i k(g p0, List p1) {
        int var1 = p1.size();
        new StringBuilder(var1);
        int var3 = p1.size();
        if (var3 <= 0) {
            // jump to target [offset 32]
        }
        int var7 = p1.size();
        if (var7 < 0) {
            // jump to target [offset 14]
        }
        Object var11 = p1.get(var7);
        var11.g(new StringBuilder(var1));
        String var13 = new StringBuilder(var1).toString();
        new i(p0, var13);
        return new i(p0, var13);
        new i(p0, 0);
        return new i(p0, 0);
    }

    public g c() {
        return this.a;
    }

    public int d() {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 18]
        }
        int var4 = this.b.length();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        return r1;
        return r2;
        return 1;
    }

    public long e() {
        long var1 = this.a.i();
        return var1;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        boolean var1 = TextUtils.isEmpty(this.b);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return this.b;
        k var6 = this.a.m();
        String var7 = var6.b();
        String[] var8 = var7.split(".");
        if (r3 != 2) {
            // jump to target [offset 7]
        }
        boolean var12 = this.a.z();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 6]
        }
        String var16 = var8[idx].toLowerCase();
        boolean var17 = this.a.y();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 6]
        }
        String var21 = "".toLowerCase();
        boolean var22 = var21.isEmpty();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 6]
        }
        String var26 = d.s(var16, ".", var21);
        return var26;
    }

    public String h() {
        k var1 = this.a.m();
        String var2 = var1.toString();
        return var2;
    }

    public long i() {
        long var1 = this.a.n();
        return var1;
    }

    public boolean j() {
        boolean var1 = this.a.t();
        return var1;
    }

    public void l(ByteBuffer p0) {
        boolean var1 = TextUtils.isEmpty(this.b);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 49]
        }
        k var5 = this.a.m();
        byte var6 = var5.a();
        int var7 = this.d();
        g var8 = g.a(this.b, r4, var6, var7, 1);
        var8.E(p0);
        if (r2 <= 0) {
            // jump to target [offset 16]
        }
        g var13 = g.a(this.b, r4, var6, r2, 0);
        var13.E(p0);
        this.a.E(p0);
        return;
    }

    public void m() {
        this.a.G();
        return;
    }

    public void n(long p0) {
        this.a.H(p0, r3);
        return;
    }

    public void o() {
        long var1 = System.currentTimeMillis();
        this.a.J(var1, r2);
        return;
    }

    public void p() {
        long var1 = System.currentTimeMillis();
        this.a.K(var1, r2);
        return;
    }

    public void q(String p0, k p1) {
        this.b = p0;
        this.a.L(p1);
        return;
    }

    public void r(long p0) {
        this.a.M(p0, r3);
        return;
    }

    public String toString() {
        new StringBuilder("[FatLfnDirectoryEntry getName()=");
        String var2 = this.g();
        String var3 = d.e(new StringBuilder("[FatLfnDirectoryEntry getName()="), var2, "]");
        return var3;
    }
}
