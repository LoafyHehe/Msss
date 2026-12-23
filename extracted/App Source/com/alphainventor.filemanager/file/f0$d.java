// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.f0$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;

class f0$d extends ax.q7.o {

    String h;
    int i;
    String j;
    String k;
    f0 l;
    c$a m;
    final e$a n;
    String o;
    String p;
    String q;
    boolean r;
    f0$f s;
    String t;

    public f0$d(Context p0, f0 p1, c$a p2, int p3, e$a p4) {
        super(o$e.X);
        this.l = p1;
        this.m = p2;
        this.n = p4;
        f0$j var1 = f0.J0(p0);
        ax.u6.o var2 = var1.p(p3);
        this.y(var2);
        this.r = false;
        return;
    }

    public f0$d(ax.u6.o p0, c$a p1, e$a p2) {
        super(o$e.X);
        this.m = p1;
        this.n = p2;
        this.y(p0);
        this.r = true;
        return;
    }

    private void y(ax.u6.o p0) {
        String var1 = p0.d();
        this.h = var1;
        int var2 = p0.h();
        this.i = var2;
        String var3 = p0.k();
        this.j = var3;
        String var4 = p0.g();
        this.k = var4;
        String var5 = p0.f();
        this.o = var5;
        String var6 = p0.i();
        this.p = var6;
        String var7 = p0.e();
        this.q = var7;
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        super.r();
        if (this.m != null) {
            this.m.H();
        }
        return;
    }

    public Boolean w(Object[] p0) {
        if (this.l != null) {
            this.l.i();
        }
        f0.v0();
        if (this.r) {
            if (this.q == null) {
                f0$f var1 = f0.A0(this.j, this.h, this.i);
                this.s = var1;
                if (this.l != null) {
                    this.l.j();
                }
                return Boolean.FALSE;
            } else {
                f0$f var4 = new f0$f(true, false);
                Session var5 = f0.w0(this.j, this.k, this.h, this.i, this.p, this.q, var4, this.n);
                this.s = var4;
                if (this.l != null) {
                    this.l.j();
                }
                return Boolean.FALSE;
                if (this.q != null) {
                } else {
                }
                f0$f var7 = new f0$f(false, false);
                Session var8 = f0.w0(this.j, this.k, this.h, this.i, this.p, this.q, var7, this.n);
                if (this.l != null) {
                    f0.x0(this.l, var8);
                    this.l.T0(this.j, this.k, this.h, this.i, this.p, this.q);
                    f0.y0(this.l, true);
                    if (this.o == null) {
                        String var9 = this.l.I0();
                        this.o = var9;
                    }
                    this.l.U0(this.o);
                } else {
                    var8.r();
                }
                if (this.l != null) {
                    this.l.j();
                }
                return Boolean.TRUE;
            }
        }
        String var10 = var3.getMessage();
        this.t = var10;
        if (!(var3 instanceof JSchUnknownHostKeyException)) {
            if (!(var3 instanceof JSchChangedHostKeyException)) { break; }
        }
        if (this.q != null) {
            this.s = var2;
            if (this.l != null) {
                this.l.j();
            }
            return Boolean.FALSE;
        }
        var3.printStackTrace();
        if (this.l != null) {
            this.l.j();
        }
        return Boolean.FALSE;
        if (this.l != null) {
            this.l.j();
        }
        throw var2;
    }

    public void x(Boolean p0) {
        if (this.m != null) {
            boolean var1 = TextUtils.isEmpty(this.o);
            if (!var1) {
                String var2 = h1.V(this.o);
                this.o = var2;
            }
            boolean var3 = p0.booleanValue();
            if (!var3) {
                if (this.s != null) {
                    boolean var4 = p0.booleanValue();
                    this.m.W(var4, this.s);
                    return;
                }
                boolean var5 = p0.booleanValue();
                this.m.W(var5, this.t);
                return;
            }
            boolean var6 = p0.booleanValue();
            this.m.W(var6, this.o);
        }
        return;
    }
}
