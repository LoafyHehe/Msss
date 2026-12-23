// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;

public final class q3 implements Callable {

    public final byte a;
    public final Object b;
    public final Object c;

    public q3(e4 p0, l9 p1) {
        this.a = 0;
        super();
        this.b = p1;
        this.c = p0;
        return;
    }

    public q3(u2 p0, String p1) {
        this.a = 1;
        super();
        this.b = p0;
        this.c = p1;
        return;
    }

    public final Object call() {
        switch (this.a) { /* cases omitted */ }
        q2 var1 = new q2(this.b, this.c);
        j var2 = new j("internal.remoteConfig");
        b9 var3 = new b9(var2, var1);
        Object var4 = var2.X.put("getValue", var3);
        return var2;
        var3.e.A();
        Bundle var5 = var3.e.p0(var2.X.q);
        o var6 = new o(var5);
        return var6;
    }
}
