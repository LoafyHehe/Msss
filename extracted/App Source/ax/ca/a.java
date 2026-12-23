// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;
import java.util.List;

public class a {

    protected final String a;
    protected final s2 b;
    protected final boolean c;
    protected final Date d;
    protected final boolean e;
    protected final List f;
    protected final boolean g;

    public a(String p0, s2 p1, boolean p2, Date p3, boolean p4, List p5, boolean p6) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 70]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 56]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 46]
        }
        new Object().b = p1;
        new Object().c = p2;
        Date var15 = d.b(p3);
        new Object().d = var15;
        new Object().e = p4;
        if (p5 == null || p5 == 0) {
            // jump to target [offset 27]
        }
        Iterator var21 = p5.iterator();
        boolean var22 = var21.hasNext();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 17]
        }
        Object var26 = var21.next();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'propertyGroups' is null");
        throw 0;
        new Object().f = p5;
        new Object().g = p6;
        return;
        g.l("Required value for 'mode' is null");
        throw 0;
        g.l("String 'path' does not match pattern");
        throw 0;
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public static a$a a(String p0) {
        new a$a(p0);
        return new a$a(p0);
    }

    public String b() {
        String var1 = a$b.b.j(this, 1);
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
            // jump to target [offset 75]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 61]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 49]
        }
        if (this.c != p0.c) {
            // jump to target [offset 43]
        }
        if (this.d == p0.d) {
            // jump to target [offset 10]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 35]
        }
        boolean var38 = this.d.equals(p0.d);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 29]
        }
        if (this.e != p0.e) {
            // jump to target [offset 23]
        }
        if (this.f == p0.f) {
            // jump to target [offset 10]
        }
        if (this.f == null || this.f == 0) {
            // jump to target [offset 15]
        }
        boolean var51 = this.f.equals(p0.f);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 9]
        }
        if (this.g != p0.g) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.c);
        Boolean var2 = Boolean.valueOf(this.e);
        Boolean var3 = Boolean.valueOf(this.g);
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = var1;
        array[idx] = this.d;
        array[idx] = var2;
        array[idx] = this.f;
        array[idx] = var3;
        int var11 = Arrays.hashCode(new Object[7]);
        return var11;
    }

    public String toString() {
        String var1 = a$b.b.j(this, 0);
        return var1;
    }
}
