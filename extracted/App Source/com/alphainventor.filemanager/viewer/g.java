// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import androidx.media3.ui.d;
import androidx.recyclerview.widget.RecyclerView;
import ax.j2.d0;
import ax.j2.n0;
import ax.nf.x;
import ax.u4.c;

public class g {

    private final PopupWindow a;
    private final RecyclerView b;
    private final Context c;
    private final g$c d;
    private final g$e e;
    private final g$b f;
    private final c g;
    private final int h;
    private boolean i;
    private g$h j;

    public g(Context p0, g$c p1) {
        super();
        this.c = p0;
        this.d = p1;
        Resources var4 = p0.getResources();
        int var5 = var4.getDimensionPixelSize(2131165384);
        this.h = var5;
        g$e var7 = new g$e(this, p0, p1);
        this.e = var7;
        g$b var9 = new g$b(this, p0, p1);
        this.f = var9;
        Resources var11 = p0.getResources();
        c var12 = new c(var11);
        this.g = var12;
        Context var14 = this.g();
        LayoutInflater var15 = LayoutInflater.from(var14);
        View var16 = var15.inflate(2131558536, 0);
        this.b = var16;
        Context var18 = this.g();
        LinearLayoutManager var19 = new LinearLayoutManager(1);
        var16.setLayoutManager(var19);
        PopupWindow var21 = new PopupWindow(var16, -2, -2, 1);
        this.a = var21;
        if (l0.a >= 23) {
            // jump to target [offset 11]
        }
        ColorDrawable var26 = new ColorDrawable(0);
        var21.setBackgroundDrawable(var26);
        g$a var28 = new g$a(this);
        var21.setOnDismissListener(var28);
        return;
    }

    public static void a(g p0, d0 p1, g$f p2) {
        p0.m(p1, p2);
        return;
    }

    public static PopupWindow b(g p0) {
        return p0.a;
    }

    public static g$h c(g p0) {
        return p0.j;
    }

    private void e(RecyclerView$f p0, View p1) {
        this.b.setAdapter(p0);
        this.p();
        this.i = 0;
        this.a.dismiss();
        this.i = 1;
        int var6 = this.a.getHeight();
        int var7 = p1.getHeight();
        this.a.showAsDropDown(p1, 0, var6);
        return;
    }

    private x f(n0 p0, int p1) {
        x$a var1 = new x$a();
        x var2 = p0.a();
        int var3 = var2.size();
        if (0 >= var3) {
            // jump to target [offset 58]
        }
        Object var7 = var2.get(0);
        int var8 = var7.d();
        if (var8 == p1) {
            // jump to target [offset 3]
        }
        if (0 >= var7.a) {
            // jump to target [offset 37]
        }
        boolean var15 = var7.j(0);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        s var19 = var7.b(0);
        if (var19.e == null || var19.e == 0) {
            // jump to target [offset 3]
        }
        String var23 = this.g.a(var19);
        g$f var24 = new g$f(p0, 0, 0, var23);
        x$a var25 = var1.h(var24);
        x var26 = var1.k();
        return var26;
    }

    private Context g() {
        return this.c;
    }

    private void j() {
        d0 var1 = this.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        b.g("player is null when init trackselectionadapter");
        this.e.I();
        this.f.I();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 43]
        }
        boolean var11 = var1.Z(30);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 35]
        }
        boolean var15 = var1.Z(29);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        n0 var19 = var1.U();
        x var20 = this.f(var19, 1);
        this.f.P(var20);
        x var22 = this.f(var19, 3);
        this.e.O(var22);
        return;
    }

    private void m(d0 p0, g$f p1) {
        boolean var1 = p0.Z(29);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        m0 var6 = p0.j0();
        m0$c var7 = var6.I();
        k0 var8 = p1.a.a();
        Integer var9 = Integer.valueOf(p1.b);
        x var10 = x.A(var9);
        l0 var11 = new l0(var8, var10);
        m0$c var12 = var7.N(var11);
        int var13 = p1.a.d();
        m0$c var14 = var12.U(var13, 0);
        m0 var15 = var14.F();
        p0.N(var15);
        return;
    }

    private void p() {
        d var1 = this.i();
        this.b.measure(0, 0);
        int var3 = var1.getWidth();
        int var4 = this.b.getMeasuredWidth();
        int var5 = Math.min(var4, var3);
        this.a.setWidth(var5);
        int var7 = var1.getHeight();
        int var8 = this.b.getMeasuredHeight();
        int var9 = Math.min(var7, var8);
        this.a.setHeight(var9);
        return;
    }

    public void d() {
        this.i = 0;
        this.a.dismiss();
        this.i = 1;
        return;
    }

    public d0 h() {
        d0 var1 = this.d.h();
        return var1;
    }

    public d i() {
        d var1 = this.d.k();
        return var1;
    }

    public void k() {
        d0 var1 = this.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        n0 var6 = var1.U();
        x var7 = this.f(var6, 3);
        int var8 = var7.size();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 8]
        }
        b.g("no subtitle track");
        return;
        int var14 = var7.size();
        if (var14 == 1) {
            // jump to target [offset 23]
        }
        StringBuilder var18 = new StringBuilder("subtitle count : ");
        int var19 = var7.size();
        StringBuilder var20 = var18.append(var19);
        String var21 = var18.toString();
        b.g(var21);
        Object var23 = var7.get(0);
        this.m("no subtitle track", var23);
        return;
    }

    public void l() {
        d0 var1 = this.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 40]
        }
        boolean var5 = var1.Z(29);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 32]
        }
        m0 var9 = var1.j0();
        m0$c var10 = var9.I();
        m0$c var11 = var10.G(3);
        m0$c var12 = var11.M(-3);
        m0$c var13 = var12.U(3, 1);
        m0 var14 = var13.F();
        var1.N(var14);
        return;
    }

    public void n(View p0) {
        this.e(this.f, p0);
        return;
    }

    public void o(View p0, g$h p1) {
        this.e(this.e, p0);
        this.j = p1;
        return;
    }

    public void q() {
        this.j();
        return;
    }
}
