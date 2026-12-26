// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

class ComponentActivity$3 implements LifecycleEventObserver {

    final ComponentActivity this$0;

    ComponentActivity$3(ComponentActivity p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void onStateChanged(LifecycleOwner p0, Lifecycle$Event p1) {
        if (p1 == Lifecycle$Event.ON_DESTROY) {
            this.this$0.mContextAwareHelper.clearAvailableContext();
            boolean var1 = this.this$0.isChangingConfigurations();
            if (!var1) {
                ViewModelStore var2 = this.this$0.getViewModelStore();
                var2.clear();
            }
            this.this$0.mReportFullyDrawnExecutor.activityDestroyed();
        }
        return;
    }
}
