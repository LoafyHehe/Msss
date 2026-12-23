// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e2.d$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e2;

import java.util.concurrent.FutureTask;

public final class d$b extends FutureTask {

    public final d q;

    public d$b(d p0, d$a p1) {
        this.q = p0;
        new FutureTask(p1);
        return;
    }

    public final void done() {
        Object var1 = this.get();
        boolean var2 = this.q.Z.get();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 38]
        }
        this.q.d(var1);
        return;
        b.s("An error occurred while executing doInBackground()", this.q);
        return;
        boolean var10 = this.q.Z.get();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 22]
        }
        this.q.d(0);
        Throwable var15 = this.q.getCause();
        b.s(0, var15);
        return;
        int var18 = Log.w("AsyncTask", 0);
        return;
    }
}
