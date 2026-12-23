// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c0.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c0;

import ax.rf.e;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

public abstract class a implements e {

    public static final boolean Z;
    public static final Logger n0;
    public static final a$a o0;
    public static final Object p0;
    public a$d X;
    public a$h Y;
    public Object q;

    static {
        String var1 = System.getProperty("guava.concurrent.generate_cancellation_cause", "false");
        boolean var2 = Boolean.parseBoolean(var1);
        a.Z = var2;
        String var4 = a.class.getName();
        Logger var5 = Logger.getLogger(var4);
        a.n0 = var5;
        AtomicReferenceFieldUpdater var7 = AtomicReferenceFieldUpdater.newUpdater(a$h.class, Thread.class, "a");
        AtomicReferenceFieldUpdater var8 = AtomicReferenceFieldUpdater.newUpdater(a$h.class, a$h.class, "b");
        AtomicReferenceFieldUpdater var9 = AtomicReferenceFieldUpdater.newUpdater(a.class, a$h.class, "Y");
        AtomicReferenceFieldUpdater var10 = AtomicReferenceFieldUpdater.newUpdater(a.class, a$d.class, "X");
        AtomicReferenceFieldUpdater var11 = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "q");
        a$e var12 = new a$e(var7, var8, var9, var10, var11);
        Object var13 = new Object();
        a.o0 = var13;
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        a.n0.log(Level.SEVERE, "SafeAtomicHelper is broken!", 0);
        Object var19 = new Object();
        a.p0 = var19;
        return;
    }

    public a() {
        super();
        return;
    }

    public static void h(a p0) {
        boolean var1 = a.o0.c(p0, p0.Y, a$h.c);
        if (var1 == null || var1 == 0) {
            // jump to target [offset -10]
        }
        if (p0.Y == null || p0.Y == 0) {
            // jump to target [offset 14]
        }
        if (p0.Y.a == null || p0.Y.a == 0) {
            // jump to target [offset 7]
        }
        p0.Y.a = 0;
        LockSupport.unpark(p0.Y.a);
        p0.g();
        boolean var14 = a.o0.a(p0, p0.X, a$d.d);
        if (var14 == null || var14 == 0) {
            // jump to target [offset -10]
        }
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 9]
        }
        p0.X.c = 0;
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 18]
        }
        if ((p0.X.a instanceof a$f) != null && (p0.X.a instanceof a$f) != 0) {
            // jump to target [offset 9]
        }
        a.i(p0.X.a, p0.X.b);
        throw 0;
        return;
    }

    public static void i(Runnable p0, Executor p1) {
        p1.execute(p0);
        return;
        StringBuilder var3 = new StringBuilder("RuntimeException while executing runnable ");
        StringBuilder var4 = var3.append(p0);
        StringBuilder var5 = var3.append(" with executor ");
        StringBuilder var6 = var3.append(p1);
        String var7 = var3.toString();
        a.n0.log(Level.SEVERE, var7, r0);
        return;
    }

    public static Object j(Object p0) {
        if ((p0 instanceof a$b) != null && (p0 instanceof a$b) != 0) {
            // jump to target [offset 22]
        }
        if ((p0 instanceof a$c) != null && (p0 instanceof a$c) != 0) {
            // jump to target [offset 8]
        }
        if (p0 != a.p0) {
            // jump to target [offset 3]
        }
        return 0;
        ExecutionException var11 = new ExecutionException(0.a);
        throw var11;
        CancellationException var13 = new CancellationException("Task was cancelled.");
        Throwable var14 = var13.initCause(0.a.b);
        throw var13;
    }

    public static Object k(a p0) {
        Object var1 = p0.get();
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        Thread var5 = Thread.currentThread();
        var5.interrupt();
        return var1;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        Thread var11 = Thread.currentThread();
        var11.interrupt();
        throw var1;
    }

    public final void c(Runnable p0, Executor p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        if (this.X == a$d.d) {
            // jump to target [offset 22]
        }
        a$d var6 = new a$d(p0, p1);
        var6.c = this.X;
        boolean var8 = a.o0.a(this, this.X, var6);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.X != a$d.d) {
            // jump to target [offset -13]
        }
        a.i(p0, p1);
        return;
    }

    public final boolean cancel(boolean p0) {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 50]
        }
        if (a.Z == null || a.Z == 0) {
            // jump to target [offset 15]
        }
        CancellationException var10 = new CancellationException("Future.cancel() was called.");
        a$b var11 = new a$b(p0, var10);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        boolean var15 = a.o0.b(this, this.q, a$b.d);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 12]
        }
        a.h(this);
        if ((this.q instanceof a$f) != null && (this.q instanceof a$f) != 0) {
            // jump to target [offset 3]
        }
        return 1;
        throw 0;
        if ((this.q instanceof a$f) != null && (this.q instanceof a$f) != 0) {
            // jump to target [offset -22]
        }
        return 0;
    }

    public final void f(StringBuilder p0) {
        Object var1 = a.k(this);
        StringBuilder var2 = p0.append("SUCCESS, result=[");
        if (var1 != this) {
            // jump to target [offset 5]
        }
        String var6 = String.valueOf("this future");
        StringBuilder var7 = p0.append(var6);
        StringBuilder var8 = p0.append("]");
        return;
        StringBuilder var10 = p0.append("UNKNOWN, cause=[");
        Class var11 = "]".getClass();
        StringBuilder var12 = p0.append(var11);
        StringBuilder var13 = p0.append(" thrown from get()]");
        StringBuilder var14 = p0.append("CANCELLED");
        StringBuilder var15 = p0.append("FAILURE, cause=[");
        Throwable var16 = "UNKNOWN, cause=[".getCause();
        StringBuilder var17 = p0.append(var16);
        StringBuilder var18 = p0.append("CANCELLED");
        return;
    }

    public void g() {
        return;
    }

    public final Object get() {
        boolean var1 = Thread.interrupted();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 89]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        Object var11 = a.j(this.q);
        return var11;
        if (this.Y == var11) {
            // jump to target [offset 58]
        }
        a$h var16 = new a$h();
        a.o0.d(var16, this.Y);
        boolean var18 = a.o0.c(this, this.Y, var16);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 38]
        }
        LockSupport.park(this);
        boolean var23 = Thread.interrupted();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 20]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset -20]
        }
        Object var33 = a.j(this.q);
        return var33;
        this.n(var16);
        InterruptedException var36 = new InterruptedException();
        throw var36;
        if (this.Y != var36) {
            // jump to target [offset -49]
        }
        Object var41 = a.j(this.q);
        return var41;
        InterruptedException var43 = new InterruptedException();
        throw var43;
    }

    public final Object get(long p0, TimeUnit p1) {
        long var1 = p1.toNanos(p0, r2);
        boolean var2 = Thread.interrupted();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 333]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        Object var12 = a.j(this.q);
        return var12;
        if (this.q <= 0) {
            // jump to target [offset 8]
        }
        long var17 = System.nanoTime();
        if (this.q < 0) {
            // jump to target [offset 89]
        }
        if (this.Y == a$h.c) {
            // jump to target [offset 78]
        }
        a$h var24 = new a$h();
        a.o0.d(var24, this.Y);
        boolean var26 = a.o0.c(this, this.Y, var24);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 56]
        }
        LockSupport.parkNanos(this, var1, r6);
        boolean var31 = Thread.interrupted();
        if (var31 != null && var31 != 0) {
            // jump to target [offset 38]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        Object var41 = a.j(this.q);
        return var41;
        long var43 = System.nanoTime();
        if ((this.q instanceof a$f) >= 0) {
            // jump to target [offset 7]
        }
        this.n(var24);
        this.n(var24);
        InterruptedException var49 = new InterruptedException();
        throw var49;
        if (this.Y != var43) {
            // jump to target [offset -67]
        }
        Object var54 = a.j(this.q);
        return var54;
        if (var43 <= 0) {
            // jump to target [offset 40]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        Object var65 = a.j(this.q);
        return var65;
        boolean var67 = Thread.interrupted();
        if (var67 != null && var67 != 0) {
            // jump to target [offset 9]
        }
        long var71 = System.nanoTime();
        InterruptedException var72 = new InterruptedException();
        throw var72;
        String var74 = this.toString();
        String var75 = p1.toString();
        String var76 = var75.toLowerCase(Locale.ROOT);
        StringBuilder var77 = i.h(var72, r2, "Waited ", " ");
        String var78 = p1.toString();
        String var79 = var78.toLowerCase(Locale.ROOT);
        StringBuilder var80 = var77.append(var79);
        String var81 = var77.toString();
        if (var79 >= 0) {
            // jump to target [offset 91]
        }
        String var85 = var81.concat(" (plus ");
        long var86 = p1.convert(0, (this.q instanceof a$f), TimeUnit.NANOSECONDS);
        long var87 = p1.toNanos(var86, "Waited ");
        if (var87 == null || var87 == 0) {
            // jump to target [offset 10]
        }
        if (p1 <= 0) {
            // jump to target [offset 3]
        }
        if (var87 <= 0) {
            // jump to target [offset 32]
        }
        StringBuilder var97 = new StringBuilder(var85);
        StringBuilder var98 = var97.append(var86, "Waited ");
        StringBuilder var99 = var97.append(" ");
        StringBuilder var100 = var97.append(var76);
        String var101 = var97.toString();
        if (1 == null || 1 == 0) {
            // jump to target [offset 8]
        }
        String var105 = var101.concat(",");
        String var106 = var105.concat(" ");
        if (1 == null || 1 == 0) {
            // jump to target [offset 19]
        }
        StringBuilder var110 = new StringBuilder(var106);
        StringBuilder var111 = var110.append(0, (this.q instanceof a$f));
        StringBuilder var112 = var110.append(" nanoseconds ");
        String var113 = var110.toString();
        String var114 = var113.concat("delay)");
        boolean var115 = this.isDone();
        if (var115 == null || var115 == 0) {
            // jump to target [offset 14]
        }
        String var119 = var114.concat(" but future completed as timeout expired");
        TimeoutException var120 = new TimeoutException(var119);
        // ... (10 additional opcodes)
    }

    public final boolean isCancelled() {
        return (this.q instanceof a$b);
    }

    public final boolean isDone() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        return (this.q instanceof a$f);
    }

    public String m() {
        if ((this.q instanceof a$f) == null || (this.q instanceof a$f) == 0) {
            // jump to target [offset 5]
        }
        return "setFuture=[null]";
        if ((this instanceof ScheduledFuture) == null || (this instanceof ScheduledFuture) == 0) {
            // jump to target [offset 31]
        }
        StringBuilder var8 = new StringBuilder("remaining delay=[");
        long var9 = this.getDelay(TimeUnit.MILLISECONDS);
        StringBuilder var10 = var8.append(var9, TimeUnit.MILLISECONDS);
        StringBuilder var11 = var8.append(" ms]");
        String var12 = var8.toString();
        return var12;
        return 0;
    }

    public final void n(a$h p0) {
        p0.a = 0;
        if (this.Y != a$h.c) {
            // jump to target [offset 3]
        }
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 30]
        }
        if (this.Y.a == null || this.Y.a == 0) {
            // jump to target [offset 4]
        }
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 9]
        }
        this.Y.b = this.Y.b;
        if (this.Y.a != null && this.Y.a != 0) {
            // jump to target [offset 12]
        }
        boolean var18 = a.o0.c(this, this.Y.a, this.Y.b);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        return;
    }

    public boolean o(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        boolean var4 = a.o0.b(this, 0, a.p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        a.h(this);
        return 1;
        return 0;
    }

    public boolean p(Throwable p0) {
        a$c var1 = new a$c(p0);
        boolean var2 = a.o0.b(this, 0, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        a.h(this);
        return 1;
        return 0;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder();
        String var2 = super.toString();
        StringBuilder var3 = var1.append(var2);
        StringBuilder var4 = var1.append("[status=");
        if ((this.q instanceof a$b) == null || (this.q instanceof a$b) == 0) {
            // jump to target [offset 8]
        }
        StringBuilder var8 = var1.append("CANCELLED");
        boolean var9 = this.isDone();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 6]
        }
        this.f(var1);
        String var14 = this.m();
        StringBuilder var15 = new StringBuilder("Exception thrown from implementation: ");
        Class var16 = var14.getClass();
        StringBuilder var17 = var15.append(var16);
        String var18 = var15.toString();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 20]
        }
        boolean var22 = var18.isEmpty();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 14]
        }
        StringBuilder var26 = var1.append("PENDING, info=[");
        StringBuilder var27 = var1.append(var18);
        StringBuilder var28 = var1.append("]");
        boolean var29 = this.isDone();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 6]
        }
        this.f(var1);
        StringBuilder var34 = var1.append("PENDING");
        StringBuilder var35 = var1.append("]");
        String var36 = var1.toString();
        return var36;
    }
}
