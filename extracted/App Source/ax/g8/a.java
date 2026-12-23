// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g8.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g8;

import java.io.Closeable;
import java.io.File;
import java.io.Writer;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadPoolExecutor;

public final class a implements Closeable {

    private final File X;
    private final File Y;
    private final File Z;
    private final int n0;
    private long o0;
    private final int p0;
    private final File q;
    private long q0;
    private Writer r0;
    private final LinkedHashMap s0;
    private int t0;
    private long u0;
    final ThreadPoolExecutor v0;
    private final Callable w0;

    private a(File p0, int p1, int p2, long p3) {
        new Object();
        new Object().q0 = 0L;
        new LinkedHashMap(0, 1061158912, 1);
        new Object().s0 = new LinkedHashMap(0, 1061158912, 1);
        new Object().u0 = 0L;
        new LinkedBlockingQueue();
        new a$b(0);
        new ThreadPoolExecutor(0, 1, 60L, r12, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a$b(0));
        new Object().v0 = new ThreadPoolExecutor(0, 1, 60L, r12, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a$b(0));
        new a$a(new Object());
        new Object().w0 = new a$a(new Object());
        new Object().q = p0;
        new Object().n0 = p1;
        new File(p0, "journal");
        new Object().X = new File(p0, "journal");
        new File(p0, "journal.tmp");
        new Object().Y = new File(p0, "journal.tmp");
        new File(p0, "journal.bkp");
        new Object().Z = new File(p0, "journal.bkp");
        new Object().p0 = p2;
        new Object().o0 = p3;
        return;
    }

