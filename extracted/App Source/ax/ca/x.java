// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class x extends p0 {

    protected final String f;
    protected final String g;
    protected final y h;
    protected final List i;

    public x(String p0, String p1, String p2, String p3, String p4, String p5, String p6, y p7, List p8) {
        super(p0, p2, p3, p4, p5);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 68]
        }
        int var5 = p1.length();
        if (var5 < 1) {
            // jump to target [offset 55]
        }
        this.f = p1;
        if (p6 == null || p6 == 0) {
            // jump to target [offset 17]
        }
        boolean var13 = Pattern.matches("[-_0-9a-zA-Z:]+", p6);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        g.l("String 'sharedFolderId' does not match pattern");
        throw 0;
        this.g = p6;
        this.h = p7;
        if (p8 == null || p8 == 0) {
            // jump to target [offset 27]
        }
        Iterator var24 = p8.iterator();
        boolean var25 = var24.hasNext();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 17]
        }
        Object var29 = var24.next();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'propertyGroups' is null");
        throw 0;
        this.i = p8;
        return;
        g.l("String 'id' is shorter than 1");
        throw 0;
        g.l("Required value for 'id' is null");
        throw 0;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        String var1 = x$a.b.j(this, 1);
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
            // jump to target [offset 129]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 113]
        }
        if (this.f == p0.f) {
            // jump to target [offset 8]
        }
        boolean var25 = this.f.equals(p0.f);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 101]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 93]
        }
        boolean var35 = this.b.equals(p0.b);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 87]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 79]
        }
        boolean var45 = this.c.equals(p0.c);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 73]
        }
        if (this.d == p0.d) {
            // jump to target [offset 10]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 65]
        }
        boolean var55 = this.d.equals(p0.d);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 59]
        }
        if (this.e == p0.e) {
            // jump to target [offset 10]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 51]
        }
        boolean var65 = this.e.equals(p0.e);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 45]
        }
        if (this.g == p0.g) {
            // jump to target [offset 10]
        }
        if (this.g == null || this.g == 0) {
            // jump to target [offset 37]
        }
        boolean var75 = this.g.equals(p0.g);
        if (var75 == null || var75 == 0) {
            // jump to target [offset 31]
        }
        if (this.h == p0.h) {
            // jump to target [offset 10]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 23]
        }
        boolean var85 = this.h.equals(p0.h);
        if (var85 == null || var85 == 0) {
            // jump to target [offset 17]
        }
        if (this.i == p0.i) {
            // jump to target [offset 12]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 9]
        }
        boolean var95 = this.i.equals(p0.i);
        if (var95 == null || var95 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        new Object[4][0] = this.f;
        new Object[4][1] = this.g;
        new Object[4][2] = this.h;
        new Object[4][3] = this.i;
        int var5 = Arrays.hashCode(new Object[4]);
        int var6 = super.hashCode();
        return var6;
    }

    public String toString() {
        String var1 = x$a.b.j(this, 0);
        return var1;
    }
}
