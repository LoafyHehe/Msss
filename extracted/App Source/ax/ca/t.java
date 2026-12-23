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
        if (p1 != null) {
            int var1 = p1.length();
            if (var1 >= 1) {
                this.f = p1;
                if (p2 != null) {
                    Date var2 = d.b(p2);
                    this.g = var2;
                    if (p3 != null) {
                        Date var3 = d.b(p3);
                        this.h = var3;
                        if (p4 != null) {
                            int var4 = p4.length();
                            if (var4 >= 9) {
                                boolean var5 = Pattern.matches("[0-9a-f]+", p4);
                                if (!var5) { break; }
                                this.i = p4;
                                this.j = p5;
                                this.k = p10;
                                this.l = p11;
                                this.m = p12;
                                this.n = p13;
                                this.o = p14;
                                if (p15 == null) { break; }
                                Iterator var6 = p15.iterator();
                                boolean var7 = var6.hasNext();
                                if (!var7) { break; }
                                Object var8 = var6.next();
                                if (var8 == null) { break; }
                                continue;
                                g.l("An item in list 'propertyGroups' is null");
                                throw 0;
                                this.p = p15;
                                this.q = p16;
                                if (p17 == null) { break; }
                                int var9 = p17.length();
                                if (var9 < 64) { break; }
                                int var10 = p17.length();
                                if (var10 > 64) { break; }
                                g.l("String 'contentHash' is longer than 64");
                                throw 0;
                                g.l("String 'contentHash' is shorter than 64");
                                throw 0;
                                this.r = p17;
                                this.s = p18;
                                return;
                                g.l("String 'rev' does not match pattern");
                                throw 0;
                            }
                            g.l("String 'rev' is shorter than 9");
                            throw 0;
                        }
                        g.l("Required value for 'rev' is null");
                        throw 0;
                    }
                    g.l("Required value for 'serverModified' is null");
                    throw 0;
                }
                g.l("Required value for 'clientModified' is null");
                throw 0;
            }
            g.l("String 'id' is shorter than 1");
            throw 0;
        }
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
        String var1 = t$a.b.j(this, true);
        return var1;
    }

    public Date e() {
        return this.g;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        Class var1 = p0.getClass();
        Class var2 = this.getClass();
        boolean var3 = var1.equals(var2);
        if (var3) {
            if (this.a != p0.a) {
                boolean var4 = this.a.equals(p0.a);
                if (!var4) { break; }
            }
            if (this.f != p0.f) {
                boolean var5 = this.f.equals(p0.f);
                if (!var5) { break; }
            }
            if (this.g != p0.g) {
                boolean var6 = this.g.equals(p0.g);
                if (!var6) { break; }
            }
            if (this.h != p0.h) {
                boolean var7 = this.h.equals(p0.h);
                if (!var7) { break; }
            }
            if (this.i != p0.i) {
                boolean var8 = this.i.equals(p0.i);
                if (!var8) { break; }
            }
            if (Long.compare(this.j, p0.j) == 0) {
                if (this.b != p0.b) {
                    if (this.b == null) { break; }
                    boolean var9 = this.b.equals(p0.b);
                    if (!var9) { break; }
                }
                if (this.c != p0.c) {
                    if (this.c == null) { break; }
                    boolean var10 = this.c.equals(p0.c);
                    if (!var10) { break; }
                }
                if (this.d != p0.d) {
                    if (this.d == null) { break; }
                    boolean var11 = this.d.equals(p0.d);
                    if (!var11) { break; }
                }
                if (this.e != p0.e) {
                    if (this.e == null) { break; }
                    boolean var12 = this.e.equals(p0.e);
                    if (!var12) { break; }
                }
                if (this.k != p0.k) {
                    if (this.k == null) { break; }
                    boolean var13 = this.k.equals(p0.k);
                    if (!var13) { break; }
                }
                if (this.l != p0.l) {
                    if (this.l == null) { break; }
                    boolean var14 = this.l.equals(p0.l);
                    if (!var14) { break; }
                }
                if (this.m != p0.m) {
                    if (this.m == null) { break; }
                    boolean var15 = this.m.equals(p0.m);
                    if (!var15) { break; }
                }
                if (this.n == p0.n) {
                    if (this.o != p0.o) {
                        if (this.o == null) { break; }
                        boolean var16 = this.o.equals(p0.o);
                        if (!var16) { break; }
                    }
                    if (this.p != p0.p) {
                        if (this.p == null) { break; }
                        boolean var17 = this.p.equals(p0.p);
                        if (!var17) { break; }
                    }
                    if (this.q != p0.q) {
                        if (this.q == null) { break; }
                        boolean var18 = this.q.equals(p0.q);
                        if (!var18) { break; }
                    }
                    if (this.r != p0.r) {
                        if (this.r == null) { break; }
                        boolean var19 = this.r.equals(p0.r);
                        if (!var19) { break; }
                    }
                    if (this.s != p0.s) {
                        if (this.s == null) { break; }
                        boolean var20 = this.s.equals(p0.s);
                        if (!var20) { break; }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public long f() {
        return this.j;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.j);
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
        int var3 = Arrays.hashCode(new Object[14]);
        int var4 = super.hashCode();
        return ((var4 * 31) + var3);
    }

    public String toString() {
        String var1 = t$a.b.j(this, false);
        return var1;
    }
}
