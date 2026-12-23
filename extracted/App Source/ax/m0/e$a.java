// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.Activity;
import android.os.Bundle;

public final class e$a implements Application$ActivityLifecycleCallbacks {

    public Activity X;
    public final int Y;
    public boolean Z;
    public boolean n0;
    public boolean o0;
    public Object q;

    public e$a(Activity p0) {
        new Object();
        new Object().Z = 0;
        new Object().n0 = 0;
        new Object().o0 = 0;
        new Object().X = p0;
        int var6 = p0.hashCode();
        new Object().Y = var6;
        return;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityDestroyed(Activity p0) {
        if (this.X != p0) {
            // jump to target [offset 8]
        }
        this.X = 0;
        this.n0 = 1;
        return;
    }

    public final void onActivityPaused(Activity p0) {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 60]
        }
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 56]
        }
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 52]
        }
        Object var10 = e.c.get(p0);
        if (var10 != this.q) {
            // jump to target [offset 42]
        }
        int var14 = p0.hashCode();
        if (var14 == this.Y) {
            // jump to target [offset 3]
        }
        Object var18 = e.b.get(p0);
        new l5(var18, var10);
        boolean var20 = e.g.postAtFrontOfQueue(new l5(var18, var10));
        this.o0 = 1;
        this.q = 0;
        return;
        int var24 = Log.e("ActivityRecreator", "Exception while fetching field values", 0);
        return;
    }

    public final void onActivityResumed(Activity p0) {
        return;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityStarted(Activity p0) {
        if (this.X != p0) {
            // jump to target [offset 5]
        }
        this.Z = 1;
        return;
    }

    public final void onActivityStopped(Activity p0) {
        return;
    }
}
