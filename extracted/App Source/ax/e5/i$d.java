// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.i$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import ax.f5.a;
import java.util.LinkedHashMap;

public final class i$d {

    public final LinkedHashMap a;

    public i$d() {
        new Object();
        new LinkedHashMap();
        new Object().a = new LinkedHashMap();
        return;
    }

    public final void a(a[] p0) {
        if (0 >= r0) {
            // jump to target [offset 85]
        }
        Integer var4 = Integer.valueOf(p0[idx].a);
        Object var5 = this.a.get(var4);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 10]
        }
        new TreeMap();
        Object var10 = this.a.put(var4, new TreeMap());
        Integer var11 = Integer.valueOf(p0[idx].b);
        boolean var12 = new TreeMap().containsKey(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 37]
        }
        new StringBuilder("Overriding migration ");
        Integer var17 = Integer.valueOf(p0[idx].b);
        Object var18 = new TreeMap().get(var17);
        StringBuilder var19 = new StringBuilder("Overriding migration ").append(var18);
        StringBuilder var20 = new StringBuilder("Overriding migration ").append(" with ");
        StringBuilder var21 = new StringBuilder("Overriding migration ").append(p0[idx]);
        String var22 = new StringBuilder("Overriding migration ").toString();
        int var23 = Log.w("ROOM", var22);
        Integer var24 = Integer.valueOf(p0[idx].b);
        Object var25 = new TreeMap().put(var24, p0[idx]);
        return;
    }
}
