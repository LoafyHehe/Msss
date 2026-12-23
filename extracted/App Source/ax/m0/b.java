// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.Activity;
import ax.n0.b;

public final class b extends b {

    public static final int a;

    public static void g(Activity p0) {
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 6]
        }
        p0.recreate();
        return;
        Looper var6 = p0.getMainLooper();
        new Handler(var6);
        new x(p0, 1);
        boolean var9 = new Handler(var6).post(new x(p0, 1));
        return;
    }
}
