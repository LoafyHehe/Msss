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
        super();
        ArrayList var1 = new ArrayList();
        this.a = var1;
        x$a var2 = new x$a(this);
        this.b = var2;
        this.c = 0;
        Object var3 = new Object();
        this.d = var3;
        return;
    }

    private void d() {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.a();
            continue;
        }
        return;
    }

    public c0 a() {
        return this.b;
    }

    public boolean b() {
        boolean var1 = this.c();
        return var1;
        throw var2;
    }

    public boolean c() {
        if (this.c > 0) {
        } else {
        }
        return false;
        throw var1;
    }

    public void e() {
        if (this.c > 0) {
            StringBuilder var1 = new StringBuilder("Resetting OperationMonitor with ");
            var1.append(this.c);
            var1.append(" active operations.");
            String var2 = var1.toString();
            int var3 = Log.w("OperationMonitor", var2);
        } else {
            this.c = 0;
            this.d();
            return;
        }
        throw var4;
    }

    public void f() {
        this.c = (this.c + 1);
        if ((this.c + 1) == 1) {
            this.d();
        } else {
            return;
        }
        throw var1;
    }

    public void g() {
        if (this.c == 0) {
            return;
        } else {
            this.c = (this.c + this.c);
            if ((this.c + this.c) == 0) {
                this.d();
            }
            return;
        }
        throw var1;
    }
}
