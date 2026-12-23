// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.widget.PopupWindow;
import ax.u.p;

public final class f {

    public static Method a;
    public static boolean b;
    public static Field c;
    public static boolean d;

    public static void a(p p0, boolean p1) {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 6]
        }
        f$a.c(p0, p1);
        return;
        if (f.d != null && f.d != 0) {
            // jump to target [offset 25]
        }
        Field var9 = PopupWindow.class.getDeclaredField("mOverlapAnchor");
        f.c = var9;
        var9.setAccessible(1);
        int var12 = Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", var9);
        f.d = 1;
        if (f.c == null || f.c == 0) {
            // jump to target [offset 16]
        }
        Boolean var17 = Boolean.valueOf(p1);
        f.c.set(p0, var17);
        int var19 = Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", p0);
        return;
    }

    public static void b(PopupWindow p0, int p1) {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 6]
        }
        f$a.d(p0, p1);
        return;
        if (f.b != null && f.b != 0) {
            // jump to target [offset 23]
        }
        new Class[1][0] = Integer.TYPE;
        Method var10 = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", new Class[1]);
        f.a = var10;
        var10.setAccessible(1);
        f.b = 1;
        if (f.a == null || f.a == 0) {
            // jump to target [offset 13]
        }
        Integer var17 = Integer.valueOf(p1);
        new Object[1][0] = var17;
        Object var19 = f.a.invoke(p0, new Object[1]);
        return;
    }
}
