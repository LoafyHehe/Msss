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
        new ThreadLocal();
        d.a = new ThreadLocal();
        new ThreadLocal();
        d.b = new ThreadLocal();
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
        new Matrix();
        d.a.set(new Matrix());
        new Matrix().reset();
        d.b(p0, p1, new Matrix());
        Object var12 = d.b.get();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 10]
        }
        new RectF();
        d.b.set(new RectF());
        new RectF().set(p2);
        boolean var19 = new Matrix().mapRect(new RectF());
        p2.set(new RectF().left, new RectF().top, new RectF().right, new RectF().bottom);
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
