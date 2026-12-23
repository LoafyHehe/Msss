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
        switch (this.q) { /* cases omitted */ }
        boolean var1 = TextUtils.isEmpty(this.Y);
        if (var1) {
            int var2 = Log.d("UserMessagingPlatform", "Error on action: empty action name");
        } else {
            String var3 = this.Y.toLowerCase();
            boolean var4 = TextUtils.isEmpty(this.X);
            if (var4) {
                JSONObject var5 = new JSONObject();
            } else {
                JSONObject var6 = new JSONObject(this.X);
            }
            String var7 = var6.toString();
            StringBuilder var8 = new StringBuilder("Action[");
            var8.append(var3);
            var8.append("]: ");
            var8.append(var7);
            String var9 = var8.toString();
            int var10 = Log.d("UserMessagingPlatform", var9);
            if (0 < this.Z.length) {
                k var11 = new k(this.Z[0], var3, var6);
                FutureTask var12 = new FutureTask(var11);
                Executor var13 = this.Z[0].a();
                var13.execute(var12);
                Object var14 = var12.get();
                boolean var15 = var14.booleanValue();
                if (!var15) {
                    StringBuilder var18 = new StringBuilder("Thread interrupted for Action[");
                    var18.append(var3);
                    var18.append("]: ");
                    String var19 = var18.toString();
                    int var20 = Log.d("UserMessagingPlatform", var19, var16);
                    String var21 = e.b("Failed to run Action[", var3, "]: ");
                    Throwable var22 = var17.getCause();
                    int var23 = Log.d("UserMessagingPlatform", var21, var22);
                    continue;
                    StringBuilder var24 = new StringBuilder("]: ");
                    var24.append(var3);
                    var24.append("]: failed to parse args: ");
                    var24.append(var6);
                    String var25 = var24.toString();
                    int var26 = Log.d("UserMessagingPlatform", var25);
                }
            }
        }
        return;
        if (this.Y.Z == null) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.a("[sgtm] Discarding data. Failed to update batch upload status.");
        } else {
            this.Y.Z.k0(this.X, this.Z);
            this.Y.v();
            d3.m(this.Y.q.o0);
            Long var28 = Long.valueOf(this.Z.q, this.Y.Z);
            this.Y.q.o0.o0.c("[sgtm] Failed to update batch upload status, rowId, exception", var28, var27);
        }
        return;
        "[sgtm] Discarding data. Failed to update batch upload status.".e.A();
        Object var29 = this.Y.k();
        if (var29 == null) {
            "[sgtm] Discarding data. Failed to update batch upload status.".e.W(this.Y.X, this.X);
        } else {
            "[sgtm] Discarding data. Failed to update batch upload status.".e.V(this.Y, this.X);
        }
        return;
    }
}
