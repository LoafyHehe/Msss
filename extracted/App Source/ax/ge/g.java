// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ge.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ge;

import android.content.res.Configuration;
import android.graphics.Typeface;

public final class g {

    public static Typeface a(Configuration p0, Typeface p1) {
        if (Build$VERSION.SDK_INT < 31) {
            // jump to target [offset 40]
        }
        int var4 = d.f(p0);
        if (var4 == 2147483647) {
            // jump to target [offset 31]
        }
        if (var4 == null || var4 == 0) {
            // jump to target [offset 29]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 27]
        }
        int var14 = p1.getWeight();
        int var15 = d.f(p0);
        int var16 = m0.d(var14, 1, 1000);
        boolean var17 = p1.isItalic();
        Typeface var18 = Typeface.create(p1, var16, var17);
        return var18;
        return 0;
    }
}
