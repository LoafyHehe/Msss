// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import java.io.File;
import java.util.HashMap;
import java.util.logging.Logger;

public class a {

    private static final Logger b;
    private static a c;
    private HashMap a;

    static {
        Logger var1 = Logger.getLogger("FileManager.FileObserverManager");
        a.b = var1;
        return;
    }

    public a() {
        new Object();
        new HashMap();
        new Object().a = new HashMap();
        return;
    }

    public static void a(a p0, String p1) {
        p0.h(p1);
        return;
    }

    public static void b(a p0, a$c p1) {
        p0.o(p1);
        return;
    }

    public static a$c c(a p0, File p1) {
        a$c var1 = p0.i(p1);
        return var1;
    }

    public static void d(a p0, a$c p1, boolean p2) {
        p0.f(p1, p2);
        return;
    }

    private void f(a$c p0, boolean p1) {
        int var1 = a$c.i(p0);
        if (var1 != 1) {
            // jump to target [offset 3]
        }
        return;
        String var6 = a$c.a(p0);
        new File(var6);
        long var8 = new File(var6).lastModified();
        long var9 = new File(var6).length();
        long var10 = a$c.k(p0);
        if (r8 != null && r8 != 0) {
            // jump to target [offset 54]
        }
        long var14 = a$c.m(p0);
        if (r8 == null || r8 == 0) {
            // jump to target [offset 3]
        }
        boolean var18 = a$c.o(p0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 38]
        }
        int var22 = a$c.i(p0);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 32]
        }
        new StringBuilder("update : file modified. ");
        StringBuilder var27 = new StringBuilder("update : file modified. ").append(p1);
        StringBuilder var28 = new StringBuilder("update : file modified. ").append(",");
        StringBuilder var29 = new StringBuilder("update : file modified. ").append(var8, r3);
        StringBuilder var30 = new StringBuilder("update : file modified. ").append(",");
        StringBuilder var31 = new StringBuilder("update : file modified. ").append(var9, r5);
        String var32 = new StringBuilder("update : file modified. ").toString();
        this.h(var32);
        return;
        new StringBuilder("update : file date changed. ");
        StringBuilder var36 = new StringBuilder("update : file date changed. ").append(var32);
        StringBuilder var37 = new StringBuilder("update : file date changed. ").append(",");
        StringBuilder var38 = new StringBuilder("update : file date changed. ").append(var8, r3);
        StringBuilder var39 = new StringBuilder("update : file date changed. ").append(",");
        StringBuilder var40 = new StringBuilder("update : file date changed. ").append(var9, r5);
        String var41 = new StringBuilder("update : file date changed. ").toString();
        this.h(var41);
        long var43 = a$c.l(p0, var8, r3);
        long var44 = a$c.n(p0, var9, r5);
        boolean var45 = a$c.p(p0, 0);
        String var46 = a$c.a(p0);
        String var47 = a$c.q(p0);
        a.q(var46, var47, 1);
        return;
    }

    private void g(a$c p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        boolean var4 = a$c.c(p0, 1);
        this.s(p0);
        return;
    }

    private void h(String p0) {
        return;
    }

    private a$c i(File p0) {
        int var1 = this.a.size();
        if (var1 > 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = p0.getAbsolutePath();
        Collection var7 = this.a.values();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 28]
        }
        Object var13 = var8.next();
        String var14 = a$c.a(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset -16]
        }
        String var18 = a$c.a(var13);
        boolean var19 = var18.equals(var6);
        if (var19 == null || var19 == 0) {
            // jump to target [offset -26]
        }
        return var13;
        return 0;
        throw var6;
    }

    public static a j() {
        if (a.c != null && a.c != 0) {
            // jump to target [offset 9]
        }
        new a();
        a.c = new a();
        return new a();
    }

    private void o(a$c p0) {
        this.r(p0);
        return;
        throw p0;
    }

    public static void q(String p0, String p1, boolean p2) {
        new Intent("check_file_update");
        Intent var2 = new Intent("check_file_update").putExtra("location_uri", p1);
        Intent var3 = new Intent("check_file_update").putExtra("filepath", p0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 16]
        }
        boolean var7 = v.H();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 10]
        }
        g var11 = g.a();
        var11.g(new Intent("check_file_update"));
        return;
        g var14 = g.a();
        var14.e(new Intent("check_file_update"));
        return;
    }

    private void r(a$c p0) {
        this.s(p0);
        String var2 = a$c.a(p0);
        new a$b(this, var2, p0);
        FileObserver var4 = a$c.e(p0, new a$b(this, var2, p0));
        FileObserver var5 = a$c.d(p0);
        var5.startWatching();
        new StringBuilder("observer started : ");
        String var8 = a$c.q(p0);
        StringBuilder var9 = new StringBuilder("observer started : ").append(var8);
        String var10 = new StringBuilder("observer started : ").toString();
        this.h(var10);
        return;
        throw var10;
    }

    private void s(a$c p0) {
        FileObserver var1 = a$c.d(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 35]
        }
        new StringBuilder("stop observer : ");
        String var6 = a$c.q(p0);
        StringBuilder var7 = new StringBuilder("stop observer : ").append(var6);
        String var8 = new StringBuilder("stop observer : ").toString();
        this.h(var8);
        FileObserver var10 = a$c.d(p0);
        var10.stopWatching();
        FileObserver var12 = a$c.e(p0, 0);
        return;
        throw p0;
    }

    public void e(String p0, String p1) {
        new StringBuilder("file added :");
        StringBuilder var2 = new StringBuilder("file added :").append(p1);
        String var3 = new StringBuilder("file added :").toString();
        this.h(var3);
        new File(p0);
        new a$c(new File(p0), p1);
        Object var7 = this.a.put(p1, new a$c(new File(p0), p1));
        this.r(new a$c(new File(p0), p1));
        return;
        throw new a$c(new File(p0), p1);
    }

    public a$d k() {
        new a$a(this);
        return new a$a(this);
    }

    public void l(String p0) {
        Object var1 = this.a.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        boolean var5 = a$c.s(var1, 1);
        return;
        throw var1;
    }

    public void m(String p0) {
        Object var1 = this.a.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        boolean var5 = a$c.s(var1, 0);
        return;
        throw var1;
    }

    public void n() {
        Collection var1 = this.a.values();
        new ArrayList(var1);
        this.a.clear();
        int var4 = new ArrayList(var1).size();
        if (0 >= var4) {
            // jump to target [offset 16]
        }
        Object var8 = new ArrayList(var1).get(0);
        this.g(var8);
        return;
        throw new ArrayList(var1);
    }

    public void p(String p0) {
        Object var1 = this.a.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        this.o(var1);
        return;
        throw var1;
    }

    public void t(String p0, long p1) {
        Object var1 = this.a.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        long var5 = a$c.l(var1, p1, r5);
        new StringBuilder("Observer update failed : not found ");
        StringBuilder var7 = new StringBuilder("Observer update failed : not found ").append(p0);
        String var8 = new StringBuilder("Observer update failed : not found ").toString();
        a.b.severe(var8);
        return;
        throw var8;
    }
}
