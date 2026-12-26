// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

class ComponentActivity$4 implements LifecycleEventObserver {

    final ComponentActivity this$0;

    ComponentActivity$4(ComponentActivity p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void onStateChanged(LifecycleOwner p0, Lifecycle$Event p1) {
        this.this$0.ensureViewModelStore();
        Lifecycle var1 = this.this$0.getLifecycle();
        var1.removeObserver(this);
        return;
    }
}
