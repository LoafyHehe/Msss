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
        switch (this.q) { /* cases omitted */ }
        if (this.X.p0 < 2) {
            this.X.p0 = 2;
            g var1 = g.e();
            StringBuilder var2 = new StringBuilder("Stopping work for WorkSpec ");
            var2.append(this.X.Y.a);
            String var3 = var2.toString();
            var1.a(d.v0, var3);
            Intent var4 = new Intent(this.X.q, SystemAlarmService.class);
            Intent var5 = var4.setAction("ACTION_STOP_WORK");
            b.e(var4, this.X.Y);
            e$b var6 = new e$b(this.X.X, var4, this.X.Z);
            this.X.r0.execute(var6);
            boolean var7 = this.X.Z.Z.f(this.X.Y.a);
            if (var7) {
                g var8 = g.e();
                StringBuilder var9 = new StringBuilder("WorkSpec ");
                var9.append(this.X.Y.a);
                var9.append(" needs to be rescheduled");
                String var10 = var9.toString();
                var8.a(d.v0, var10);
                Intent var11 = new Intent(this.X.q, SystemAlarmService.class);
                Intent var12 = var11.setAction("ACTION_SCHEDULE_WORK");
                b.e(var11, this.X.Y);
                e$b var13 = new e$b(this.X.X, var11, this.X.Z);
                this.X.r0.execute(var13);
            } else {
                g var14 = g.e();
                StringBuilder var15 = new StringBuilder("Processor does not have WorkSpec ");
                var15.append(this.X.Y.a);
                var15.append(". No need to reschedule");
                String var16 = var15.toString();
                var14.a(d.v0, var16);
                g var17 = g.e();
                StringBuilder var18 = new StringBuilder("Already stopped work for ");
                var18.append(this.X.Y.a);
                String var19 = var18.toString();
                var17.a(d.v0, var19);
            }
        }
        return;
        var19.e();
        return;
        SshAuthenticationService.a(var19);
        return;
        LinkedBlockingQueue var20 = new LinkedBlockingQueue();
        ThreadPoolExecutor var21 = new ThreadPoolExecutor(0, 1, 0L, this.X.Y, TimeUnit.MILLISECONDS, var20);
        h var22 = new h(var19, 0);
        var21.execute(var22);
        return;
    }
}
