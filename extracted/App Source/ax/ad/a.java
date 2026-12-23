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
        if (0 >= var1) {
            // jump to target [offset 30]
        }
        Object var5 = this.a.c.get(0);
        boolean var6 = p0.equals(var5.first);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 13]
        }
        int var10 = Log.w("FA", "OnEventListener already registered.");
        return;
        s2 var12 = new s2("FA");
        Pair var13 = new Pair("FA", var12);
        boolean var14 = this.a.c.add(var13);
        if ("OnEventListener already registered.".f == null || "OnEventListener already registered.".f == 0) {
            // jump to target [offset 15]
        }
        "OnEventListener already registered.".f.registerOnMeasurementEventListener(var12);
        return;
        int var20 = Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
        p2 var21 = new p2("OnEventListener already registered.", var12);
        "OnEventListener already registered.".c(var21);
        return;
        throw var21;
    }
}
