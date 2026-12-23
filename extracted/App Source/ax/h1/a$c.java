// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h1.a$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h1;

import android.os.Bundle;
import ax.z0.b;
import ax.z0.c;

public final class a$c extends c {

    public final a b;

    public a$c(a p0) {
        this.b = p0;
        new c();
        return;
    }

    public final b a(int p0) {
        b var1 = this.b.n(p0);
        AccessibilityNodeInfo var2 = AccessibilityNodeInfo.obtain(var1.a);
        new b(var2);
        return new b(var2);
    }

    public final b b(int p0) {
        if (p0 != 2) {
            // jump to target [offset 5]
        }
        if (this.b.l != -2147483648) {
            // jump to target [offset 4]
        }
        return 0;
        b var8 = this.a(0);
        return var8;
    }

    public final boolean c(int p0, int p1, Bundle p2) {
        if (p0 == -1) {
            // jump to target [offset 125]
        }
        if (p1 == 1) {
            // jump to target [offset 117]
        }
        if (p1 == 2) {
            // jump to target [offset 109]
        }
        if (p1 == 64) {
            // jump to target [offset 58]
        }
        if (p1 == 128) {
            // jump to target [offset 40]
        }
        if (p1 != 16) {
            // jump to target [offset 31]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        boolean var22 = this.b.q.performClick();
        return var22;
        if (var22 != 1) {
            // jump to target [offset 22]
        }
        this.b.q.playSoundEffect(0);
        if (this.b.q.t0 == null || this.b.q.t0 == 0) {
            // jump to target [offset 6]
        }
        this.b.q.t0.onClick(this.b.q);
        if (this.b.q.E0 == null || this.b.q.E0 == 0) {
            // jump to target [offset 7]
        }
        this.b.q.D0.r(1, 1);
        return 1;
        if (this.b.q.k != this.b.q.D0) {
            // jump to target [offset 11]
        }
        this.b.q.k = -2147483648;
        16.invalidate();
        this.b.q.r(this.b.q.D0, 65536);
        return 1;
        return 1;
        boolean var45 = this.b.q.h.isEnabled();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 35]
        }
        boolean var49 = this.b.q.h.isTouchExplorationEnabled();
        if (var49 != null && var49 != 0) {
            // jump to target [offset 3]
        }
        if (this.b.q.k == this.b.q.D0) {
            // jump to target [offset 24]
        }
        if (this.b.q.k == -2147483648) {
            // jump to target [offset 10]
        }
        this.b.q.k = -2147483648;
        16.invalidate();
        this.b.q.r(this.b.q.k, 65536);
        this.b.q.k = this.b.q.D0;
        16.invalidate();
        this.b.q.r(this.b.q.D0, 32768);
        return 1;
        return 1;
        boolean var67 = this.b.q.j(this.b.q.D0);
        return var67;
        boolean var69 = this.b.q.q(var67);
        return var69;
        boolean var71 = 16.performAccessibilityAction(32768, 1);
        return var71;
    }
}
