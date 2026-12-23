// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import ax.i5.f;
import ax.jp.j;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class m {

    public final i a;
    public final AtomicBoolean b;
    public final j c;

    public m(i p0) {
        Class var1 = p0.getClass();
        new Object();
        new Object().a = p0;
        new AtomicBoolean(0);
        new Object().b = new AtomicBoolean(0);
        new m$a(new Object());
        new j(new m$a(new Object()));
        new Object().c = new j(new m$a(new Object()));
        return;
    }

    public final f a() {
        this.a.a();
        boolean var2 = this.b.compareAndSet(0, 1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        Object var6 = this.c.getValue();
        return var6;
        String var8 = this.b();
        Class var9 = var6.getClass();
        var6.a();
        var6.b();
        c var12 = var6.g();
        b var13 = var12.S();
        f var14 = var13.A(var8);
        return var14;
    }

    public String b() {
        return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
    }

    public final void c(f p0) {
        Class var1 = p0.getClass();
        Object var2 = this.c.getValue();
        if (p0 != var2) {
            // jump to target [offset 8]
        }
        this.b.set(0);
        return;
    }
}
