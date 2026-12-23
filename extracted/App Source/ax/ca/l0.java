// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class l0 {

    protected final List a;
    protected final String b;
    protected final boolean c;

    public l0(List p0, String p1, boolean p2) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 55]
        }
        Iterator var5 = p0.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 17]
        }
        Object var10 = var5.next();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'entries' is null");
        throw 0;
        new Object().a = "An item in list 'entries' is null";
        if (p1 == null || p1 == 0) {
            // jump to target [offset 20]
        }
        int var20 = p1.length();
        if (var20 < 1) {
            // jump to target [offset 7]
        }
        new Object().b = p1;
        new Object().c = p2;
        return;
        g.l("String 'cursor' is shorter than 1");
        throw 0;
        g.l("Required value for 'cursor' is null");
        throw 0;
        g.l("Required value for 'entries' is null");
        throw 0;
    }

    public String a() {
        return this.b;
    }

    public List b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }

    public String d() {
        String var1 = l0$a.b.j(this, 1);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = p0.getClass();
        Class var10 = this.getClass();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 35]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 21]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 9]
        }
        if (this.c != p0.c) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.c);
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = var1;
        int var5 = Arrays.hashCode(new Object[3]);
        return var5;
    }

    public String toString() {
        String var1 = l0$a.b.j(this, 0);
        return var1;
    }
}
