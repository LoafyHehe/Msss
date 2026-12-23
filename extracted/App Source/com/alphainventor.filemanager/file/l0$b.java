// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.l0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.lm.a;
import ax.q7.o;
import ax.u6.o;

class l0$b extends o {

    c$a h;
    String i;
    int j;
    String k;
    String l;
    boolean m;
    String n;
    boolean o;
    l0 p;
    Context q;
    a r;
    o s;

    public l0$b(Context p0, o p1, c$a p2) {
        super(o$e.X);
        this.h = p2;
        this.y(p1);
        this.q = p0;
        return;
    }

    public l0$b(Context p0, l0 p1, int p2, c$a p3) {
        super(o$e.X);
        this.p = p1;
        this.h = p3;
        l0$c var4 = l0.E0(p0);
        o var5 = var4.p(p2);
        this.y(var5);
        this.q = p0;
        return;
    }

    private void y(o p0) {
        this.s = p0;
        String var2 = p0.d();
        this.i = var2;
        int var4 = p0.h();
        this.j = var4;
        String var6 = p0.k();
        this.k = var6;
        String var8 = p0.g();
        this.l = var8;
        String var10 = p0.f();
        this.n = var10;
        boolean var12 = p0.o();
        this.m = var12;
        boolean var14 = p0.l();
        this.o = var14;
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
        if (this.h == null || this.h == 0) {
            // jump to target [offset 5]
        }
        this.h.H();
        return;
    }

    public Boolean w(Object[] p0) {
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.i();
        l0.O0(this.q);
        a var6 = b.b(ServerType.TYPE_COMMON, this.k, this.l, this.o, 12000L, r6);
        String var7 = l0.o0(this.s);
        boolean var8 = TextUtils.isEmpty(this.n);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 34]
        }
        String var12 = h1.V(this.n);
        boolean var13 = "/".equals(var12);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 23]
        }
        StringBuilder var17 = new StringBuilder();
        StringBuilder var18 = var17.append(var7);
        StringBuilder var19 = var17.append(var12);
        String var20 = var17.toString();
        StringBuilder var21 = new StringBuilder();
        StringBuilder var22 = var21.append(var20);
        StringBuilder var23 = var21.append("/");
        String var24 = var21.toString();
        HttpUrl var25 = HttpUrl.parse(var24);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 18]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.j();
        return Boolean.FALSE;
        int var34 = this.p.g(var24);
        this.p.b(var34);
        Logger var36 = l0.p0();
        StringBuilder var37 = new StringBuilder(this.p);
        StringBuilder var38 = var37.append(var34);
        String var39 = var37.toString();
        var36.fine(var39);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 15]
        }
        this.p.W0(var20, 0);
        this.p.U0(this.p);
        this.p.V0(var34);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.j();
        return Boolean.TRUE;
        a var52 = new a(Boolean.TRUE);
        this.r = var52;
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.j();
        return Boolean.FALSE;
        this.r = Boolean.FALSE;
        Boolean.FALSE.printStackTrace();
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.j();
        return Boolean.FALSE;
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.j();
        throw Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = p0.booleanValue();
        this.h.W(var4, this.r);
        return;
    }
}
