// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.wp.a;
import ax.xp.k;

public final class e0 extends k implements a {

    public final m q;

    public e0(m p0) {
        this.q = p0;
        new k(0);
        return;
    }

    public final Object invoke() {
        Object var1 = this.q.a.e.getValue();
        String var2 = var1.toString();
        boolean var3 = g.f.contains(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 51]
        }
        boolean var7 = g.f.add(var2);
        Object var8 = this.q.a.e.getValue();
        Object var9 = this.q.a.e.getValue();
        Object var10 = this.q.a.c.i(var9, this.q.a.a);
        new f(this.q.a);
        new j(this.q.a.a, var8, this.q.a.b, var10, new f(this.q.a));
        return new j(this.q.a.a, var8, this.q.a.b, var10, new f(this.q.a));
        new StringBuilder(var10);
        StringBuilder var15 = new StringBuilder(var10).append(var9);
        StringBuilder var16 = new StringBuilder(var10).append(". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).");
        String var17 = new StringBuilder(var10).toString();
        String var18 = var17.toString();
        new IllegalStateException(var18);
        throw new IllegalStateException(var18);
        throw var18;
    }
}
