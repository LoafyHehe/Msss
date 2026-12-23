// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.CommandService$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

class CommandService$b implements Runnable {

    final CommandService X;
    final long q;

    public CommandService$b(CommandService p0, long p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void run() {
        boolean var1 = CommandService.a(this.X);
        if (!var1) {
            StringBuilder var2 = new StringBuilder("current service null=");
            CommandService var3 = CommandService.b();
            if (var3 == null) {
            } else {
            }
            var2.append(false);
            var2.append(",diff=");
            CommandService var4 = CommandService.b();
            if (var4 != this.X) {
            } else {
            }
            var2.append(false);
            var2.append(",this service destroyed=");
            boolean var5 = CommandService.c(this.X);
            var2.append(var5);
            var2.append(",not started?");
            long var6 = CommandService.d();
            if (",not started?" < 0) {
            } else {
            }
            var2.append(false);
            var2.append(":");
            long var7 = CommandService.d();
            if (":" > 0) {
            }
            var2.append(true);
            String var8 = var2.toString();
            b var9 = c.h();
            b var10 = var9.f();
            b var11 = var10.b("!!! PENDING CHECK NOT STARTED !!!");
            b var12 = var11.g(var8);
            var12.h();
            long var13 = CommandService.f(this.X, 0L, r2);
            return;
        }
        boolean var14 = CommandService.c(this.X);
        if (var14) {
            b.g("CommandService started but destroyed");
            return;
        }
        long var15 = CommandService.e(this.X);
        if (this.X == null) {
            long var16 = CommandService.f(this.X, 0L, r2);
            this.X.h();
        }
        return;
    }
}
