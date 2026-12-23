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
        new Object();
        new Object().b = p1;
        new Object().c = p0;
        return;
    }

    public q3(u2 p0, String p1) {
        this.a = 1;
        new Object();
        new Object().b = p0;
        new Object().c = p1;
        return;
    }

    public final Object call() {
        new q2(this.b, this.c);
        new j("internal.remoteConfig");
        new b9(new j("internal.remoteConfig"), new q2(this.b, this.c));
        Object var4 = new j("internal.remoteConfig").X.put("getValue", new b9(new j("internal.remoteConfig"), new q2(this.b, this.c)));
        return new j("internal.remoteConfig");
        new b9(new j("internal.remoteConfig"), new q2(this.b, this.c)).e.A();
        Bundle var7 = new b9(new j("internal.remoteConfig"), new q2(this.b, this.c)).e.p0(new j("internal.remoteConfig").X.q);
        new o(var7);
        return new o(var7);
    }
}
