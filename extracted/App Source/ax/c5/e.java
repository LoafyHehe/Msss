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
        super();
        d0 var1 = new d0();
        this.a = var1;
        ArrayList var2 = new ArrayList(1);
        this.b = var2;
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        String var3 = p0.trim();
        boolean var4 = var3.isEmpty();
        t0.b((var4 ^ 1));
        if (p1 != null) {
        } else {
        }
        t0.b(false);
        if (p2 != null) {
        } else {
        }
        t0.b(false);
        if (p3 != null) {
        }
        t0.b(true);
        this.i = p0;
        this.c = p1;
        this.d = p2;
        this.e = p3;
        e$b var5 = new e$b(this);
        this.f = var5;
        boolean var6 = p2.a();
        this.h = (var6 ^ 1);
        e$a var7 = new e$a(this);
        this.g = var7;
        return;
    }

    private void A() {
        Iterator var1 = this.b.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.c();
            continue;
        }
        return;
    }

    private void B(d0 p0) {
        Iterator var1 = p0.q.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            this.y(var3, false);
            continue;
        }
        Iterator var4 = p0.X.iterator();
        boolean var5 = var4.hasNext();
        if (var5) {
            Object var6 = var4.next();
            this.y(var6, false);
            continue;
        }
        return;
    }

    private void C() {
        int var1 = this.b.size();
        if ((var1 + var1) >= 0) {
            Object var2 = this.b.get((var1 + var1));
            var2.d();
            continue;
        }
        return;
    }

    private boolean E(Iterable p0, boolean p1) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            if (p1) {
                boolean var4 = this.r(var3, true);
                if (var4) {
                    boolean var5 = this.a.add(var3);
                    if (var5) {
                    } else {
                        boolean var6 = this.r(var3, false);
                        if (!var6) { continue; }
                        boolean var7 = this.a.remove(var3);
                        if (!var7) { continue; }
                    }
                }
            }
            if (1 != 0) {
                this.y(var3, p1);
            }
            continue;
        }
        return false;
    }

    private boolean r(Object p0, boolean p1) {
        boolean var1 = this.d.c(p0, p1);
        return var1;
    }

    private void s() {
        boolean var1 = this.j();
        if (!var1) {
            return;
        }
        d0 var2 = this.u();
        this.B(var2);
        this.z();
        return;
    }

    private d0 u() {
        this.j = null;
        t var1 = new t();
        boolean var2 = this.j();
        if (var2) {
            this.v(var1);
            this.a.clear();
        }
        return var1;
    }

    private void x(int p0, int p1) {
        boolean var1 = this.k();
        if (!var1) {
            int var2 = Log.e("DefaultSelectionTracker", "Ignoring attempt to extend unestablished range. Ignoring.");
            return;
        }
        if (p0 == -1) {
            StringBuilder var3 = new StringBuilder("Ignoring attempt to extend range to invalid position: ");
            var3.append(p0);
            String var4 = var3.toString();
            int var5 = Log.w("DefaultSelectionTracker", var4);
            return;
        }
        this.j.b(p0, p1);
        this.z();
        return;
    }

    private void y(Object p0, boolean p1) {
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        int var1 = this.b.size();
        if ((var1 - 1) >= 0) {
            Object var2 = this.b.get((var1 - 1));
            var2.a(p0, p1);
            continue;
        }
        return;
    }

    private void z() {
        int var1 = this.b.size();
        if ((var1 + var1) >= 0) {
            Object var2 = this.b.get((var1 + var1));
            var2.b();
            continue;
        }
        return;
    }

    public void D() {
        boolean var1 = this.a.isEmpty();
        if (var1) {
            int var2 = Log.d("DefaultSelectionTracker", "Ignoring onDataSetChange. No active selection.");
            return;
        }
        this.a.e();
        this.C();
        Iterator var3 = this.a.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            int var6 = this.c.b(var5);
            if (var6 != -1) {
                boolean var7 = this.r(var5, true);
                if (!var7) {
                } else {
                    int var8 = this.b.size();
                    if ((var8 - 1) < 0) { continue; }
                    Object var9 = this.b.get((var8 - 1));
                    var9.a(var5, true);
                    continue;
                }
            }
            if (0 == 0) {
                ArrayList var10 = new ArrayList();
            }
            boolean var11 = var10.add(var5);
            continue;
        }
        if (0 != 0) {
            int var12 = 0.size();
            if (0 < var12) {
                Object var13 = 0.get(0);
                boolean var14 = this.e(var13);
                continue;
            }
        }
        this.z();
        return;
    }

    public void F(int p0, int p1, boolean p2) {
        if (p1 >= p0) {
        } else {
        }
        t0.b(false);
        if (p0 <= p1) {
            Object var1 = this.c.a(p0);
            if (var1 == null) {
            } else {
                if (p2) {
                    boolean var2 = this.r(var1, true);
                    if (!var2) { break; }
                    boolean var3 = this.a.q.contains(var1);
                    if (var3) { break; }
                    boolean var4 = this.a.X.add(var1);
                } else {
                    boolean var5 = this.a.X.remove(var1);
                }
                this.y(var1, p2);
            }
            continue;
        }
        this.z();
        return;
    }

    public void G(int p0, int p1, boolean p2) {
        if (p1 >= p0) {
        } else {
        }
        t0.b(false);
        if (p0 <= p1) {
            Object var1 = this.c.a(p0);
            if (var1 == null) {
            } else {
                if (p2) {
                    boolean var2 = this.n(var1);
                } else {
                    boolean var3 = this.e(var1);
                }
            }
            continue;
        }
        return;
    }

    public void a(i0$b p0) {
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        boolean var1 = this.b.add(p0);
        return;
    }

    public boolean b() {
        boolean var1 = this.j();
        if (!var1) {
            boolean var2 = this.k();
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public void c(int p0) {
        if (p0 != -1) {
        } else {
        }
        t0.b(false);
        Object var1 = this.c.a(p0);
        boolean var2 = this.a.contains(var1);
        t0.b(var2);
        a0 var3 = new a0(p0, this.f);
        this.j = var3;
        return;
    }

    public boolean d() {
        boolean var1 = this.j();
        if (!var1) {
            return false;
        }
        this.t();
        this.s();
        this.A();
        return true;
    }

    public boolean e(Object p0) {
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        boolean var1 = this.a.contains(p0);
        if (var1) {
            boolean var2 = this.r(p0, false);
            if (!var2) {
                return false;
            }
            boolean var3 = this.a.remove(p0);
            this.y(p0, false);
            this.z();
            boolean var4 = this.a.isEmpty();
            if (var4) {
                boolean var5 = this.k();
                if (var5) {
                    this.w();
                }
            }
            return true;
        }
        return false;
    }

    public void f(int p0) {
        if (this.h) {
            return;
        }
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
        return (var1 ^ var1);
    }

    public boolean k() {
        if (this.j != null) {
            return true;
        }
        return false;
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
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        boolean var1 = this.a.contains(p0);
        if (var1) {
            return false;
        }
        boolean var2 = this.r(p0, true);
        if (!var2) {
            return false;
        }
        if (this.h) {
            boolean var3 = this.j();
            if (var3) {
                d0 var4 = this.u();
                this.B(var4);
            }
        }
        boolean var5 = this.a.add(p0);
        this.y(p0, true);
        this.z();
        return true;
    }

    public boolean o(Iterable p0, boolean p1) {
        boolean var1 = this.E(p0, p1);
        this.z();
        return var1;
    }

    public void p(Set p0) {
        if (this.h) {
            return;
        }
        Map var1 = this.a.j(p0);
        Set var2 = var1.entrySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            Object var6 = var5.getKey();
            Object var7 = var5.getValue();
            boolean var8 = var7.booleanValue();
            this.y(var6, var8);
            continue;
        }
        this.z();
        return;
    }

    public void q(int p0) {
        Object var1 = this.c.a(p0);
        boolean var2 = this.a.contains(var1);
        if (!var2) {
            Object var3 = this.c.a(p0);
            boolean var4 = this.n(var3);
            if (var4) {
            } else {
                return;
            }
        }
        this.c(p0);
        return;
    }

    public void reset() {
        boolean var1 = this.d();
        this.j = null;
        return;
    }

    public void t() {
        Iterator var1 = this.a.X.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            this.y(var3, false);
            continue;
        }
        this.a.e();
        return;
    }

    public void v(t p0) {
        p0.g(this.a);
        return;
    }

    public void w() {
        this.j = null;
        this.t();
        return;
    }
}
