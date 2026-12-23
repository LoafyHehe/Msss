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
        super();
        ArrayList var1 = new ArrayList();
        this.d = var1;
        SparseArray var2 = new SparseArray();
        this.e = var2;
        ArrayList var3 = new ArrayList();
        this.f = var3;
        ArrayList var4 = new ArrayList();
        this.g = var4;
        SparseBooleanArray var5 = new SparseBooleanArray();
        this.h = var5;
        LinkedHashSet var6 = new LinkedHashSet();
        this.i = var6;
        this.n = -1;
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        if (p1 != null) {
        } else {
        }
        t0.b(false);
        if (p2 != null) {
        }
        t0.b(true);
        this.a = p0;
        this.b = p1;
        this.c = p2;
        n$a var7 = new n$a(this);
        this.o = var7;
        p0.a(var7);
        return;
    }

    private boolean b(n$e p0, n$e p1) {
        boolean var1 = this.h(p0.a, p1.a);
        if (var1) {
            boolean var2 = this.h(p0.b, p1.b);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    private boolean c(Object p0) {
        boolean var1 = this.c.c(p0, true);
        return var1;
    }

    private Rect d() {
        Rect var1 = new Rect();
        n$d var2 = this.n(this.k.a, this.l.a);
        int var3 = this.i(var2, this.f, true);
        var1.left = var3;
        n$d var4 = this.m(this.k.a, this.l.a);
        int var5 = this.i(var4, this.f, false);
        var1.right = var5;
        n$d var6 = this.n(this.k.b, this.l.b);
        int var7 = this.i(var6, this.g, true);
        var1.top = var7;
        n$d var8 = this.m(this.k.b, this.l.b);
        int var9 = this.i(var8, this.g, false);
        var1.bottom = var9;
        return var1;
    }

    private int e() {
        n$d var1 = this.n(this.k.b, this.l.b);
        boolean var2 = this.k.b.equals(var1);
        n$d var3 = this.n(this.k.a, this.l.a);
        boolean var4 = this.k.a.equals(var3);
        if (var4) {
            return (var2 ^ var2);
        }
        return ((var2 ^ var2) | (var2 ^ var2));
    }

    private void f() {
        boolean var1 = this.b(this.l, this.k);
        if (var1) {
            Rect var2 = this.d();
            this.z(var2);
            return;
        }
        this.i.clear();
        this.n = -1;
        return;
    }

    private boolean h(n$d p0, n$d p1) {
        if (p0.q == 1) {
            if (p1.q == 1) {
                return false;
            }
        }
        if (p0.q == 0) {
            if (p1.q == 0) {
                return false;
            }
        }
        if (p0.q == 2) {
            if (p1.q == 2) {
                boolean var1 = p0.X.equals(p1.X);
                if (var1) {
                    boolean var2 = p0.Y.equals(p1.Y);
                    if (var2) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private int i(n$d p0, List p1, boolean p2) {
        if (p0.q != 0) {
            if (p0.q != 1) {
                if (p0.q != 2) {
                    if (p0.q == 3) {
                        return p0.X.q;
                    }
                    u.p("Invalid coordinate value.");
                    return 0;
                }
                if (p2) {
                    return p0.Y.q;
                }
                return p0.X.X;
            }
            Object var1 = p1.get(0);
            return var1.q;
        }
        int var2 = p1.size();
        Object var3 = p1.get((var2 - 1));
        return var3.X;
    }

    private boolean k() {
        int var1 = this.f.size();
        if (var1 != 0) {
            int var2 = this.g.size();
            if (var2 == 0) {
            } else {
                return false;
            }
        }
        return true;
    }

    private boolean l(int p0, int p1, int p2, int p3, int p4, int p5) {
        int var1 = this.e();
        if (var1 != 0) {
            if (var1 != 1) {
                if (var1 != 2) {
                    if (var1 == 3) {
                        if (p3 == p5) {
                            return true;
                        }
                        return false;
                    }
                    u.p("Invalid corner type.");
                    return false;
                }
                if (p0 == p2) {
                    if (p3 == p4) {
                        return true;
                    }
                }
                return false;
            }
            if (p0 == p1) {
                if (p3 == p5) {
                    return true;
                }
            }
            return false;
        }
        if (p0 == p1) {
            if (p3 == p4) {
                return true;
            }
        }
        return false;
    }

    private n$d m(n$d p0, n$d p1) {
        int var1 = p0.c(p1);
        if (var1 > 0) {
            return p0;
        }
        return p1;
    }

    private n$d n(n$d p0, n$d p1) {
        int var1 = p0.c(p1);
        if (var1 < 0) {
            return p0;
        }
        return p1;
    }

    private void o() {
        Iterator var1 = this.d.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.a(this.i);
            continue;
        }
        return;
    }

    private void r(Rect p0, int p1) {
        int var1 = this.f.size();
        int var2 = this.a.h();
        if (var1 != var2) {
            n$c var3 = new n$c(p0.left, p0.right);
            this.s(this.f, var3);
        }
        n$c var4 = new n$c(p0.top, p0.bottom);
        this.s(this.g, var4);
        Object var5 = this.e.get(p0.left);
        if (var5 == null) {
            SparseIntArray var6 = new SparseIntArray();
            this.e.put(p0.left, var6);
        }
        var6.put(p0.top, p1);
        return;
    }

    private void s(List p0, n$c p1) {
        int var1 = Collections.binarySearch(p0, p1);
        if (var1 < 0) {
            p0.add((~var1), p1);
        }
        return;
    }

    private void t() {
        int var1 = this.a.i();
        if (0 < var1) {
            int var2 = this.a.g(0);
            boolean var3 = this.a.j(var2);
            if (var3) {
                boolean var4 = this.c.b(var2, true);
                if (var4) {
                    boolean var5 = this.h.get(var2);
                    if (!var5) {
                        this.h.put(var2, true);
                        Rect var6 = this.a.f(0);
                        this.r(var6, var2);
                    }
                }
            }
            continue;
        }
        return;
    }

    private void x() {
        boolean var1 = this.k();
        t0.f(null, (var1 ^ var1));
        n$e var2 = this.g(this.j);
        this.l = var2;
        boolean var3 = var2.equals(this.l);
        if (var3) {
            return;
        }
        this.f();
        this.o();
        return;
    }

    private void y(int p0, int p1, int p2, int p3) {
        this.i.clear();
        if (p0 <= p1) {
            Object var1 = this.f.get(p0);
            Object var2 = this.e.get(var1.q);
            if (p2 <= p3) {
                Object var3 = this.g.get(p2);
                int var4 = var2.get(var3.q, -1);
                if (var4 != -1) {
                    Object var5 = this.b.a(var4);
                    if (var5 != null) {
                        boolean var6 = this.c(var5);
                        if (var6) {
                            boolean var7 = this.i.add(var5);
                        }
                    }
                    boolean var8 = this.l(p0, p0, p1, p2, p2, p3);
                    if (!var8) { break; }
                    this.n = var4;
                } else {
                }
                continue;
            }
            continue;
        }
        return;
    }

    private void z(Rect p0) {
        n$c var1 = new n$c(p0.left, p0.left);
        int var2 = Collections.binarySearch(this.f, var1);
        if (var2 >= 0) {
        } else {
        }
        t0.c(false, "Rect doesn't intesect any known column.");
        int var3 = this.f.size();
        if (var2 < var3) {
            Object var4 = this.f.get(var2);
            if (var4.q <= p0.right) {
                continue;
            }
        }
        n$c var5 = new n$c(p0.top, p0.top);
        int var6 = Collections.binarySearch(this.g, var5);
        if (var6 < 0) {
            this.n = -1;
            return;
        }
        int var7 = this.g.size();
        if (var6 < var7) {
            Object var8 = this.g.get(var6);
            if (var8.q <= p0.bottom) {
                continue;
            }
        }
        this.y(var2, var2, var6, var6);
        return;
    }

    public void a(n$f p0) {
        boolean var1 = this.d.add(p0);
        return;
    }

    public n$e g(Point p0) {
        boolean var1 = this.f.isEmpty();
        t0.f("Column bounds not established.", (var1 ^ var1));
        boolean var2 = this.g.isEmpty();
        t0.f("Row bounds not established.", (var2 ^ var2));
        n$d var3 = new n$d(this.f, p0.x);
        n$d var4 = new n$d(this.g, p0.y);
        n$e var5 = new n$e(var3, var4);
        return var5;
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
        if (!this.m) {
        } else {
            this.j.x = (this.j.x + p1);
            this.j.y = (this.j.y + p2);
            this.t();
            boolean var1 = this.k();
            if (!var1) {
                this.x();
            }
        }
        return;
    }

    public void u(Point p0) {
        Point var1 = this.a.e(p0);
        this.j = var1;
        boolean var2 = this.k();
        if (!var2) {
            this.x();
        }
        return;
    }

    public void v(Point p0) {
        this.t();
        boolean var1 = this.k();
        if (var1) {
            return;
        }
        this.m = true;
        Point var2 = this.a.e(p0);
        this.j = var2;
        n$e var3 = this.g(var2);
        this.k = var3;
        n$e var4 = this.g(this.j);
        this.l = var4;
        this.f();
        this.o();
        return;
    }

    public void w() {
        this.m = false;
        return;
    }
}
