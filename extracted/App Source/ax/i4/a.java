// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i4.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i4;

import ax.h4.j;
import ax.h4.n;
import ax.h4.o;
import ax.m2.a0;
import java.util.ArrayList;
import java.util.List;

public final class a extends e {

    private static final int[] A;
    private static final int[] B;
    private static final int[] C;
    private static final int[] D;
    private static final int[] E;
    private static final int[] F;
    private static final boolean[] G;
    private static final int[] z;
    private final a0 h;
    private final int i;
    private final int j;
    private final int k;
    private final long l;
    private final ArrayList m;
    private a$a n;
    private List o;
    private List p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private byte u;
    private byte v;
    private int w;
    private boolean x;
    private long y;

    static {
        a.z = new int[8];
        a.A = new int[8];
        a.B = new int[7];
        a.C = new int[96];
        a.D = new int[16];
        a.E = new int[32];
        a.F = new int[32];
        a.G = new boolean[256];
        return;
    }

    public a(String p0, int p1, long p2) {
        new e();
        new a0();
        new e().h = new a0();
        new ArrayList();
        new e().m = new ArrayList();
        new a$a(0, 4);
        new e().n = new a$a(0, 4);
        new e().w = 0;
        if (r5 == null || r5 == 0) {
            // jump to target [offset 21]
        }
        if (r7 < 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        new e().l = p2;
        new e().l = -9223372036854775807L;
        boolean var18 = "application/x-mp4-cea-608".equals(p0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        new e().i = 3;
        if (p1 == 1) {
            // jump to target [offset 35]
        }
        if (p1 == 2) {
            // jump to target [offset 28]
        }
        if (p1 == 3) {
            // jump to target [offset 21]
        }
        if (p1 == 4) {
            // jump to target [offset 14]
        }
        s.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
        new e().k = 0;
        new e().j = 0;
        new e().k = 1;
        new e().j = 1;
        new e().k = 0;
        new e().j = 1;
        new e().k = 1;
        new e().j = 0;
        new e().k = 0;
        new e().j = 0;
        new e().P(0);
        new e().O();
        new e().x = 1;
        new e().y = -9223372036854775807L;
        return;
    }

    private void A(byte p0) {
        if (p0 == 32) {
            // jump to target [offset 100]
        }
        if (p0 == 41) {
            // jump to target [offset 91]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 3]
        }
        if (p0 == 33) {
            // jump to target [offset 50]
        }
        List var13 = this.u();
        this.o = var13;
        this.O();
        return;
        this.O();
        return;
        if (this.q != 1) {
            // jump to target [offset 25]
        }
        boolean var22 = this.n.i();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 17]
        }
        this.n.k();
        return;
        this.o = Collections.EMPTY_LIST;
        if (this.q == 1) {
            // jump to target [offset 6]
        }
        if (this.q != 3) {
            // jump to target [offset 3]
        }
        return;
        this.O();
        return;
        this.n.f();
        return;
        this.P(1);
        this.Q(4);
        return;
        this.P(1);
        this.Q(3);
        return;
        this.P(1);
        this.Q(this.q);
        return;
        this.P(3);
        return;
        this.P(this.q);
        return;
    }

