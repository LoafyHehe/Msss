// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a5.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a5;

public final class g implements Runnable {

    public final Object X;
    public final byte q;

    public g(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        if (this.X.p0 >= 2) {
            // jump to target [offset 133]
        }
        this.X.p0 = 2;
        g var5 = g.e();
        new StringBuilder("Stopping work for WorkSpec ");
        StringBuilder var7 = new StringBuilder("Stopping work for WorkSpec ").append(this.X.Y.a);
        String var8 = new StringBuilder("Stopping work for WorkSpec ").toString();
        var5.a(d.v0, var8);
        new Intent(this.X.q, SystemAlarmService.class);
        Intent var11 = new Intent(this.X.q, SystemAlarmService.class).setAction("ACTION_STOP_WORK");
        b.e(new Intent(this.X.q, SystemAlarmService.class), this.X.Y);
        new e$b(this.X.X, new Intent(this.X.q, SystemAlarmService.class), this.X.Z);
        this.X.r0.execute(new e$b(this.X.X, new Intent(this.X.q, SystemAlarmService.class), this.X.Z));
        boolean var15 = this.X.Z.Z.f(this.X.Y.a);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 50]
        }
        g var19 = g.e();
        new StringBuilder("WorkSpec ");
        StringBuilder var21 = new StringBuilder("WorkSpec ").append(this.X.Y.a);
        StringBuilder var22 = new StringBuilder("WorkSpec ").append(" needs to be rescheduled");
        String var23 = new StringBuilder("WorkSpec ").toString();
        var19.a(d.v0, var23);
        new Intent(this.X.q, SystemAlarmService.class);
        Intent var26 = new Intent(this.X.q, SystemAlarmService.class).setAction("ACTION_SCHEDULE_WORK");
        b.e(new Intent(this.X.q, SystemAlarmService.class), this.X.Y);
        new e$b(this.X.X, new Intent(this.X.q, SystemAlarmService.class), this.X.Z);
        this.X.r0.execute(new e$b(this.X.X, new Intent(this.X.q, SystemAlarmService.class), this.X.Z));
        g var30 = g.e();
        new StringBuilder("Processor does not have WorkSpec ");
        StringBuilder var32 = new StringBuilder("Processor does not have WorkSpec ").append(var23);
        StringBuilder var33 = new StringBuilder("Processor does not have WorkSpec ").append(". No need to reschedule");
        String var34 = new StringBuilder("Processor does not have WorkSpec ").toString();
        var30.a(d.v0, var34);
        g var36 = g.e();
        new StringBuilder("Already stopped work for ");
        StringBuilder var38 = new StringBuilder("Already stopped work for ").append(var23);
        String var39 = new StringBuilder("Already stopped work for ").toString();
        var36.a(d.v0, var39);
        return;
        var39.e();
        return;
        SshAuthenticationService.a(var39);
        return;
        new LinkedBlockingQueue();
        new ThreadPoolExecutor(0, 1, 0L, this.X.Y, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        new h(var39, 0);
        new ThreadPoolExecutor(0, 1, 0L, this.X.Y, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new h(var39, 0));
        return;
    }
}
