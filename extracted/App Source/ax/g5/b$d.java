// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g5.b$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g5;

import java.util.List;

public final class b$d {

    public final String a;
    public final boolean b;
    public final List c;
    public final List d;

    public b$d(String p0, boolean p1, List p2, List p3) {
        Class var1 = p2.getClass();
        Class var2 = p3.getClass();
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        boolean var8 = p3.isEmpty();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 22]
        }
        int var12 = p2.size();
        new ArrayList(var12);
        if (0 >= var12) {
            // jump to target [offset 10]
        }
        boolean var17 = new ArrayList(var12).add("ASC");
        new Object().d = new ArrayList(var12);
        return;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 4]
        }
        return 1;
        if ((1 instanceof b$d) != null && (1 instanceof b$d) != 0) {
            // jump to target [offset 3]
        }
        if (this.b == 1.b) {
            // jump to target [offset 3]
        }
        boolean var11 = j.a(this.c, 1.c);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = j.a(this.d, 1.d);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var20 = i.D(this.a, "index_", 0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 7]
        }
        boolean var24 = i.D(1.a, "index_", 0);
        return var24;
        boolean var26 = var24.equals(1.a);
        return var26;
    }

    public final int hashCode() {
        boolean var1 = i.D(this.a, "index_", 0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        int var5 = this.a.hashCode();
        int var6 = this.c.hashCode();
        int var7 = this.d.hashCode();
        return var7;
    }

    public final String toString() {
        new StringBuilder("Index{name='");
        StringBuilder var2 = new StringBuilder("Index{name='").append(this.a);
        StringBuilder var3 = new StringBuilder("Index{name='").append("', unique=");
        StringBuilder var4 = new StringBuilder("Index{name='").append(this.b);
        StringBuilder var5 = new StringBuilder("Index{name='").append(", columns=");
        StringBuilder var6 = new StringBuilder("Index{name='").append(this.c);
        StringBuilder var7 = new StringBuilder("Index{name='").append(", orders=");
        StringBuilder var8 = new StringBuilder("Index{name='").append(this.d);
        StringBuilder var9 = new StringBuilder("Index{name='").append("'}");
        String var10 = new StringBuilder("Index{name='").toString();
        return var10;
    }
}
