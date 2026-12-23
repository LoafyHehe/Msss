// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.content.res.ColorStateList;
import android.widget.ImageView;

public final class d$a {

    public static ColorStateList a(ImageView p0) {
        ColorStateList var1 = p0.getImageTintList();
        return var1;
    }

    public static PorterDuff$Mode b(ImageView p0) {
        PorterDuff$Mode var1 = p0.getImageTintMode();
        return var1;
    }

    public static void c(ImageView p0, ColorStateList p1) {
        p0.setImageTintList(p1);
        return;
    }

    public static void d(ImageView p0, PorterDuff$Mode p1) {
        p0.setImageTintMode(p1);
        return;
    }
}
