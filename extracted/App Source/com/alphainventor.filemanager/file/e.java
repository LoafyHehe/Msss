// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.o;
import java.util.List;
import java.util.Map;

public class e extends o {

    k h;
    private int i;
    private int j;
    private long k;
    private long l;
    private e$b m;
    private List n;
    private Map o;
    private boolean p;
    private e$c q;

    public e(e$c p0, k p1, List p2, boolean p3, e$b p4) {
        super(o$e.n0);
        HashMap var1 = new HashMap();
        this.o = var1;
        this.q = p0;
        this.h = p1;
        this.m = p4;
        this.n = p2;
        this.p = p3;
        return;
    }

    private void A(j p0, e$a p1) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p0);
        boolean var3 = var1.isEmpty();
        if (!var3) {
            Object var4 = var1.pop();
            boolean var5 = this.isCancelled();
            if (!var5) {
                if (this.q == e$c.q) {
                    boolean var6 = var4.g();
                } else {
                }
                boolean var7 = var4.isDirectory();
                if (var7) {
                    if (1 != 0) {
                        this.i = (this.i + 1);
                        p1.a = (p1.a + 1);
                        this.z();
                        List var8 = this.h.f0(var4);
                        Iterator var9 = var8.iterator();
                        boolean var10 = var9.hasNext();
                        if (!var10) { continue; }
                        Object var11 = var9.next();
                        if (this.p) {
                            boolean var12 = d0.n2(var11);
                            if (var12) {
                                continue;
                            } else {
                                Object var14 = var1.push(var11);
                                continue;
                            }
                        }
                        var13.printStackTrace();
                        continue;
                    }
                }
                long var15 = var4.i();
                this.j = (this.j + 1);
                p1.b = (p1.b + 1);
                this.k = (this.k + var15);
                p1.c = (p1.c + var15);
                this.z();
                continue;
            }
            b.j();
        }
        return;
    }

    private void z() {
        long var1 = System.currentTimeMillis();
        if (r6 > 0) {
            this.l = var1;
            this.v(new Void[0]);
        }
        return;
    }

    public Object g(Object[] p0) {
        Void var1 = this.w(p0);
        return var1;
    }

    public void o() {
        this.h.k0(false);
        return;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        this.h.n0();
        return;
    }

    public void s(Object[] p0) {
        this.y(p0);
        return;
    }

    public Void w(Void[] p0) {
        if (this.h != null) {
            boolean var1 = this.h.a();
            if (!var1) {
                i var2 = this.h.S();
                if (var2 != i.P0) {
                    i var3 = this.h.S();
                    if (var3 != i.Q0) {
                        b var4 = l.d("DIRECTORY SCAN DISCONNECTED");
                        StringBuilder var5 = new StringBuilder("location:");
                        i var6 = this.h.S();
                        var5.append(var6);
                        var5.append(",scanType:");
                        var5.append(this.q);
                        String var7 = var5.toString();
                        b var8 = var4.g(var7);
                        var8.h();
                    }
                }
            }
        }
        Iterator var9 = this.n.iterator();
        boolean var10 = var9.hasNext();
        if (var10) {
            Object var11 = var9.next();
            boolean var12 = t.T1();
            if (var12) {
                if ((var11 instanceof t)) {
                    var11.k1();
                }
            }
            boolean var13 = var11.h();
            e$a var14 = new e$a();
            this.A(var11, var14);
            String var15 = var11.H();
            Object var16 = this.o.put(var15, var14);
            continue;
        }
        this.v(new Void[0]);
        return null;
    }

    public void x(Void p0) {
        this.h.k0(false);
        this.m.a(this.i, this.j, this.k, r5, this.o);
        return;
    }

    public void y(Void[] p0) {
        this.m.b(this.i, this.j, this.k, r3);
        return;
    }
}
