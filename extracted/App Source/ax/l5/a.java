// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l5.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l5;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;

public final class a {

    public static a d;
    public static final Object e;
    public final HashMap a;
    public final HashSet b;
    public final Context c;

    static {
        new Object();
        a.e = new Object();
        return;
    }

    public a(Context p0) {
        new Object();
        Context var2 = p0.getApplicationContext();
        new Object().c = var2;
        new HashSet();
        new Object().b = new HashSet();
        new HashMap();
        new Object().a = new HashMap();
        return;
    }

    public static a c(Context p0) {
        if (a.d != null && a.d != 0) {
            // jump to target [offset 23]
        }
        if (a.d != null && a.d != 0) {
            // jump to target [offset 12]
        }
        new a(p0);
        a.d = new a(p0);
        throw p0;
        return a.d;
    }

    public final void a(Bundle p0) {
        String var1 = this.c.getString(2131951668);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 84]
        }
        new HashSet();
        Set var6 = p0.keySet();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 37]
        }
        Object var12 = var7.next();
        String var13 = p0.getString(var12, 0);
        boolean var14 = var1.equals(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset -23]
        }
        Class var18 = Class.forName(var12);
        boolean var19 = b.class.isAssignableFrom(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset -35]
        }
        boolean var23 = this.b.add(var18);
        Iterator var24 = this.b.iterator();
        boolean var25 = var24.hasNext();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 18]
        }
        Object var29 = var24.next();
        Object var30 = this.b(var29, new HashSet());
        new RuntimeException(var24);
        throw new RuntimeException(var24);
        return;
    }

    public final Object b(Class p0, HashSet p1) {
        boolean var1 = a.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        String var5 = p0.getSimpleName();
        Trace.beginSection(var5);
        boolean var7 = p1.contains(p0);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 87]
        }
        boolean var11 = this.a.containsKey(p0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 73]
        }
        boolean var15 = p1.add(p0);
        Constructor var16 = p0.getDeclaredConstructor(0);
        Object var17 = var16.newInstance(0);
        List var18 = var17.a();
        boolean var19 = var18.isEmpty();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 30]
        }
        Iterator var23 = var18.iterator();
        boolean var24 = var23.hasNext();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 20]
        }
        Object var28 = var23.next();
        boolean var29 = this.a.containsKey(var28);
        if (var29 != null && var29 != 0) {
            // jump to target [offset -16]
        }
        Object var33 = this.b(var28, p1);
        Object var34 = var17.b(this.c);
        boolean var35 = p1.remove(p0);
        Object var36 = this.a.put(p0, var34);
        new RuntimeException(p0);
        throw new RuntimeException(p0);
        Object var39 = this.a.get(p0);
        Trace.endSection();
        return var39;
        String var42 = p0.getName();
        new StringBuilder(var39);
        StringBuilder var44 = new StringBuilder(var39).append(var42);
        StringBuilder var45 = new StringBuilder(var39).append(". Cycle detected.");
        String var46 = new StringBuilder(var39).toString();
        new IllegalStateException(var46);
        throw new IllegalStateException(var46);
        Trace.endSection();
        throw var46;
    }
}
