// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import ax.bb.a;

public class b {

    private static final String e = "b";
    private a a;
    private long[] b;
    private int[] c;
    private j d;

    public b(a p0, c p1, j p2) {
        new Object();
        new Object().a = p0;
        new Object().d = p2;
        boolean var4 = p1.l();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 37]
        }
        byte var8 = p1.k();
        new Object().c = var8;
        new StringBuilder("fat is not mirrored, fat ");
        StringBuilder var11 = new StringBuilder("fat is not mirrored, fat ").append(var8);
        StringBuilder var12 = new StringBuilder("fat is not mirrored, fat ").append(" is valid");
        String var13 = new StringBuilder("fat is not mirrored, fat ").toString();
        int var14 = Log.i(b.e, var13);
        byte var15 = p1.d();
        new Object().c = new int[var15];
        if (0 >= var15) {
            // jump to target [offset 9]
        }
        array[idx] = 0;
        new StringBuilder("fat is mirrored, fat count: ");
        StringBuilder var22 = new StringBuilder("fat is mirrored, fat count: ").append(var15);
        String var23 = new StringBuilder("fat is mirrored, fat count: ").toString();
        int var24 = Log.i(b.e, var23);
        new Object().b = new long[new Object().c];
        if (0 >= b.e) {
            // jump to target [offset 15]
        }
        long var29 = p1.e(new Object().c[idx]);
        array[idx] = var29;
        return;
    }

    public Long[] a(Long[] p0, int p1) {
        new ArrayList(r4);
        List var2 = Arrays.asList(p0);
        boolean var3 = new ArrayList(r4).addAll(var2);
        int var4 = this.a.b();
        ByteBuffer var5 = ByteBuffer.allocate(var4);
        ByteBuffer var6 = var5.order(ByteOrder.LITTLE_ENDIAN);
        if (ByteOrder.LITTLE_ENDIAN == null || ByteOrder.LITTLE_ENDIAN == 0) {
            // jump to target [offset 11]
        }
        long var10 = p0[idx].longValue();
        long var11 = this.d.c();
        if (j.d != null && j.d != 0) {
            // jump to target [offset 4]
        }
        if (p1 <= 0) {
            // jump to target [offset 65]
        }
        if (-1L == null || -1L == 0) {
            // jump to target [offset 11]
        }
        Buffer var21 = var5.clear();
        this.a.g(p1, this.b[idx], var5);
        int var23 = var5.getInt(p1);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 15]
        }
        Long var27 = Long.valueOf(2L, r13);
        boolean var28 = new ArrayList(r4).add(var27);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 50]
        }
        if (this.b[idx] == null || this.b[idx] == 0) {
            // jump to target [offset 11]
        }
        Buffer var35 = var5.clear();
        this.a.g(2L, r13, var5);
        Object var37 = new ArrayList(r4).get(this.b[idx]);
        long var38 = var37.longValue();
        ByteBuffer var39 = var5.putInt(this.a, 1);
        int var40 = new ArrayList(r4).size();
        if (p0 >= var40) {
            // jump to target [offset 70]
        }
        Object var44 = new ArrayList(r4).get(p0);
        long var45 = var44.longValue();
        if (0 == null || 0 == 0) {
            // jump to target [offset 19]
        }
        Buffer var49 = var5.clear();
        this.a.j(2L, r15, var5);
        Buffer var51 = var5.clear();
        this.a.g(2L, r13, var5);
        Object var53 = new ArrayList(r4).get(p0);
        long var54 = var53.longValue();
        ByteBuffer var55 = var5.putInt(this.a, var38);
        Object var56 = d.o(new ArrayList(r4), 1);
        long var57 = var56.longValue();
        if (this.b == null || this.b == 0) {
            // jump to target [offset 18]
        }
        Buffer var61 = var5.clear();
        this.a.j(2L, r15, var5);
        Buffer var63 = var5.clear();
        this.a.g(2L, r13, var5);
        ByteBuffer var65 = var5.putInt(this.a, 268435448);
        Buffer var66 = var5.clear();
        this.a.j(2L, r13, var5);
        this.d.f(var57, var54);
        this.d.a(268435448, var5);
        this.d.g();
        int var71 = Log.i(b.e, "allocating clusters finished");
        Object[] var72 = new ArrayList(r4).toArray(new Long[0]);
        return var72;
    }

    public Long[] b(Long[] p0, int p1) {
        int var1 = this.a.b();
        ByteBuffer var2 = ByteBuffer.allocate(var1);
        ByteBuffer var3 = var2.order(ByteOrder.LITTLE_ENDIAN);
        if (r3 < 0) {
            // jump to target [offset 182]
        }
        if (r3 >= r11) {
            // jump to target [offset 58]
        }
        long var10 = p0[idx].longValue();
        if (r13 == null || r13 == 0) {
            // jump to target [offset 23]
        }
        if (r13 == null || r13 == 0) {
            // jump to target [offset 10]
        }
        Buffer var17 = var2.clear();
        this.a.j(-1L, r10, var2);
        Buffer var19 = var2.clear();
        this.a.g(this.b, 4L, var2);
        ByteBuffer var21 = var2.putInt(r7, 0);
        if (r3 <= 0) {
            // jump to target [offset 63]
        }
        long var25 = p0[idx].longValue();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        Buffer var29 = var2.clear();
        this.a.j(this.b, r10, var2);
        Buffer var31 = var2.clear();
        this.a.g(this.b, 4L, var2);
        ByteBuffer var33 = var2.putInt(this.a, 268435448);
        Buffer var34 = var2.clear();
        this.a.j(this.b, 4L, var2);
        Buffer var36 = var2.clear();
        this.a.j(this.b, r10, var2);
        new StringBuilder("freed ");
        StringBuilder var39 = new StringBuilder("freed ").append(p1);
        StringBuilder var40 = new StringBuilder("freed ").append(" clusters");
        String var41 = new StringBuilder("freed ").toString();
        int var42 = Log.i(b.e, var41);
        this.d.a(var41, " clusters");
        this.d.g();
        Object[] var45 = Arrays.copyOfRange(p0, 0, r3);
        return var45;
        d.u("trying to remove more clusters in chain than currently exist!");
        return 0;
    }

    public Long[] c(long p0, long p1) {
        if (r9 != null && r9 != 0) {
            // jump to target [offset 5]
        }
        return new Long[0];
        new ArrayList();
        int var6 = this.a.b();
        ByteBuffer var7 = ByteBuffer.allocate(var6);
        ByteBuffer var8 = var7.order(ByteOrder.LITTLE_ENDIAN);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 170]
        }
        Long var12 = Long.valueOf(new Long[0], r15);
        boolean var13 = new ArrayList().add(var12);
        if (r8 == null || r8 == 0) {
            // jump to target [offset 12]
        }
        Buffer var17 = var7.clear();
        this.a.g(0, 4L, var7);
        int var19 = var7.getInt(0);
        int var20 = new ArrayList().size();
        if (this.a > 0) {
            // jump to target [offset 27]
        }
        if (this.a < 0) {
            // jump to target [offset 23]
        }
        if (this.a < 0) {
            // jump to target [offset 12]
        }
        Object[] var30 = new ArrayList().toArray(new Long[0]);
        return var30;
        int var32 = new ArrayList().size();
        new StringBuilder("Too large cluster size : len : ");
        StringBuilder var34 = new StringBuilder("Too large cluster size : len : ").append(var32);
        StringBuilder var35 = new StringBuilder("Too large cluster size : len : ").append(":");
        StringBuilder var36 = new StringBuilder("Too large cluster size : len : ").append(p1, r4);
        String var37 = new StringBuilder("Too large cluster size : len : ").toString();
        new a(var37);
        throw new a(var37);
        StringBuilder var40 = i.h(0, r13, "IndexOutOfBoundsException: ", ":");
        StringBuilder var41 = var40.append(new Long[0], r15);
        StringBuilder var42 = var40.append(":");
        StringBuilder var43 = var40.append(this.b[idx], this.a);
        StringBuilder var44 = var40.append(":");
        StringBuilder var45 = var40.append(new a(var37), var37);
        StringBuilder var46 = var40.append(":");
        StringBuilder var47 = var40.append(var6);
        String var48 = var40.toString();
        new IOException(var48);
        throw new IOException(var48);
        e.g("IndexOutOfBoundsException: fatOffset length 0");
        return 0;
    }
}
