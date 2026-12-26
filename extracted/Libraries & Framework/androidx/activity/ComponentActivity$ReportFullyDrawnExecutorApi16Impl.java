// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$ReportFullyDrawnExecutorApi16Impl (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import android.view.View;

class ComponentActivity$ReportFullyDrawnExecutorApi16Impl implements ComponentActivity$ReportFullyDrawnExecutor, ViewTreeObserver$OnDrawListener, Runnable {

    final long mEndWatchTimeMillis;
    boolean mOnDrawScheduled;
    Runnable mRunnable;
    final ComponentActivity this$0;

    ComponentActivity$ReportFullyDrawnExecutorApi16Impl(ComponentActivity p0) {
        this.this$0 = p0;
        super();
        long var1 = SystemClock.uptimeMillis();
        this.mEndWatchTimeMillis = (var1 + 10000L);
        this.mOnDrawScheduled = false;
        return;
    }

    public void activityDestroyed() {
        Window var1 = this.this$0.getWindow();
        View var2 = var1.getDecorView();
        boolean var3 = var2.removeCallbacks(this);
        Window var4 = this.this$0.getWindow();
        View var5 = var4.getDecorView();
        ViewTreeObserver var6 = var5.getViewTreeObserver();
        var6.removeOnDrawListener(this);
        return;
    }

    public void execute(Runnable p0) {
        this.mRunnable = p0;
        Window var1 = this.this$0.getWindow();
        View var2 = var1.getDecorView();
        if (this.mOnDrawScheduled) {
            Looper var3 = Looper.myLooper();
            Looper var4 = Looper.getMainLooper();
            if (var3 == var4) {
                var2.invalidate();
            } else {
                var2.postInvalidate();
                ComponentActivity$ReportFullyDrawnExecutorApi16Impl$$ExternalSyntheticLambda0 var5 = new ComponentActivity$ReportFullyDrawnExecutorApi16Impl$$ExternalSyntheticLambda0(this);
                var2.postOnAnimation(var5);
            }
        }
        return;
    }

    void lambda$execute$0$androidx-activity-ComponentActivity$ReportFullyDrawnExecutorApi16Impl() {
        if (this.mRunnable != null) {
            this.mRunnable.run();
            this.mRunnable = null;
        }
        return;
    }

    public void onDraw() {
        if (this.mRunnable != null) {
            this.mRunnable.run();
            this.mRunnable = null;
            boolean var1 = this.this$0.mFullyDrawnReporter.isFullyDrawnReported();
            if (!var1) { break; }
            this.mOnDrawScheduled = false;
            Window var2 = this.this$0.getWindow();
            View var3 = var2.getDecorView();
            boolean var4 = var3.post(this);
        } else {
            long var5 = SystemClock.uptimeMillis();
            if (Long.compare(var5, this.mEndWatchTimeMillis) > 0) {
                this.mOnDrawScheduled = false;
                Window var6 = this.this$0.getWindow();
                View var7 = var6.getDecorView();
                boolean var8 = var7.post(this);
            }
        }
        return;
    }

    public void run() {
        Window var1 = this.this$0.getWindow();
        View var2 = var1.getDecorView();
        ViewTreeObserver var3 = var2.getViewTreeObserver();
        var3.removeOnDrawListener(this);
        return;
    }

    public void viewCreated(View p0) {
        if (!this.mOnDrawScheduled) {
            this.mOnDrawScheduled = true;
            ViewTreeObserver var1 = p0.getViewTreeObserver();
            var1.addOnDrawListener(this);
        }
        return;
    }
}
