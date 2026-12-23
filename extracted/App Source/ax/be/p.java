// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.be.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.be;

import android.content.Context;

public final class p {

    public static float a(Context p0, int p1) {
        Resources var1 = p0.getResources();
        DisplayMetrics var2 = var1.getDisplayMetrics();
        float var3 = TypedValue.applyDimension(1, ((float) p1), var2);
        return var3;
    }

    public static PorterDuff$Mode b(int p0, PorterDuff$Mode p1) {
        if (p0 != 3) {
            if (p0 != 5) {
                if (p0 != 9) {
                    switch (p0) { /* cases omitted */ }
                    return p1;
                    return PorterDuff$Mode.ADD;
                    return PorterDuff$Mode.SCREEN;
                    return PorterDuff$Mode.MULTIPLY;
                }
                return PorterDuff$Mode.SRC_ATOP;
            }
            return PorterDuff$Mode.SRC_IN;
        }
        return PorterDuff$Mode.SRC_OVER;
    }
}
