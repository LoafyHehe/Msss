// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$ReportFullyDrawnExecutor (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import android.view.View;
import java.util.concurrent.Executor;

interface ComponentActivity$ReportFullyDrawnExecutor extends Executor {

    public abstract void activityDestroyed();

    public abstract void viewCreated(View p0);
}
