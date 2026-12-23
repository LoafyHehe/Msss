// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.content.res.ColorStateList;
import android.widget.ImageView;

public final class d {

    public static void a(ImageView p0, ColorStateList p1) {
        d$a.c(p0, p1);
        if (Build$VERSION.SDK_INT != 21) {
            // jump to target [offset 30]
        }
        Drawable var5 = p0.getDrawable();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 24]
        }
        ColorStateList var9 = d$a.a(p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 18]
        }
        boolean var13 = var5.isStateful();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 9]
        }
        int[] var17 = p0.getDrawableState();
        boolean var18 = var5.setState(var17);
        p0.setImageDrawable(var5);
        return;
    }
}
