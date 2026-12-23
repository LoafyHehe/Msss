// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Set;

final class n {

    private final n$b a;
    private final p b;
    private final i0$c c;
    private final List d;
    private final SparseArray e;
    private final List f;
    private final List g;
    private final SparseBooleanArray h;
    private final Set i;
    private Point j;
    private n$e k;
    private n$e l;
    private boolean m;
    private int n;
    private final RecyclerView$t o;

    public n(n$b p0, p p1, i0$c p2) {
        new Object();
        new ArrayList();
        new Object().d = new ArrayList();
        new SparseArray();
        new Object().e = new SparseArray();
        new ArrayList();
        new Object().f = new ArrayList();
        new ArrayList();
        new Object().g = new ArrayList();
        new SparseBooleanArray();
        new Object().h = new SparseBooleanArray();
        new LinkedHashSet();
        new Object().i = new LinkedHashSet();
        new Object().n = -1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new n$a(new Object());
        new Object().o = new n$a(new Object());
        p0.a(new n$a(new Object()));
        return;
    }

    private boolean b(n$e p0, n$e p1) {
        boolean var1 = this.h(p0.a, p1.a);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        boolean var5 = this.h(p0.b, p1.b);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean c(Object p0) {
        boolean var1 = this.c.c(p0, 1);
        return var1;
    }

    private Rect d() {
        new Rect();
        n$d var2 = this.n(this.k.a, this.l.a);
        int var3 = this.i(var2, this.f, 1);
        new Rect().left = var3;
        n$d var5 = this.m(this.k.a, this.l.a);
        int var6 = this.i(var5, this.f, 0);
        new Rect().right = var6;
        n$d var8 = this.n(this.k.b, this.l.b);
        int var9 = this.i(var8, this.g, 1);
        new Rect().top = var9;
        n$d var11 = this.m(this.k.b, this.l.b);
        int var12 = this.i(var11, this.g, 0);
        new Rect().bottom = var12;
        return new Rect();
    }

    private int e() {
        n$d var1 = this.n(this.k.b, this.l.b);
        boolean var2 = this.k.b.equals(var1);
        n$d var3 = this.n(this.k.a, this.l.a);
        boolean var4 = this.k.a.equals(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        return var2;
    }

    private void f() {
        boolean var1 = this.b(this.l, this.k);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        Rect var5 = this.d();
        this.z(var5);
        return;
        this.i.clear();
        this.n = -1;
        return;
    }

    private boolean h(n$d p0, n$d p1) {
        if (p0.q != 1) {
            // jump to target [offset 7]
        }
        if (p1.q != 1) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0.q != null && p0.q != 0) {
            // jump to target [offset 7]
        }
        if (p1.q != null && p1.q != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0.q != 2) {
            // jump to target [offset 27]
        }
        if (p1.q != 2) {
            // jump to target [offset 23]
        }
        boolean var21 = p0.X.equals(p1.X);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        boolean var25 = p0.Y.equals(p1.Y);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private int i(n$d p0, List p1, boolean p2) {
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 43]
        }
        if (p0.q == 1) {
            // jump to target [offset 31]
        }
        if (p0.q == 2) {
            // jump to target [offset 16]
        }
        if (p0.q != 3) {
            // jump to target [offset 7]
        }
        return p0.X.q;
        u.p("Invalid coordinate value.");
        return 0;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 7]
        }
        return "Invalid coordinate value.".Y.q;
        return "Invalid coordinate value.".Y.q.X.X;
        Object var21 = 3.get(0);
        return var21.q;
        int var23 = 3.size();
        Object var24 = 3.get(var23);
        return var24.X;
    }

    private boolean k() {
        int var1 = this.f.size();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        int var5 = this.g.size();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean l(int p0, int p1, int p2, int p3, int p4, int p5) {
        int var1 = this.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 33]
        }
        if (var1 == 1) {
            // jump to target [offset 25]
        }
        if (var1 == 2) {
            // jump to target [offset 16]
        }
        if (var1 != 3) {
            // jump to target [offset 6]
        }
        if (p3 != p5) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        u.p("Invalid corner type.");
        return 0;
        if (0 != p2) {
            // jump to target [offset 5]
        }
        if (p3 != p4) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (0 != 2) {
            // jump to target [offset 5]
        }
        if (p3 != p5) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (0 != 2) {
            // jump to target [offset 5]
        }
        if (p3 != p4) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private n$d m(n$d p0, n$d p1) {
        int var1 = p0.c(p1);
        if (var1 <= 0) {
            // jump to target [offset 3]
        }
        return p0;
        return p1;
    }

    private n$d n(n$d p0, n$d p1) {
        int var1 = p0.c(p1);
        if (var1 >= 0) {
            // jump to target [offset 3]
        }
        return p0;
        return p1;
    }

    private void o() {
        Iterator var1 = this.d.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        Object var6 = var1.next();
        var6.a(this.i);
        return;
    }

    private void r(Rect p0, int p1) {
        int var1 = this.f.size();
        int var2 = this.a.h();
        if (var1 == var2) {
            // jump to target [offset 16]
        }
        new n$c(p0.left, p0.right);
        this.s(this.f, new n$c(p0.left, p0.right));
        new n$c(p0.top, p0.bottom);
        this.s(this.g, new n$c(p0.top, p0.bottom));
        Object var10 = this.e.get(p0.left);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 14]
        }
        new SparseIntArray();
        this.e.put(p0.left, new SparseIntArray());
        new SparseIntArray().put(p0.top, p1);
        return;
    }

    private void s(List p0, n$c p1) {
        int var1 = Collections.binarySearch(p0, p1);
        if (var1 >= 0) {
            // jump to target [offset 6]
        }
        p0.add(var1, p1);
        return;
    }

    private void t() {
        int var1 = this.a.i();
        if (0 >= var1) {
            // jump to target [offset 50]
        }
        int var5 = this.a.g(0);
        boolean var6 = this.a.j(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 33]
        }
        boolean var10 = this.c.b(var5, 1);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 24]
        }
        boolean var14 = this.h.get(var5);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 16]
        }
        this.h.put(var5, 1);
        Rect var19 = this.a.f(0);
        this.r(var19, var5);
        return;
    }

    private void x() {
        boolean var1 = this.k();
        t0.f(0, var1);
        n$e var3 = this.g(this.j);
        this.l = var3;
        boolean var5 = var3.equals(this.l);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.f();
        this.o();
        return;
    }

    private void y(int p0, int p1, int p2, int p3) {
        this.i.clear();
        if (p0 > p1) {
            // jump to target [offset 91]
        }
        Object var5 = this.f.get(p0);
        Object var6 = this.e.get(var5.q);
        if (p2 > p3) {
            // jump to target [offset 63]
        }
        Object var10 = this.g.get(p2);
        int var11 = var6.get(var10.q, -1);
        if (var11 == -1) {
            // jump to target [offset 35]
        }
        Object var15 = this.b.a(var11);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        boolean var19 = this.c(var15);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 7]
        }
        boolean var23 = this.i.add(var15);
        boolean var24 = this.l(p0, p0, p1, p2, p2, p3);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 9]
        }
        this.n = var11;
        return;
    }

    private void z(Rect p0) {
        new n$c(p0.left, p0.left);
        int var2 = Collections.binarySearch(this.f, new n$c(p0.left, p0.left));
        if (var2 < 0) {
            // jump to target [offset 4]
        }
        t0.c(0, "Rect doesn't intesect any known column.");
        int var7 = this.f.size();
        if (var2 >= var7) {
            // jump to target [offset 22]
        }
        Object var11 = this.f.get(var2);
        if (var11.q > p0.right) {
            // jump to target [offset 8]
        }
        new n$c(p0.top, p0.top);
        int var16 = Collections.binarySearch(this.g, new n$c(p0.top, p0.top));
        if (var16 >= 0) {
            // jump to target [offset 6]
        }
        this.n = -1;
        return;
        int var22 = this.g.size();
        if (var16 >= var22) {
            // jump to target [offset 22]
        }
        Object var26 = this.g.get(var16);
        if (var26.q > -1.bottom) {
            // jump to target [offset 8]
        }
        this.y(var2, var2, var16, var16);
        return;
    }

    public void a(n$f p0) {
        boolean var1 = this.d.add(p0);
        return;
    }

    public n$e g(Point p0) {
        boolean var1 = this.f.isEmpty();
        t0.f("Column bounds not established.", var1);
        boolean var3 = this.g.isEmpty();
        t0.f("Row bounds not established.", var3);
        new n$d(this.f, p0.x);
        new n$d(this.g, p0.y);
        new n$e(new n$d(this.f, p0.x), new n$d(this.g, p0.y));
        return new n$e(new n$d(this.f, p0.x), new n$d(this.g, p0.y));
    }

    public int j() {
        return this.n;
    }

    public void p() {
        this.d.clear();
        this.a.k(this.o);
        return;
    }

    public void q(RecyclerView p0, int p1, int p2) {
        if (this.m != null && this.m != 0) {
            // jump to target [offset 3]
        }
        this.j.x = this.j.x;
        this.j.y = this.j.y;
        this.t();
        boolean var7 = this.k();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 5]
        }
        this.x();
        return;
    }

    public void u(Point p0) {
        Point var1 = this.a.e(p0);
        this.j = var1;
        boolean var3 = this.k();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 5]
        }
        this.x();
        return;
    }

    public void v(Point p0) {
        this.t();
        boolean var2 = this.k();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.m = 1;
        Point var8 = this.a.e(p0);
        this.j = var8;
        n$e var10 = this.g(var8);
        this.k = var10;
        n$e var12 = this.g(this.j);
        this.l = var12;
        this.f();
        this.o();
        return;
    }

    public void w() {
        this.m = 0;
        return;
    }
}
