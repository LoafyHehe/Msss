// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d2;

import android.os.Bundle;
import ax.b2.f;
import ax.b2.r;
import ax.e2.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public final class b extends a {

    public final f a;
    public final b$c b;

    public b(f p0, r p1) {
        super();
        this.a = p0;
        r var1 = new r(p1, b$c.f);
        String var2 = b$c.class.getCanonicalName();
        if (var2 != null) {
            String var3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(var2);
            q var4 = var1.a(b$c.class, var3);
            this.b = var4;
            return;
        }
        g.l("Local and anonymous classes can not be ViewModels");
        throw 0;
    }

    public final c b(int p0) {
        if (!this.b.e) {
            Class var1 = this.b.d.getClass();
            Object var2 = u.a(this.b.d, p0);
            if (var2 != null) {
                return var2.n;
            }
            return null;
        }
        d.u("Called while creating a loader");
        return null;
    }

    public final c c(int p0, Bundle p1, a$a p2) {
        if (!this.b.e) {
            Looper var1 = Looper.getMainLooper();
            Looper var2 = Looper.myLooper();
            if (var1 == var2) {
                Class var3 = this.b.d.getClass();
                Object var4 = u.a(this.b.d, p0);
                if (var4 == null) {
                    c var5 = this.e(p0, p1, p2, null);
                    return var5;
                }
                b$b var6 = new b$b(var4.n, p2);
                var4.d(this.a, var6);
                if (var4.p != null) {
                    var4.h(var4.p);
                }
                var4.o = this.a;
                var4.p = var6;
                return var4.n;
            }
            d.u("initLoader must be called on the main thread");
            return null;
        }
        d.u("Called while creating a loader");
        return null;
    }

    public final c d(int p0, Bundle p1, a$a p2) {
        if (!this.b.e) {
            Looper var1 = Looper.getMainLooper();
            Looper var2 = Looper.myLooper();
            if (var1 == var2) {
                Class var3 = this.b.d.getClass();
                Object var4 = u.a(this.b.d, p0);
                if (var4 != null) {
                    c var5 = var4.k(false);
                }
                c var6 = this.e(p0, p1, p2, var5);
                return var6;
            }
            d.u("restartLoader must be called on the main thread");
            return null;
        }
        d.u("Called while creating a loader");
        return null;
    }

    public final c e(int p0, Bundle p1, a$a p2, c p3) {
        this.b.e = true;
        c var1 = p2.C(p0, p1);
        if (var1 != null) {
            Class var2 = var1.getClass();
            boolean var3 = var2.isMemberClass();
            if (var3) {
                Class var4 = var1.getClass();
                int var5 = var4.getModifiers();
                boolean var6 = Modifier.isStatic(var5);
                if (var6) {
                } else {
                    StringBuilder var7 = new StringBuilder("Object returned from onCreateLoader must not be a non-static inner member class: ");
                    var7.append(var1);
                    String var8 = var7.toString();
                    IllegalArgumentException var9 = new IllegalArgumentException(var8);
                    throw var9;
                }
            }
            b$a var11 = new b$a(p0, p1, var1, p3);
            this.b.d.c(p0, var11);
            this.b.e = false;
            b$b var12 = new b$b(var11.n, p2);
            var11.d(this.a, var12);
            if (var11.p != null) {
                var11.h(var11.p);
            }
            var11.o = this.a;
            var11.p = var12;
            return var11.n;
        }
        IllegalArgumentException var13 = new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        throw var13;
        this.b.e = false;
        throw var10;
    }

    @Deprecated
    public final void f(String p0, FileDescriptor p1, PrintWriter p2, String[] p3) {
        int var1 = this.b.d.d();
        if (var1 > 0) {
            p2.print(p0);
            p2.println("Loaders:");
            StringBuilder var2 = new StringBuilder();
            var2.append(p0);
            var2.append("    ");
            String var3 = var2.toString();
            int var4 = this.b.d.d();
            if (0 < var4) {
                Object var5 = this.b.d.e(0);
                p2.print(p0);
                p2.print("  #");
                if (this.b.d.q) {
                    u.b(this.b.d);
                }
                p2.print(this.b.d.X[0]);
                p2.print(": ");
                String var6 = var5.toString();
                p2.println(var6);
                p2.print(var3);
                p2.print("mId=");
                p2.print(var5.l);
                p2.print(" mArgs=");
                p2.println(var5.m);
                p2.print(var3);
                p2.print("mLoader=");
                p2.println(var5.n);
                String var7 = var3.concat("  ");
                var5.n.i(var7, p1, p2, p3);
                if (var5.p != null) {
                    p2.print(var3);
                    p2.print("mCallbacks=");
                    p2.println(var5.p);
                    String var8 = var3.concat("  ");
                    Class var9 = var5.p.getClass();
                    p2.print(var8);
                    p2.print("mDeliveredData=");
                    p2.println(var5.p.c);
                }
                p2.print(var3);
                p2.print("mData=");
                if (var5.e != LiveData.k) {
                } else {
                }
                String var10 = var5.n.f(null);
                p2.println(var10);
                p2.print(var3);
                p2.print("mStarted=");
                if (var5.c > 0) {
                } else {
                }
                p2.println(false);
                continue;
            }
        }
        return;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder(128);
        var1.append("LoaderManager{");
        int var2 = System.identityHashCode(this);
        String var3 = Integer.toHexString(var2);
        var1.append(var3);
        var1.append(" in ");
        Class var4 = this.a.getClass();
        String var5 = var4.getSimpleName();
        var1.append(var5);
        var1.append("{");
        int var6 = System.identityHashCode(var4);
        String var7 = Integer.toHexString(var6);
        var1.append(var7);
        var1.append("}}");
        String var8 = var1.toString();
        return var8;
    }
}
