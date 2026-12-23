// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.be.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.be;

import android.graphics.Rect;
import android.view.WindowManager;

public final class r {

    public static Rect a(WindowManager p0) {
        WindowMetrics var1 = p0.getCurrentWindowMetrics();
        Rect var2 = var1.getBounds();
        return var2;
    }
}
