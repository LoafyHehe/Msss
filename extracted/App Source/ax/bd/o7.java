// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.app.job.JobParameters;

public final class o7 implements Runnable {

    public final w1 X;
    public final JobParameters Y;
    public final q7 q;

    public o7(q7 p0, w1 p1, JobParameters p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public final void run() {
        this.X.w0.a("AppMeasurementJobService processed last upload request.");
        this.q.a.c(this.Y);
        return;
    }
}
