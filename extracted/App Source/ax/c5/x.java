// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import java.util.List;

public final class x {

    private final List a;
    private final c0 b;
    private int c;
    private final Object d;

    public x() {
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        new x$a(new Object());
        new Object().b = new x$a(new Object());
        new Object().c = 0;
        new Object();
        new Object().d = new Object();
        return;
    }

    private void d() {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        Object var6 = var1.next();
        var6.a();
        return;
    }

    public c0 a() {
        return this.b;
    }

    public boolean b() {
        boolean var1 = this.c();
        return var1;
        throw var1;
    }

    public boolean c() {
        if (this.c <= 0) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
    }

    public void e() {
        if (this.c <= 0) {
            // jump to target [offset 29]
        }
        new StringBuilder("Resetting OperationMonitor with ");
        StringBuilder var5 = new StringBuilder("Resetting OperationMonitor with ").append(this.c);
        StringBuilder var6 = new StringBuilder("Resetting OperationMonitor with ").append(" active operations.");
        String var7 = new StringBuilder("Resetting OperationMonitor with ").toString();
        int var8 = Log.w("OperationMonitor", var7);
        this.c = 0;
        this.d();
        return;
        throw 0;
    }

    public void f() {
        this.c = this.c;
        if (this.c != 1) {
            // jump to target [offset 8]
        }
        this.d();
        return;
        throw this.c;
    }

    public void g() {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 6]
        }
        return;
        this.c = this.c;
        if (this.c != null && this.c != 0) {
            // jump to target [offset 5]
        }
        this.d();
        return;
        throw this.c;
    }
}
