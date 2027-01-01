// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.j1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.graphics.Point;
import android.view.View;
import android.view.WindowInsets;

public final class j1 extends l1 {

    public j1(UnityPlayer p0) {
        super(p0);
        FrameLayout var1 = p0.getFrameLayout();
        if (var1 != null) {
            return;
        }
        UnsupportedOperationException var2 = new UnsupportedOperationException("FrameLayout must be valid.");
        throw var2;
    }

    public final int a() {
        int var1 = WindowInsets$Type.captionBar();
        return var1;
    }

    public final void a(int p0) {
        this.c = (this.c & (~p0));
        if (p0 == 0) {
            return;
        }
        FrameLayout var1 = this.getFrameLayout();
        WindowInsetsController var2 = var1.getWindowInsetsController();
        if (var2 == null) {
            Window var3 = this.getWindow();
            View var4 = var3.getDecorView();
            WindowInsetsController var5 = var4.getWindowInsetsController();
        }
        if (var5 == null) {
            t.logWarning("WindowInsetsController is null.");
        }
        if (var5 != null) {
            var5.hide(p0);
        }
        Window var6 = this.getWindow();
        var6.setDecorFitsSystemWindows(false);
        return;
    }

    public final int b() {
        FrameLayout var1 = this.getFrameLayout();
        WindowInsetsController var2 = var1.getWindowInsetsController();
        if (var2 == null) {
            Window var3 = this.getWindow();
            View var4 = var3.getDecorView();
            WindowInsetsController var5 = var4.getWindowInsetsController();
        }
        if (var5 == null) {
            t.logWarning("WindowInsetsController is null.");
        }
        if (var5 != null) {
            int var6 = var5.getSystemBarsBehavior();
            return var6;
        }
        return -1;
    }

    public final void b(int p0) {
        super.b(p0);
        if (p0 != 1) {
            if (p0 != 2) {
                StringBuilder var1 = new StringBuilder("Unknown SystemBarsBehavior: ");
                var1.append(p0);
                String var2 = var1.toString();
                t.logError(var2);
            }
        }
        FrameLayout var3 = this.getFrameLayout();
        WindowInsetsController var4 = var3.getWindowInsetsController();
        if (var4 == null) {
            Window var5 = this.getWindow();
            View var6 = var5.getDecorView();
            WindowInsetsController var7 = var6.getWindowInsetsController();
        }
        if (var7 == null) {
            t.logWarning("WindowInsetsController is null.");
        }
        if (var7 != null) {
            var7.setSystemBarsBehavior(2);
        }
        return;
    }

    public final Point c() {
        UnityPlayer var1 = this.getParent();
        Context var2 = var1.getContext();
        Object var3 = var2.getSystemService("window");
        WindowMetrics var4 = var3.getCurrentWindowMetrics();
        Rect var5 = var4.getBounds();
        int var6 = var5.width();
        Rect var7 = var4.getBounds();
        int var8 = var7.height();
        Point var9 = new Point(var6, var8);
        return var9;
    }

    public final void c(int p0) {
        this.c = (this.c | p0);
        if (p0 == 0) {
            return;
        }
        FrameLayout var1 = this.getFrameLayout();
        WindowInsetsController var2 = var1.getWindowInsetsController();
        if (var2 == null) {
            Window var3 = this.getWindow();
            View var4 = var3.getDecorView();
            WindowInsetsController var5 = var4.getWindowInsetsController();
        }
        if (var5 == null) {
            t.logWarning("WindowInsetsController is null.");
        }
        if (var5 != null) {
            var5.show(p0);
        }
        Window var6 = this.getWindow();
        var6.setDecorFitsSystemWindows(false);
        return;
    }

    public final int d() {
        int var1 = WindowInsets$Type.navigationBars();
        return var1;
    }

    public final int e() {
        int var1 = WindowInsets$Type.statusBars();
        return var1;
    }

    public WindowInsets handleOnApplyWindowInsets(View p0, WindowInsets p1) {
        WindowInsets var1 = super.handleOnApplyWindowInsets(p0, p1);
        int var2 = this.getRequestedVisibleInsets();
        Insets var3 = p1.getInsets(var2);
        StringBuilder var4 = new StringBuilder("handleOnApplyWindowInsets(requestedInsets(");
        int var5 = this.getRequestedVisibleInsets();
        var4.append(var5);
        var4.append(") : ");
        var4.append(var3);
        var4.append(")");
        String var6 = var4.toString();
        StringBuilder var7 = new StringBuilder("WindowSupport: ");
        var7.append(var6);
        String var8 = var7.toString();
        t.logVerbose(var8);
        boolean var9 = p0.hasWindowFocus();
        StringBuilder var10 = new StringBuilder("updatePadding (hasWindowFocus: ");
        var10.append(var9);
        var10.append(", ");
        var10.append(var3);
        var10.append(")");
        String var11 = var10.toString();
        StringBuilder var12 = new StringBuilder("WindowSupport: ");
        var12.append(var11);
        String var13 = var12.toString();
        t.logVerbose(var13);
        FrameLayout var14 = this.getFrameLayout();
        var14.setPadding(var3.left, var3.top, var3.right, var3.bottom);
        UnityPlayer var15 = this.getParent();
        var15.dispatchFrameLayoutPadding();
        return p1;
    }
}
