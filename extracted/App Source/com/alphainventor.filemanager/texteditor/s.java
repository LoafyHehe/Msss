// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        this.g = true;
        m var1 = new m(this);
        this.k = var1;
        this.a = p1;
        View var2 = p0.findViewById(2131363023);
        this.b = var2;
        View var3 = p0.findViewById(2131363028);
        this.c = var3;
        View var4 = p0.findViewById(2131363025);
        this.d = var4;
        View var5 = p0.findViewById(2131363027);
        this.e = var5;
        View var6 = p0.findViewById(2131363026);
        this.f = var6;
        u var7 = p1.getSearcher();
        var7.o(true);
        u var8 = p1.getSearcher();
        var8.p(false);
        s$a var9 = new s$a(this);
        var3.addTextChangedListener(var9);
        n var10 = new n(this);
        var3.setOnEditorActionListener(var10);
        s$b var11 = new s$b(this);
        var5.setOnClickListener(var11);
        s$c var12 = new s$c(this);
        var6.setOnClickListener(var12);
        View var13 = p0.findViewById(2131363024);
        s$d var14 = new s$d(this);
        var13.setOnClickListener(var14);
        o var15 = new o(this);
        i0 var16 = p1.n2(c0.class, var15);
        p var17 = new p(this);
        i0 var18 = p1.n2(f0.class, var17);
        q var19 = new q(this);
        i0 var20 = p1.n2(d.class, var19);
        return;
    }

    private void A() {
        boolean var1 = this.m();
        if (!var1) {
            return;
        }
        u var2 = this.a.getSearcher();
        boolean var3 = var2.k();
        if (var3) {
            int var4 = var2.h();
        } else {
        }
        boolean var5 = var2.k();
        if (var5) {
            int var6 = var2.g();
        } else {
        }
        if (this.h) {
            Context var7 = this.c.getContext();
            String var8 = var7.getString(2131952695);
        } else {
            Context var9 = this.c.getContext();
            Integer var10 = Integer.valueOf(0);
            Integer var11 = Integer.valueOf(0);
            new Object[2][0] = var10;
            new Object[2][1] = var11;
            String var12 = var9.getString(2131952692, new Object[2]);
        }
        this.d.setText(var12);
        if (!this.g) {
            if (!this.h) {
                if (0 > 0) {
                } else {
                }
            }
        }
        this.e.setEnabled(false);
        if (!this.g) {
            if (!this.h) {
                if (0 > 0) {
                }
            }
        }
        this.f.setEnabled(true);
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
        if (var1) {
            u var2 = this.a.getSearcher();
            boolean var3 = var2.k();
            if (var3) {
                return true;
            }
        }
        return false;
    }

    private boolean n(TextView p0, int p1, KeyEvent p2) {
        if (p2 != null) {
            int var1 = p2.getKeyCode();
            if (var1 != 66) {
                int var2 = p2.getKeyCode();
                if (var2 != 160) { break; }
            }
        } else {
        }
        if (p1 != 3) {
            if (0 == 0) {
                return false;
            }
        }
        if (p2 != null) {
            int var3 = p2.getAction();
            if (var3 != 0) { break; }
            int var4 = p2.getRepeatCount();
            if (var4 != 0) { break; }
        }
        this.u(false);
        return true;
    }

    private void o(c0 p0, k0 p1) {
        boolean var1 = this.l();
        if (!var1) {
            return;
        }
        r var2 = new r(this, this.j);
        boolean var3 = this.c.post(var2);
        return;
    }

    private void p(int p0) {
        boolean var1 = this.l();
        if (var1) {
            if (this.j != p0) {
            } else {
                this.h = false;
                this.y();
                this.A();
            }
        }
        return;
    }

    private void q(f0 p0, k0 p1) {
        this.A();
        return;
    }

    private void r(d p0, k0 p1) {
        boolean var1 = this.l();
        if (var1) {
            this.j = (this.j + 1);
            this.h = true;
            this.A();
        }
        return;
    }

    private void s() {
        boolean var1 = this.m();
        if (var1) {
            boolean var2 = this.c.hasFocus();
            if (var2) {
                Context var3 = this.c.getContext();
                Object var4 = var3.getSystemService("input_method");
                boolean var5 = var4.showSoftInput(this.c, 1);
            }
        }
        return;
    }

    private void t(boolean p0) {
        boolean var1 = this.a.hasFocus();
        boolean var2 = this.a.isFocusable();
        boolean var3 = this.a.isFocusableInTouchMode();
        if (!var1) {
            this.a.setFocusable(false);
        }
        if (p0) {
            u var4 = this.a.getSearcher();
            boolean var5 = var4.j();
        } else {
            u var7 = this.a.getSearcher();
            boolean var8 = var7.i();
            if (!var1) {
                this.a.setFocusable(var2);
                this.a.setFocusableInTouchMode(var3);
            }
            return;
        }
        if (!var1) {
            this.a.setFocusable(var2);
            this.a.setFocusableInTouchMode(var3);
        }
        throw var6;
    }

    private void u(boolean p0) {
        if (!this.g) {
            if (!this.h) {
                u var1 = this.a.getSearcher();
                boolean var2 = var1.k();
                if (!var2) {
                } else {
                    this.t(p0);
                    this.A();
                }
            }
        }
        return;
    }

    private void w() {
        this.j = (this.j + 1);
        boolean var1 = this.c.removeCallbacks(this.k);
        u var2 = this.a.getSearcher();
        var2.q();
        this.a.invalidate();
        boolean var3 = this.m();
        if (var3) {
            int var4 = this.c.length();
            if (var4 > 0) {
            } else {
            }
        }
        this.h = false;
        this.i = false;
        this.A();
        if (this.h) {
            if (!this.g) {
                boolean var5 = this.c.postDelayed(this.k, 250L, r3);
            }
        }
        return;
    }

    private void x() {
        boolean var1 = this.m();
        if (var1) {
            if (!this.g) {
                int var2 = this.c.length();
                if (var2 == 0) {
                } else {
                    this.h = true;
                    this.i = true;
                    this.A();
                    Editable var3 = this.c.getText();
                    CharSequence var4 = TextEditorView.u2(var3);
                    String var5 = var4.toString();
                    u var6 = this.a.getSearcher();
                    u$c var7 = new u$c(true, false);
                    var6.n(var5, var7);
                }
            }
        }
        return;
    }

    private void y() {
        if (!this.g) {
            if (this.i) {
                u var1 = this.a.getSearcher();
                boolean var2 = var1.k();
                if (var2) {
                    this.i = false;
                    u var3 = this.a.getSearcher();
                    int var4 = var3.h();
                    if (var4 > 0) {
                        this.t(false);
                    }
                }
            }
        }
        return;
    }

    public void j() {
        this.j = (this.j + this.j);
        this.b.setVisibility(8);
        boolean var1 = this.c.removeCallbacks(this.k);
        this.i = false;
        this.h = false;
        u var2 = this.a.getSearcher();
        var2.q();
        this.a.invalidate();
        Context var3 = this.c.getContext();
        Object var4 = var3.getSystemService("input_method");
        IBinder var5 = this.c.getWindowToken();
        boolean var6 = var4.hideSoftInputFromWindow(var5, 0);
        boolean var7 = this.a.requestFocus();
        return;
    }

    public void k() {
        this.j = (this.j + this.j);
        boolean var1 = this.c.removeCallbacks(this.k);
        this.b.setVisibility(8);
        u var2 = this.a.getSearcher();
        var2.q();
        this.a.invalidate();
        return;
    }

    public boolean m() {
        int var1 = this.b.getVisibility();
        if (var1 == 0) {
            return true;
        }
        return false;
    }

    public void v(boolean p0) {
        this.g = p0;
        if (!p0) {
            boolean var1 = this.m();
            if (var1) {
                u var2 = this.a.getSearcher();
                boolean var3 = var2.k();
                if (!var3) {
                    int var4 = this.c.length();
                    if (var4 > 0) {
                        boolean var5 = this.c.removeCallbacks(this.k);
                        this.x();
                    } else {
                        if (!this.h) {
                            this.y();
                        }
                    }
                }
            }
        }
        this.A();
        return;
    }

    public void z() {
        this.b.setVisibility(0);
        boolean var1 = this.c.requestFocus();
        this.w();
        l var2 = new l(this);
        boolean var3 = this.c.post(var2);
        return;
    }
}
