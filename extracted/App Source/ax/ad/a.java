// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ad.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ad;

import ax.xc.y2;

public final class a {

    public final y2 a;

    public a(y2 p0) {
        super();
        this.a = p0;
        return;
    }

    public final void a(a$a p0) {
        int var1 = this.a.c.size();
        if (0 < var1) {
            Object var2 = this.a.c.get(0);
            boolean var3 = p0.equals(var2.first);
            if (var3) {
                int var4 = Log.w("FA", "OnEventListener already registered.");
                return;
            } else {
                continue;
                s2 var6 = new s2(p0);
                Pair var7 = new Pair(p0, var6);
                boolean var8 = this.a.c.add(var7);
                if (this.a.f != null) {
                    this.a.f.registerOnMeasurementEventListener(var6);
                    return;
                    int var9 = Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
                p2 var10 = new p2(this.a, var6);
                this.a.c(var10);
                return;
            }
        }
        throw var5;
    }
}
