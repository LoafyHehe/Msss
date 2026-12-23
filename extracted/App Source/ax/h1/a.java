// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h1.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h1;

import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import ax.y0.a;
import ax.z0.b;
import ax.z0.c;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;

public abstract class a extends a {

    public static final Rect n;
    public static final a$a o;
    public static final a$b p;
    public final Rect d;
    public final Rect e;
    public final Rect f;
    public final int[] g;
    public final AccessibilityManager h;
    public final Chip i;
    public a$c j;
    public int k;
    public int l;
    public int m;

    static {
        new Rect(2147483647, 2147483647, -2147483648, -2147483648);
        a.n = new Rect(2147483647, 2147483647, -2147483648, -2147483648);
        new Object();
        a.o = new Object();
        new Object();
        a.p = new Object();
        return;
    }

    public a(Chip p0) {
        new a();
        new Rect();
        new a().d = new Rect();
        new Rect();
        new a().e = new Rect();
        new Rect();
        new a().f = new Rect();
        new a().g = new int[2];
        new a().k = -2147483648;
        new a().l = -2147483648;
        new a().m = -2147483648;
        new a().i = p0;
        Context var13 = p0.getContext();
        Object var14 = var13.getSystemService("accessibility");
        new a().h = var14;
        p0.setFocusable(1);
        int var17 = p0.getImportantForAccessibility();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 5]
        }
        p0.setImportantForAccessibility(1);
        return;
    }

    public final c b(View p0) {
        if (this.j != null && this.j != 0) {
            // jump to target [offset 9]
        }
        new a$c(this);
        this.j = new a$c(this);
        return new a$c(this);
    }

    public final void d(View p0, b p1) {
        this.a.onInitializeAccessibilityNodeInfo(p0, p1.a);
        if (this.q.q0 == null || this.q.q0 == 0) {
            // jump to target [offset 8]
        }
        if (this.q.q0.j1 == null || this.q.q0.j1 == 0) {
            // jump to target [offset 4]
        }
        p1.a.setCheckable(0);
        boolean var9 = this.q.isClickable();
        p1.a.setClickable(var9);
        CharSequence var11 = this.q.getAccessibilityClassName();
        p1.j(var11);
        CharSequence var13 = this.q.getText();
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 6]
        }
        p1.r(var13);
        return;
        p1.a.setContentDescription(var13);
        return;
    }

    public final boolean j(int p0) {
        if (this.l == p0) {
            // jump to target [offset 3]
        }
        return 0;
        this.l = -2147483648;
        this.p(p0, 0);
        this.r(p0, 8);
        return 1;
    }

    public final b k(int p0) {
        AccessibilityNodeInfo var1 = AccessibilityNodeInfo.obtain();
        new b(var1);
        var1.setEnabled(1);
        var1.setFocusable(1);
        new b(var1).j("android.view.View");
        var1.setBoundsInParent(a.n);
        var1.setBoundsInScreen(a.n);
        var1.setParent(this.i);
        this.o(p0, new b(var1));
        CharSequence var10 = new b(var1).g();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 15]
        }
        CharSequence var14 = var1.getContentDescription();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        u.p("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        return 0;
        new b(var1).f(this.e);
        boolean var21 = this.e.equals(a.n);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 212]
        }
        int var25 = var1.getActions();
        if (r7 != null && r7 != 0) {
            // jump to target [offset 198]
        }
        if (var25 != null && var25 != 0) {
            // jump to target [offset 187]
        }
        Context var32 = this.i.getContext();
        String var33 = var32.getPackageName();
        var1.setPackageName(var33);
        new b(var1).b = "Callbacks must add text or a content description in populateNodeForVirtualViewId()";
        var1.setSource(this.i, "Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        if (this.k != "Callbacks must add text or a content description in populateNodeForVirtualViewId()") {
            // jump to target [offset 9]
        }
        var1.setAccessibilityFocused(1);
        new b(var1).a(128);
        var1.setAccessibilityFocused(0);
        new b(var1).a(64);
        if (this.l != "Callbacks must add text or a content description in populateNodeForVirtualViewId()") {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        new b(var1).a(2);
        boolean var51 = var1.isFocusable();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 5]
        }
        new b(var1).a(1);
        var1.setFocused(0);
        this.i.getLocationOnScreen(this.g);
        var1.getBoundsInScreen(this.d);
        boolean var59 = this.d.equals(a.n);
        if (var59 == null || var59 == 0) {
            // jump to target [offset 22]
        }
        new b(var1).f(this.d);
        int var64 = this.i.getScrollX();
        int var65 = this.i.getScrollY();
        this.d.offset(this.g[idx], this.g[idx]);
        boolean var67 = this.i.getLocalVisibleRect(this.f);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 80]
        }
        int var71 = this.i.getScrollX();
        int var72 = this.i.getScrollY();
        this.f.offset(this.g[idx], this.g[idx]);
        boolean var74 = this.d.intersect(this.f);
        if (var74 == null || var74 == 0) {
            // jump to target [offset 57]
        }
        var1.setBoundsInScreen(this.d);
        boolean var79 = this.d.isEmpty();
        if (var79 == null || var79 == 0) {
            // jump to target [offset 3]
        }
        int var83 = this.i.getWindowVisibility();
        if (var83 == null || var83 == 0) {
            // jump to target [offset 3]
        }
        ViewParent var87 = this.i.getParent();
        if ((var87 instanceof View) == null || (var87 instanceof View) == 0) {
            // jump to target [offset 25]
        }
        float var91 = var87.getAlpha();
        if (var91 <= 0) {
            // jump to target [offset 21]
        }
        int var95 = var87.getVisibility();
        if (var95 == null || var95 == 0) {
            // jump to target [offset 3]
        }
        ViewParent var99 = var87.getParent();
        if (var99 == null || var99 == 0) {
            // jump to target [offset 7]
        }
        new b(var1).a.setVisibleToUser(1);
        return new b(var1);
        u.p("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        return this.g[idx];
        u.p("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        return this.g[idx];
        u.p("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        return this.g[idx];
    }

    public abstract void l(ArrayList p0);

    public final boolean m(int p0, Rect p1) {
        new ArrayList();
        this.l(new ArrayList());
        new t();
        int var4 = new ArrayList().size();
        if (0 >= var4) {
            // jump to target [offset 32]
        }
        Object var8 = new ArrayList().get(0);
        int var9 = var8.intValue();
        b var10 = this.k(var9);
        Object var11 = new ArrayList().get(0);
        int var12 = var11.intValue();
        new t().c(var12, var10);
        if (this.l != -2147483648) {
            // jump to target [offset 4]
        }
        Object var17 = u.a(new t(), 0);
        if (p0 == 1) {
            // jump to target [offset 264]
        }
        if (p0 == 2) {
            // jump to target [offset 262]
        }
        if (p0 == 17) {
            // jump to target [offset 8]
        }
        if (p0 == 33) {
            // jump to target [offset 6]
        }
        if (p0 == 66) {
            // jump to target [offset 4]
        }
        if (p0 != 130) {
            // jump to target [offset 5]
        }
        g.l("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        new Rect();
        if (this.l == -2147483648) {
            // jump to target [offset 10]
        }
        b var42 = this.n(this.l);
        var42.f(new Rect());
        if (var42 == null || var42 == 0) {
            // jump to target [offset 6]
        }
        new Rect().set(var42);
        int var48 = this.i.getWidth();
        int var49 = this.i.getHeight();
        if ("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}." == 17) {
            // jump to target [offset 28]
        }
        if ("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}." == 33) {
            // jump to target [offset 21]
        }
        if ("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}." == 66) {
            // jump to target [offset 14]
        }
        if ("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}." != 130) {
            // jump to target [offset 7]
        }
        new Rect().set(0, -1, var48, -1);
        g.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        new Rect().set(-1, 0, -1, var49);
        new Rect().set(0, var49, var48, var49);
        new Rect().set(var48, 0, var48, var49);
        new Rect(new Rect());
        if ("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}." == 17) {
            // jump to target [offset 48]
        }
        if ("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}." == 33) {
            // jump to target [offset 35]
        }
        if ("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}." == 66) {
            // jump to target [offset 21]
        }
        if ("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}." != 130) {
            // jump to target [offset 14]
        }
        int var81 = new Rect().height();
        new Rect(new Rect()).offset(0, var81);
        g.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        int var85 = new Rect().width();
        new Rect(new Rect()).offset(var85, 0);
        int var87 = new Rect().height();
        new Rect(new Rect()).offset(0, var87);
        int var89 = new Rect().width();
        new Rect(new Rect()).offset(var89, 0);
        Class var91 = a.p.getClass();
        int var92 = new t().d();
        new Rect();
        if (0 >= var92) {
            // jump to target [offset 86]
        }
        Object var97 = new t().e(0);
        if (var97 != var17) {
            // jump to target [offset 3]
        }
        Class var101 = a.o.getClass();
        var97.f(new Rect());
        boolean var103 = b.c("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.", new Rect(), new Rect());
        if (var103 != null && var103 != 0) {
            // jump to target [offset 3]
        }
        boolean var107 = b.c("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.", new Rect(), new Rect(new Rect()));
        if (var107 != null && var107 != 0) {
            // jump to target [offset 3]
        }
        boolean var111 = b.a("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.", new Rect(), new Rect(), new Rect(new Rect()));
        if (var111 == null || var111 == 0) {
            // jump to target [offset 3]
        }
        boolean var115 = b.a("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.", new Rect(), new Rect(new Rect()), new Rect());
        if (var115 == null || var115 == 0) {
            // jump to target [offset 3]
        }
        int var119 = b.d("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.", new Rect(), new Rect());
        int var120 = b.e("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.", new Rect(), new Rect());
        // ... (109 additional opcodes)
    }

    public final b n(int p0) {
        if (p0 != -1) {
            // jump to target [offset 72]
        }
        AccessibilityNodeInfo var4 = AccessibilityNodeInfo.obtain(this.i);
        new b(var4);
        this.i.onInitializeAccessibilityNodeInfo(var4);
        new ArrayList();
        this.l(new ArrayList());
        int var9 = var4.getChildCount();
        if (var9 <= 0) {
            // jump to target [offset 16]
        }
        int var13 = new ArrayList().size();
        if (var13 > 0) {
            // jump to target [offset 3]
        }
        u.p("Views cannot have both real and virtual children");
        return 0;
        int var19 = new ArrayList().size();
        if (0 >= var19) {
            // jump to target [offset 20]
        }
        Object var23 = new ArrayList().get(0);
        int var24 = var23.intValue();
        new b(var4).a.addChild(0, var24);
        return new b(var4);
        b var27 = this.k(0);
        return var27;
    }

    public abstract void o(int p0, b p1);

    public abstract void p(int p0, boolean p1);

    public final boolean q(int p0) {
        boolean var1 = this.i.isFocused();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 9]
        }
        boolean var5 = this.i.requestFocus();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        if (this.l != p0) {
            // jump to target [offset 3]
        }
        if (this.l == -2147483648) {
            // jump to target [offset 5]
        }
        boolean var15 = this.j(this.l);
        if (p0 != -2147483648) {
            // jump to target [offset 4]
        }
        return 0;
        this.l = 0;
        this.p(0, 1);
        this.r(0, 8);
        return 1;
    }

    public final void r(int p0, int p1) {
        if (p0 == -2147483648) {
            // jump to target [offset 135]
        }
        boolean var4 = this.h.isEnabled();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        ViewParent var8 = this.i.getParent();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        if (p0 == -1) {
            // jump to target [offset 103]
        }
        AccessibilityEvent var15 = AccessibilityEvent.obtain(p1);
        b var16 = this.n(p0);
        List var17 = var15.getText();
        CharSequence var18 = var16.g();
        boolean var19 = var17.add(var18);
        CharSequence var20 = var16.a.getContentDescription();
        var15.setContentDescription(var20);
        boolean var22 = var16.a.isScrollable();
        var15.setScrollable(var22);
        boolean var24 = var16.a.isPassword();
        var15.setPassword(var24);
        boolean var26 = var16.a.isEnabled();
        var15.setEnabled(var26);
        boolean var28 = var16.a.isChecked();
        var15.setChecked(var28);
        List var30 = var15.getText();
        boolean var31 = var30.isEmpty();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 15]
        }
        CharSequence var35 = var15.getContentDescription();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 3]
        }
        u.p("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        return;
        CharSequence var41 = var16.a.getClassName();
        var15.setClassName(var41);
        var15.setSource(this.i, "Callbacks must add text or a content description in populateEventForVirtualViewId()");
        Context var44 = this.i.getContext();
        String var45 = var44.getPackageName();
        var15.setPackageName(var45);
        AccessibilityEvent var47 = AccessibilityEvent.obtain(var15);
        this.i.onInitializeAccessibilityEvent(var47);
        boolean var49 = var8.requestSendAccessibilityEvent(this.i, var47);
        return;
    }
}
