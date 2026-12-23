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
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p0);
            if (var1) {
                this.a = p0;
                if (p1 != null) {
                    this.b = p1;
                    this.c = p2;
                    Date var2 = d.b(p3);
                    this.d = var2;
                    this.e = p4;
                    if (p5 != null) {
                        Iterator var3 = p5.iterator();
                        boolean var4 = var3.hasNext();
                        if (var4) {
                            Object var5 = var3.next();
                            if (var5 != null) {
                                continue;
                            }
                            g.l("An item in list 'propertyGroups' is null");
                            throw 0;
                        }
                    }
                    this.f = p5;
                    this.g = p6;
                    return;
                }
                g.l("Required value for 'mode' is null");
                throw 0;
            }
            g.l("String 'path' does not match pattern");
            throw 0;
        }
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public static a$a a(String p0) {
        a$a var1 = new a$a(p0);
        return var1;
    }

    public String b() {
        String var1 = a$b.b.j(this, true);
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
                boolean var4 = this.a.equals(p0.a);
                if (!var4) { break; }
            }
            if (this.b != p0.b) {
                boolean var5 = this.b.equals(p0.b);
                if (!var5) { break; }
            }
            if (this.c == p0.c) {
                if (this.d != p0.d) {
                    if (this.d == null) { break; }
                    boolean var6 = this.d.equals(p0.d);
                    if (!var6) { break; }
                }
                if (this.e == p0.e) {
                    if (this.f != p0.f) {
                        if (this.f == null) { break; }
                        boolean var7 = this.f.equals(p0.f);
                        if (!var7) { break; }
                    }
                    if (this.g == p0.g) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.c);
        Boolean var2 = Boolean.valueOf(this.e);
        Boolean var3 = Boolean.valueOf(this.g);
        new Object[7][0] = this.a;
        new Object[7][1] = this.b;
        new Object[7][2] = var1;
        new Object[7][3] = this.d;
        new Object[7][4] = var2;
        new Object[7][5] = this.f;
        new Object[7][6] = var3;
        int var4 = Arrays.hashCode(new Object[7]);
        return var4;
    }

    public String toString() {
        String var1 = a$b.b.j(this, false);
        return var1;
    }
}
