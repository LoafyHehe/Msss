// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import java.nio.ByteBuffer;

class g {

    private ByteBuffer a;
    private k b;

    private g() {
        new Object();
        return;
    }

    private g(ByteBuffer p0) {
        new Object();
        new Object().a = p0;
        ByteBuffer var3 = p0.order(ByteOrder.LITTLE_ENDIAN);
        k var4 = k.c(p0);
        new Object().b = var4;
        Buffer var6 = p0.clear();
        return;
    }

    public static g D(ByteBuffer p0) {
        int var1 = p0.position();
        byte var2 = p0.get(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        ByteBuffer var7 = 0.get(new byte[32]);
        ByteBuffer var8 = ByteBuffer.wrap(new byte[32]);
        new g(var8);
        return new g(var8);
    }

    private void I(int p0) {
        int var1 = this.j();
        ByteBuffer var2 = this.a.put(11, p0);
        return;
    }

    private void N(int p0, int p1) {
        ByteBuffer var1 = this.a.put(p0, r1);
        ByteBuffer var2 = this.a.put(p0, p1);
        return;
    }

    private void O(int p0, long p1) {
        ByteBuffer var1 = this.a.put(p0, r3);
        ByteBuffer var2 = this.a.put(r3, 8);
        ByteBuffer var3 = this.a.put(r3, 16);
        ByteBuffer var4 = this.a.put(p0, p1);
        return;
    }

    public static g a(String p0, int p1, byte p2, int p3, boolean p4) {
        new g();
        if (p4 == null || p4 == 0) {
            // jump to target [offset 43]
        }
        int var5 = p0.length();
        if (var5 >= 13) {
            // jump to target [offset 36]
        }
        new StringBuilder(13);
        int var10 = p0.length();
        StringBuilder var11 = new StringBuilder(13).append(p0, p1, var10);
        StringBuilder var12 = new StringBuilder(13).append(0);
        if (0 >= p1) {
            // jump to target [offset 11]
        }
        StringBuilder var16 = new StringBuilder(13).append(65535);
        String var17 = new StringBuilder(13).toString();
        ByteBuffer var18 = ByteBuffer.allocate(32);
        ByteBuffer var19 = var18.order(ByteOrder.LITTLE_ENDIAN);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 4]
        }
        ByteBuffer var23 = var18.put(0, p3);
        char var24 = var17.charAt(0);
        ByteBuffer var25 = var18.putShort(1, var24);
        char var26 = var17.charAt(var24);
        ByteBuffer var27 = var18.putShort(3, var26);
        char var28 = var17.charAt(var26);
        ByteBuffer var29 = var18.putShort(5, var28);
        char var30 = var17.charAt(var28);
        ByteBuffer var31 = var18.putShort(7, var30);
        char var32 = var17.charAt(var30);
        ByteBuffer var33 = var18.putShort(9, var32);
        ByteBuffer var34 = var18.put(11, 15);
        ByteBuffer var35 = var18.put(12, 0);
        ByteBuffer var36 = var18.put(13, p2);
        char var37 = var17.charAt(p2);
        ByteBuffer var38 = var18.putShort(14, var37);
        char var39 = var17.charAt(var37);
        ByteBuffer var40 = var18.putShort(16, var39);
        char var41 = var17.charAt(var39);
        ByteBuffer var42 = var18.putShort(18, var41);
        char var43 = var17.charAt(var41);
        ByteBuffer var44 = var18.putShort(20, var43);
        char var45 = var17.charAt(var43);
        ByteBuffer var46 = var18.putShort(22, var45);
        char var47 = var17.charAt(var45);
        ByteBuffer var48 = var18.putShort(24, var47);
        ByteBuffer var49 = var18.putShort(26, 0);
        char var50 = var17.charAt(26);
        ByteBuffer var51 = var18.putShort(28, var50);
        char var52 = var17.charAt(0);
        ByteBuffer var53 = var18.putShort(30, var52);
        new g().a = var18;
        return new g();
    }

    public static g b() {
        new g();
        ByteBuffer var2 = ByteBuffer.allocate(32);
        new g().a = var2;
        long var4 = System.currentTimeMillis();
        new g().F(var4, r2);
        new g().J(var4, r2);
        new g().K(var4, r2);
        return new g();
    }

    public static g c(String p0) {
        new g();
        ByteBuffer var2 = ByteBuffer.allocate(32);
        ByteBuffer var3 = var2.order(ByteOrder.LITTLE_ENDIAN);
        Charset var4 = Charset.forName("ASCII");
        byte[] var5 = p0.getBytes(var4);
        byte[] var6 = var2.array();
        int var7 = p0.length();
        System.arraycopy(var5, 0, var6, 0, var7);
        new g().a = var2;
        new g().I(8);
        return new g();
    }

    private static long d(int p0, int p1) {
        TimeZone var1 = d.b();
        Calendar var2 = Calendar.getInstance(var1);
        var2.set(1, r1);
        var2.set(2, r1);
        var2.set(5, p0);
        var2.set(11, p0);
        var2.set(12, p0);
        var2.set(13, p0);
        long var9 = var2.getTimeInMillis();
        return var9;
    }

    private static int e(long p0) {
        TimeZone var1 = d.b();
        Calendar var2 = Calendar.getInstance(var1);
        var2.setTimeInMillis(p0, r3);
        int var4 = var2.get(1);
        int var5 = var2.get(2);
        int var6 = var2.get(5);
        return var6;
    }

    private static int f(long p0) {
        TimeZone var1 = d.b();
        Calendar var2 = Calendar.getInstance(var1);
        var2.setTimeInMillis(p0, r2);
        int var4 = var2.get(11);
        int var5 = var2.get(12);
        int var6 = var2.get(13);
        return var6;
    }

    private int j() {
        byte var1 = this.a.get(11);
        return var1;
    }

    private int o(int p0) {
        byte var1 = this.a.get(p0);
        byte var2 = this.a.get(p0);
        return var2;
    }

    private long p(int p0) {
        byte var1 = this.a.get(p0);
        byte var2 = this.a.get(r3);
        byte var3 = this.a.get(r5);
        byte var4 = this.a.get(p0);
        return var1;
    }

    private int q(int p0) {
        byte var1 = this.a.get(p0);
        return var1;
    }

    private boolean u(int p0) {
        int var1 = this.j();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean A() {
        boolean var1 = this.u(4);
        return var1;
    }

    public boolean B() {
        boolean var1 = this.u(8);
        return var1;
    }

    public boolean C() {
        boolean var1 = this.w();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var6 = this.j();
        if (var6 != 8) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void E(ByteBuffer p0) {
        byte[] var1 = this.a.array();
        ByteBuffer var2 = p0.put(var1);
        return;
    }

    public void F(long p0) {
        int var1 = g.e(p0, r4);
        this.N(16, var1);
        int var3 = g.f(p0, r4);
        this.N(14, var3);
        return;
    }

    public void G() {
        this.I(16);
        return;
    }

    public void H(long p0) {
        this.O(28, p0, r3);
        return;
    }

    public void J(long p0) {
        int var1 = g.e(p0, r3);
        this.N(18, var1);
        return;
    }

    public void K(long p0) {
        int var1 = g.e(p0, r4);
        this.N(24, var1);
        int var3 = g.f(p0, r4);
        this.N(22, var3);
        return;
    }

    public void L(k p0) {
        this.b = p0;
        p0.d(this.a);
        Buffer var3 = this.a.clear();
        return;
    }

    public void M(long p0) {
        this.N(20, r1);
        this.N(26, r6);
        return;
    }

    public void g(StringBuilder p0) {
        short var1 = this.a.getShort(1);
        short var2 = this.a.getShort(3);
        short var3 = this.a.getShort(5);
        short var4 = this.a.getShort(7);
        short var5 = this.a.getShort(9);
        short var6 = this.a.getShort(14);
        short var7 = this.a.getShort(16);
        short var8 = this.a.getShort(18);
        short var9 = this.a.getShort(20);
        short var10 = this.a.getShort(22);
        short var11 = this.a.getShort(24);
        short var12 = this.a.getShort(28);
        short var13 = this.a.getShort(30);
        array[idx] = var1;
        array[idx] = var2;
        array[idx] = var3;
        array[idx] = var4;
        array[idx] = var5;
        array[idx] = var6;
        array[idx] = var7;
        array[idx] = var8;
        array[idx] = var9;
        array[idx] = var10;
        array[idx] = var11;
        array[idx] = var12;
        array[idx] = var13;
        if (0 >= 13) {
            // jump to target [offset 9]
        }
        if (new char[13][idx] == null || new char[13][idx] == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var33 = p0.append(new char[13], 0, 0);
        return;
    }

    public long h() {
        int var1 = this.o(16);
        int var2 = this.o(14);
        long var3 = g.d(var1, var2);
        return var3;
    }

    public long i() {
        long var1 = this.p(28);
        return var1;
    }

    public long k() {
        int var1 = this.o(18);
        long var2 = g.d(var1, 0);
        return var2;
    }

    public long l() {
        int var1 = this.o(24);
        int var2 = this.o(22);
        long var3 = g.d(var1, var2);
        return var3;
    }

    public k m() {
        byte var1 = this.a.get(0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        return this.b;
    }

    public long n() {
        int var1 = this.o(20);
        int var2 = this.o(26);
        return var1;
    }

    public String r() {
        new StringBuilder();
        if (0 >= 11) {
            // jump to target [offset 18]
        }
        byte var5 = this.a.get(0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        StringBuilder var9 = new StringBuilder().append(var5);
        String var10 = new StringBuilder().toString();
        return var10;
    }

    public boolean s() {
        int var1 = this.q(0);
        if (var1 != 229) {
            // jump to target [offset 3]
        }
        return 1;
    }

    public boolean t() {
        int var1 = this.j();
        if (var1 != 16) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public String toString() {
        new StringBuilder("[FatDirectoryEntry shortName=");
        String var2 = this.b.b();
        String var3 = d.e(new StringBuilder("[FatDirectoryEntry shortName="), var2, "]");
        return var3;
    }

    public boolean v() {
        boolean var1 = this.u(2);
        return var1;
    }

    public boolean w() {
        boolean var1 = this.v();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 22]
        }
        boolean var5 = this.B();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 16]
        }
        boolean var9 = this.x();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 10]
        }
        boolean var13 = this.A();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean x() {
        boolean var1 = this.u(1);
        return var1;
    }

    public boolean y() {
        byte var1 = this.a.get(12);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean z() {
        byte var1 = this.a.get(12);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
