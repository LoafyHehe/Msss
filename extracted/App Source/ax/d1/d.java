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
        if (Build$VERSION.SDK_INT == 21) {
            Drawable var1 = p0.getDrawable();
            if (var1 != null) {
                ColorStateList var2 = d$a.a(p0);
                if (var2 != null) {
                    boolean var3 = var1.isStateful();
                    if (var3) {
                        int[] var4 = p0.getDrawableState();
                        boolean var5 = var1.setState(var4);
                    }
                    p0.setImageDrawable(var1);
                }
            }
        }
        return;
    }
}
