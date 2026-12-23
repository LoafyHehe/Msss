// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.lm.a;

class l0$b extends ax.q7.o {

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
    ax.u6.o s;

    public l0$b(Context p0, ax.u6.o p1, c$a p2) {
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
        l0$c var1 = l0.E0(p0);
        ax.u6.o var2 = var1.p(p2);
        this.y(var2);
        this.q = p0;
        return;
    }

    private void y(ax.u6.o p0) {
        this.s = p0;
        String var1 = p0.d();
        this.i = var1;
        int var2 = p0.h();
        this.j = var2;
        String var3 = p0.k();
        this.k = var3;
        String var4 = p0.g();
        this.l = var4;
        String var5 = p0.f();
        this.n = var5;
        boolean var6 = p0.o();
        this.m = var6;
        boolean var7 = p0.l();
        this.o = var7;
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
        if (this.h != null) {
            this.h.H();
        }
        return;
    }

    public Boolean w(Object[] p0) {
        if (this.p != null) {
            this.p.i();
        }
        l0.O0(this.q);
        a var1 = b.b(ServerType.TYPE_COMMON, this.k, this.l, this.o, 12000L, r6);
        String var2 = l0.o0(this.s);
        boolean var3 = TextUtils.isEmpty(this.n);
        if (!var3) {
            String var4 = h1.V(this.n);
            boolean var5 = "/".equals(var4);
            if (var5) { break; }
            StringBuilder var6 = new StringBuilder();
            var6.append(var2);
            var6.append(var4);
            String var7 = var6.toString();
        } else {
            StringBuilder var9 = new StringBuilder();
            var9.append(var2);
            var9.append("/");
            String var10 = var9.toString();
            HttpUrl var11 = HttpUrl.parse(var10);
            if (var11 == null) {
                if (this.p != null) {
                    this.p.j();
                }
                return Boolean.FALSE;
            } else {
                int var14 = var1.g(var10);
                var1.b(var14);
                Logger var15 = l0.p0();
                StringBuilder var16 = new StringBuilder("detected server type : ");
                var16.append(var14);
                String var17 = var16.toString();
                var15.fine(var17);
                if (this.p != null) {
                    this.p.W0(var2, null);
                    this.p.U0(var1);
                    this.p.V0(var14);
                }
                if (this.p != null) {
                    this.p.j();
                }
                return Boolean.TRUE;
                a var18 = new a(var12);
                this.r = var18;
                if (this.p != null) {
                    this.p.j();
                }
                return Boolean.FALSE;
            }
            this.r = var13;
            var13.printStackTrace();
            if (this.p != null) {
                this.p.j();
            }
            return Boolean.FALSE;
        }
        if (this.p != null) {
            this.p.j();
        }
        throw var8;
    }

    public void x(Boolean p0) {
        if (this.h != null) {
            boolean var1 = p0.booleanValue();
            this.h.W(var1, this.r);
        }
        return;
    }
}
