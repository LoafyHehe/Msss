// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.app.Activity;
import android.os.Bundle;

class b$b implements Application$ActivityLifecycleCallbacks {

    final b q;

    public b$b(b p0) {
        this.q = p0;
        new Object();
        return;
    }

    public void onActivityCreated(Activity p0, Bundle p1) {
        return;
    }

    public void onActivityDestroyed(Activity p0) {
        return;
    }

    public void onActivityPaused(Activity p0) {
        AtomicInteger var1 = b.c(this.q);
        int var2 = var1.decrementAndGet();
        return;
    }

    public void onActivityResumed(Activity p0) {
        AtomicInteger var1 = b.c(this.q);
        int var2 = var1.incrementAndGet();
        return;
    }

    public void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        return;
    }

    public void onActivityStarted(Activity p0) {
        return;
    }

    public void onActivityStopped(Activity p0) {
        return;
    }
}
