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
        ThreadLocal var2 = new ThreadLocal();
        d.b = var2;
        return;
    }

    public static void a(ViewGroup p0, View p1, Rect p2) {
        int var1 = p1.getWidth();
        int var2 = p1.getHeight();
        p2.set(0, 0, var1, var2);
        Object var3 = d.a.get();
        if (var3 == null) {
            Matrix var4 = new Matrix();
            d.a.set(var4);
        } else {
            var3.reset();
        }
        d.b(p0, p1, var3);
        Object var5 = d.b.get();
        if (var5 == null) {
            RectF var6 = new RectF();
            d.b.set(var6);
        }
        var6.set(p2);
        boolean var7 = var3.mapRect(var6);
        p2.set(((int) (var6.left + 1056964608)), ((int) (var6.top + 1056964608)), ((int) (var6.right + 1056964608)), ((int) (var6.bottom + 1056964608)));
        return;
    }

    public static void b(ViewParent p0, View p1, Matrix p2) {
        ViewParent var1 = p1.getParent();
        if ((var1 instanceof View)) {
            if (var1 != p0) {
                d.b(p0, var1, p2);
                int var2 = var1.getScrollX();
                int var3 = var1.getScrollY();
                boolean var4 = p2.preTranslate(((float) (-var2)), ((float) (-var3)));
            }
        }
        int var5 = p1.getLeft();
        int var6 = p1.getTop();
        boolean var7 = p2.preTranslate(((float) var5), ((float) var6));
        Matrix var8 = p1.getMatrix();
        boolean var9 = var8.isIdentity();
        if (!var9) {
            Matrix var10 = p1.getMatrix();
            boolean var11 = p2.preConcat(var10);
        }
        return;
    }
}
