// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.u3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class u3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final Object Z;
    public final byte q;

    public u3(e4 p0, f9 p1, l9 p2) {
        this.q = 0;
        super();
        this.Y = p1;
        this.X = p2;
        this.Z = p0;
        return;
    }

    public u3(Object p0, Object p1, Object p2, byte p3) {
        this.q = p3;
        this.Y = p0;
        this.X = p1;
        this.Z = p2;
        super();
        return;
    }

    public final void run() {
        boolean var1 = TextUtils.isEmpty(this.Y);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        int var5 = Log.d("UserMessagingPlatform", "Error on action: empty action name");
        String var6 = this.Y.toLowerCase();
        boolean var7 = TextUtils.isEmpty(this.X);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        JSONObject var11 = new JSONObject();
        JSONObject var12 = new JSONObject(var11);
        String var13 = var12.toString();
        StringBuilder var14 = new StringBuilder("Action[");
        StringBuilder var15 = var14.append(var6);
        StringBuilder var16 = var14.append("]: ");
        StringBuilder var17 = var14.append(var13);
        String var18 = var14.toString();
        int var19 = Log.d("UserMessagingPlatform", var18);
        if (0 >= var14) {
            // jump to target [offset 98]
        }
        k var23 = new k(this.Z[0], var6, var12);
        FutureTask var24 = new FutureTask(var23);
        Executor var25 = this.Z[0].a();
        var25.execute(var24);
        Object var27 = var24.get();
        boolean var28 = var27.booleanValue();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 67]
        }
        StringBuilder var32 = new StringBuilder("Thread interrupted for Action[");
        StringBuilder var33 = var32.append(var6);
        StringBuilder var34 = var32.append("]: ");
        String var35 = var32.toString();
        int var36 = Log.d("UserMessagingPlatform", var35, var28);
        String var37 = e.b("Failed to run Action[", var6, "]: ");
        Throwable var38 = var28.getCause();
        int var39 = Log.d("UserMessagingPlatform", var37, var38);
        StringBuilder var40 = new StringBuilder("]: ");
        StringBuilder var41 = var40.append(var6);
        StringBuilder var42 = var40.append("]: failed to parse args: ");
        StringBuilder var43 = var40.append(var12);
        String var44 = var40.toString();
        int var45 = Log.d("UserMessagingPlatform", var44);
        return;
        if (0.Z != null && 0.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(0.q.o0);
        0.q.o0.o0.a("[sgtm] Discarding data. Failed to update batch upload status.");
        0.Z.k0(var12, "[sgtm] Discarding data. Failed to update batch upload status.");
        0.v();
        d3.m(0.q.o0.o0.o0);
        Long var55 = Long.valueOf("[sgtm] Discarding data. Failed to update batch upload status.".q, 0.Z);
        0.q.o0.o0.o0.o0.c("[sgtm] Failed to update batch upload status, rowId, exception", var55, var12);
        return;
        "[sgtm] Failed to update batch upload status, rowId, exception".e.A();
        Object var59 = var55.k();
        if (var59 != null && var59 != 0) {
            // jump to target [offset 8]
        }
        "[sgtm] Failed to update batch upload status, rowId, exception".e.W(var55.X, var12);
        "[sgtm] Failed to update batch upload status, rowId, exception".e.V(var55, var12);
        return;
    }
}
