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
        if (Build$VERSION.SDK_INT >= 23) {
            f$a.c(p0, p1);
            return;
        }
        if (!f.d) {
            Field var1 = PopupWindow.class.getDeclaredField("mOverlapAnchor");
            f.c = var1;
            var1.setAccessible(true);
            int var3 = Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", var2);
            f.d = true;
        }
        if (f.c != null) {
            Boolean var4 = Boolean.valueOf(p1);
            f.c.set(p0, var4);
            int var6 = Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", var5);
        }
        return;
    }

    public static void b(PopupWindow p0, int p1) {
        if (Build$VERSION.SDK_INT >= 23) {
            f$a.d(p0, p1);
            return;
        }
        if (!f.b) {
            new Class[1][0] = Integer.TYPE;
            Method var1 = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", new Class[1]);
            f.a = var1;
            var1.setAccessible(true);
            f.b = true;
        }
        if (f.a != null) {
            Integer var2 = Integer.valueOf(p1);
            new Object[1][0] = var2;
            Object var3 = f.a.invoke(p0, new Object[1]);
        }
        return;
    }
}
