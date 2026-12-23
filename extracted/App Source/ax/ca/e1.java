// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.e1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class e1 {

    protected final String a;
    protected final long b;
    protected final f1 c;
    protected final w d;
    protected final boolean e;
    protected final List f;
    protected final List g;
    protected final String h;

    public e1() {
        new e1(0, 100L, r3, 0, w.q, 0, 0, 0, 0);
        return;
    }

    public e1(String p0, long p1, f1 p2, w p3, boolean p4, List p5, List p6, String p7) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 17]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        g.l("String 'path' does not match pattern");
        throw 0;
        new Object().a = "String 'path' does not match pattern";
        if ("String 'path' does not match pattern" < 0) {
            // jump to target [offset 120]
        }
        if ("String 'path' does not match pattern" > 0) {
            // jump to target [offset 108]
        }
        new Object().b = p1;
        new Object().c = p2;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 96]
        }
        new Object().d = p3;
        new Object().e = p4;
        if (p5 == null || p5 == 0) {
            // jump to target [offset 27]
        }
        Iterator var28 = p5.iterator();
        boolean var29 = var28.hasNext();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 17]
        }
        Object var33 = var28.next();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'fileExtensions' is null");
        throw 0;
        new Object().f = p5;
        if (p6 == null || p6 == 0) {
            // jump to target [offset 27]
        }
        Iterator var43 = p6.iterator();
        boolean var44 = var43.hasNext();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 17]
        }
        Object var48 = var43.next();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'fileCategories' is null");
        throw 0;
        new Object().g = p6;
        if (p7 == null || p7 == 0) {
            // jump to target [offset 29]
        }
        int var58 = p7.length();
        if (var58 < 40) {
            // jump to target [offset 15]
        }
        int var62 = p7.length();
        if (var62 > 40) {
            // jump to target [offset 3]
        }
        g.l("String 'accountId' is longer than 40");
        throw 0;
        g.l("String 'accountId' is shorter than 40");
        throw 0;
        new Object().h = p7;
        return;
        g.l("Required value for 'fileStatus' is null");
        throw 0;
        g.l("Number 'maxResults' is larger than 1000L");
        throw 0;
        g.l("Number 'maxResults' is smaller than 1L");
        throw 0;
    }

    public static e1$a a() {
        new e1$a();
        return new e1$a();
    }

    public String b() {
        String var1 = e1$b.b.j(this, 1);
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
            // jump to target [offset 101]
        }
        if (this.a == p0.a) {
            // jump to target [offset 10]
        }
        if (this.a == null || this.a == 0) {
            // jump to target [offset 91]
        }
        boolean var21 = this.a.equals(p0.a);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 85]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 77]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 69]
        }
        boolean var34 = this.c.equals(p0.c);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 63]
        }
        if (this.d == p0.d) {
            // jump to target [offset 8]
        }
        boolean var41 = this.d.equals(p0.d);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 51]
        }
        if (this.e != p0.e) {
            // jump to target [offset 45]
        }
        if (this.f == p0.f) {
            // jump to target [offset 10]
        }
        if (this.f == null || this.f == 0) {
            // jump to target [offset 37]
        }
        boolean var54 = this.f.equals(p0.f);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 31]
        }
        if (this.g == p0.g) {
            // jump to target [offset 10]
        }
        if (this.g == null || this.g == 0) {
            // jump to target [offset 23]
        }
        boolean var64 = this.g.equals(p0.g);
        if (var64 == null || var64 == 0) {
            // jump to target [offset 17]
        }
        if (this.h == p0.h) {
            // jump to target [offset 10]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 9]
        }
        boolean var74 = this.h.equals(p0.h);
        if (var74 == null || var74 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.b, r2);
        Boolean var2 = Boolean.valueOf(this.e);
        array[idx] = this.a;
        array[idx] = var1;
        array[idx] = this.c;
        array[idx] = this.d;
        array[idx] = var2;
        array[idx] = this.f;
        array[idx] = this.g;
        array[idx] = this.h;
        int var11 = Arrays.hashCode(new Object[8]);
        return var11;
    }

    public String toString() {
        String var1 = e1$b.b.j(this, 0);
        return var1;
    }
}
