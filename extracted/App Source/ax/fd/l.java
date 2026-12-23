// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import ax.gh.g;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class l {

    public static Object a(i p0) {
        k.f("Must not be called on the main application thread");
        Looper var2 = Looper.myLooper();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 26]
        }
        Thread var6 = var2.getThread();
        String var7 = var6.getName();
        boolean var8 = Objects.equals(var7, "GoogleApiHandler");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        d.u("Must not be called on GoogleApiHandler thread.");
        return 0;
        k.h(0, "Task must not be null");
        boolean var15 = 0.k();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 7]
        }
        Object var19 = l.h(0);
        return var19;
        new x8();
        c0 var22 = var19.e(k.b, new x8());
        c0 var23 = var19.d(k.b, new x8());
        var19.a(k.b, new x8());
        new x8().q.await();
        Object var26 = l.h(var19);
        return var26;
    }

    public static Object b(i p0, long p1) {
        k.f("Must not be called on the main application thread");
        Looper var2 = Looper.myLooper();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 26]
        }
        Thread var6 = var2.getThread();
        String var7 = var6.getName();
        boolean var8 = Objects.equals(var7, "GoogleApiHandler");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        d.u("Must not be called on GoogleApiHandler thread.");
        return 0;
        k.h(0, "Task must not be null");
        k.h(TimeUnit.MILLISECONDS, "TimeUnit must not be null");
        boolean var16 = 0.k();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 7]
        }
        Object var20 = l.h(0);
        return var20;
        new x8();
        c0 var23 = var20.e(k.b, new x8());
        c0 var24 = var20.d(k.b, new x8());
        var20.a(k.b, new x8());
        boolean var26 = new x8().q.await(p1, r5, TimeUnit.MILLISECONDS);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 7]
        }
        Object var30 = l.h(var20);
        return var30;
        new TimeoutException("Timed out waiting for Task");
        throw new TimeoutException("Timed out waiting for Task");
    }

    @Deprecated
    public static c0 c(Executor p0, Callable p1) {
        k.h(p0, "Executor must not be null");
        new c0();
        new n3(new c0(), p1);
        p0.execute(new n3(new c0(), p1));
        return new c0();
    }

    public static c0 d(g p0) {
        new c0();
        new c0().n(p0);
        return new c0();
    }

    public static c0 e(Object p0) {
        new c0();
        new c0().o(p0);
        return new c0();
    }

    public static c0 f(List p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 77]
        }
        boolean var4 = p0.isEmpty();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        Iterator var8 = p0.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 17]
        }
        Object var13 = var8.next();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        g.i("null tasks are not accepted");
        return 0;
        new c0();
        int var20 = "null tasks are not accepted".size();
        new o(var20, new c0());
        Iterator var22 = "null tasks are not accepted".iterator();
        boolean var23 = var22.hasNext();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 20]
        }
        Object var27 = var22.next();
        c0 var28 = var27.e(k.b, new o(var20, new c0()));
        c0 var29 = var27.d(k.b, new o(var20, new c0()));
        var27.a(k.b, new o(var20, new c0()));
        return new c0();
        c0 var32 = l.e(new c0());
        return var32;
    }

    public static i g(i[] p0) {
        if (r0 != null && r0 != 0) {
            // jump to target [offset 9]
        }
        c0 var4 = l.e(Collections.EMPTY_LIST);
        return var4;
        List var6 = Arrays.asList(var4);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 23]
        }
        boolean var10 = var6.isEmpty();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        c0 var14 = l.f(var6);
        new n(var6);
        i var16 = var14.g(k.a, new n(var6));
        return var16;
        c0 var18 = l.e(Collections.EMPTY_LIST);
        return var18;
    }

    public static Object h(i p0) {
        boolean var1 = p0.l();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        Object var5 = p0.i();
        return var5;
        boolean var7 = var5.j();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 10]
        }
        new CancellationException("Task is already canceled");
        throw new CancellationException("Task is already canceled");
        Exception var13 = new CancellationException("Task is already canceled").h();
        new ExecutionException(var13);
        throw new ExecutionException(var13);
    }
}
