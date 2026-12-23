// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.y8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.k5;
import ax.xc.u5;
import java.util.ArrayList;

public final class y8 {

    public u5 a;
    public ArrayList b;
    public ArrayList c;
    public long d;
    public final b9 e;

    public y8(b9 p0) {
        super();
        this.e = p0;
        return;
    }

    public final boolean a(long p0, k5 p1) {
        if (this.c == null) {
            ArrayList var1 = new ArrayList();
            this.c = var1;
        }
        if (this.b == null) {
            ArrayList var2 = new ArrayList();
            this.b = var2;
        }
        boolean var3 = this.c.isEmpty();
        if (!var3) {
            Object var4 = this.c.get(0);
            long var5 = var4.v();
            long var6 = p1.v();
            if (Long.compare((((var5 / 1000L) / 60L) / 60L), (((var6 / 1000L) / 60L) / 60L)) != 0) { break; }
        }
        int var7 = p1.a();
        l var8 = this.e.e0();
        boolean var9 = var8.s(null, a1.f1);
        if (var9) {
            boolean var10 = this.c.isEmpty();
            if (var10) { break; }
            l var11 = this.e.e0();
            Object var12 = a1.j.a(null);
            int var13 = var12.intValue();
            int var14 = Math.max(0, var13);
            if (Long.compare((this.d + ((long) var7)), ((long) var14)) >= 0) { break; }
        } else {
            l var15 = this.e.e0();
            Object var16 = a1.j.a(null);
            int var17 = var16.intValue();
            int var18 = Math.max(0, var17);
            if (Long.compare((this.d + ((long) var7)), ((long) var18)) < 0) {
                this.d = (this.d + ((long) var7));
                boolean var19 = this.c.add(p1);
                Long var20 = Long.valueOf(p0);
                boolean var21 = this.b.add(var20);
                int var22 = this.c.size();
                l var23 = this.e.e0();
                Object var24 = a1.k.a(null);
                int var25 = var24.intValue();
                int var26 = Math.max(1, var25);
                if (var22 < var26) { break; }
            }
        }
        return false;
        return true;
    }
}
