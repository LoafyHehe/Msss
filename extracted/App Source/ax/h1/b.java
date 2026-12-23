// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h1.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h1;

import android.graphics.Rect;

public final class b {

    public static boolean a(int p0, Rect p1, Rect p2, Rect p3) {
        boolean var1 = b.b(p0, p1, p2);
        boolean var2 = b.b(p0, p1, p3);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 105]
        }
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        if (p0 == 17) {
            // jump to target [offset 33]
        }
        if (p0 == 33) {
            // jump to target [offset 24]
        }
        if (p0 == 66) {
            // jump to target [offset 15]
        }
        if (p0 != 130) {
            // jump to target [offset 9]
        }
        if (p1.bottom > p3.top) {
            // jump to target [offset 75]
        }
        g.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        if (p1.right > p3.left) {
            // jump to target [offset 64]
        }
        if (p1.top < p3.bottom) {
            // jump to target [offset 57]
        }
        if (p1.left < p3.right) {
            // jump to target [offset 50]
        }
        if (p0 == 17) {
            // jump to target [offset 48]
        }
        if (p0 != 66) {
            // jump to target [offset 3]
        }
        int var41 = b.d(p0, p1, p2);
        if (p0 == 17) {
            // jump to target [offset 28]
        }
        if (p0 == 33) {
            // jump to target [offset 21]
        }
        if (p0 == 66) {
            // jump to target [offset 14]
        }
        if (p0 != 130) {
            // jump to target [offset 8]
        }
        g.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        int var56 = Math.max(1, p3.top.left);
        if (var41 >= var56) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean b(int p0, Rect p1, Rect p2) {
        if (p0 == 17) {
            // jump to target [offset 34]
        }
        if (p0 == 33) {
            // jump to target [offset 17]
        }
        if (p0 == 66) {
            // jump to target [offset 26]
        }
        if (p0 != 130) {
            // jump to target [offset 3]
        }
        g.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        if (p2.right < p1.left) {
            // jump to target [offset 23]
        }
        if (p2.left > p1.right) {
            // jump to target [offset 17]
        }
        if (p2.bottom < p1.right.top) {
            // jump to target [offset 10]
        }
        if (p2.top > p1.right.bottom) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean c(int p0, Rect p1, Rect p2) {
        if (p0 == 17) {
            // jump to target [offset 71]
        }
        if (p0 == 33) {
            // jump to target [offset 50]
        }
        if (p0 == 66) {
            // jump to target [offset 29]
        }
        if (p0 != 130) {
            // jump to target [offset 19]
        }
        if (p1.top < p2.top) {
            // jump to target [offset 6]
        }
        if (p1.bottom > p2.top) {
            // jump to target [offset 67]
        }
        if (p1.bottom >= p2.bottom) {
            // jump to target [offset 61]
        }
        g.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        if (p2.bottom.left < p2.left) {
            // jump to target [offset 6]
        }
        if (p2.bottom.right > p2.left) {
            // jump to target [offset 44]
        }
        if (p2.bottom.right >= p2.right) {
            // jump to target [offset 38]
        }
        if (p2.right.bottom > p2.bottom) {
            // jump to target [offset 6]
        }
        if (p2.right.top < p2.bottom) {
            // jump to target [offset 27]
        }
        if (p2.right.top <= p2.top) {
            // jump to target [offset 21]
        }
        if (p2.top.right > p2.right) {
            // jump to target [offset 6]
        }
        if (p2.top.left < p2.right) {
            // jump to target [offset 10]
        }
        if (p2.top.left <= p2.left) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static int d(int p0, Rect p1, Rect p2) {
        if (p0 == 17) {
            // jump to target [offset 36]
        }
        if (p0 == 33) {
            // jump to target [offset 27]
        }
        if (p0 == 66) {
            // jump to target [offset 18]
        }
        if (p0 != 130) {
            // jump to target [offset 8]
        }
        g.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        int var15 = Math.max(0, p2.bottom.left);
        return var15;
    }

    public static int e(int p0, Rect p1, Rect p2) {
        if (p0 == 17) {
            // jump to target [offset 46]
        }
        if (p0 == 33) {
            // jump to target [offset 18]
        }
        if (p0 == 66) {
            // jump to target [offset 38]
        }
        if (p0 != 130) {
            // jump to target [offset 3]
        }
        g.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
        int var15 = p1.width();
        int var16 = p2.width();
        int var17 = Math.abs(var15);
        return var17;
        int var19 = var15.height();
        int var20 = var16.height();
        int var21 = Math.abs(var19);
        return var21;
    }
}
