// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

class ComponentActivity$2 implements LifecycleEventObserver {

    final ComponentActivity this$0;

    ComponentActivity$2(ComponentActivity p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void onStateChanged(LifecycleOwner p0, Lifecycle$Event p1) {
        if (p1 == Lifecycle$Event.ON_STOP) {
            Window var1 = this.this$0.getWindow();
            if (var1 != null) {
                View var2 = var1.peekDecorView();
            }
            if (false) {
                ComponentActivity$Api19Impl.cancelPendingInputEvents(null);
            }
        }
        return;
    }
}
