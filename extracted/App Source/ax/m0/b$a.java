// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.Activity;
import android.app.SharedElementCallback;

public final class b$a {

    public static void a(Activity p0) {
        p0.finishAfterTransition();
        return;
    }

    public static void b(Activity p0) {
        p0.postponeEnterTransition();
        return;
    }

    public static void c(Activity p0, SharedElementCallback p1) {
        p0.setEnterSharedElementCallback(p1);
        return;
    }

    public static void d(Activity p0, SharedElementCallback p1) {
        p0.setExitSharedElementCallback(p1);
        return;
    }

    public static void e(Activity p0) {
        p0.startPostponedEnterTransition();
        return;
    }
}
