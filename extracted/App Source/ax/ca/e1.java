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
        this(null, 100L, null, w.q, false, null, null, null);
        return;
    }

    public e1(String p0, long p1, f1 p2, w p3, boolean p4, List p5, List p6, String p7) {
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", p0);
            if (!(var1)) {
                g.l("String 'path' does not match pattern");
                throw 0;
            }
        }
        this.a = p0;
        if (Long.compare(p1, 1L) >= 0) {
            if (Long.compare(p1, 1000L) <= 0) {
                this.b = p1;
                this.c = p2;
                if (p3 != null) {
                    this.d = p3;
                    this.e = p4;
                    if (p5 != null) {
                        Iterator var2 = p5.iterator();
                        boolean var3 = var2.hasNext();
                        if (var3) {
                            Object var4 = var2.next();
                            if (var4 != null) {
                                continue;
                            }
                            g.l("An item in list 'fileExtensions' is null");
                            throw 0;
                        }
                    }
                    this.f = p5;
                    if (p6 != null) {
                        Iterator var5 = p6.iterator();
                        boolean var6 = var5.hasNext();
                        if (var6) {
                            Object var7 = var5.next();
                            if (var7 != null) {
                                continue;
                            }
                            g.l("An item in list 'fileCategories' is null");
                            throw 0;
                        }
                    }
                    this.g = p6;
                    if (p7 != null) {
                        int var8 = p7.length();
                        if (var8 >= 40) {
                            int var9 = p7.length();
                            if (var9 > 40) {
                                g.l("String 'accountId' is longer than 40");
                                throw 0;
                                g.l("String 'accountId' is shorter than 40");
                                throw 0;
                            }
                        }
                    }
                    this.h = p7;
                    return;
                }
                g.l("Required value for 'fileStatus' is null");
                throw 0;
            }
            g.l("Number 'maxResults' is larger than 1000L");
            throw 0;
        }
        g.l("Number 'maxResults' is smaller than 1L");
        throw 0;
    }

    public static e1$a a() {
        e1$a var1 = new e1$a();
        return var1;
    }

    public String b() {
        String var1 = e1$b.b.j(this, true);
        return var1;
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
                if (this.a == null) { break; }
                boolean var4 = this.a.equals(p0.a);
                if (!var4) { break; }
            }
            if (Long.compare(this.b, p0.b) == 0) {
                if (this.c != p0.c) {
                    if (this.c == null) { break; }
                    boolean var5 = this.c.equals(p0.c);
                    if (!var5) { break; }
                }
                if (this.d != p0.d) {
                    boolean var6 = this.d.equals(p0.d);
                    if (!var6) { break; }
                }
                if (this.e == p0.e) {
                    if (this.f != p0.f) {
                        if (this.f == null) { break; }
                        boolean var7 = this.f.equals(p0.f);
                        if (!var7) { break; }
                    }
                    if (this.g != p0.g) {
                        if (this.g == null) { break; }
                        boolean var8 = this.g.equals(p0.g);
                        if (!var8) { break; }
                    }
                    if (this.h != p0.h) {
                        if (this.h == null) { break; }
                        boolean var9 = this.h.equals(p0.h);
                        if (!var9) { break; }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.b);
        Boolean var2 = Boolean.valueOf(this.e);
        new Object[8][0] = this.a;
        new Object[8][1] = var1;
        new Object[8][2] = this.c;
        new Object[8][3] = this.d;
        new Object[8][4] = var2;
        new Object[8][5] = this.f;
        new Object[8][6] = this.g;
        new Object[8][7] = this.h;
        int var3 = Arrays.hashCode(new Object[8]);
        return var3;
    }

    public String toString() {
        String var1 = e1$b.b.j(this, false);
        return var1;
    }
}
