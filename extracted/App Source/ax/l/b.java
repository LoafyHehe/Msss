// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l;

import android.content.Context;
import android.content.Intent;

public final class b extends a {

    public final a$a b(Context p0, Object p1) {
        Class var1 = p1.getClass();
        if (r0 != null && r0 != 0) {
            // jump to target [offset 10]
        }
        new a$a(s.q);
        return new a$a(s.q);
        if (0 >= r0) {
            // jump to target [offset 15]
        }
        int var10 = b.a(new a$a(s.q), s.q[idx]);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 5]
        }
        return 0;
        int var15 = w.f(0);
        if (var15 >= 16) {
            // jump to target [offset 4]
        }
        new LinkedHashMap(16);
        if (0 >= 16) {
            // jump to target [offset 12]
        }
        Object var23 = new LinkedHashMap(16).put(s.q[idx], Boolean.TRUE);
        new a$a(new LinkedHashMap(16));
        return new a$a(new LinkedHashMap(16));
    }

    public final Object c(int p0, Intent p1) {
        if (p0 == -1) {
            // jump to target [offset 4]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        String[] var7 = p1.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] var8 = p1.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 96]
        }
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        new ArrayList(r1);
        if (0 >= r1) {
            // jump to target [offset 19]
        }
        if (var8[idx] != null && var8[idx] != 0) {
            // jump to target [offset 4]
        }
        Boolean var22 = Boolean.valueOf(0);
        boolean var23 = new ArrayList(r1).add(var22);
        ArrayList var24 = i.l(var7);
        Iterator var25 = var24.iterator();
        Iterator var26 = new ArrayList(r1).iterator();
        int var27 = k.u(var24);
        int var28 = k.u(new ArrayList(r1));
        int var29 = Math.min(var27, var28);
        new ArrayList(var29);
        boolean var31 = var25.hasNext();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 25]
        }
        boolean var35 = var26.hasNext();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 19]
        }
        Object var39 = var25.next();
        Object var40 = var26.next();
        new g(var39, var40);
        boolean var42 = new ArrayList(var29).add(new g(var39, var40));
        Map var43 = x.g(new ArrayList(var29));
        return var43;
        return s.q;
    }
}
