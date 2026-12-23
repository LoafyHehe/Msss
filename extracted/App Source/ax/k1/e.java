// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k1.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k1;

import ax.wp.a;
import ax.xp.k;

public final class e extends k implements a {

    public final g q;

    public e(g p0) {
        this.q = p0;
        new k(0);
        return;
    }

    public final Object invoke() {
        Object var1 = this.q.d.invoke();
        boolean var2 = var1.isAbsolute();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        a0 var6 = var1.k();
        return var6;
        new StringBuilder("OkioStorage requires absolute paths, but did not get an absolute path from producePath = ");
        StringBuilder var9 = new StringBuilder("OkioStorage requires absolute paths, but did not get an absolute path from producePath = ").append(var6);
        StringBuilder var10 = new StringBuilder("OkioStorage requires absolute paths, but did not get an absolute path from producePath = ").append(", instead got ");
        StringBuilder var11 = new StringBuilder("OkioStorage requires absolute paths, but did not get an absolute path from producePath = ").append(var1);
        String var12 = new StringBuilder("OkioStorage requires absolute paths, but did not get an absolute path from producePath = ").toString();
        String var13 = var12.toString();
        new IllegalStateException(var13);
        throw new IllegalStateException(var13);
    }
}
