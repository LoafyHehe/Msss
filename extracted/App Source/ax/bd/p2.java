// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.fd.d;
import ax.fd.i;
import ax.jq.b;
import ax.wc.q0;
import ax.zo.a;
import java.util.List;
import java.util.Map;

public final class p2 implements y1, b, a, d, q0 {

    public Object q;

    public p2(Object p0) {
        this.q = p0;
        super();
        return;
    }

    public Object a() {
        if (this.q != null) {
            Object var1 = this.q.a();
            return var1;
        }
        u.k();
        return null;
    }

    public void b(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        this.q.z(p0, p1, p2, p3, p4);
        return;
    }

    public void d(i p0) {
        Exception var1 = p0.h();
        if (var1 == null) {
            boolean var2 = p0.j();
            if (var2) {
                boolean var3 = this.q.q(null);
                return;
            }
            Object var4 = p0.i();
            this.q.f(var4);
            return;
        }
        h$a var5 = new h$a(var1);
        this.q.f(var5);
        return;
    }

    public Object e(ax.jq.c p0, ax.pp.c p1) {
        if ((p1 instanceof a)) {
            if ((p1.p0 & -2147483648) != 0) {
                p1.p0 = (p1.p0 - -2147483648);
            } else {
                a var1 = new a(this, p1);
            }
        }
        if (var1.p0 != 0) {
            if (var1.p0 == 1) {
                i.b(var1.n0);
            } else {
                d.u("call to 'resume' before 'invoke' with coroutine");
                return null;
                i.b(var1.n0);
                f var3 = var1.a();
                n var4 = new n(p0, var3);
                var1.Z = var4;
                var1.p0 = 1;
                Object var5 = this.q.i(var4, var1);
                if (var5 == a.q) {
                } else {
                }
                if (m.a == a.q) {
                    return a.q;
                }
                var4.o();
                return m.a;
                continue;
            }
        }
        var1.Z.o();
        throw var2;
    }

    public void f(int p0, String p1, List p2, boolean p3, boolean p4) {
        if ((p0 + p0) != 0) {
            if ((p0 + p0) != 1) {
                if ((p0 + p0) != 3) {
                    if ((p0 + p0) != 4) {
                        d3.m(this.q.q.o0);
                    } else {
                        if (p3) {
                            d3.m(this.q.q.o0);
                        } else {
                            if (!p4) {
                                d3.m(this.q.q.o0);
                            } else {
                                d3.m(this.q.q.o0);
                                d3.m(this.q.q.o0);
                                if (!p3) { break; }
                                d3.m(this.q.q.o0);
                                if (p4) { break; }
                                d3.m(this.q.q.o0);
                                d3.m(this.q.q.o0);
                                d3.m(this.q.q.o0);
                            }
                        }
                    }
                }
            }
        }
        int var1 = p2.size();
        if (var1 != 1) {
            if (var1 != 2) {
                if (var1 != 3) {
                    this.q.q.o0.v0.a(p1);
                    return;
                }
                Object var2 = p2.get(0);
                Object var3 = p2.get(1);
                Object var4 = p2.get(2);
                this.q.q.o0.v0.d(p1, var2, var3, var4);
                return;
            }
            Object var5 = p2.get(0);
            Object var6 = p2.get(1);
            this.q.q.o0.v0.c(p1, var5, var6);
            return;
        }
        Object var7 = p2.get(0);
        this.q.q.o0.v0.b(var7, p1);
        return;
    }

    public Object get() {
        Class var1 = this.q.q.getClass();
        Class var2 = k0.a.getClass();
        b var3 = k0.a(this.q.q);
        return var3;
    }
}