    private void B(byte p0, byte p1) {
        if (a.z == null || a.z == 0) {
            // jump to target [offset 4]
        }
        int var4 = a$a.b(this.n);
        if (a.z[idx] == var4) {
            // jump to target [offset 35]
        }
        if (this.q == 1) {
            // jump to target [offset 26]
        }
        boolean var11 = this.n.i();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 18]
        }
        new a$a(this.q, this.r);
        this.n = new a$a(this.q, this.r);
        boolean var17 = this.m.add(new a$a(this.q, this.r));
        int var18 = a$a.c(this.n, a.z[idx]);
        if (a.z[idx] != 16) {
            // jump to target [offset 4]
        }
        if (16 != 1) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        this.n.p(p1, 1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        int var32 = a$a.d(this.n, a.A[idx]);
        return;
    }

    private static boolean C(byte p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean D(byte p0, byte p1) {
        if (p0 != 18) {
            // jump to target [offset 10]
        }
        if (p0 != 32) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean E(byte p0, byte p1) {
        if (p0 != 17) {
            // jump to target [offset 10]
        }
        if (p0 != 32) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean F(byte p0, byte p1) {
        if (p0 != 20) {
            // jump to target [offset 10]
        }
        if (p0 != 32) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean G(byte p0, byte p1) {
        if (p0 != 16) {
            // jump to target [offset 10]
        }
        if (p0 != 64) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean H(byte p0) {
        if (p0 != 16) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean I(boolean p0, byte p1, byte p2) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 31]
        }
        boolean var4 = a.H(p1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 25]
        }
        if (this.t == null || this.t == 0) {
            // jump to target [offset 13]
        }
        if (this.u != p1) {
            // jump to target [offset 9]
        }
        if (this.v != p2) {
            // jump to target [offset 5]
        }
        this.t = 0;
        return 1;
        this.t = 1;
        this.u = p1;
        this.v = p2;
        this.t = 0;
        return 0;
    }

    private static boolean J(byte p0) {
        if (p0 != 20) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean K(byte p0, byte p1) {
        if (p0 != 17) {
            // jump to target [offset 10]
        }
        if (p0 != 48) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean L(byte p0, byte p1) {
        if (p0 != 23) {
            // jump to target [offset 12]
        }
        if (p1 < 33) {
            // jump to target [offset 8]
        }
        if (p1 > 35) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean M(byte p0) {
        if (1 > p0) {
            // jump to target [offset 7]
        }
        if (p0 > 15) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void N(byte p0, byte p1) {
        boolean var1 = a.M(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.x = 0;
        return;
        boolean var7 = a.J(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 23]
        }
        if (p1 == 32) {
            // jump to target [offset 16]
        }
        if (p1 == 47) {
            // jump to target [offset 12]
        }
        this.x = 0;
        return;
        this.x = 1;
        return;
    }

    private void O() {
        this.n.j(this.q);
        this.m.clear();
        boolean var3 = this.m.add(this.n);
        return;
    }

    private void P(int p0) {
        if (this.q != p0) {
            // jump to target [offset 3]
        }
        this.q = p0;
        if (p0 != 3) {
            // jump to target [offset 25]
        }
        int var8 = this.m.size();
        if (0 >= var8) {
            // jump to target [offset 27]
        }
        Object var12 = this.m.get(0);
        var12.l(p0);
        this.O();
        if (0 == var12) {
            // jump to target [offset 9]
        }
        if (p0 == 1) {
            // jump to target [offset 6]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.o = Collections.EMPTY_LIST;
        return;
    }

    private void Q(int p0) {
        this.r = p0;
        this.n.m(p0);
        return;
    }

    private boolean R() {
        if (r5 == null || r5 == 0) {
            // jump to target [offset 24]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 3]
        }
        long var7 = this.m();
        if (r5 < 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean S(byte p0) {
        boolean var1 = a.C(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        int var5 = a.t(p0);
        this.w = var5;
        if (this.w != this.k) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static int[] r() {
        return a.B;
    }

    private static char s(byte p0) {
        return a.C[idx];
    }

    private static int t(byte p0) {
        return p0;
    }

    private List u() {
        int var1 = this.m.size();
        new ArrayList(var1);
        if (0 >= var1) {
            // jump to target [offset 30]
        }
        Object var6 = this.m.get(0);
        a var7 = var6.g(-2147483648);
        boolean var8 = new ArrayList(var1).add(var7);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        int var12 = Math.min(2, var7.i);
        new ArrayList(var1);
        if (0 >= var1) {
            // jump to target [offset 38]
        }
        Object var17 = new ArrayList(var1).get(0);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 27]
        }
        if (var17.i == var12) {
            // jump to target [offset 20]
        }
        Object var24 = this.m.get(0);
        a var25 = var24.g(var12);
        Object var26 = a.e(var25);
        boolean var27 = new ArrayList(var1).add(var26);
        return new ArrayList(var1);
    }

    private static char v(byte p0) {
        return a.E[idx];
    }

    private static char w(byte p0) {
        return a.F[idx];
    }

    private static char x(byte p0, byte p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        char var4 = a.v(p1);
        return var4;
        char var6 = a.w(p1);
        return var6;
    }

    private static char y(byte p0) {
        return a.D[idx];
    }

    private void z(byte p0) {
        this.n.e(32);
        if (this.n != 1) {
            // jump to target [offset 4]
        }
        this.n.p(p0, 0);
        return;
    }

    public Object a() {
        o var1 = this.k();
        return var1;
    }

    public void c() {
        return;
    }

    public void e(long p0) {
        super.e(p0, r2);
        return;
    }

    public void flush() {
        super.flush();
        this.o = 0;
        this.p = 0;
        this.P(0);
        this.Q(4);
        this.O();
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = 1;
        this.y = -9223372036854775807L;
        return;
    }

    public String getName() {
        return "Cea608Decoder";
    }

    public j h() {
        this.p = this.o;
        Object var2 = a.e(this.o);
        new f(var2);
        return new f(var2);
    }

    public void i(n p0) {
        Object var1 = a.e(p0.Z);
        byte[] var2 = var1.array();
        int var3 = var1.limit();
        this.h.Z(var2, var3);
        int var5 = this.h.a();
        if (var5 < this.i) {
            // jump to target [offset 213]
        }
        if (this.i != 2) {
            // jump to target [offset 4]
        }
        int var12 = this.h.M();
        int var13 = this.h.M();
        int var14 = this.h.M();
        if (r5 == null || r5 == 0) {
            // jump to target [offset 3]
        }
        if (r5 == this.j) {
            // jump to target [offset 3]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 5]
        }
        if (this.j != null && this.j != 0) {
            // jump to target [offset 3]
        }
        if (var12 != 4) {
            // jump to target [offset 14]
        }
        if (a.G[idx] == null || a.G[idx] == 0) {
            // jump to target [offset 8]
        }
        if (a.G[idx] == null || a.G[idx] == 0) {
            // jump to target [offset 4]
        }
        this.s = 0;
        boolean var37 = this.I(0, r5, this.j);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 3]
        }
        if (this.s != null && this.s != 0) {
            // jump to target [offset 9]
        }
        if (this.s == null || this.s == 0) {
            // jump to target [offset -90]
        }
        this.O();
        this.N(r5, this.j);
        if (this.x != null && this.x != 0) {
            // jump to target [offset 3]
        }
        boolean var52 = this.S(r5);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 3]
        }
        boolean var56 = a.C(r5);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 83]
        }
        boolean var60 = a.K(r5, this.j);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 12]
        }
        char var64 = a.y(this.j);
        this.n.e(var64);
        boolean var66 = a.D(r5, this.j);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 17]
        }
        this.n.f();
        char var71 = a.x(r5, this.j);
        this.n.e(var71);
        boolean var73 = a.E(r5, this.j);
        if (var73 == null || var73 == 0) {
            // jump to target [offset 6]
        }
        this.z(this.j);
        boolean var78 = a.G(r5, this.j);
        if (var78 == null || var78 == 0) {
            // jump to target [offset 6]
        }
        this.B(r5, this.j);
        boolean var83 = a.L(r5, this.j);
        if (var83 == null || var83 == 0) {
            // jump to target [offset 10]
        }
        int var87 = a$a.a(this.n, this.j);
        boolean var88 = a.F(r5, this.j);
        if (var88 == null || var88 == 0) {
            // jump to target [offset -98]
        }
        this.A(this.j);
        char var93 = a.s(r5);
        this.n.e(var93);
        if (this.n == null || this.n == 0) {
            // jump to target [offset -115]
        }
        char var98 = a.s(this.j);
        this.n.e(var98);
        if (this.n == null || this.n == 0) {
            // jump to target [offset 21]
        }
        if (this.q == 1) {
            // jump to target [offset 5]
        }
        if (this.q != 3) {
            // jump to target [offset 14]
        }
        List var109 = this.u();
        this.o = var109;
        long var111 = this.m();
        this.y = var111;
        return;
    }

    public n j() {
        n var1 = super.j();
        return var1;
    }

    public o k() {
        o var1 = super.k();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        boolean var6 = this.R();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 36]
        }
        o var10 = this.l();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 30]
        }
        this.o = Collections.EMPTY_LIST;
        this.y = -9223372036854775807L;
        j var16 = this.h();
        long var17 = this.m();
        var10.u(var17, r3, var16, 9223372036854775807L, r6);
        return var10;
        return 0;
    }

    public boolean n() {
        if (this.o == this.p) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void o(n p0) {
        super.o(p0);
        return;
    }
}
