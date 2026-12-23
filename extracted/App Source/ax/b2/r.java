// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b2.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b2;

import java.util.LinkedHashMap;

public final class r {

    public final LinkedHashMap a;

    public r() {
        super();
        LinkedHashMap var1 = new LinkedHashMap();
        this.a = var1;
        return;
    }

    public final void a() {
        Collection var1 = this.a.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            var4.c = true;
            if (var4.a != null) {
                Collection var5 = var4.a.values();
                Iterator var6 = var5.iterator();
                boolean var7 = var6.hasNext();
                if (var7) {
                    Object var8 = var6.next();
                    q.a(var8);
                    continue;
                } else {
                }
                throw var9;
            }
            if (var4.b != null) {
                Iterator var10 = var4.b.iterator();
                boolean var11 = var10.hasNext();
                if (var11) {
                    Object var12 = var10.next();
                    q.a(var12);
                    continue;
                } else {
                }
                throw var13;
            }
            var4.b();
            continue;
        }
        this.a.clear();
        return;
    }
}
