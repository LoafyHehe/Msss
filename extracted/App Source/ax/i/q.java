// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

import ax.wp.a;
import ax.xp.k;

public final class q extends k implements a {

    public final Object X;
    public final byte q;

    public q(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new k(0);
        return;
    }

    public final Object invoke() {
        Class var1 = d0.b.getClass();
        String var2 = d0.b.concat(".preferences_pb");
        Context var3 = this.X.getApplicationContext();
        File var4 = var3.getFilesDir();
        String var5 = "datastore/".concat(var2);
        new File(var4, var5);
        return new File(var4, var5);
        var4.b();
        return m.a;
    }
}
