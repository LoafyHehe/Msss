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
        new Object();
        new Object().a = p0;
        new r(p1, b$c.f);
        String var4 = b$c.class.getCanonicalName();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 17]
        }
        String var8 = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(var4);
        q var9 = new r(p1, b$c.f).a(b$c.class, var8);
        new Object().b = var9;
        return;
        g.l("Local and anonymous classes can not be ViewModels");
        throw 0;
    }

    public final c b(int p0) {
        if (this.b.e != null && this.b.e != 0) {
            // jump to target [offset 19]
        }
        Class var4 = this.b.d.getClass();
        Object var5 = u.a(this.b.d, p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        return var5.n;
        return 0;
        d.u("Called while creating a loader");
        return 0;
    }

    public final c c(int p0, Bundle p1, a$a p2) {
        if (this.b.e != null && this.b.e != 0) {
            // jump to target [offset 60]
        }
        Looper var4 = Looper.getMainLooper();
        Looper var5 = Looper.myLooper();
        if (var4 != var5) {
            // jump to target [offset 44]
        }
        Class var9 = this.b.d.getClass();
        Object var10 = u.a(this.b.d, p0);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 7]
        }
        c var14 = this.e(p0, p1, p2, 0);
        return var14;
        new b$b(var10.n, p2);
        var10.d(this.a, new b$b(var10.n, p2));
        if (var10.p == null || var10.p == 0) {
            // jump to target [offset 5]
        }
        var10.h(var10.p);
        var10.o = this.a;
        var10.p = new b$b(var10.n, p2);
        return var10.n;
        d.u("initLoader must be called on the main thread");
        return 0;
        d.u("Called while creating a loader");
        return 0;
    }

    public final c d(int p0, Bundle p1, a$a p2) {
        if (this.b.e != null && this.b.e != 0) {
            // jump to target [offset 41]
        }
        Looper var4 = Looper.getMainLooper();
        Looper var5 = Looper.myLooper();
        if (var4 != var5) {
            // jump to target [offset 25]
        }
        Class var9 = this.b.d.getClass();
        Object var10 = u.a(this.b.d, p0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 7]
        }
        c var14 = var10.k(0);
        c var15 = this.e(p0, p1, p2, var14);
        return var15;
        d.u("restartLoader must be called on the main thread");
        return var14;
        d.u("Called while creating a loader");
        return var14;
    }

    public final c e(int p0, Bundle p1, a$a p2, c p3) {
        this.b.e = 1;
        c var2 = p2.C(p0, p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 83]
        }
        Class var6 = var2.getClass();
        boolean var7 = var6.isMemberClass();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 37]
        }
        Class var11 = var2.getClass();
        int var12 = var11.getModifiers();
        boolean var13 = Modifier.isStatic(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        new StringBuilder("Object returned from onCreateLoader must not be a non-static inner member class: ");
        StringBuilder var18 = new StringBuilder("Object returned from onCreateLoader must not be a non-static inner member class: ").append(var2);
        String var19 = new StringBuilder("Object returned from onCreateLoader must not be a non-static inner member class: ").toString();
        new IllegalArgumentException(var19);
        throw new IllegalArgumentException(var19);
        new b$a(new IllegalArgumentException(var19), var19, var2, p3);
        this.b.d.c(new IllegalArgumentException(var19), new b$a(new IllegalArgumentException(var19), var19, var2, p3));
        this.b.e = 0;
        new b$b(new b$a(new IllegalArgumentException(var19), var19, var2, p3).n, p2);
        new b$a(new IllegalArgumentException(var19), var19, var2, p3).d(this.a, new b$b(new b$a(new IllegalArgumentException(var19), var19, var2, p3).n, p2));
        if (new b$a(new IllegalArgumentException(var19), var19, var2, p3).p == null || new b$a(new IllegalArgumentException(var19), var19, var2, p3).p == 0) {
            // jump to target [offset 5]
        }
        new b$a(new IllegalArgumentException(var19), var19, var2, p3).h(new b$a(new IllegalArgumentException(var19), var19, var2, p3).p);
        new b$a(new IllegalArgumentException(var19), var19, var2, p3).o = this.a;
        new b$a(new IllegalArgumentException(var19), var19, var2, p3).p = new b$b(new b$a(new IllegalArgumentException(var19), var19, var2, p3).n, p2);
        return new b$a(new IllegalArgumentException(var19), var19, var2, p3).n;
        new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        this.b.e = 0;
        throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
    }

    @Deprecated
    public final void f(String p0, FileDescriptor p1, PrintWriter p2, String[] p3) {
        int var1 = this.b.d.d();
        if (var1 <= 0) {
            // jump to target [offset 214]
        }
        p2.print(p0);
        p2.println("Loaders:");
        new StringBuilder();
        StringBuilder var8 = new StringBuilder().append(p0);
        StringBuilder var9 = new StringBuilder().append("    ");
        String var10 = new StringBuilder().toString();
        int var11 = this.b.d.d();
        if (0 >= var11) {
            // jump to target [offset 179]
        }
        Object var15 = this.b.d.e(0);
        p2.print(p0);
        p2.print("  #");
        if (this.b.d.q == null || this.b.d.q == 0) {
            // jump to target [offset 5]
        }
        u.b(this.b.d);
        p2.print(this.b.d.X[idx]);
        p2.print(": ");
        String var24 = var15.toString();
        p2.println(var24);
        p2.print(var10);
        p2.print("mId=");
        p2.print(var15.l);
        p2.print(" mArgs=");
        p2.println(var15.m);
        p2.print(var10);
        p2.print("mLoader=");
        p2.println(var15.n);
        String var34 = var10.concat("  ");
        var15.n.i(var34, p1, p2, p3);
        if (var15.p == null || var15.p == 0) {
            // jump to target [offset 37]
        }
        p2.print(var10);
        p2.print("mCallbacks=");
        p2.println(var15.p);
        String var42 = var10.concat("  ");
        Class var43 = var15.p.getClass();
        p2.print(var42);
        p2.print("mDeliveredData=");
        p2.println(var15.p.c);
        p2.print(var10);
        p2.print("mData=");
        if (var15.e == LiveData.k) {
            // jump to target [offset 3]
        }
        String var52 = var15.n.f(0);
        p2.println(var52);
        p2.print(var10);
        p2.print("mStarted=");
        if (var15.c <= 0) {
            // jump to target [offset 4]
        }
        p2.println(0);
        return;
    }

    public final String toString() {
        new StringBuilder(128);
        StringBuilder var2 = new StringBuilder(128).append("LoaderManager{");
        int var3 = System.identityHashCode(this);
        String var4 = Integer.toHexString(var3);
        StringBuilder var5 = new StringBuilder(128).append(var4);
        StringBuilder var6 = new StringBuilder(128).append(" in ");
        Class var7 = this.a.getClass();
        String var8 = var7.getSimpleName();
        StringBuilder var9 = new StringBuilder(128).append(var8);
        StringBuilder var10 = new StringBuilder(128).append("{");
        int var11 = System.identityHashCode(var7);
        String var12 = Integer.toHexString(var11);
        StringBuilder var13 = new StringBuilder(128).append(var12);
        StringBuilder var14 = new StringBuilder(128).append("}}");
        String var15 = new StringBuilder(128).toString();
        return var15;
    }
}
