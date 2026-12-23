// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;
import java.util.List;

public class t extends p0 {

    protected final String f;
    protected final Date g;
    protected final Date h;
    protected final String i;
    protected final long j;
    protected final n0 k;
    protected final l1 l;
    protected final v m;
    protected final boolean n;
    protected final q o;
    protected final List p;
    protected final Boolean q;
    protected final String r;
    protected final s s;

    public t(String p0, String p1, Date p2, Date p3, String p4, long p5, String p6, String p7, String p8, String p9, n0 p10, l1 p11, v p12, boolean p13, q p14, List p15, Boolean p16, String p17, s p18) {
        super(p0, p6, p7, p8, p9);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 174]
        }
        int var5 = p1.length();
        if (var5 < 1) {
            // jump to target [offset 161]
        }
        this.f = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 151]
        }
        Date var13 = d.b(p2);
        this.g = var13;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 137]
        }
        Date var18 = d.b(p3);
        this.h = var18;
        if (p4 == null || p4 == 0) {
            // jump to target [offset 123]
        }
        int var23 = p4.length();
        if (var23 < 9) {
            // jump to target [offset 109]
        }
        boolean var27 = Pattern.matches("[0-9a-f]+", p4);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 95]
        }
        this.i = p4;
        this.j = p5;
        this.k = p10;
        this.l = p11;
        this.m = p12;
        this.n = p13;
        this.o = p14;
        if (p15 == null || p15 == 0) {
            // jump to target [offset 27]
        }
        Iterator var41 = p15.iterator();
        boolean var42 = var41.hasNext();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 17]
        }
        Object var46 = var41.next();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'propertyGroups' is null");
        throw 0;
        this.p = p15;
        this.q = p16;
        if (p17 == null || p17 == 0) {
            // jump to target [offset 29]
        }
        int var57 = p17.length();
        if (var57 < 64) {
            // jump to target [offset 15]
        }
        int var61 = p17.length();
        if (var61 > 64) {
            // jump to target [offset 3]
        }
        g.l("String 'contentHash' is longer than 64");
        throw 0;
        g.l("String 'contentHash' is shorter than 64");
        throw 0;
        this.r = p17;
        this.s = p18;
        return;
        g.l("String 'rev' does not match pattern");
        throw p18;
        g.l("String 'rev' is shorter than 9");
        throw p18;
        g.l("Required value for 'rev' is null");
        throw p18;
        g.l("Required value for 'serverModified' is null");
        throw p18;
        g.l("Required value for 'clientModified' is null");
        throw p18;
        g.l("String 'id' is shorter than 1");
        throw p18;
        g.l("Required value for 'id' is null");
        throw p18;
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
        String var1 = t$a.b.j(this, 1);
        return var1;
    }

    public Date e() {
        return this.g;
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
            // jump to target [offset 247]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 233]
        }
        if (this.f == p0.f) {
            // jump to target [offset 8]
        }
        boolean var25 = this.f.equals(p0.f);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 221]
        }
        if (this.g == p0.g) {
            // jump to target [offset 8]
        }
        boolean var32 = this.g.equals(p0.g);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 209]
        }
        if (this.h == p0.h) {
            // jump to target [offset 8]
        }
        boolean var39 = this.h.equals(p0.h);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 197]
        }
        if (this.i == p0.i) {
            // jump to target [offset 8]
        }
        boolean var46 = this.i.equals(p0.i);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 185]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 177]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 169]
        }
        boolean var59 = this.b.equals(p0.b);
        if (var59 == null || var59 == 0) {
            // jump to target [offset 163]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 155]
        }
        boolean var69 = this.c.equals(p0.c);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 149]
        }
        if (this.d == p0.d) {
            // jump to target [offset 10]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 141]
        }
        boolean var79 = this.d.equals(p0.d);
        if (var79 == null || var79 == 0) {
            // jump to target [offset 135]
        }
        if (this.e == p0.e) {
            // jump to target [offset 10]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 127]
        }
        boolean var89 = this.e.equals(p0.e);
        if (var89 == null || var89 == 0) {
            // jump to target [offset 121]
        }
        if (this.k == p0.k) {
            // jump to target [offset 10]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 113]
        }
        boolean var99 = this.k.equals(p0.k);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 107]
        }
        if (this.l == p0.l) {
            // jump to target [offset 10]
        }
        if (this.l == null || this.l == 0) {
            // jump to target [offset 99]
        }
        boolean var109 = this.l.equals(p0.l);
        if (var109 == null || var109 == 0) {
            // jump to target [offset 93]
        }
        if (this.m == p0.m) {
            // jump to target [offset 10]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 85]
        }
        boolean var119 = this.m.equals(p0.m);
        if (var119 == null || var119 == 0) {
            // jump to target [offset 79]
        }
        // ... (40 additional opcodes)
    }

    public long f() {
        return this.j;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.j, r6);
        Boolean var2 = Boolean.valueOf(this.n);
        new Object[14][0] = this.f;
        new Object[14][1] = this.g;
        new Object[14][2] = this.h;
        new Object[14][3] = this.i;
        new Object[14][4] = var1;
        new Object[14][5] = this.k;
        new Object[14][6] = this.l;
        new Object[14][7] = this.m;
        new Object[14][8] = var2;
        new Object[14][9] = this.o;
        new Object[14][10] = this.p;
        new Object[14][11] = this.q;
        new Object[14][12] = this.r;
        new Object[14][13] = this.s;
        int var17 = Arrays.hashCode(new Object[14]);
        int var18 = super.hashCode();
        return var18;
    }

    public String toString() {
        String var1 = t$a.b.j(this, 0);
        return var1;
    }
}
