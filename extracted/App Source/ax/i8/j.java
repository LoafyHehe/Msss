// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i8.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i8;

import ax.a0.a;
import java.security.MessageDigest;

public final class j implements h {

    private final a b;

    public j() {
        new Object();
        new a();
        new Object().b = new a();
        return;
    }

    private static void f(i p0, Object p1, MessageDigest p2) {
        p0.g(p1, p2);
        return;
    }

    public void a(MessageDigest p0) {
        Set var1 = this.b.entrySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 21]
        }
        Object var7 = var2.next();
        Object var8 = var2.getKey();
        Object var9 = var2.getValue();
        j.f(var8, var9, p0);
        return;
    }

    public Object c(i p0) {
        boolean var1 = this.b.containsKey(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        Object var5 = this.b.get(p0);
        return var5;
        Object var7 = var5.c();
        return var7;
    }

    public void d(j p0) {
        this.b.h(p0.b);
        return;
    }

    public j e(i p0, Object p1) {
        Object var1 = this.b.put(p0, p1);
        return this;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof j) == null || (p0 instanceof j) == 0) {
            // jump to target [offset 13]
        }
        boolean var4 = this.b.equals(p0.b);
        return var4;
        return 0;
    }

    public int hashCode() {
        int var1 = this.b.hashCode();
        return var1;
    }

    public String toString() {
        new StringBuilder("Options{values=");
        StringBuilder var2 = new StringBuilder("Options{values=").append(this.b);
        StringBuilder var3 = new StringBuilder("Options{values=").append(125);
        String var4 = new StringBuilder("Options{values=").toString();
        return var4;
    }
}
