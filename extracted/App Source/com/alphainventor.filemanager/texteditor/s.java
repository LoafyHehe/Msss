// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import ax.cn.c0;
import ax.cn.d;
import ax.cn.f0;
import ax.cn.k0;
import ax.eo.b;

final class s {

    private final b a;
    private final View b;
    private final EditText c;
    private final TextView d;
    private final View e;
    private final View f;
    private boolean g;
    private boolean h;
    private boolean i;
    private int j;
    private final Runnable k;

    public s(Activity p0, b p1) {
        super();
        this.g = 1;
        m var3 = new m(this);
        this.k = var3;
        this.a = p1;
        View var6 = p0.findViewById(2131363023);
        this.b = var6;
        View var8 = p0.findViewById(2131363028);
        this.c = var8;
        View var10 = p0.findViewById(2131363025);
        this.d = var10;
        View var12 = p0.findViewById(2131363027);
        this.e = var12;
        View var14 = p0.findViewById(2131363026);
        this.f = var14;
        u var16 = p1.getSearcher();
        var16.o(1);
        u var18 = p1.getSearcher();
        var18.p(0);
        s$a var20 = new s$a(this);
        var8.addTextChangedListener(var20);
        n var22 = new n(this);
        var8.setOnEditorActionListener(var22);
        s$b var24 = new s$b(this);
        var12.setOnClickListener(var24);
        s$c var26 = new s$c(this);
        var14.setOnClickListener(var26);
        View var28 = p0.findViewById(2131363024);
        s$d var29 = new s$d(this);
        var28.setOnClickListener(var29);
        o var31 = new o(this);
        i0 var32 = p1.n2(c0.class, var31);
        p var33 = new p(this);
        i0 var34 = p1.n2(f0.class, var33);
        q var35 = new q(this);
        i0 var36 = p1.n2(d.class, var35);
        return;
    }

