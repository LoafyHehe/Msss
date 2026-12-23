// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import com.google.android.gms.common.api.Status;
import java.util.Map;

public final class m {

    public final Map a;
    public final Map b;

    public m() {
        new Object();
        new WeakHashMap();
        Map var3 = DesugarCollections.synchronizedMap(new WeakHashMap());
        new Object().a = var3;
        new WeakHashMap();
        Map var6 = DesugarCollections.synchronizedMap(new WeakHashMap());
        new Object().b = var6;
        return;
    }

    public final void a(boolean p0, Status p1) {
        new HashMap(this.a);
        new HashMap(this.b);
        Set var3 = new HashMap(this.a).entrySet();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 32]
        }
        Object var9 = var4.next();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 14]
        }
        Object var13 = var9.getValue();
        boolean var14 = var13.booleanValue();
        if (var14 == null || var14 == 0) {
            // jump to target [offset -24]
        }
        Object var18 = var9.getKey();
        var18.c(p1);
        Set var20 = new HashMap(this.b).entrySet();
        Iterator var21 = var20.iterator();
        boolean var22 = var21.hasNext();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 37]
        }
        Object var26 = var21.next();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 14]
        }
        Object var30 = var26.getValue();
        boolean var31 = var30.booleanValue();
        if (var31 == null || var31 == 0) {
            // jump to target [offset -24]
        }
        Object var35 = var26.getKey();
        new b(p1);
        boolean var37 = var35.a(new b(p1));
        return;
        throw p0;
        throw p0;
    }
}
