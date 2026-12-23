// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k;

import android.content.Intent;
import android.os.Bundle;
import ax.l.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public abstract class e {

    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final ArrayList d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;
    public final Bundle g;

    public e() {
        new Object();
        new LinkedHashMap();
        new Object().a = new LinkedHashMap();
        new LinkedHashMap();
        new Object().b = new LinkedHashMap();
        new LinkedHashMap();
        new Object().c = new LinkedHashMap();
        new ArrayList();
        new Object().d = new ArrayList();
        new LinkedHashMap();
        new Object().e = new LinkedHashMap();
        new LinkedHashMap();
        new Object().f = new LinkedHashMap();
        new Bundle();
        new Object().g = new Bundle();
        return;
    }

    public final boolean a(int p0, int p1, Intent p2) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.a.get(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object var7 = this.e.get(0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 25]
        }
        boolean var14 = this.d.contains(0);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 17]
        }
        Object var18 = var7.b.c(p1, p2);
        var7.a.a(var18);
        boolean var20 = this.d.remove(0);
        Object var21 = this.f.remove(0);
        new a(var18, p2);
        this.g.putParcelable(0, new a(var18, p2));
        return 1;
    }

    public abstract void b(int p0, a p1, Object p2);

    public final h c(String p0, a p1, b p2) {
        this.d(p0);
        new e$a(p1, p2);
        Object var3 = this.e.put(p0, new e$a(p1, p2));
        boolean var4 = this.f.containsKey(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        Object var8 = this.f.get(p0);
        Object var9 = this.f.remove(p0);
        p2.a(var8);
        Object var11 = b.a(this.g, p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 16]
        }
        this.g.remove(p0);
        Object var16 = p1.c(var11.q, var11.X);
        p2.a(var16);
        new h(this, p0, p1);
        return new h(this, p0, p1);
    }

    public final void d(String p0) {
        Object var1 = this.b.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        Class var6 = f.q.getClass();
        new j(f.q);
        new d(f.q, new j(f.q));
        new a(new d(f.q, new j(f.q)));
        Iterator var10 = new a(new d(f.q, new j(f.q))).iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 43]
        }
        Object var15 = var10.next();
        int var16 = var15.intValue();
        Integer var17 = Integer.valueOf(var16);
        boolean var18 = this.a.containsKey(var17);
        if (var18 != null && var18 != 0) {
            // jump to target [offset -26]
        }
        int var22 = var15.intValue();
        Integer var23 = Integer.valueOf(var22);
        Object var24 = this.a.put(var23, p0);
        Integer var25 = Integer.valueOf(var22);
        Object var26 = this.b.put(p0, var25);
        return;
        new NoSuchElementException("Sequence contains no element matching the predicate.");
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void e(String p0) {
        boolean var1 = this.d.contains(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 17]
        }
        Object var5 = this.b.remove(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        Object var9 = this.a.remove(var5);
        Object var10 = this.e.remove(p0);
        boolean var11 = this.f.containsKey(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 23]
        }
        StringBuilder var15 = l.m("Dropping pending result for request ", p0, ": ");
        Object var16 = this.f.get(p0);
        StringBuilder var17 = var15.append(var16);
        String var18 = var15.toString();
        int var19 = Log.w("ActivityResultRegistry", var18);
        Object var20 = this.f.remove(p0);
        boolean var21 = this.g.containsKey(p0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 32]
        }
        Object var25 = b.a(this.g, p0);
        new StringBuilder("Dropping pending result for request ");
        StringBuilder var27 = new StringBuilder("Dropping pending result for request ").append(p0);
        StringBuilder var28 = new StringBuilder("Dropping pending result for request ").append(": ");
        StringBuilder var29 = new StringBuilder("Dropping pending result for request ").append(var25);
        String var30 = new StringBuilder("Dropping pending result for request ").toString();
        int var31 = Log.w("ActivityResultRegistry", var30);
        this.g.remove(p0);
        Object var33 = this.c.get(p0);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 31]
        }
        int var37 = var33.b.size();
        if (0 >= var37) {
            // jump to target [offset 16]
        }
        Object var41 = var33.b.get(0);
        var33.a.c(var41);
        var33.b.clear();
        Object var44 = this.c.remove(p0);
        return;
    }
}
