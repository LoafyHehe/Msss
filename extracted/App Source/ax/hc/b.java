// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public final class b implements Application$ActivityLifecycleCallbacks, ComponentCallbacks2 {

    public static final b n0;
    public final AtomicBoolean X;
    public final ArrayList Y;
    public boolean Z;
    public final AtomicBoolean q;

    static {
        new b();
        b.n0 = new b();
        return;
    }

    public b() {
        new Object();
        new AtomicBoolean();
        new Object().q = new AtomicBoolean();
        new AtomicBoolean();
        new Object().X = new AtomicBoolean();
        new ArrayList();
        new Object().Y = new ArrayList();
        new Object().Z = 0;
        return;
    }

    public static void b(Application p0) {
        if (b.n0.Z != null && b.n0.Z != 0) {
            // jump to target [offset 14]
        }
        p0.registerActivityLifecycleCallbacks(b.n0);
        p0.registerComponentCallbacks(b.n0);
        b.n0.Z = 1;
        return;
        throw 1;
    }

    public final void a(b$a p0) {
        boolean var1 = this.Y.add(p0);
        return;
        throw p0;
    }

    public final void c(boolean p0) {
        int var1 = this.Y.size();
        if (0 >= var1) {
            // jump to target [offset 16]
        }
        Object var5 = this.Y.get(0);
        var5.a(p0);
        return;
        throw p0;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        boolean var1 = this.q.compareAndSet(1, 0);
        this.X.set(1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.c(0);
        return;
    }

    public final void onActivityDestroyed(Activity p0) {
        return;
    }

    public final void onActivityPaused(Activity p0) {
        return;
    }

    public final void onActivityResumed(Activity p0) {
        boolean var1 = this.q.compareAndSet(1, 0);
        this.X.set(1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.c(0);
        return;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityStarted(Activity p0) {
        return;
    }

    public final void onActivityStopped(Activity p0) {
        return;
    }

    public final void onConfigurationChanged(Configuration p0) {
        return;
    }

    public final void onLowMemory() {
        return;
    }

    public final void onTrimMemory(int p0) {
        if (p0 != 20) {
            // jump to target [offset 20]
        }
        boolean var4 = this.q.compareAndSet(0, 1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 10]
        }
        this.X.set(1);
        this.c(1);
        return;
    }
}
