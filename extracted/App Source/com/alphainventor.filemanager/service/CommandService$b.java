// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 127]
        }
        StringBuilder var5 = new StringBuilder("current service null=");
        CommandService var6 = CommandService.b();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        StringBuilder var10 = var5.append(0);
        StringBuilder var11 = var5.append(",diff=");
        CommandService var12 = CommandService.b();
        if (var12 == this.X) {
            // jump to target [offset 4]
        }
        StringBuilder var16 = var5.append(0);
        StringBuilder var17 = var5.append(",this service destroyed=");
        boolean var18 = CommandService.c(this.X);
        StringBuilder var19 = var5.append(var18);
        StringBuilder var20 = var5.append(",not started?");
        long var21 = CommandService.d();
        if (",not started?" >= 0) {
            // jump to target [offset 4]
        }
        StringBuilder var25 = var5.append(0);
        StringBuilder var26 = var5.append(":");
        long var27 = CommandService.d();
        if (":" <= 0) {
            // jump to target [offset 3]
        }
        StringBuilder var31 = var5.append(1);
        String var32 = var5.toString();
        b var33 = c.h();
        b var34 = var33.f();
        b var35 = var34.b("!!! PENDING CHECK NOT STARTED !!!");
        b var36 = var35.g(var32);
        var36.h();
        long var38 = CommandService.f(this.X, 0L, r2);
        return;
        boolean var40 = CommandService.c(this.X);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 8]
        }
        b.g("CommandService started but destroyed");
        return;
        long var46 = CommandService.e(this.X);
        if (this.X != null && this.X != 0) {
            // jump to target [offset 12]
        }
        long var50 = CommandService.f(this.X, 0L, r2);
        this.X.h();
        return;
    }
}
