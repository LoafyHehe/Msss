// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class o9 {

    public final d3 a;

    public o9(d3 p0) {
        super();
        this.a = p0;
        return;
    }

    public final void a(Bundle p0, String p1) {
        d3.m(this.a.p0);
        this.a.p0.i();
        boolean var1 = this.a.a();
        if (!var1) {
            boolean var2 = p0.isEmpty();
            if (!(var2)) {
                boolean var3 = p1.isEmpty();
                if (1 == var3) {
                }
                Uri$Builder var4 = new Uri$Builder();
                Uri$Builder var5 = var4.path("auto");
                Set var6 = p0.keySet();
                Iterator var7 = var6.iterator();
                boolean var8 = var7.hasNext();
                if (var8) {
                    Object var9 = var7.next();
                    String var10 = p0.getString(var9);
                    Uri$Builder var11 = var4.appendQueryParameter(var9, var10);
                    continue;
                }
                Uri var12 = var4.build();
                String var13 = var12.toString();
            }
            boolean var14 = TextUtils.isEmpty(var13);
            if (!var14) {
                d3.k(this.a.n0);
                this.a.n0.F0.b(var13);
                Class var15 = this.a.t0.getClass();
                long var16 = System.currentTimeMillis();
                this.a.n0.G0.b(var16);
            }
        }
        return;
    }

    public final boolean b() {
        boolean var1 = this.c();
        if (var1) {
            Class var2 = this.a.t0.getClass();
            long var3 = System.currentTimeMillis();
            d3.k(this.a.n0);
            long var4 = this.a.n0.G0.a();
            long var5 = this.a.Z.p(null, a1.k0);
            if (Long.compare((var3 - var4), var5) > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        d3.k(this.a.n0);
        long var1 = this.a.n0.G0.a();
        if (Long.compare(var1, 0L) > 0) {
            return true;
        }
        return false;
    }
}