    private void C(a$c p0, boolean p1) {
        a$d var1 = a$c.c(p0);
        a$c var2 = a$d.g(var1);
        if (var2 != p0) {
            // jump to target [offset 258]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 68]
        }
        boolean var9 = a$d.e(var1);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 62]
        }
        if (0 >= this.p0) {
            // jump to target [offset 57]
        }
        boolean[] var16 = a$c.d(p0);
        if (var16[idx] == null || var16[idx] == 0) {
            // jump to target [offset 23]
        }
        File var20 = var1.k(0);
        boolean var21 = var20.exists();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 10]
        }
        p0.a();
        return;
        p0.a();
        new StringBuilder();
        StringBuilder var29 = new StringBuilder().append("Newly created entry didn't create value for index ");
        StringBuilder var30 = new StringBuilder().append(0);
        String var31 = new StringBuilder().toString();
        new IllegalStateException(var31);
        throw new IllegalStateException(var31);
        if (0 >= this.p0) {
            // jump to target [offset 50]
        }
        File var37 = "Newly created entry didn't create value for index ".k(0);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 38]
        }
        boolean var41 = var37.exists();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 35]
        }
        File var45 = "Newly created entry didn't create value for index ".j(0);
        boolean var46 = var37.renameTo(var45);
        long[] var47 = a$d.a("Newly created entry didn't create value for index ");
        long var48 = var45.length();
        long[] var49 = a$d.a("Newly created entry didn't create value for index ");
        array[idx] = var48;
        this.q0 = this.q0;
        a.H(var49);
        this.t0 = this.t0;
        a$c var54 = a$d.h("Newly created entry didn't create value for index ", 0);
        boolean var55 = a$d.e("Newly created entry didn't create value for index ");
        if (var55 == null || var55 == 0) {
            // jump to target [offset 53]
        }
        boolean var59 = a$d.f("Newly created entry didn't create value for index ", 1);
        Writer var60 = this.r0.append("CLEAN");
        Writer var61 = this.r0.append(32);
        String var62 = a$d.b("Newly created entry didn't create value for index ");
        Writer var63 = this.r0.append(var62);
        String var64 = "Newly created entry didn't create value for index ".l();
        Writer var65 = this.r0.append(var64);
        Writer var66 = this.r0.append(10);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 48]
        }
        this.u0 = 1L;
        long var71 = a$d.d("Newly created entry didn't create value for index ", this.u0, var31);
        String var72 = a$d.b("Newly created entry didn't create value for index ");
        Object var73 = this.s0.remove(var72);
        Writer var74 = this.r0.append("REMOVE");
        Writer var75 = this.r0.append(32);
        String var76 = a$d.b("Newly created entry didn't create value for index ");
        Writer var77 = this.r0.append(var76);
        Writer var78 = this.r0.append(10);
        this.r0.flush();
        if (10 > 0) {
            // jump to target [offset 8]
        }
        boolean var83 = this.g0();
        if (var83 == null || var83 == 0) {
            // jump to target [offset 9]
        }
        Future var87 = this.v0.submit(this.w0);
        return;
        new IllegalStateException();
        throw new IllegalStateException();
        throw new IllegalStateException();
    }

    private static void H(File p0) {
        boolean var1 = p0.exists();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 15]
        }
        boolean var5 = p0.delete();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        new IOException();
        throw new IOException();
        return;
    }

    private a$c W(String p0, long p1) {
        this.x();
        Object var2 = this.s0.get(p0);
        if (r4 == null || r4 == 0) {
            // jump to target [offset 17]
        }
        if (var2 == null || var2 == 0) {
            // jump to target [offset 13]
        }
        long var9 = a$d.c(var2);
        if (r4 == null || r4 == 0) {
            // jump to target [offset 7]
        }
        return 0;
        if (var2 != null && var2 != 0) {
            // jump to target [offset 13]
        }
        new a$d(this, p0, 0);
        Object var18 = this.s0.put(p0, new a$d(this, p0, 0));
        a$c var19 = a$d.g(new a$d(this, p0, 0));
        if (var19 == null || var19 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        new a$c(this, new a$d(this, p0, 0), 0);
        a$c var25 = a$d.h(new a$d(this, p0, 0), new a$c(this, new a$d(this, p0, 0), 0));
        Writer var26 = this.r0.append("DIRTY");
        Writer var27 = this.r0.append(32);
        Writer var28 = this.r0.append(p0);
        Writer var29 = this.r0.append(10);
        this.r0.flush();
        return new a$c(this, new a$d(this, p0, 0), 0);
        throw this.r0;
    }

    public static Writer a(a p0) {
        return p0.r0;
    }

    public static int b(a p0) {
        return p0.p0;
    }

    public static void c(a p0) {
        p0.w0();
        return;
    }

    public static File d(a p0) {
        return p0.q;
    }

    public static void f(a p0, a$c p1, boolean p2) {
        p0.C(p1, p2);
        return;
    }

    private boolean g0() {
        if (this.t0 < 2000) {
            // jump to target [offset 12]
        }
        int var4 = this.s0.size();
        if (this.t0 < var4) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static a h0(File p0, int p1, int p2, long p3) {
        if (r3 <= 0) {
            // jump to target [offset 125]
        }
        if (p2 <= 0) {
            // jump to target [offset 117]
        }
        new File(p0, "journal.bkp");
        boolean var8 = new File(p0, "journal.bkp").exists();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 23]
        }
        new File(p0, "journal");
        boolean var13 = new File(p0, "journal").exists();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 6]
        }
        boolean var17 = new File(p0, "journal.bkp").delete();
        a.v0(new File(p0, "journal.bkp"), new File(p0, "journal"), 0);
        new a(p0, p1, p2, p3, r8);
        boolean var20 = new a(p0, p1, p2, p3, r8).X.exists();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 50]
        }
        new a(p0, p1, p2, p3, r8).m0();
        new a(p0, p1, p2, p3, r8).i0();
        return new a(p0, p1, p2, p3, r8);
        new StringBuilder("DiskLruCache ");
        StringBuilder var28 = new StringBuilder("DiskLruCache ").append(p0);
        StringBuilder var29 = new StringBuilder("DiskLruCache ").append(" is corrupt: ");
        String var30 = new File(p0, "journal.bkp").getMessage();
        StringBuilder var31 = new StringBuilder("DiskLruCache ").append(var30);
        StringBuilder var32 = new StringBuilder("DiskLruCache ").append(", removing");
        String var33 = new StringBuilder("DiskLruCache ").toString();
        System.out.println(var33);
        new a(p0, p1, p2, p3, r8).delete();
        boolean var36 = p0.mkdirs();
        new a(p0, p1, p2, p3, r9);
        new a(p0, p1, p2, p3, r9).p0();
        return new a(p0, p1, p2, p3, r9);
        g.l("valueCount <= 0");
        return 0;
        g.l("maxSize <= 0");
        return 0;
    }

    private void i0() {
        a.H(this.Y);
        Collection var2 = this.s0.values();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 62]
        }
        Object var8 = var3.next();
        a$c var9 = a$d.g(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 20]
        }
        if (0 >= this.p0) {
            // jump to target [offset -21]
        }
        long[] var16 = a$d.a(var8);
        this.q0 = this.q0;
        a$c var18 = a$d.h(var8, 0);
        if (0 >= this.p0) {
            // jump to target [offset 19]
        }
        File var22 = var8.j(0);
        a.H(var22);
        File var24 = var8.k(0);
        a.H(var24);
        var3.remove();
        return;
    }

    private void m0() {
        new FileInputStream(this.X);
        new b(new FileInputStream(this.X), c.a);
        String var3 = new b(new FileInputStream(this.X), c.a).d();
        String var4 = new b(new FileInputStream(this.X), c.a).d();
        String var5 = new b(new FileInputStream(this.X), c.a).d();
        String var6 = new b(new FileInputStream(this.X), c.a).d();
        String var7 = new b(new FileInputStream(this.X), c.a).d();
        boolean var8 = "libcore.io.DiskLruCache".equals(var3);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 100]
        }
        boolean var12 = "1".equals(var4);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 92]
        }
        String var16 = Integer.toString(this.n0);
        boolean var17 = var16.equals(var5);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 80]
        }
        String var21 = Integer.toString(this.p0);
        boolean var22 = var21.equals(var6);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 68]
        }
        boolean var26 = "".equals(var7);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 60]
        }
        String var30 = new b(new FileInputStream(this.X), c.a).d();
        this.n0(var30);
        int var32 = this.s0.size();
        this.t0 = 0;
        boolean var34 = new b(new FileInputStream(this.X), c.a).c();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 6]
        }
        this.p0();
        new FileOutputStream(this.X, 1);
        new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a);
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a));
        this.r0 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a));
        c.a(new b(new FileInputStream(this.X), c.a));
        return;
        new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a));
        StringBuilder var46 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).append(new FileOutputStream(this.X, 1));
        StringBuilder var47 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).append(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)));
        StringBuilder var48 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).append(c.a);
        StringBuilder var49 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).append(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)));
        StringBuilder var50 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).append(var6);
        StringBuilder var51 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).append(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)));
        StringBuilder var52 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).append(var7);
        StringBuilder var53 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).append("]");
        String var54 = new StringBuilder(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).toString();
        new IOException(var54);
        throw new IOException(var54);
        c.a(new b(new FileInputStream(this.X), c.a));
        throw var54;
    }

    public static boolean n(a p0) {
        boolean var1 = p0.g0();
        return var1;
    }

    private void n0(String p0) {
        int var1 = p0.indexOf(32);
        if (var1 == -1) {
            // jump to target [offset 134]
        }
        int var5 = p0.indexOf(32, r4);
        if (var5 != -1) {
            // jump to target [offset 23]
        }
        String var9 = p0.substring(r4);
        if (var1 != 6) {
            // jump to target [offset 20]
        }
        boolean var13 = p0.startsWith("REMOVE");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 12]
        }
        Object var17 = this.s0.remove(var9);
        return;
        String var19 = this.s0.substring(var9, var5);
        Object var20 = this.s0.get(var19);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 12]
        }
        new a$d(this, var19, 0);
        Object var25 = this.s0.put(var19, new a$d(this, var19, 0));
        if (var5 == -1) {
            // jump to target [offset 34]
        }
        if (var1 != 5) {
            // jump to target [offset 32]
        }
        boolean var32 = this.s0.startsWith("CLEAN");
        if (var32 == null || var32 == 0) {
            // jump to target [offset 24]
        }
        String var36 = this.s0.substring(var5);
        String[] var37 = var36.split(" ");
        boolean var38 = a$d.f(new a$d(this, var19, 0), 1);
        a$c var39 = a$d.h(new a$d(this, var19, 0), 0);
        a$d.i(new a$d(this, var19, 0), var37);
        return;
        if (" " != -1) {
            // jump to target [offset 21]
        }
        if (1 != 5) {
            // jump to target [offset 19]
        }
        boolean var48 = var37.startsWith("DIRTY");
        if (var48 == null || var48 == 0) {
            // jump to target [offset 11]
        }
        new a$c(this, new a$d(this, var19, 0), 0);
        a$c var53 = a$d.h(new a$d(this, var19, 0), new a$c(this, new a$d(this, var19, 0), 0));
        return;
        if (" " != -1) {
            // jump to target [offset 14]
        }
        if (1 != 4) {
            // jump to target [offset 11]
        }
        boolean var61 = new a$c(this, new a$d(this, var19, 0), 0).startsWith("READ");
        if (var61 == null || var61 == 0) {
            // jump to target [offset 3]
        }
        return;
        String var66 = "unexpected journal line: ".concat(new a$c(this, new a$d(this, var19, 0), 0));
        e.g(var66);
        return;
        String var69 = "unexpected journal line: ".concat(var66);
        e.g(var69);
        return;
    }

    private void p0() {
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 9]
        }
        this.r0.close();
        new FileOutputStream(this.Y);
        new OutputStreamWriter(new FileOutputStream(this.Y), c.a);
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a));
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write("libcore.io.DiskLruCache");
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write("\n");
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write("1");
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write("\n");
        String var12 = Integer.toString(this.n0);
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write(var12);
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write("\n");
        String var15 = Integer.toString(this.p0);
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write(var15);
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write("\n");
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write("\n");
        Collection var19 = this.s0.values();
        Iterator var20 = var19.iterator();
        boolean var21 = var20.hasNext();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 81]
        }
        Object var25 = var20.next();
        a$c var26 = a$d.g(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 32]
        }
        new StringBuilder();
        StringBuilder var31 = new StringBuilder().append("DIRTY ");
        String var32 = a$d.b(var25);
        StringBuilder var33 = new StringBuilder().append(var32);
        StringBuilder var34 = new StringBuilder().append(10);
        String var35 = new StringBuilder().toString();
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write(var35);
        new StringBuilder();
        StringBuilder var38 = new StringBuilder().append("CLEAN ");
        String var39 = a$d.b(var35);
        StringBuilder var40 = new StringBuilder().append(var39);
        String var41 = var35.l();
        StringBuilder var42 = new StringBuilder().append(var41);
        StringBuilder var43 = new StringBuilder().append(10);
        String var44 = new StringBuilder().toString();
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).write(var44);
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Y), c.a)).close();
        boolean var47 = this.X.exists();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 9]
        }
        a.v0(this.X, this.Z, 1);
        a.v0(this.Y, this.X, 0);
        boolean var53 = this.Z.delete();
        new FileOutputStream(this.X, 1);
        new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a);
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a));
        this.r0 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a));
        return;
        new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a)).close();
        throw c.a;
        throw new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.X, 1), c.a));
    }

    public static void r(a p0) {
        p0.p0();
        return;
    }

    public static int v(a p0, int p1) {
        p0.t0 = p1;
        return p1;
    }

    private static void v0(File p0, File p1, boolean p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        a.H(p1);
        boolean var5 = p0.renameTo(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return;
        new IOException();
        throw new IOException();
    }

    private void w0() {
        if (r4 <= 0) {
            // jump to target [offset 28]
        }
        Set var4 = this.s0.entrySet();
        Iterator var5 = var4.iterator();
        Object var6 = var5.next();
        Object var7 = var6.getKey();
        boolean var8 = this.t0(var7);
        return;
    }

    private void x() {
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 3]
        }
        return;
        d.u("cache is closed");
        return;
    }

    public a$c O(String p0) {
        a$c var1 = this.W(p0, -1L, r1);
        return var1;
    }

    public void close() {
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 4]
        }
        return;
        Collection var5 = this.s0.values();
        new ArrayList(var5);
        int var7 = new ArrayList(var5).size();
        if (0 >= var7) {
            // jump to target [offset 26]
        }
        Object var11 = new ArrayList(var5).get(0);
        a$c var12 = a$d.g(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset -14]
        }
        a$c var16 = a$d.g(var11);
        var16.a();
        this.w0();
        this.r0.close();
        this.r0 = 0;
        return;
        throw 0;
    }

    public void delete() {
        this.close();
        c.b(this.q);
        return;
    }

    public a$e f0(String p0) {
        this.x();
        Object var2 = this.s0.get(p0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var7 = a$d.e(var2);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (0 >= r3) {
            // jump to target [offset 19]
        }
        boolean var15 = var2.c[idx].exists();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        this.t0 = this.t0;
        Writer var21 = this.r0.append("READ");
        Writer var22 = this.r0.append(32);
        Writer var23 = this.r0.append(var2);
        Writer var24 = this.r0.append(10);
        boolean var25 = this.g0();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 9]
        }
        Future var29 = this.v0.submit(this.w0);
        long var30 = a$d.c(var2);
        long[] var31 = a$d.a(var2);
        new a$e(this, var2, var30, 0, var2.c, var31, 0);
        return new a$e(this, var2, var30, 0, var2.c, var31, 0);
        throw new a$e(this, var2, var30, 0, var2.c, var31, 0);
    }

    public boolean t0(String p0) {
        this.x();
        Object var2 = this.s0.get(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 130]
        }
        a$c var6 = a$d.g(var2);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        if (0 >= this.p0) {
            // jump to target [offset 66]
        }
        File var13 = var2.j(0);
        boolean var14 = var13.exists();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 34]
        }
        boolean var18 = var13.delete();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        new StringBuilder();
        StringBuilder var23 = new StringBuilder().append("failed to delete ");
        StringBuilder var24 = new StringBuilder().append(var13);
        String var25 = new StringBuilder().toString();
        new IOException(var25);
        throw new IOException(var25);
        long[] var28 = a$d.a(var25);
        this.q0 = this.q0;
        long[] var30 = a$d.a(var25);
        array[idx] = 0L;
        this.t0 = this.t0;
        Writer var33 = this.r0.append("REMOVE");
        Writer var34 = this.r0.append(32);
        Writer var35 = this.r0.append(new IOException(var25));
        Writer var36 = this.r0.append(10);
        Object var37 = this.s0.remove(new IOException(var25));
        boolean var38 = this.g0();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 9]
        }
        Future var42 = this.v0.submit(this.w0);
        return 1;
        return 1;
        throw this.v0;
    }
}
