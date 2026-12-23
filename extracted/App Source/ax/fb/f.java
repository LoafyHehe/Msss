// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import ax.bb.a;
import ax.eb.a;
import ax.eb.e;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

public class f extends a {

    private static String v0 = "f";
    private a X;
    private a Y;
    private b Z;
    private c n0;
    private List o0;
    private Map p0;
    private Map q0;
    private f r0;
    private i s0;
    private String t0;
    private boolean u0;

    private f(a p0, b p1, c p2, f p3) {
        new a();
        new a().Y = p0;
        new a().Z = p1;
        new a().n0 = p2;
        new a().r0 = p3;
        new HashMap();
        new a().p0 = new HashMap();
        new HashMap();
        new a().q0 = new HashMap();
        return;
    }

    private void b(i p0, g p1) {
        boolean var1 = this.o0.add(p0);
        String var2 = p0.g();
        Locale var3 = Locale.getDefault();
        String var4 = var2.toLowerCase(var3);
        Object var5 = this.p0.put(var4, p0);
        k var6 = p1.m();
        Object var7 = this.q0.put(var6, p1);
        return;
        throw this.q0;
    }

    public static f c(i p0, a p1, b p2, c p3, f p4) {
        new f(p1, p2, p3, p4);
        new f(p1, p2, p3, p4).s0 = p0;
        return new f(p1, p2, p3, p4);
    }

