// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import java.util.Map;

public final class h {

    private final Map a;

    public h() {
        new Object();
        new LinkedHashMap();
        new Object().a = new LinkedHashMap();
        return;
    }

    public void a(g p0) {
        if (r1 <= 0) {
            // jump to target [offset 30]
        }
        Long var4 = Long.valueOf(p0.e[idx], r4);
        boolean var5 = this.a.containsKey(var4);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 15]
        }
        Long var9 = Long.valueOf(p0.e[idx], p0.e[idx]);
        Object var10 = this.a.put(var9, p0);
        return;
    }

    public g b() {
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        Collection var5 = this.a.values();
        Iterator var6 = var5.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 29]
        }
        Object var11 = var6.next();
        boolean var12 = new ArrayList().add(var11.b);
        boolean var13 = new ArrayList().add(var11.c);
        boolean var14 = new ArrayList().add(var11.d);
        boolean var15 = new ArrayList().add(var11.e);
        int var16 = new ArrayList().size();
        Object[] var17 = new ArrayList().toArray(new int[][var16]);
        int[] var18 = f.f(var17);
        int var19 = new ArrayList().size();
        Object[] var20 = new ArrayList().toArray(new long[][var19]);
        long[] var21 = h.c(var20);
        int var22 = new ArrayList().size();
        Object[] var23 = new ArrayList().toArray(new long[][var22]);
        long[] var24 = h.c(var23);
        int var25 = new ArrayList().size();
        Object[] var26 = new ArrayList().toArray(new long[][var25]);
        long[] var27 = h.c(var26);
        new g(var18, var21, var24, var27);
        return new g(var18, var21, var24, var27);
    }

    public int c() {
        int var1 = this.a.size();
        return var1;
    }
}
