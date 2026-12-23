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
        String var3 = a.class.getName();
        Logger var4 = Logger.getLogger(var3);
        a.n0 = var4;
        AtomicReferenceFieldUpdater var5 = AtomicReferenceFieldUpdater.newUpdater(a$h.class, Thread.class, "a");
        AtomicReferenceFieldUpdater var6 = AtomicReferenceFieldUpdater.newUpdater(a$h.class, a$h.class, "b");
        AtomicReferenceFieldUpdater var7 = AtomicReferenceFieldUpdater.newUpdater(a.class, a$h.class, "Y");
        AtomicReferenceFieldUpdater var8 = AtomicReferenceFieldUpdater.newUpdater(a.class, a$d.class, "X");
        AtomicReferenceFieldUpdater var9 = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "q");
        a$e var10 = new a$e(var5, var6, var7, var8, var9);
        Object var12 = new Object();
        a.o0 = var10;
        if (0 != 0) {
            a.n0.log(Level.SEVERE, "SafeAtomicHelper is broken!", null);
        }
        Object var13 = new Object();
        a.p0 = var13;
        return;
    }

    public a() {
        super();
        return;
    }

    public static void h(a p0) {
        boolean var1 = a.o0.c(p0, p0.Y, a$h.c);
        if (!var1) { continue; }
        if (p0.Y != null) {
            if (p0.Y.a != null) {
                p0.Y.a = null;
                LockSupport.unpark(p0.Y.a);
            }
            continue;
        }
        p0.g();
        boolean var2 = a.o0.a(p0, p0.X, a$d.d);
        if (!var2) { continue; }
        if (p0.X != null) {
            p0.X.c = null;
            continue;
        }
        if (0 != 0) {
            if (!(0.a instanceof a$f)) {
                a.i(0.a, 0.b);
                continue;
            }
            throw 0;
        }
        return;
    }

    public static void i(Runnable p0, Executor p1) {
        p1.execute(p0);
        return;
        StringBuilder var2 = new StringBuilder("RuntimeException while executing runnable ");
        var2.append(p0);
        var2.append(" with executor ");
        var2.append(p1);
        String var3 = var2.toString();
        a.n0.log(Level.SEVERE, var3, var1);
        return;
    }

    public static Object j(Object p0) {
        if (!(p0 instanceof a$b)) {
            if (!(p0 instanceof a$c)) {
                if (p0 == a.p0) {
                }
                return null;
            }
            ExecutionException var1 = new ExecutionException(p0.a);
            throw var1;
        }
        CancellationException var2 = new CancellationException("Task was cancelled.");
        Throwable var3 = var2.initCause(p0.b);
        throw var2;
    }

    public static Object k(a p0) {
        Object var1 = p0.get();
        if (0 != 0) {
            Thread var2 = Thread.currentThread();
            var2.interrupt();
        }
        return var1;
        if (var2 != null) {
            Thread var4 = Thread.currentThread();
            var4.interrupt();
        }
        throw var3;
        continue;
    }

    public final void c(Runnable p0, Executor p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        if (this.X != a$d.d) {
            a$d var3 = new a$d(p0, p1);
            var3.c = this.X;
            boolean var4 = a.o0.a(this, this.X, var3);
            if (var4) {
                return;
            }
            if (this.X != a$d.d) { continue; }
        }
        a.i(p0, p1);
        return;
    }

    public final boolean cancel(boolean p0) {
        if (this.q == null) {
        } else {
        }
        if ((0 | (this.q instanceof a$f)) != 0) {
            if (a.Z) {
                CancellationException var1 = new CancellationException("Future.cancel() was called.");
                a$b var2 = new a$b(p0, var1);
            } else {
                if (p0) {
                } else {
                }
            }
            boolean var3 = a.o0.b(this, this.q, a$b.d);
            if (var3) {
                a.h(this);
                if (!(this.q instanceof a$f)) {
                    return true;
                }
                throw 0;
            }
            if ((this.q instanceof a$f)) { continue; }
        }
        return false;
    }

    public final void f(StringBuilder p0) {
        Object var1 = a.k(this);
        p0.append("SUCCESS, result=[");
        if (var1 == this) {
        } else {
            String var2 = String.valueOf(var1);
        }
        p0.append(var2);
        p0.append("]");
        return;
        p0.append("UNKNOWN, cause=[");
        Class var5 = var3.getClass();
        p0.append(var5);
        p0.append(" thrown from get()]");
        p0.append("CANCELLED");
        p0.append("FAILURE, cause=[");
        Throwable var6 = var4.getCause();
        p0.append(var6);
        p0.append(var3);
        return;
    }

    public void g() {
        return;
    }

    public final Object get() {
        boolean var1 = Thread.interrupted();
        if (!var1) {
            if (this.q != null) {
            } else {
            }
            if ((0 & ((this.q instanceof a$f) ^ 1)) != 0) {
                Object var2 = a.j(this.q);
                return var2;
            }
            if (this.Y != a$h.c) {
                a$h var3 = new a$h();
                a.o0.d(var3, this.Y);
                boolean var4 = a.o0.c(this, this.Y, var3);
                if (var4) {
                    LockSupport.park(this);
                    boolean var5 = Thread.interrupted();
                    if (!var5) {
                        if (this.q != null) {
                        } else {
                        }
                        if ((0 & ((this.q instanceof a$f) ^ 1)) == 0) { continue; }
                        Object var6 = a.j(this.q);
                        return var6;
                    }
                    this.n(var3);
                    InterruptedException var7 = new InterruptedException();
                    throw var7;
                }
                if (this.Y != a$h.c) { continue; }
            }
            Object var8 = a.j(this.q);
            return var8;
        }
        InterruptedException var9 = new InterruptedException();
        throw var9;
    }

    public final Object get(long p0, TimeUnit p1) {
        long var1 = p1.toNanos(p0, r2);
        boolean var2 = Thread.interrupted();
        if (!var2) {
            if (this.q != null) {
            } else {
            }
            if ((0 & ((this.q instanceof a$f) ^ 1)) != 0) {
                Object var3 = a.j(this.q);
                return var3;
            }
            if (this.q > 0) {
                long var4 = System.nanoTime();
            } else {
            }
            if (this.q >= 0) {
                if (this.Y != a$h.c) {
                    a$h var5 = new a$h();
                    a.o0.d(var5, this.Y);
                    boolean var6 = a.o0.c(this, this.Y, var5);
                    if (var6) {
                        LockSupport.parkNanos(this, var1, r6);
                        boolean var7 = Thread.interrupted();
                        if (!var7) {
                            if (this.q != null) {
                            } else {
                            }
                            if ((0 & ((this.q instanceof a$f) ^ (this.q instanceof a$f))) != 0) {
                                Object var8 = a.j(this.q);
                                return var8;
                            }
                            long var9 = System.nanoTime();
                            if (((this.q instanceof a$f) ^ (this.q instanceof a$f)) < 0) {
                                this.n(var5);
                            } else {
                                continue;
                                this.n(var5);
                                InterruptedException var10 = new InterruptedException();
                                throw var10;
                                if (this.Y != a$h.c) { continue; }
                                Object var11 = a.j(this.q);
                                return var11;
                            }
                        }
                    }
                }
            }
            if (a$h.c > 0) {
                if (this.q != null) {
                } else {
                }
                if ((0 & ((this.q instanceof a$f) ^ (this.q instanceof a$f))) != 0) {
                    Object var12 = a.j(this.q);
                    return var12;
                }
                boolean var13 = Thread.interrupted();
                if (!var13) {
                    long var14 = System.nanoTime();
                    continue;
                }
                InterruptedException var15 = new InterruptedException();
                throw var15;
            }
            String var16 = this.toString();
            String var17 = p1.toString();
            String var18 = var17.toLowerCase(Locale.ROOT);
            StringBuilder var19 = i.h(p0, r2, "Waited ", " ");
            String var20 = p1.toString();
            String var21 = var20.toLowerCase(Locale.ROOT);
            var19.append(var21);
            String var22 = var19.toString();
            if (var21 < 0) {
                String var23 = var22.concat(" (plus ");
                long var24 = p1.convert((-var1), r6, TimeUnit.NANOSECONDS);
                long var25 = p1.toNanos(var24, "Waited ");
                if (var25 != 0) {
                    if (p1 > 0) {
                    } else {
                    }
                }
                if (var25 > 0) {
                    StringBuilder var26 = new StringBuilder(var23);
                    var26.append(var24, "Waited ");
                    var26.append(" ");
                    var26.append(var18);
                    String var27 = var26.toString();
                    if (1 != 0) {
                        String var28 = var27.concat(",");
                    }
                    String var29 = var28.concat(" ");
                }
                if (1 != 0) {
                    StringBuilder var30 = new StringBuilder(var29);
                    var30.append(((-var1) - var25), r6);
                    var30.append(" nanoseconds ");
                    String var31 = var30.toString();
                }
                String var32 = var31.concat("delay)");
            }
            boolean var33 = this.isDone();
            if (var33) {
                String var34 = var32.concat(" but future completed as timeout expired");
                TimeoutException var35 = new TimeoutException(var34);
                throw var35;
            }
            String var36 = e.b(var32, " for ", var16);
            TimeoutException var37 = new TimeoutException(var36);
            throw var37;
        }
        InterruptedException var38 = new InterruptedException();
        throw var38;
    }

    public final boolean isCancelled() {
        return (this.q instanceof a$b);
    }

    public final boolean isDone() {
        if (this.q != null) {
        } else {
        }
        return (((this.q instanceof a$f) ^ 1) & 0);
    }

    public String m() {
        if ((this.q instanceof a$f)) {
            return "setFuture=[null]";
        }
        if ((this instanceof ScheduledFuture)) {
            StringBuilder var1 = new StringBuilder("remaining delay=[");
            long var2 = this.getDelay(TimeUnit.MILLISECONDS);
            var1.append(var2, TimeUnit.MILLISECONDS);
            var1.append(" ms]");
            String var3 = var1.toString();
            return var3;
        }
        return null;
    }

    public final void n(a$h p0) {
        p0.a = null;
        if (this.Y == a$h.c) {
        } else {
            if (this.Y != null) {
                if (this.Y.a != null) {
                } else {
                    if (0 != 0) {
                        0.b = this.Y.b;
                        if (0.a != null) { break; }
                        continue;
                    }
                    boolean var1 = a.o0.c(this, this.Y, this.Y.b);
                    if (!var1) {
                        continue;
                    }
                }
                continue;
            }
        }
        return;
    }

    public boolean o(Object p0) {
        if (p0 == null) {
        }
        boolean var1 = a.o0.b(this, null, a.p0);
        if (var1) {
            a.h(this);
            return true;
        }
        return false;
    }

    public boolean p(Throwable p0) {
        a$c var1 = new a$c(p0);
        boolean var2 = a.o0.b(this, null, var1);
        if (var2) {
            a.h(this);
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder();
        String var2 = super.toString();
        var1.append(var2);
        var1.append("[status=");
        if ((this.q instanceof a$b)) {
            var1.append("CANCELLED");
        } else {
            boolean var3 = this.isDone();
            if (var3) {
                this.f(var1);
            } else {
                String var4 = this.m();
                StringBuilder var6 = new StringBuilder("Exception thrown from implementation: ");
                Class var7 = var5.getClass();
                var6.append(var7);
                String var8 = var6.toString();
                if (var4 != null) {
                    boolean var9 = var4.isEmpty();
                    if (!var9) {
                        var1.append("PENDING, info=[");
                        var1.append(var4);
                        var1.append("]");
                    } else {
                        boolean var10 = this.isDone();
                        if (var10) {
                            this.f(var1);
                        } else {
                            var1.append("PENDING");
                        }
                    }
                }
            }
        }
        var1.append("]");
        String var11 = var1.toString();
        return var11;
    }
}
