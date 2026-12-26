// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

class ComponentActivity$6 implements LifecycleEventObserver {

    final ComponentActivity this$0;

    ComponentActivity$6(ComponentActivity p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void onStateChanged(LifecycleOwner p0, Lifecycle$Event p1) {
        if (p1 == Lifecycle$Event.ON_CREATE) {
            if (Build$VERSION.SDK_INT >= 33) {
                OnBackPressedDispatcher var1 = ComponentActivity.access$100(this.this$0);
                OnBackInvokedDispatcher var2 = ComponentActivity$Api33Impl.getOnBackInvokedDispatcher(p0);
                var1.setOnBackInvokedDispatcher(var2);
            }
        }
        return;
    }
}
