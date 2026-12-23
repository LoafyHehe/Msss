// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.q7.o;
import ax.u6.o;

class f0$d extends o {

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
        f0$j var5 = f0.J0(p0);
        o var6 = var5.p(p3);
        this.y(var6);
        this.r = 0;
        return;
    }

    public f0$d(o p0, c$a p1, e$a p2) {
        super(o$e.X);
        this.m = p1;
        this.n = p2;
        this.y(p0);
        this.r = 1;
        return;
    }

    private void y(o p0) {
        String var1 = p0.d();
        this.h = var1;
        int var3 = p0.h();
        this.i = var3;
        String var5 = p0.k();
        this.j = var5;
        String var7 = p0.g();
        this.k = var7;
        String var9 = p0.f();
        this.o = var9;
        String var11 = p0.i();
        this.p = var11;
        String var13 = p0.e();
        this.q = var13;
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
        if (this.m == null || this.m == 0) {
            // jump to target [offset 5]
        }
        this.m.H();
        return;
    }

    public Boolean w(Object[] p0) {
        if (this.l == null || this.l == 0) {
            // jump to target [offset 5]
        }
        this.l.i();
        f0.v0();
        if (this.r == null || this.r == 0) {
            // jump to target [offset 74]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 31]
        }
        f0$f var12 = f0.A0(this.j, this.h, this.i);
        this.s = var12;
        if (this.l == null || this.l == 0) {
            // jump to target [offset 5]
        }
        this.l.j();
        return Boolean.FALSE;
        f0$f var19 = new f0$f(this.i, this.h);
        Session var20 = f0.w0(this.j, this.k, this.h, this.i, this.p, this.q, var19, this.n);
        this.s = var19;
        if (this.l == null || this.l == 0) {
            // jump to target [offset 5]
        }
        this.l.j();
        return Boolean.FALSE;
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        f0$f var30 = new f0$f(0, this.h);
        Session var31 = f0.w0(this.j, this.k, this.h, this.i, this.p, this.q, var30, this.n);
        if (this.l == null || this.l == 0) {
            // jump to target [offset 47]
        }
        f0.x0(this.l, var31);
        this.l.T0(this.j, this.k, this.h, this.i, this.p, this.q);
        f0.y0(this.l, this.i);
        if (this.o != null && this.o != 0) {
            // jump to target [offset 10]
        }
        String var41 = this.l.I0();
        this.o = var41;
        this.l.U0(this.o);
        this.l.r();
        if (this.l == null || this.l == 0) {
            // jump to target [offset 5]
        }
        this.l.j();
        return Boolean.TRUE;
        String var50 = this.l.getMessage();
        this.t = var50;
        if ((this.l instanceof JSchUnknownHostKeyException) != null && (this.l instanceof JSchUnknownHostKeyException) != 0) {
            // jump to target [offset 6]
        }
        if ((this.l instanceof JSchChangedHostKeyException) == null || (this.l instanceof JSchChangedHostKeyException) == 0) {
            // jump to target [offset 18]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 14]
        }
        this.s = Boolean.TRUE;
        if (this.l == null || this.l == 0) {
            // jump to target [offset 5]
        }
        this.l.j();
        return Boolean.FALSE;
        this.l.printStackTrace();
        if (this.l == null || this.l == 0) {
            // jump to target [offset 5]
        }
        this.l.j();
        return Boolean.FALSE;
        if (this.l == null || this.l == 0) {
            // jump to target [offset 5]
        }
        this.l.j();
        throw Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.m == null || this.m == 0) {
            // jump to target [offset 61]
        }
        boolean var4 = TextUtils.isEmpty(this.o);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 10]
        }
        String var8 = h1.V(this.o);
        this.o = var8;
        boolean var10 = p0.booleanValue();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 28]
        }
        if (this.s == null || this.s == 0) {
            // jump to target [offset 12]
        }
        boolean var17 = p0.booleanValue();
        this.m.W(var17, this.s);
        return;
        boolean var20 = var17.booleanValue();
        this.m.W(var20, this.t);
        return;
        boolean var23 = var20.booleanValue();
        this.m.W(var23, this.o);
        return;
    }
}
