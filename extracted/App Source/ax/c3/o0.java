// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import androidx.media3.exoplayer.d1;
import ax.f3.p;
import ax.s2.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

final class o0 implements c0, c0$a {

    private final boolean[] X;
    private final IdentityHashMap Y;
    private final j Z;
    private final ArrayList n0;
    private final HashMap o0;
    private c0$a p0;
    private final c0[] q;
    private n1 q0;
    private c0[] r0;
    private c1 s0;

    public o0(j p0, long[] p1, c0[] p2) {
        super();
        this.Z = p0;
        this.q = p2;
        ArrayList var1 = new ArrayList();
        this.n0 = var1;
        HashMap var2 = new HashMap();
        this.o0 = var2;
        c1 var3 = p0.empty();
        this.s0 = var3;
        IdentityHashMap var4 = new IdentityHashMap();
        this.Y = var4;
        this.r0 = new c0[0];
        this.X = new boolean[p2.length];
        if (0 < p2.length) {
            if (r4 != 0) {
                this.X[0] = 1;
                i1 var5 = new i1(p2[0], p1[0], r1);
                this.q[0] = var5;
            }
            continue;
        }
        return;
    }

    public static List o(c0 p0) {
        List var1 = o0.s(p0);
        return var1;
    }

    private static List s(c0 p0) {
        n1 var1 = p0.r();
        x var2 = var1.d();
        return var2;
    }

    public boolean a(d1 p0) {
        boolean var1 = this.n0.isEmpty();
        if (!var1) {
            int var2 = this.n0.size();
            if (0 < var2) {
                Object var3 = this.n0.get(0);
                boolean var4 = var3.a(p0);
                continue;
            }
            return false;
        }
        boolean var5 = this.s0.a(p0);
        return var5;
    }

    public long b() {
        long var1 = this.s0.b();
        return var1;
    }

    public boolean c() {
        boolean var1 = this.s0.c();
        return var1;
    }

    public long d() {
        long var1 = this.s0.d();
        return var1;
    }

    public void e(long p0) {
        this.s0.e(p0, r3);
        return;
    }

    public void f(c1 p0) {
        this.t(p0);
        return;
    }

    public void h(c0 p0) {
        boolean var1 = this.n0.remove(p0);
        boolean var2 = this.n0.isEmpty();
        if (!var2) {
            return;
        }
        if (0 < this.q.length) {
            n1 var3 = this.q[0].r();
            continue;
        }
        if (0 < this.q.length) {
            n1 var4 = this.q[0].r();
            if (0 < var4.a) {
                k0 var5 = var4.c(0);
                if (0 < var5.a) {
                    s var6 = var5.b(0);
                    s$b var7 = var6.b();
                    StringBuilder var8 = new StringBuilder();
                    var8.append(0);
                    var8.append(":");
                    if (var6.a == null) {
                    }
                    var8.append("");
                    String var9 = var8.toString();
                    s$b var10 = var7.j0(var9);
                    s var11 = var10.P();
                    new s[var5.a][0] = var11;
                    continue;
                }
                StringBuilder var12 = new StringBuilder();
                var12.append(0);
                var12.append(":");
                var12.append(var5.b);
                String var13 = var12.toString();
                k0 var14 = new k0(var13, new s[var5.a]);
                Object var15 = this.o0.put(var14, var5);
                new k0[0][0] = var14;
                continue;
            }
            continue;
        }
        n1 var16 = new n1(new k0[0]);
        this.q0 = var16;
        Object var17 = a.e(this.p0);
        var17.h(this);
        return;
    }

    public void i(c0$a p0, long p1) {
        this.p0 = p0;
        boolean var1 = Collections.addAll(this.n0, this.q);
        if (0 < this.q.length) {
            this.q[0].i(this, p1, r6);
            continue;
        }
        return;
    }

    public void k() {
        if (0 < this.q.length) {
            this.q[0].k();
            continue;
        }
        return;
    }

    public long l(long p0) {
        long var1 = this.r0[0].l(p0, r6);
        if (1 < this.r0.length) {
            long var2 = this.r0[1].l(var1, r6);
            if (r3 == 0) {
                continue;
            }
            d.u("Unexpected child seekToUs result.");
        }
        return 0L;
    }

