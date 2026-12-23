// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import android.database.Cursor;
import ax.i5.c;
import ax.i5.e;
import ax.j5.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public abstract class i {

    public b a;
    public Executor b;
    public c c;
    public final h d;
    public boolean e;
    public ArrayList f;
    public final LinkedHashMap g;
    public final ReentrantReadWriteLock h;
    public final ThreadLocal i;
    public final Map j;
    public final LinkedHashMap k;

    public i() {
        new Object();
        h var2 = new Object().d();
        new Object().d = var2;
        new LinkedHashMap();
        new Object().g = new LinkedHashMap();
        new ReentrantReadWriteLock();
        new Object().h = new ReentrantReadWriteLock();
        new ThreadLocal();
        new Object().i = new ThreadLocal();
        new LinkedHashMap();
        Map var11 = DesugarCollections.synchronizedMap(new LinkedHashMap());
        Class var12 = var11.getClass();
        new Object().j = var11;
        new LinkedHashMap();
        new Object().k = new LinkedHashMap();
        return;
    }

    public static Object n(Class p0, c p1) {
        boolean var1 = p0.isInstance(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return p1;
        if ((p1 instanceof c) == null || (p1 instanceof c) == 0) {
            // jump to target [offset 13]
        }
        c var9 = p1.a();
        Object var10 = i.n(p0, var9);
        return var10;
        return 0;
    }

    public final void a() {
        if (this.e == null || this.e == 0) {
            // jump to target [offset 3]
        }
        return;
        Looper var5 = Looper.getMainLooper();
        Thread var6 = var5.getThread();
        Thread var7 = Thread.currentThread();
        if (var6 == var7) {
            // jump to target [offset 3]
        }
        return;
        d.u("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        return;
    }

    public final void b() {
        c var1 = this.g();
        b var2 = var1.S();
        boolean var3 = var2.s0();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 16]
        }
        Object var7 = this.i.get();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        d.u("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        return;
    }

    public final void c() {
        this.a();
        this.a();
        c var3 = this.g();
        b var4 = var3.S();
        this.d.c(var4);
        boolean var6 = var4.z0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        var4.N();
        return;
        var4.m();
        return;
    }

    public abstract h d();

    public abstract c e(b p0);

    public List f(Map p0) {
        Class var1 = p0.getClass();
        return r.q;
    }

    public final c g() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        return this.c;
        j.d("internalOpenHelper");
        throw 0;
    }

    public Set h() {
        return t.q;
    }

    public Map i() {
        return s.q;
    }

    public final void j() {
        c var1 = this.g();
        b var2 = var1.S();
        var2.Y();
        c var4 = this.g();
        b var5 = var4.S();
        boolean var6 = var5.s0();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 33]
        }
        boolean var10 = this.d.e.compareAndSet(0, 1);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 21]
        }
        if (this.d.a.b == null || this.d.a.b == 0) {
            // jump to target [offset 8]
        }
        this.d.a.b.execute(this.d.l);
        return;
        j.d("internalQueryExecutor");
        throw 0;
        return;
    }

    public final Cursor k(e p0) {
        this.a();
        this.b();
        c var3 = this.g();
        b var4 = var3.S();
        Cursor var5 = var4.X(p0);
        return var5;
    }

    public final Object l(Callable p0) {
        this.c();
        Object var2 = p0.call();
        this.m();
        this.j();
        return var2;
        this.j();
        throw var2;
    }

    public final void m() {
        c var1 = this.g();
        b var2 = var1.S();
        var2.M();
        return;
    }
}
