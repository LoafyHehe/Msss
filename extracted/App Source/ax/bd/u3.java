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
        new Object();
        new Object().Y = p1;
        new Object().X = p2;
        new Object().Z = p0;
        return;
    }

    public u3(Object p0, Object p1, Object p2, byte p3) {
        this.q = p3;
        this.Y = p0;
        this.X = p1;
        this.Z = p2;
        new Object();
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
        new JSONObject();
        new JSONObject(new JSONObject());
        String var13 = new JSONObject(new JSONObject()).toString();
        new StringBuilder("Action[");
        StringBuilder var15 = new StringBuilder("Action[").append(var6);
        StringBuilder var16 = new StringBuilder("Action[").append("]: ");
        StringBuilder var17 = new StringBuilder("Action[").append(var13);
        String var18 = new StringBuilder("Action[").toString();
        int var19 = Log.d("UserMessagingPlatform", var18);
        if (0 >= new StringBuilder("Action[")) {
            // jump to target [offset 98]
        }
        new k(this.Z[idx], var6, new JSONObject(new JSONObject()));
        new FutureTask(new k(this.Z[idx], var6, new JSONObject(new JSONObject())));
        Executor var25 = this.Z[idx].a();
        var25.execute(new FutureTask(new k(this.Z[idx], var6, new JSONObject(new JSONObject()))));
        Object var27 = new FutureTask(new k(this.Z[idx], var6, new JSONObject(new JSONObject()))).get();
        boolean var28 = var27.booleanValue();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 67]
        }
        new StringBuilder("Thread interrupted for Action[");
        StringBuilder var33 = new StringBuilder("Thread interrupted for Action[").append(var6);
        StringBuilder var34 = new StringBuilder("Thread interrupted for Action[").append("]: ");
        String var35 = new StringBuilder("Thread interrupted for Action[").toString();
        int var36 = Log.d("UserMessagingPlatform", var35, var28);
        String var37 = e.b("Failed to run Action[", var6, "]: ");
        Throwable var38 = var28.getCause();
        int var39 = Log.d("UserMessagingPlatform", var37, var38);
        new StringBuilder("]: ");
        StringBuilder var41 = new StringBuilder("]: ").append(var6);
        StringBuilder var42 = new StringBuilder("]: ").append("]: failed to parse args: ");
        StringBuilder var43 = new StringBuilder("]: ").append(new JSONObject(new JSONObject()));
        String var44 = new StringBuilder("]: ").toString();
        int var45 = Log.d("UserMessagingPlatform", var44);
        return;
        if (0.Z != null && 0.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(0.q.o0);
        0.q.o0.o0.a("[sgtm] Discarding data. Failed to update batch upload status.");
        0.Z.k0(new JSONObject(new JSONObject()), "[sgtm] Discarding data. Failed to update batch upload status.");
        0.v();
        d3.m(0.q.o0.o0.o0);
        Long var55 = Long.valueOf("[sgtm] Discarding data. Failed to update batch upload status.".q, 0.Z);
        0.q.o0.o0.o0.o0.c("[sgtm] Failed to update batch upload status, rowId, exception", var55, new JSONObject(new JSONObject()));
        return;
        "[sgtm] Failed to update batch upload status, rowId, exception".e.A();
        Object var59 = var55.k();
        if (var59 != null && var59 != 0) {
            // jump to target [offset 8]
        }
        "[sgtm] Failed to update batch upload status, rowId, exception".e.W(var55.X, new JSONObject(new JSONObject()));
        "[sgtm] Failed to update batch upload status, rowId, exception".e.V(var55, new JSONObject(new JSONObject()));
        return;
    }
}