    public long m(long p0, w p1) {
        if (this.r0.length > 0) {
        } else {
        }
        long var1 = this.q[0].m(p0, r5, p1);
        return var1;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (0 < p0.length) {
            if (p2[0] == null) {
            } else {
                Object var1 = this.Y.get(p2[0]);
            }
            if (var1 == null) {
            } else {
                int var2 = var1.intValue();
            }
            new int[p0.length][0] = var2;
            if (p0[0] != null) {
                k0 var3 = p0[0].b();
                int var4 = var3.b.indexOf(":");
                String var5 = var3.b.substring(0, var4);
                int var6 = Integer.parseInt(var5);
                new int[p0.length][0] = var6;
            } else {
                new int[p0.length][0] = -1;
            }
            continue;
        }
        this.Y.clear();
        ArrayList var7 = new ArrayList(this.q.length);
        if (0 < this.q.length) {
            if (0 < p0.length) {
                if (new int[p0.length][0] == 0) {
                } else {
                }
                new b1[p0.length][0] = 0;
                if (new int[p0.length][0] == 0) {
                    Object var8 = a.e(p0[0]);
                    k0 var9 = var8.b();
                    Object var10 = this.o0.get(var9);
                    Object var11 = a.e(var10);
                    o0$a var12 = new o0$a(var8, var11);
                    new p[p0.length][0] = var12;
                } else {
                    new p[p0.length][0] = 0;
                }
                continue;
            }
            long var13 = this.q[0].n(new p[p0.length], p1, new b1[p0.length], p3, p4, r16);
            if (0 == 0) {
            } else {
                if (r8 != 0) { break; }
            }
            if (0 < p0.length) {
                if (new int[p0.length][0] == 0) {
                    Object var14 = a.e(new b1[p0.length][0]);
                    new b1[p0.length][0] = new b1[p0.length][0];
                    Integer var15 = Integer.valueOf(0);
                    Object var16 = this.Y.put(var14, var15);
                } else {
                    if (new int[p0.length][0] == 0) {
                        if (new b1[p0.length][0] == null) {
                        } else {
                        }
                        a.g(false);
                    }
                }
                continue;
            }
            if (0 != 0) {
                boolean var17 = var7.add(this.q[0]);
            }
            continue;
            d.u("Children enabled at different positions.");
            return 0L;
        }
        System.arraycopy(new b1[p0.length], 0, p2, 0, p0.length);
        Object[] var18 = var7.toArray(new c0[0]);
        this.r0 = var18;
        Object var19 = new Object();
        List var20 = d0.i(var7, var19);
        c1 var21 = this.Z.a(var7, var20);
        this.s0 = var21;
        return p4;
    }

    public c0 p(int p0) {
        if (this.X[p0]) {
            c0 var1 = this.q[p0].o();
            return var1;
        }
        return this.q[p0];
    }

    public long q() {
        if (0 < this.r0.length) {
            long var1 = this.r0[0].q();
            if (r15 != 0) {
                if (r15 == 0) {
                    if (0 < this.r0.length) {
                        if (this.r0[0] == this.r0[0]) {
                        } else {
                            long var2 = this.r0[0].l(var1, r11);
                            if (r18 == 0) {
                                continue;
                            }
                            d.u("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                } else {
                    if (-9223372036854775807L == 0) {
                    } else {
                        d.u("Conflicting discontinuities.");
                        return 0L;
                        if (-9223372036854775807L != 0) {
                            long var3 = this.r0[0].l(-9223372036854775807L, r8);
                            if (this.r0[0] == null) {
                            } else {
                                d.u("Unexpected child seekToUs result.");
                                return 0L;
                            }
                        }
                    }
                }
            }
            continue;
        }
        return -9223372036854775807L;
    }

    public n1 r() {
        Object var1 = a.e(this.q0);
        return var1;
    }

    public void t(c0 p0) {
        Object var1 = a.e(this.p0);
        var1.f(this);
        return;
    }

    public void v(long p0, boolean p1) {
        if (0 < this.r0.length) {
            this.r0[0].v(p0, r6, p1);
            continue;
        }
        return;
    }
}