    private void A() {
        boolean var1 = this.m();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        u var6 = this.a.getSearcher();
        boolean var7 = var6.k();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        int var11 = var6.h();
        boolean var12 = var6.k();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 8]
        }
        int var16 = var6.g();
        if (this.h == null || this.h == 0) {
            // jump to target [offset 14]
        }
        Context var20 = this.c.getContext();
        String var21 = var20.getString(2131952695);
        Context var22 = this.c.getContext();
        Integer var23 = Integer.valueOf(var21);
        Integer var24 = Integer.valueOf(0);
        new Object[2][0] = var23;
        new Object[2][1] = var24;
        String var27 = var22.getString(2131952692, new Object[2]);
        this.d.setText(var27);
        if (this.g != null && this.g != 0) {
            // jump to target [offset 10]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 6]
        }
        if (0 <= 0) {
            // jump to target [offset 4]
        }
        this.e.setEnabled(0);
        if (this.g != null && this.g != 0) {
            // jump to target [offset 9]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 5]
        }
        if (0 <= 0) {
            // jump to target [offset 3]
        }
        this.f.setEnabled(1);
        return;
    }

    public static void a(s p0, f0 p1, k0 p2) {
        p0.q(p1, p2);
        return;
    }

    public static void b(s p0, d p1, k0 p2) {
        p0.r(p1, p2);
        return;
    }

    public static boolean c(s p0, TextView p1, int p2, KeyEvent p3) {
        boolean var1 = p0.n(p1, p2, p3);
        return var1;
    }

    public static void d(s p0, int p1) {
        p0.p(p1);
        return;
    }

    public static void e(s p0, c0 p1, k0 p2) {
        p0.o(p1, p2);
        return;
    }

    public static void f(s p0) {
        p0.x();
        return;
    }

    public static void g(s p0) {
        p0.s();
        return;
    }

    public static void h(s p0) {
        p0.w();
        return;
    }

    public static void i(s p0, boolean p1) {
        p0.u(p1);
        return;
    }

    private boolean l() {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 16]
        }
        u var5 = this.a.getSearcher();
        boolean var6 = var5.k();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean n(TextView p0, int p1, KeyEvent p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 20]
        }
        int var4 = p2.getKeyCode();
        if (var4 == 66) {
            // jump to target [offset 10]
        }
        int var8 = p2.getKeyCode();
        if (var8 != 160) {
            // jump to target [offset 4]
        }
        if (p1 == 3) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 14]
        }
        int var22 = p2.getAction();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 11]
        }
        int var26 = p2.getRepeatCount();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 5]
        }
        this.u(0);
        return 1;
    }

    private void o(c0 p0, k0 p1) {
        boolean var1 = this.l();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        r var6 = new r(this, this.j);
        boolean var7 = this.c.post(var6);
        return;
    }

    private void p(int p0) {
        boolean var1 = this.l();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 16]
        }
        if (this.j == p0) {
            // jump to target [offset 3]
        }
        this.h = 0;
        this.y();
        this.A();
        return;
    }

    private void q(f0 p0, k0 p1) {
        this.A();
        return;
    }

    private void r(d p0, k0 p1) {
        boolean var1 = this.l();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        this.j = this.j;
        this.h = 1;
        this.A();
        return;
    }

    private void s() {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 30]
        }
        boolean var5 = this.c.hasFocus();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 22]
        }
        Context var9 = this.c.getContext();
        Object var10 = var9.getSystemService("input_method");
        boolean var11 = var10.showSoftInput(this.c, 1);
        return;
    }

    private void t(boolean p0) {
        boolean var1 = this.a.hasFocus();
        boolean var2 = this.a.isFocusable();
        boolean var3 = this.a.isFocusableInTouchMode();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        this.a.setFocusable(0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        u var11 = this.a.getSearcher();
        boolean var12 = var11.j();
        u var13 = this.a.getSearcher();
        boolean var14 = var13.i();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        this.a.setFocusable(var2);
        this.a.setFocusableInTouchMode(var3);
        return;
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        this.a.setFocusable(var2);
        this.a.setFocusableInTouchMode(var3);
        throw this.a;
    }

    private void u(boolean p0) {
        if (this.g != null && this.g != 0) {
            // jump to target [offset 25]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 21]
        }
        u var7 = this.a.getSearcher();
        boolean var8 = var7.k();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        this.t(p0);
        this.A();
        return;
    }

    private void w() {
        this.j = this.j;
        boolean var2 = this.c.removeCallbacks(this.k);
        u var3 = this.a.getSearcher();
        var3.q();
        this.a.invalidate();
        boolean var6 = this.m();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        int var10 = this.c.length();
        if (var10 <= 0) {
            // jump to target [offset 3]
        }
        this.h = 0;
        this.i = 0;
        this.A();
        if (this.h == null || this.h == 0) {
            // jump to target [offset 15]
        }
        if (this.g != null && this.g != 0) {
            // jump to target [offset 11]
        }
        boolean var23 = this.c.postDelayed(this.k, 250L, r3);
        return;
    }

    private void x() {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 52]
        }
        if (this.g != null && this.g != 0) {
            // jump to target [offset 48]
        }
        int var8 = this.c.length();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        this.h = 1;
        this.i = 1;
        this.A();
        Editable var15 = this.c.getText();
        CharSequence var16 = TextEditorView.u2(var15);
        String var17 = var16.toString();
        u var18 = this.a.getSearcher();
        u$c var19 = new u$c(1, 0);
        var18.n(var17, var19);
        return;
    }

    private void y() {
        if (this.g != null && this.g != 0) {
            // jump to target [offset 36]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 32]
        }
        u var7 = this.a.getSearcher();
        boolean var8 = var7.k();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 20]
        }
        this.i = 0;
        u var13 = this.a.getSearcher();
        int var14 = var13.h();
        if (var14 <= 0) {
            // jump to target [offset 5]
        }
        this.t(0);
        return;
    }

    public void j() {
        this.j = this.j;
        this.b.setVisibility(8);
        boolean var3 = this.c.removeCallbacks(this.k);
        this.i = 0;
        this.h = 0;
        u var6 = this.a.getSearcher();
        var6.q();
        this.a.invalidate();
        Context var9 = this.c.getContext();
        Object var10 = var9.getSystemService("input_method");
        IBinder var11 = this.c.getWindowToken();
        boolean var12 = var10.hideSoftInputFromWindow(var11, 0);
        boolean var13 = this.a.requestFocus();
        return;
    }

    public void k() {
        this.j = this.j;
        boolean var2 = this.c.removeCallbacks(this.k);
        this.b.setVisibility(8);
        u var4 = this.a.getSearcher();
        var4.q();
        this.a.invalidate();
        return;
    }

    public boolean m() {
        int var1 = this.b.getVisibility();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void v(boolean p0) {
        this.g = p0;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 46]
        }
        boolean var5 = this.m();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 40]
        }
        u var9 = this.a.getSearcher();
        boolean var10 = var9.k();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 21]
        }
        int var14 = this.c.length();
        if (var14 <= 0) {
            // jump to target [offset 13]
        }
        boolean var18 = this.c.removeCallbacks(this.k);
        this.x();
        if (this.h != null && this.h != 0) {
            // jump to target [offset 5]
        }
        this.y();
        this.A();
        return;
    }

    public void z() {
        this.b.setVisibility(0);
        boolean var2 = this.c.requestFocus();
        this.w();
        l var4 = new l(this);
        boolean var5 = this.c.post(var4);
        return;
    }
}
