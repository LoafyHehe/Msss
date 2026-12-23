// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.gg.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.gg;

public final class w implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public w(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public final void run() {
        m0.g3(this.X, this.Y);
        return;
        Context var3 = this.X.q.getContext();
        String var4 = var3.getString(2131952421);
        String var5 = var3.getString(2131952423);
        String var6 = this.Y.replace(32, 160);
        array[idx] = var6;
        String var8 = String.format(var5, new Object[1]);
        String var9 = var3.getString(2131952422);
        Calendar var10 = f0.f();
        long var11 = var10.getTimeInMillis();
        new Date(var11, r13);
        String var13 = this.X.Y.format(new Date(var11, r13));
        String var14 = var13.replace(32, 160);
        array[idx] = var14;
        String var16 = String.format(var9, new Object[1]);
        new StringBuilder();
        StringBuilder var18 = new StringBuilder().append(var4);
        StringBuilder var19 = new StringBuilder().append("\n");
        StringBuilder var20 = new StringBuilder().append(var8);
        StringBuilder var21 = new StringBuilder().append("\n");
        StringBuilder var22 = new StringBuilder().append(var16);
        String var23 = new StringBuilder().toString();
        this.X.q.setError(var23);
        this.X.a();
        return;
        JobInfoSchedulerService.a(this.X, var23);
        return;
        i$a.g(this.X, var23);
        return;
        y0.C0(this.X, var23);
        return;
        var23.run();
        this.X.a();
        return;
        this.X.a();
        throw this.X.q;
        this.X.a(var23);
        return;
        this.X.a(var23);
        return;
    }
}
