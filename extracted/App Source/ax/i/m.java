// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

import ax.wp.a;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class m {

    private boolean a;
    private final CopyOnWriteArrayList b;
    private a c;

    public m(boolean p0) {
        new Object();
        new Object().a = p0;
        new CopyOnWriteArrayList();
        new Object().b = new CopyOnWriteArrayList();
        return;
    }

    public final void a(c p0) {
        Class var1 = p0.getClass();
        boolean var2 = this.b.add(p0);
        return;
    }

    public final a b() {
        return this.c;
    }

    public void c() {
        return;
    }

    public abstract void d();

    public void e(b p0) {
        Class var1 = p0.getClass();
        return;
    }

    public void f(b p0) {
        Class var1 = p0.getClass();
        return;
    }

    public final boolean g() {
        return this.a;
    }

    public final void h() {
        Iterator var1 = this.b.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        Object var6 = var1.next();
        var6.cancel();
        return;
    }

    public final void i(c p0) {
        Class var1 = p0.getClass();
        boolean var2 = this.b.remove(p0);
        return;
    }

    public final void j(boolean p0) {
        this.a = p0;
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        Object var5 = this.c.invoke();
        return;
    }

    public final void k(a p0) {
        this.c = p0;
        return;
    }
}
