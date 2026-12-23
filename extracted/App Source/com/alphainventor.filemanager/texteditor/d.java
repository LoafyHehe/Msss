// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.content.Intent;
import android.view.ActionMode;
import android.view.Menu;
import ax.cn.d;
import ax.cn.k0;
import ax.eo.b;
import ax.go.a1;
import ax.k.a;
import ax.k.c;
import ax.n.e;

final class d extends a1 {

    private final e M0;
    private final c N0;
    private long O0;
    private long P0;
    private int Q0;
    private int R0;
    private final b S0;
    private ActionMode T0;
    private final ActionMode$Callback U0;

    public d(e p0, b p1) {
        super(p1);
        this.Q0 = -1;
        d$c var3 = new d$c(this, 0);
        this.U0 = var3;
        this.M0 = p0;
        this.S0 = p1;
        b var7 = new b(this);
        i0 var8 = p1.n2(d.class, var7);
        Object var9 = new Object();
        c var10 = new c(this, p1);
        c var11 = p0.registerForActivityResult(var9, var10);
        this.N0 = var11;
        return;
    }

    public static void N(d p0, d p1, k0 p2) {
        p0.X(p1, p2);
        return;
    }

    public static void O(d p0, b p1, a p2) {
        p0.Y(p1, p2);
        return;
    }

    public static boolean P(d p0) {
        boolean var1 = p0.W();
        return var1;
    }

    public static void Q(d p0, Menu p1) {
        p0.V(p1);
        return;
    }

    public static b R(d p0) {
        return p0.S0;
    }

    public static void S(d p0, Intent p1) {
        p0.Z(p1);
        return;
    }

    public static ActionMode T(d p0) {
        return p0.T0;
    }

    public static ActionMode U(d p0, ActionMode p1) {
        p0.T0 = p1;
        return p1;
    }

    private void V(Menu p0) {
        if (Build$VERSION.SDK_INT >= 23) {
            // jump to target [offset 3]
        }
        Intent var4 = new Intent("android.intent.action.PROCESS_TEXT");
        Intent var5 = var4.setType("text/plain");
        PackageManager var6 = this.M0.getPackageManager();
        List var7 = var6.queryIntentActivities(var5, 0);
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 76]
        }
        Object var13 = var8.next();
        if (var13.activityInfo != null && var13.activityInfo != 0) {
            // jump to target [offset 3]
        }
        String var17 = this.M0.getPackageName();
        boolean var18 = var17.equals(var13.activityInfo.packageName);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 19]
        }
        if (var13.activityInfo.exported == null || var13.activityInfo.exported == 0) {
            // jump to target [offset -33]
        }
        if (var13.activityInfo.permission == null || var13.activityInfo.permission == 0) {
            // jump to target [offset 11]
        }
        int var28 = b.a(this.M0, var13.activityInfo.permission);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        Intent var32 = new Intent(var5);
        Intent var33 = var32.setClassName(var13.activityInfo.packageName, var13.activityInfo.name);
        CharSequence var34 = var13.loadLabel(var6);
        MenuItem var35 = p0.add(1, 0, 10, var34);
        MenuItem var36 = var35.setIntent(var33);
        var36.setShowAsAction(1);
        return;
    }

    private boolean W() {
        l var1 = this.S0.getCursor();
        boolean var2 = var1.p();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 21]
        }
        boolean var6 = this.S0.Y0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        boolean var10 = this.S0.E0();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void X(d p0, k0 p1) {
        this.O0 = this.O0;
        return;
    }

    private void Y(b p0, a p1) {
        this.Q0 = -1;
        if (this.Q0 < 0) {
            // jump to target [offset 61]
        }
        if (p1.q != -1) {
            // jump to target [offset 57]
        }
        if (p1.X == null || p1.X == 0) {
            // jump to target [offset 55]
        }
        boolean var11 = p0.Y0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 49]
        }
        if (var11 != null && var11 != 0) {
            // jump to target [offset 41]
        }
        l var18 = p0.getCursor();
        int var19 = var18.g();
        if (var19 != this.Q0) {
            // jump to target [offset 31]
        }
        l var23 = p0.getCursor();
        int var24 = var23.l();
        if (var24 == this.R0) {
            // jump to target [offset 3]
        }
        CharSequence var28 = p1.X.getCharSequenceExtra("android.intent.extra.PROCESS_TEXT");
        if (var28 == null || var28 == 0) {
            // jump to target [offset 10]
        }
        String var32 = var28.toString();
        p0.J(var32, 0, 0);
        return;
    }

    private void Z(Intent p0) {
        l var1 = this.S0.getCursor();
        int var2 = var1.g();
        l var3 = this.S0.getCursor();
        int var4 = var3.l();
        if (var2 == var4) {
            // jump to target [offset 93]
        }
        if (r2 <= 100000) {
            // jump to target [offset 3]
        }
        boolean var11 = this.S0.Y0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        this.Q0 = -1;
        this.R0 = var4;
        this.P0 = this.O0;
        Intent var18 = new Intent(p0);
        g var19 = this.S0.getText();
        CharSequence var20 = var19.subSequence(var2, var4);
        String var21 = var20.toString();
        Intent var22 = var18.putExtra("android.intent.extra.PROCESS_TEXT", var21);
        boolean var23 = this.S0.Y0();
        Intent var24 = var22.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", var23);
        this.d();
        this.N0.a(var24);
        return;
        this.Q0 = -1;
        Toast var29 = Toast.makeText(this.M0, 2131951934, 0);
        var29.show();
        return;
    }

    public void A() {
        boolean var1 = this.isEnabled();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 85]
        }
        boolean var5 = this.S0.hasFocus();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 77]
        }
        boolean var9 = this.S0.e1();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 69]
        }
        a var13 = this.S0.getSnippetController();
        boolean var14 = var13.i();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        boolean var18 = this.W();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 6]
        }
        this.d();
        return;
        if (this.T0 != null && this.T0 != 0) {
            // jump to target [offset 26]
        }
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 11]
        }
        ActionMode var30 = d$b.a(this.S0, this.U0);
        this.T0 = var30;
        return;
        ActionMode var33 = this.S0.startActionMode(this.U0);
        this.T0 = var33;
        return;
        var33.invalidate();
        if (this.T0 == null || this.T0 == 0) {
            // jump to target [offset 9]
        }
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 5]
        }
        d$b.b(this.T0);
        return;
    }

    public void d() {
        if (this.T0 == null || this.T0 == 0) {
            // jump to target [offset 8]
        }
        this.T0 = 0;
        this.T0.finish();
        return;
    }

    public boolean k() {
        if (this.T0 == null || this.T0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void s() {
        this.A();
        return;
    }
}
