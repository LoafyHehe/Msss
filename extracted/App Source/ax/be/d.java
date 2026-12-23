// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.be.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.be;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

public final class d {

    public static final ThreadLocal a;
    public static final ThreadLocal b;

    static {
        ThreadLocal var1 = new ThreadLocal();
        d.a = var1;
        ThreadLocal var3 = new ThreadLocal();
        d.b = var3;
        return;
    }

    public static void a(ViewGroup p0, View p1, Rect p2) {
        int var1 = p1.getWidth();
        int var2 = p1.getHeight();
        p2.set(0, 0, var1, var2);
        Object var4 = d.a.get();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 11]
        }
        Matrix var8 = new Matrix();
        d.a.set(var8);
        var8.reset();
        d.b(p0, p1, var8);
        Object var12 = d.b.get();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 10]
        }
        RectF var16 = new RectF();
        d.b.set(var16);
        var16.set(p2);
        boolean var19 = var8.mapRect(var16);
        p2.set(var16.left, var16.top, var16.right, var16.bottom);
        return;
    }

    public static void b(ViewParent p0, View p1, Matrix p2) {
        ViewParent var1 = p1.getParent();
        if ((var1 instanceof View) == null || (var1 instanceof View) == 0) {
            // jump to target [offset 24]
        }
        if (var1 == p0) {
            // jump to target [offset 22]
        }
        d.b(p0, var1, p2);
        int var9 = var1.getScrollX();
        int var10 = var1.getScrollY();
        boolean var11 = p2.preTranslate(var9, var10);
        int var12 = p1.getLeft();
        int var13 = p1.getTop();
        boolean var14 = p2.preTranslate(var12, var13);
        Matrix var15 = p1.getMatrix();
        boolean var16 = var15.isIdentity();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 9]
        }
        Matrix var20 = p1.getMatrix();
        boolean var21 = p2.preConcat(var20);
        return;
    }
}
