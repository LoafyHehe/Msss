// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b2.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b2;

import java.util.LinkedHashMap;

public final class r {

    public final LinkedHashMap a;

    public r() {
        new Object();
        new LinkedHashMap();
        new Object().a = new LinkedHashMap();
        return;
    }

    public final void a() {
        Collection var1 = this.a.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 83]
        }
        Object var7 = var2.next();
        var7.c = 1;
        if (var7.a == null || var7.a == 0) {
            // jump to target [offset 33]
        }
        Collection var12 = var7.a.values();
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 12]
        }
        Object var18 = var13.next();
        q.a(var18);
        throw var2;
        if (var7.b == null || var7.b == 0) {
            // jump to target [offset 31]
        }
        Iterator var24 = var7.b.iterator();
        boolean var25 = var24.hasNext();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 14]
        }
        Object var29 = var24.next();
        q.a(var29);
        throw var2;
        var7.b();
        this.a.clear();
        return;
    }
}
