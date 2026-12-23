// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import java.util.List;
import java.util.Set;

public class e extends i0 implements c0 {

    private final d0 a;
    private final List b;
    private final p c;
    private final i0$c d;
    private final j0 e;
    private final e$b f;
    private final e$a g;
    private final boolean h;
    private final String i;
    private a0 j;

    public e(String p0, p p1, i0$c p2, j0 p3) {
        new i0();
        new d0();
        new i0().a = new d0();
        new ArrayList(1);
        new i0().b = new ArrayList(1);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        String var10 = p0.trim();
        boolean var11 = var10.isEmpty();
        t0.b(var11);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        new i0().i = p0;
        new i0().c = p1;
        new i0().d = p2;
        new i0().e = p3;
        new e$b(new i0());
        new i0().f = new e$b(new i0());
        boolean var31 = p2.a();
        new i0().h = var31;
        new e$a(new i0());
        new i0().g = new e$a(new i0());
        return;
    }

    private void A() {
        Iterator var1 = this.b.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        Object var6 = var1.next();
        var6.c();
        return;
    }

    private void B(d0 p0) {
        Iterator var1 = p0.q.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 10]
        }
        Object var6 = var1.next();
        this.y(var6, 0);
        Iterator var8 = p0.X.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 10]
        }
        Object var13 = var8.next();
        this.y(var13, 0);
        return;
    }

    private void C() {
        int var1 = this.b.size();
        if (var1 < 0) {
            // jump to target [offset 16]
        }
        Object var5 = this.b.get(var1);
        var5.d();
        return;
    }

    private boolean E(Iterable p0, boolean p1) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 47]
        }
        Object var6 = var1.next();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 19]
        }
        boolean var10 = this.r(var6, 1);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        boolean var14 = this.a.add(var6);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        boolean var18 = this.r(var6, 0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset -6]
        }
        boolean var22 = this.a.remove(var6);
        if (var22 == null || var22 == 0) {
            // jump to target [offset -14]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        this.y(var6, p1);
        return 0;
    }

    private boolean r(Object p0, boolean p1) {
        boolean var1 = this.d.c(p0, p1);
        return var1;
    }

    private void s() {
        boolean var1 = this.j();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        d0 var6 = this.u();
        this.B(var6);
        this.z();
        return;
    }

    private d0 u() {
        this.j = 0;
        new t();
        boolean var3 = this.j();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 10]
        }
        this.v(new t());
        this.a.clear();
        return new t();
    }

    private void x(int p0, int p1) {
        boolean var1 = this.k();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        int var5 = Log.e("DefaultSelectionTracker", "Ignoring attempt to extend unestablished range. Ignoring.");
        return;
        if ("Ignoring attempt to extend unestablished range. Ignoring." != -1) {
            // jump to target [offset 20]
        }
        new StringBuilder("Ignoring attempt to extend range to invalid position: ");
        StringBuilder var11 = new StringBuilder("Ignoring attempt to extend range to invalid position: ").append("Ignoring attempt to extend unestablished range. Ignoring.");
        String var12 = new StringBuilder("Ignoring attempt to extend range to invalid position: ").toString();
        int var13 = Log.w("DefaultSelectionTracker", var12);
        return;
        this.j.b(var12, new StringBuilder("Ignoring attempt to extend range to invalid position: "));
        this.z();
        return;
    }

    private void y(Object p0, boolean p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        int var5 = this.b.size();
        if (var5 < 0) {
            // jump to target [offset 16]
        }
        Object var9 = this.b.get(var5);
        var9.a(p0, p1);
        return;
    }

    private void z() {
        int var1 = this.b.size();
        if (var1 < 0) {
            // jump to target [offset 16]
        }
        Object var5 = this.b.get(var1);
        var5.b();
        return;
    }

    public void D() {
        boolean var1 = this.a.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        int var5 = Log.d("DefaultSelectionTracker", "Ignoring onDataSetChange. No active selection.");
        return;
        this.a.e();
        this.C();
        Iterator var9 = this.a.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 57]
        }
        Object var14 = var9.next();
        int var15 = this.c.b(var14);
        if (var15 == -1) {
            // jump to target [offset 33]
        }
        boolean var19 = this.r(var14, 1);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        int var23 = this.b.size();
        if (var23 < 0) {
            // jump to target [offset -34]
        }
        Object var27 = this.b.get(var23);
        var27.a(var14, 1);
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        boolean var33 = new ArrayList().add(var14);
        if (new ArrayList() == null || new ArrayList() == 0) {
            // jump to target [offset 19]
        }
        int var37 = new ArrayList().size();
        if (0 >= var37) {
            // jump to target [offset 12]
        }
        Object var41 = new ArrayList().get(0);
        boolean var42 = this.e(var41);
        this.z();
        return;
    }

    public void F(int p0, int p1, boolean p2) {
        if (p1 < p0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p0 > p1) {
            // jump to target [offset 50]
        }
        Object var8 = this.c.a(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 26]
        }
        boolean var15 = this.r(var8, 1);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 30]
        }
        boolean var19 = this.a.q.contains(var8);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 20]
        }
        boolean var23 = this.a.X.add(var8);
        boolean var24 = this.a.X.remove(var8);
        this.y(var8, p2);
        this.z();
        return;
    }

    public void G(int p0, int p1, boolean p2) {
        if (p1 < p0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p0 > p1) {
            // jump to target [offset 23]
        }
        Object var8 = this.c.a(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 6]
        }
        boolean var15 = this.n(var8);
        boolean var16 = this.e(var8);
        return;
    }

    public void a(i0$b p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        boolean var5 = this.b.add(p0);
        return;
    }

    public boolean b() {
        boolean var1 = this.j();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = this.k();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void c(int p0) {
        if (p0 == -1) {
            // jump to target [offset 4]
        }
        t0.b(0);
        Object var5 = this.c.a(p0);
        boolean var6 = this.a.contains(var5);
        t0.b(var6);
        new a0(p0, this.f);
        this.j = new a0(p0, this.f);
        return;
    }

    public boolean d() {
        boolean var1 = this.j();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        this.t();
        this.s();
        this.A();
        return 1;
    }

    public boolean e(Object p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        boolean var5 = this.a.contains(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 38]
        }
        boolean var9 = this.r(p0, 0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var14 = this.a.remove(p0);
        this.y(p0, 0);
        this.z();
        boolean var17 = this.a.isEmpty();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 11]
        }
        boolean var21 = this.k();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 5]
        }
        this.w();
        return 1;
        return 0;
    }

    public void f(int p0) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 3]
        }
        return;
        this.x(p0, 1);
        return;
    }

    public void g(int p0) {
        this.x(p0, 0);
        return;
    }

    public RecyclerView$h h() {
        return this.g;
    }

    public d0 i() {
        return this.a;
    }

    public boolean j() {
        boolean var1 = this.a.isEmpty();
        return var1;
    }

    public boolean k() {
        if (this.j == null || this.j == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean l(Object p0) {
        boolean var1 = this.a.contains(p0);
        return var1;
    }

    public void m() {
        this.a.i();
        this.z();
        return;
    }

    public boolean n(Object p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        boolean var5 = this.a.contains(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var10 = this.r(p0, 1);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.h == null || this.h == 0) {
            // jump to target [offset 15]
        }
        boolean var18 = this.j();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 9]
        }
        d0 var22 = this.u();
        this.B(var22);
        boolean var24 = this.a.add(p0);
        this.y(p0, 1);
        this.z();
        return 1;
    }

    public boolean o(Iterable p0, boolean p1) {
        boolean var1 = this.E(p0, p1);
        this.z();
        return var1;
    }

    public void p(Set p0) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 3]
        }
        return;
        Map var5 = this.a.j(p0);
        Set var6 = var5.entrySet();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 26]
        }
        Object var12 = var7.next();
        Object var13 = var12.getKey();
        Object var14 = var12.getValue();
        boolean var15 = var14.booleanValue();
        this.y(var13, var15);
        this.z();
        return;
    }

    public void q(int p0) {
        Object var1 = this.c.a(p0);
        boolean var2 = this.a.contains(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 16]
        }
        Object var6 = this.c.a(p0);
        boolean var7 = this.n(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.c(p0);
        return;
    }

    public void reset() {
        boolean var1 = this.d();
        this.j = 0;
        return;
    }

    public void t() {
        Iterator var1 = this.a.X.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        Object var6 = var1.next();
        this.y(var6, 0);
        this.a.e();
        return;
    }

    public void v(t p0) {
        p0.g(this.a);
        return;
    }

    public void w() {
        this.j = 0;
        this.t();
        return;
    }
}