    private void n() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 22]
        }
        long var4 = this.s0.i();
        new a(var4, r3, this.Y, this.Z, this.n0);
        this.X = new a(var4, r3, this.Y, this.Z, this.n0);
        long var7 = new a(var4, r3, this.Y, this.Z, this.n0).c();
        if (this.Y > 0) {
            // jump to target [offset 30]
        }
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 9]
        }
        new ArrayList();
        this.o0 = new ArrayList();
        int var16 = new ArrayList().size();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 9]
        }
        if (this.u0 != null && this.u0 != 0) {
            // jump to target [offset 5]
        }
        this.v();
        this.u0 = 1;
        return;
        long var26 = this.X.c();
        new StringBuilder("Too large chain length for directory : ");
        StringBuilder var28 = new StringBuilder("Too large chain length for directory : ").append(var26, 16777216L);
        String var29 = new StringBuilder("Too large chain length for directory : ").toString();
        new a(var29);
        throw new a(var29);
    }

    private void v() {
        long var1 = this.X.c();
        ByteBuffer var2 = ByteBuffer.allocate(r1);
        this.X.d(0L, r3, var2);
        new ArrayList();
        Buffer var5 = var2.flip();
        int var6 = var2.remaining();
        if (var6 <= 0) {
            // jump to target [offset 92]
        }
        g var10 = g.D(var2);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        boolean var14 = var10.w();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 8]
        }
        boolean var18 = new ArrayList().add(var10);
        boolean var19 = var10.C();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 46]
        }
        boolean var23 = this.e0();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 9]
        }
        int var27 = Log.w(f.v0, "volume label in non root dir!");
        String var28 = var10.r();
        this.t0 = var28;
        new StringBuilder();
        StringBuilder var31 = new StringBuilder().append("volume label: ");
        StringBuilder var32 = new StringBuilder().append(this.t0);
        String var33 = new StringBuilder().toString();
        int var34 = Log.d(f.v0, var33);
        boolean var35 = f.v0.s();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 6]
        }
        new ArrayList().clear();
        i var40 = i.k(f.v0, new ArrayList());
        this.b(var40, f.v0);
        new ArrayList().clear();
        return;
        y5.p(var2);
        return;
    }

    public static f x(a p0, b p1, c p2) {
        new f(p0, p1, p2, 0);
        long var2 = p2.h();
        new a(var2, r4, p0, p1, p2);
        new f(p0, p1, p2, 0).X = new a(var2, r4, p0, p1, p2);
        new f(p0, p1, p2, 0).n();
        return new f(p0, p1, p2, 0);
    }

    public void C(i p0) {
        boolean var1 = this.o0.remove(p0);
        String var2 = p0.g();
        Locale var3 = Locale.getDefault();
        String var4 = var2.toLowerCase(var3);
        Object var5 = this.p0.remove(var4);
        g var6 = p0.c();
        k var7 = var6.m();
        Object var8 = this.q0.remove(var7);
        return;
        throw var7;
    }

    public void H(i p0, String p1) {
        String var1 = p0.g();
        boolean var2 = var1.equals(p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 4]
        }
        return;
        this.C(p0);
        Set var8 = this.q0.keySet();
        k var9 = l.c(p1, var8);
        p0.q(p1, var9);
        g var11 = p0.c();
        this.b(p0, var11);
        this.O();
        return;
        throw p0;
    }

    public void J0(long p0) {
        boolean var1 = this.e0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        g var6 = this.s0.c();
        var6.K(p0, r3);
        return;
    }

    public void O() {
        this.n();
        boolean var2 = this.e0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 7]
        }
        Iterator var9 = this.o0.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 14]
        }
        Object var14 = var9.next();
        int var15 = var14.d();
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 6]
        }
        this.X.f(0, var9);
        this.X.f(32L, r8);
        long var24 = this.X.c();
        ByteBuffer var25 = ByteBuffer.allocate(32L);
        ByteBuffer var26 = var25.order(ByteOrder.LITTLE_ENDIAN);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        g var30 = g.c(this.t0);
        var30.E(var25);
        Iterator var32 = this.o0.iterator();
        boolean var33 = var32.hasNext();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 12]
        }
        Object var37 = var32.next();
        var37.l(var25);
        int var39 = this.n0.a();
        if (var39 != null && var39 != 0) {
            // jump to target [offset 4]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 11]
        }
        int var46 = var25.remaining();
        ByteBuffer var47 = var25.put(new byte[var46]);
        Buffer var48 = var25.flip();
        this.X.g(0L, r4, var25);
        return;
        throw this.X;
    }

    public String P0() {
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 7]
        }
        String var4 = this.s0.f();
        return var4;
        return "null entry";
    }

    public void Z(e p0) {
        boolean var1 = this.e0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 87]
        }
        boolean var5 = p0.isDirectory();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 75]
        }
        if ((p0 instanceof f) == null || (p0 instanceof f) == 0) {
            // jump to target [offset 65]
        }
        String var12 = this.s0.g();
        Locale var13 = Locale.getDefault();
        String var14 = var12.toLowerCase(var13);
        boolean var15 = p0.p0.containsKey(var14);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 35]
        }
        this.n();
        p0.n();
        this.r0.C(this.s0);
        g var22 = this.s0.c();
        p0.b(this.s0, var22);
        this.r0.O();
        p0.O();
        this.r0 = p0;
        return;
        e.g("item already exists in destination!");
        return;
        d.u("cannot move between different filesystems!");
        return;
        d.u("destination cannot be a file!");
        return;
        d.u("cannot move root dir!");
        return;
    }

    public void close() {
        new UnsupportedOperationException("This is a directory!");
        throw new UnsupportedOperationException("This is a directory!");
    }

    public f d(String p0) {
        Locale var1 = Locale.getDefault();
        String var2 = p0.toLowerCase(var1);
        boolean var3 = this.p0.containsKey(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 174]
        }
        this.n();
        Set var8 = this.q0.keySet();
        k var9 = l.c(p0, var8);
        i var10 = i.b(p0, var9);
        var10.m();
        Long[] var12 = this.Z.a(new Long[0], 1);
        long var13 = var12[idx].longValue();
        var10.r(var13, 0);
        new StringBuilder("adding entry: ");
        StringBuilder var16 = new StringBuilder("adding entry: ").append(var10);
        StringBuilder var17 = new StringBuilder("adding entry: ").append(" with short name: ");
        StringBuilder var18 = new StringBuilder("adding entry: ").append(var9);
        String var19 = new StringBuilder("adding entry: ").toString();
        int var20 = Log.d(f.v0, var19);
        g var21 = var10.c();
        this.b(var10, var21);
        this.O();
        f var24 = f.c(var10, this.Y, this.Z, this.n0, this);
        var24.u0 = 1;
        new ArrayList();
        var24.o0 = new ArrayList();
        new k(".", "");
        i var29 = i.b(0, new k(".", ""));
        var29.m();
        var29.r(var13, 0);
        i.a(var10, var29);
        g var33 = var29.c();
        var24.b(var29, var33);
        new k("..", "");
        i var36 = i.b(0, new k("..", ""));
        var36.m();
        boolean var38 = this.e0();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 5]
        }
        long var42 = var10.i();
        var36.r(var42, "");
        i.a(var10, var36);
        g var45 = var36.c();
        var24.b(var36, var45);
        var24.O();
        return var24;
        new IOException("Item already exists!");
        throw new IOException("Item already exists!");
        throw new IOException("Item already exists!");
    }

    public e d0(String p0) {
        h var1 = this.f(p0);
        return var1;
    }

    public void delete() {
        boolean var1 = this.e0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 46]
        }
        this.n();
        e[] var6 = this.u0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        if (var6 > 0) {
            // jump to target [offset 3]
        }
        e.g("Can't delete directory. SubElements exists");
        return;
        this.r0.n();
        this.r0.C(this.s0);
        this.r0.O();
        this.X.f(0L, r2);
        return;
        d.u("Root dir cannot be deleted!");
        return;
    }

    public long e() {
        boolean var1 = this.e0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return 0L;
        g var6 = this.s0.c();
        long var7 = var6.l();
        return var7;
    }

    public boolean e0() {
        if (this.s0 != null && this.s0 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public h f(String p0) {
        Locale var1 = Locale.getDefault();
        String var2 = p0.toLowerCase(var1);
        boolean var3 = this.p0.containsKey(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 87]
        }
        this.n();
        Set var8 = this.q0.keySet();
        k var9 = l.c(p0, var8);
        i var10 = i.b(p0, var9);
        Long[] var11 = this.Z.a(new Long[0], 1);
        long var12 = var11[idx].longValue();
        var10.r(var12, 0);
        new StringBuilder("adding entry: ");
        StringBuilder var15 = new StringBuilder("adding entry: ").append(var10);
        StringBuilder var16 = new StringBuilder("adding entry: ").append(" with short name: ");
        StringBuilder var17 = new StringBuilder("adding entry: ").append(var9);
        String var18 = new StringBuilder("adding entry: ").toString();
        int var19 = Log.d(f.v0, var18);
        g var20 = var10.c();
        this.b(var10, var20);
        this.O();
        h var23 = h.b(var10, this.Y, this.Z, this.n0, this);
        return var23;
        new IOException("Item already exists!");
        throw new IOException("Item already exists!");
        throw new IOException("Item already exists!");
    }

    public void g(long p0, ByteBuffer p1) {
        new UnsupportedOperationException("This is a directory!");
        throw new UnsupportedOperationException("This is a directory!");
    }

    public long getLength() {
        return 0L;
    }

    public String getName() {
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 7]
        }
        String var4 = this.s0.g();
        return var4;
        return "";
    }

    public e getParent() {
        return this.r0;
    }

    public boolean isDirectory() {
        return 1;
    }

    public void j(long p0, ByteBuffer p1) {
        new UnsupportedOperationException("This is a directory!");
        throw new UnsupportedOperationException("This is a directory!");
    }

    public e k(String p0) {
        f var1 = this.d(p0);
        return var1;
    }

    public void l0(String p0) {
        boolean var1 = this.e0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        this.r0.H(this.s0, p0);
        return;
        d.u("Cannot rename root dir!");
        return;
    }

    public String[] list() {
        this.n();
        int var2 = this.o0.size();
        new ArrayList(var2);
        int var4 = this.o0.size();
        if (0 >= var4) {
            // jump to target [offset 36]
        }
        Object var8 = this.o0.get(0);
        String var9 = var8.g();
        boolean var10 = var9.equals(".");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 13]
        }
        boolean var14 = var9.equals("..");
        if (var14 != null && var14 != 0) {
            // jump to target [offset 5]
        }
        boolean var18 = new ArrayList(var2).add(var9);
        int var19 = new ArrayList(var2).size();
        Object[] var20 = new ArrayList(var2).toArray(new String[var19]);
        return var20;
    }

    public String q() {
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 7]
        }
        String var4 = this.s0.h();
        return var4;
        return "null entry";
    }

    public void r(i p0, e p1) {
        boolean var1 = p1.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 63]
        }
        if ((p1 instanceof f) == null || (p1 instanceof f) == 0) {
            // jump to target [offset 53]
        }
        String var8 = p0.g();
        Locale var9 = Locale.getDefault();
        String var10 = var8.toLowerCase(var9);
        boolean var11 = p1.p0.containsKey(var10);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 25]
        }
        this.n();
        p1.n();
        this.C(p0);
        g var18 = p0.c();
        p1.b(p0, var18);
        this.O();
        p1.O();
        return;
        e.g("item already exists in destination!");
        return;
        d.u("cannot move between different filesystems!");
        return;
        d.u("destination cannot be a file!");
        return;
    }

    public e[] u0() {
        this.n();
        int var2 = this.o0.size();
        new ArrayList(var2);
        int var4 = this.o0.size();
        if (0 >= var4) {
            // jump to target [offset 65]
        }
        Object var8 = this.o0.get(0);
        String var9 = var8.g();
        boolean var10 = var9.equals(".");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 42]
        }
        boolean var14 = var9.equals("..");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        boolean var18 = var8.j();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 14]
        }
        f var22 = f.c(var8, this.Y, this.Z, this.n0, this);
        boolean var23 = new ArrayList(var2).add(var22);
        h var24 = h.b(var22, this.Y, this.Z, this.n0, this);
        boolean var25 = new ArrayList(var2).add(var24);
        int var26 = new ArrayList(var2).size();
        Object[] var27 = new ArrayList(var2).toArray(new e[var26]);
        return var27;
    }
}
