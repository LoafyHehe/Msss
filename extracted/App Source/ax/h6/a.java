// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h6.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h6;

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
        new a$e(var7, var8, var9, var10, var11);
        new Object();
        a.o0 = new Object();
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        a.n0.log(Level.SEVERE, "SafeAtomicHelper is broken!", 0);
        new Object();
        a.p0 = new Object();
        return;
    }

    public a() {
        new Object();
        return;
    }

    public static void b(a p0) {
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
        boolean var13 = a.o0.a(p0, p0.X, a$d.d);
        if (var13 == null || var13 == 0) {
            // jump to target [offset -10]
        }
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 7]
        }
        p0.X.c = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 40]
        }
        if ((0.a instanceof a$f) == null || (0.a instanceof a$f) == 0) {
            // jump to target [offset 25]
        }
        if (0.a.q.q != 0.a) {
            // jump to target [offset 22]
        }
        Object var30 = a.f(0.a.X);
        boolean var31 = a.o0.b(0.a.q, 0.a, var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 8]
        }
        a.d(var31, 0.a.q.b);
        return;
    }

    public static void d(Runnable p0, Executor p1) {
        p1.execute(p0);
        return;
        new StringBuilder("RuntimeException while executing runnable ");
        StringBuilder var4 = new StringBuilder("RuntimeException while executing runnable ").append(p0);
        StringBuilder var5 = new StringBuilder("RuntimeException while executing runnable ").append(" with executor ");
        StringBuilder var6 = new StringBuilder("RuntimeException while executing runnable ").append(p1);
        String var7 = new StringBuilder("RuntimeException while executing runnable ").toString();
        a.n0.log(Level.SEVERE, var7, r0);
        return;
    }

    public static Object e(Object p0) {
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
        new ExecutionException(0.a);
        throw new ExecutionException(0.a);
        new CancellationException("Task was cancelled.");
        Throwable var14 = new CancellationException("Task was cancelled.").initCause(0.a.b);
        throw new CancellationException("Task was cancelled.");
    }

    public static Object f(e p0) {
        if ((p0 instanceof a) == null || (p0 instanceof a) == 0) {
            // jump to target [offset 32]
        }
        if ((p0.q instanceof a$b) == null || (p0.q instanceof a$b) == 0) {
            // jump to target [offset 23]
        }
        if (p0.q.a == null || p0.q.a == 0) {
            // jump to target [offset 16]
        }
        if (p0.q.b == null || p0.q.b == 0) {
            // jump to target [offset 10]
        }
        new a$b(0, p0.q.b);
        return new a$b(0, p0.q.b);
        return a$b.d;
        boolean var16 = a$b.d.isCancelled();
        if (a.Z == null || a.Z == 0) {
            // jump to target [offset 5]
        }
        return a$b.d;
        Object var21 = a$b.d.get();
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        Thread var25 = Thread.currentThread();
        var25.interrupt();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 11]
        }
        return a.p0;
        return var21;
        if (var25 == null || var25 == 0) {
            // jump to target [offset 9]
        }
        Thread var35 = Thread.currentThread();
        var35.interrupt();
        throw var21;
        new a$c(a.p0);
        return new a$c(a.p0);
        if (new a$c(a.p0) != null && new a$c(a.p0) != 0) {
            // jump to target [offset 27]
        }
        new StringBuilder("get() threw CancellationException, despite reporting isCancelled() == false: ");
        StringBuilder var44 = new StringBuilder("get() threw CancellationException, despite reporting isCancelled() == false: ").append(a.p0);
        String var45 = new StringBuilder("get() threw CancellationException, despite reporting isCancelled() == false: ").toString();
        new IllegalArgumentException(var45, var35);
        new a$c(new IllegalArgumentException(var45, var35));
        return new a$c(new IllegalArgumentException(var45, var35));
        new a$b(new IllegalArgumentException(var45, var35), var35);
        return new a$b(new IllegalArgumentException(var45, var35), var35);
        Throwable var51 = new a$b(new IllegalArgumentException(var45, var35), var35).getCause();
        new a$c(var51);
        return new a$c(var51);
    }

    public final void a(StringBuilder p0) {
        Object var1 = this.get();
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        Thread var5 = Thread.currentThread();
        var5.interrupt();
        StringBuilder var7 = p0.append("SUCCESS, result=[");
        if (var1 != this) {
            // jump to target [offset 5]
        }
        String var11 = String.valueOf(var1);
        StringBuilder var12 = p0.append(var11);
        StringBuilder var13 = p0.append("]");
        return;
        if (var11 == null || var11 == 0) {
            // jump to target [offset 9]
        }
        Thread var18 = Thread.currentThread();
        var18.interrupt();
        throw var1;
        StringBuilder var21 = p0.append("UNKNOWN, cause=[");
        Class var22 = "]".getClass();
        StringBuilder var23 = p0.append(var22);
        StringBuilder var24 = p0.append(" thrown from get()]");
        StringBuilder var25 = p0.append("CANCELLED");
        StringBuilder var26 = p0.append("FAILURE, cause=[");
        Throwable var27 = "UNKNOWN, cause=[".getCause();
        StringBuilder var28 = p0.append(var27);
        StringBuilder var29 = p0.append("CANCELLED");
        return;
    }

    public final void c(Runnable p0, Executor p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        if (this.X == a$d.d) {
            // jump to target [offset 22]
        }
        new a$d(p0, p1);
        new a$d(p0, p1).c = this.X;
        boolean var8 = a.o0.a(this, this.X, new a$d(p0, p1));
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.X != a$d.d) {
            // jump to target [offset -13]
        }
        a.d(p0, p1);
        return;
    }

    public final boolean cancel(boolean p0) {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 79]
        }
        if (a.Z == null || a.Z == 0) {
            // jump to target [offset 15]
        }
        new CancellationException("Future.cancel() was called.");
        new a$b(p0, new CancellationException("Future.cancel() was called."));
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        boolean var15 = a.o0.b(this, this.q, a$b.d);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 38]
        }
        a.b(this);
        if ((this.q instanceof a$f) == null || (this.q instanceof a$f) == 0) {
            // jump to target [offset 30]
        }
        if ((this.q.X instanceof a) == null || (this.q.X instanceof a) == 0) {
            // jump to target [offset 19]
        }
        if (this.q.X.q != null && this.q.X.q != 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        boolean var32 = this.q.X.q.cancel(p0);
        return 1;
        if ((this.q.X.q instanceof a$f) != null && (this.q.X.q instanceof a$f) != 0) {
            // jump to target [offset -48]
        }
        return 1;
        return 0;
    }

    public final String g() {
        if ((this.q instanceof a$f) == null || (this.q instanceof a$f) == 0) {
            // jump to target [offset 29]
        }
        new StringBuilder("setFuture=[");
        if (this.q.X != this) {
            // jump to target [offset 5]
        }
        String var8 = String.valueOf("this future");
        String var9 = d.e(new StringBuilder("setFuture=["), var8, "]");
        return var9;
        if ((this instanceof ScheduledFuture) == null || (this instanceof ScheduledFuture) == 0) {
            // jump to target [offset 31]
        }
        new StringBuilder("remaining delay=[");
        long var15 = this.getDelay(TimeUnit.MILLISECONDS);
        StringBuilder var16 = new StringBuilder("remaining delay=[").append(var15, TimeUnit.MILLISECONDS);
        StringBuilder var17 = new StringBuilder("remaining delay=[").append(" ms]");
        String var18 = new StringBuilder("remaining delay=[").toString();
        return var18;
        return 0;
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
        Object var11 = a.e(this.q);
        return var11;
        if (this.Y == var11) {
            // jump to target [offset 58]
        }
        new a$h();
        a.o0.d(new a$h(), this.Y);
        boolean var18 = a.o0.c(this, this.Y, new a$h());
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
        Object var33 = a.e(this.q);
        return var33;
        this.h(new a$h());
        new InterruptedException();
        throw new InterruptedException();
        if (this.Y != new InterruptedException()) {
            // jump to target [offset -49]
        }
        Object var41 = a.e(this.q);
        return var41;
        new InterruptedException();
        throw new InterruptedException();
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
        Object var12 = a.e(this.q);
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
        new a$h();
        a.o0.d(new a$h(), this.Y);
        boolean var26 = a.o0.c(this, this.Y, new a$h());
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
        Object var41 = a.e(this.q);
        return var41;
        long var43 = System.nanoTime();
        if ((this.q instanceof a$f) >= 0) {
            // jump to target [offset 7]
        }
        this.h(new a$h());
        this.h(new a$h());
        new InterruptedException();
        throw new InterruptedException();
        if (this.Y != var43) {
            // jump to target [offset -67]
        }
        Object var54 = a.e(this.q);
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
        Object var65 = a.e(this.q);
        return var65;
        boolean var67 = Thread.interrupted();
        if (var67 != null && var67 != 0) {
            // jump to target [offset 9]
        }
        long var71 = System.nanoTime();
        new InterruptedException();
        throw new InterruptedException();
        String var74 = this.toString();
        String var75 = p1.toString();
        String var76 = var75.toLowerCase(Locale.ROOT);
        StringBuilder var77 = i.h(new InterruptedException(), r2, "Waited ", " ");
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
        new StringBuilder(var85);
        StringBuilder var98 = new StringBuilder(var85).append(var86, "Waited ");
        StringBuilder var99 = new StringBuilder(var85).append(" ");
        StringBuilder var100 = new StringBuilder(var85).append(var76);
        String var101 = new StringBuilder(var85).toString();
        if (1 == null || 1 == 0) {
            // jump to target [offset 8]
        }
        String var105 = var101.concat(",");
        String var106 = var105.concat(" ");
        if (1 == null || 1 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder(var106);
        StringBuilder var111 = new StringBuilder(var106).append(0, (this.q instanceof a$f));
        StringBuilder var112 = new StringBuilder(var106).append(" nanoseconds ");
        String var113 = new StringBuilder(var106).toString();
        String var114 = var113.concat("delay)");
        boolean var115 = this.isDone();
        if (var115 == null || var115 == 0) {
            // jump to target [offset 14]
        }
        String var119 = var114.concat(" but future completed as timeout expired");
        new TimeoutException(var119);
        // ... (10 additional opcodes)
    }

    public final void h(a$h p0) {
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

    public final boolean isCancelled() {
        return (this.q instanceof a$b);
    }

    public final boolean isDone() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        return (this.q instanceof a$f);
    }

    public final String toString() {
        new StringBuilder();
        String var2 = super.toString();
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append("[status=");
        if ((this.q instanceof a$b) == null || (this.q instanceof a$b) == 0) {
            // jump to target [offset 8]
        }
        StringBuilder var8 = new StringBuilder().append("CANCELLED");
        boolean var9 = this.isDone();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 6]
        }
        this.a(new StringBuilder());
        String var14 = this.g();
        new StringBuilder("Exception thrown from implementation: ");
        Class var16 = var14.getClass();
        StringBuilder var17 = new StringBuilder("Exception thrown from implementation: ").append(var16);
        String var18 = new StringBuilder("Exception thrown from implementation: ").toString();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 20]
        }
        boolean var22 = var18.isEmpty();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 14]
        }
        StringBuilder var26 = new StringBuilder().append("PENDING, info=[");
        StringBuilder var27 = new StringBuilder().append(var18);
        StringBuilder var28 = new StringBuilder().append("]");
        boolean var29 = this.isDone();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 6]
        }
        this.a(new StringBuilder());
        StringBuilder var34 = new StringBuilder().append("PENDING");
        StringBuilder var35 = new StringBuilder().append("]");
        String var36 = new StringBuilder().toString();
        return var36;
    }
}
