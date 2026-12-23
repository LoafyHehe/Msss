// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.f$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.widget.PopupWindow;

public final class f$a {

    public static boolean a(PopupWindow p0) {
        boolean var1 = p0.getOverlapAnchor();
        return var1;
    }

    public static int b(PopupWindow p0) {
        int var1 = p0.getWindowLayoutType();
        return var1;
    }

    public static void c(PopupWindow p0, boolean p1) {
        p0.setOverlapAnchor(p1);
        return;
    }

    public static void d(PopupWindow p0, int p1) {
        p0.setWindowLayoutType(p1);
        return;
    }
}
