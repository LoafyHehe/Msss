// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.result.ActivityResultRegistry$LifecycleContainer (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity.result;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import java.util.ArrayList;

class ActivityResultRegistry$LifecycleContainer {

    final Lifecycle mLifecycle;
    private final ArrayList mObservers;

    ActivityResultRegistry$LifecycleContainer(Lifecycle p0) {
        super();
        this.mLifecycle = p0;
        ArrayList var1 = new ArrayList();
        this.mObservers = var1;
        return;
    }

    void addObserver(LifecycleEventObserver p0) {
        this.mLifecycle.addObserver(p0);
        boolean var1 = this.mObservers.add(p0);
        return;
    }

    void clearObservers() {
        Iterator var1 = this.mObservers.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            this.mLifecycle.removeObserver(var3);
            continue;
        }
        this.mObservers.clear();
        return;
    }
}
