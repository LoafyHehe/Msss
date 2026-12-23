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
        super();
        return;
    }

    public final void run() {
        if (this.X.p0 >= 2) {
            // jump to target [offset 133]
        }
        this.X.p0 = 2;
        g var5 = g.e();
        StringBuilder var6 = new StringBuilder("Stopping work for WorkSpec ");
        StringBuilder var7 = var6.append(this.X.Y.a);
        String var8 = var6.toString();
        var5.a(d.v0, var8);
        Intent var10 = new Intent(this.X.q, SystemAlarmService.class);
        Intent var11 = var10.setAction("ACTION_STOP_WORK");
        b.e(var10, this.X.Y);
        e$b var13 = new e$b(this.X.X, var10, this.X.Z);
        this.X.r0.execute(var13);
        boolean var15 = this.X.Z.Z.f(this.X.Y.a);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 50]
        }
        g var19 = g.e();
        StringBuilder var20 = new StringBuilder("WorkSpec ");
        StringBuilder var21 = var20.append(this.X.Y.a);
        StringBuilder var22 = var20.append(" needs to be rescheduled");
        String var23 = var20.toString();
        var19.a(d.v0, var23);
        Intent var25 = new Intent(this.X.q, SystemAlarmService.class);
        Intent var26 = var25.setAction("ACTION_SCHEDULE_WORK");
        b.e(var25, this.X.Y);
        e$b var28 = new e$b(this.X.X, var25, this.X.Z);
        this.X.r0.execute(var28);
        g var30 = g.e();
        StringBuilder var31 = new StringBuilder("Processor does not have WorkSpec ");
        StringBuilder var32 = var31.append(var23);
        StringBuilder var33 = var31.append(". No need to reschedule");
        String var34 = var31.toString();
        var30.a(d.v0, var34);
        g var36 = g.e();
        StringBuilder var37 = new StringBuilder("Already stopped work for ");
        StringBuilder var38 = var37.append(var23);
        String var39 = var37.toString();
        var36.a(d.v0, var39);
        return;
        var39.e();
        return;
        SshAuthenticationService.a(var39);
        return;
        LinkedBlockingQueue var46 = new LinkedBlockingQueue();
        ThreadPoolExecutor var47 = new ThreadPoolExecutor(0, 1, 0L, this.X.Y, TimeUnit.MILLISECONDS, var46);
        h var48 = new h(var39, 0);
        var47.execute(var48);
        return;
    }
}
