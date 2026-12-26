// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$ReportFullyDrawnExecutorApi1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import android.os.Handler;
import android.view.View;

class ComponentActivity$ReportFullyDrawnExecutorApi1 implements ComponentActivity$ReportFullyDrawnExecutor {

    final Handler mHandler;

    ComponentActivity$ReportFullyDrawnExecutorApi1() {
        super();
        Handler var1 = this.createHandler();
        this.mHandler = var1;
        return;
    }

    private Handler createHandler() {
        Looper var1 = Looper.myLooper();
        if (var1 == null) {
            Looper var2 = Looper.getMainLooper();
        }
        Handler var3 = new Handler(var2);
        return var3;
    }

    public void activityDestroyed() {
        return;
    }

    public void execute(Runnable p0) {
        boolean var1 = this.mHandler.postAtFrontOfQueue(p0);
        return;
    }

    public void viewCreated(View p0) {
        return;
    }
}
