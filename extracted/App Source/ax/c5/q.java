// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.graphics.Point;
import android.view.MotionEvent;

final class q {

    public static MotionEvent a() {
        MotionEvent var1 = MotionEvent.obtain(0L, 1L, 3, 0, 0, 0);
        return var1;
    }

    public static Point b(MotionEvent p0) {
        float var1 = p0.getX();
        float var2 = p0.getY();
        Point var3 = new Point(((int) var1), ((int) var2));
        return var3;
    }

    private static boolean c(int p0, int p1) {
        if ((p0 & p1) != 0) {
            return true;
        }
        return false;
    }

    public static boolean d(MotionEvent p0) {
        int var1 = p0.getActionMasked();
        if (var1 == 3) {
            return true;
        }
        return false;
    }

    public static boolean e(MotionEvent p0) {
        int var1 = p0.getActionMasked();
        if (var1 == 0) {
            return true;
        }
        return false;
    }

    public static boolean f(MotionEvent p0) {
        int var1 = p0.getActionMasked();
        if (var1 == 2) {
            return true;
        }
        return false;
    }

    public static boolean g(MotionEvent p0) {
        int var1 = p0.getActionMasked();
        if (var1 == 1) {
            return true;
        }
        return false;
    }

    public static boolean h(MotionEvent p0) {
        int var1 = p0.getMetaState();
        boolean var2 = q.c(var1, 2);
        return var2;
    }

    private static boolean i(MotionEvent p0, int p1) {
        if (p1 == 0) {
            return false;
        }
        int var1 = p0.getButtonState();
        if ((var1 & p1) == p1) {
            return true;
        }
        return false;
    }

    public static boolean j(MotionEvent p0) {
        int var1 = p0.getMetaState();
        boolean var2 = q.c(var1, 4096);
        return var2;
    }

    public static boolean k(MotionEvent p0) {
        int var1 = p0.getToolType(0);
        if (var1 == 3) {
            return true;
        }
        return false;
    }

    public static boolean l(MotionEvent p0) {
        boolean var1 = q.m(p0);
        if (var1) {
            boolean var2 = q.f(p0);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(MotionEvent p0) {
        boolean var1 = q.i(p0, 1);
        return var1;
    }

    public static boolean n(MotionEvent p0) {
        boolean var1 = q.i(p0, 2);
        return var1;
    }

    public static boolean o(MotionEvent p0) {
        int var1 = p0.getMetaState();
        boolean var2 = q.c(var1, 1);
        return var2;
    }

    public static boolean p(MotionEvent p0) {
        boolean var1 = q.i(p0, 4);
        return var1;
    }

    public static boolean q(MotionEvent p0) {
        boolean var1 = q.k(p0);
        if (var1) {
            boolean var2 = q.f(p0);
            if (var2) {
                int var3 = p0.getButtonState();
                if (var3 == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
