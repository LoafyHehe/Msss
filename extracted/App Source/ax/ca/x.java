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
        if (p1 != null) {
            int var1 = p1.length();
            if (var1 >= 1) {
                this.f = p1;
                if (p6 != null) {
                    boolean var2 = Pattern.matches("[-_0-9a-zA-Z:]+", p6);
                    if (var2) {
                    } else {
                        g.l("String 'sharedFolderId' does not match pattern");
                        throw 0;
                    }
                }
                this.g = p6;
                this.h = p7;
                if (p8 != null) {
                    Iterator var3 = p8.iterator();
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
                this.i = p8;
                return;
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
        String var1 = x$a.b.j(this, true);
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
            if (this.f != p0.f) {
                boolean var5 = this.f.equals(p0.f);
                if (!var5) { break; }
            }
            if (this.b != p0.b) {
                if (this.b == null) { break; }
                boolean var6 = this.b.equals(p0.b);
                if (!var6) { break; }
            }
            if (this.c != p0.c) {
                if (this.c == null) { break; }
                boolean var7 = this.c.equals(p0.c);
                if (!var7) { break; }
            }
            if (this.d != p0.d) {
                if (this.d == null) { break; }
                boolean var8 = this.d.equals(p0.d);
                if (!var8) { break; }
            }
            if (this.e != p0.e) {
                if (this.e == null) { break; }
                boolean var9 = this.e.equals(p0.e);
                if (!var9) { break; }
            }
            if (this.g != p0.g) {
                if (this.g == null) { break; }
                boolean var10 = this.g.equals(p0.g);
                if (!var10) { break; }
            }
            if (this.h != p0.h) {
                if (this.h == null) { break; }
                boolean var11 = this.h.equals(p0.h);
                if (!var11) { break; }
            }
            if (this.i != p0.i) {
                if (this.i != null) {
                    boolean var12 = this.i.equals(p0.i);
                    if (var12) {
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[4][0] = this.f;
        new Object[4][1] = this.g;
        new Object[4][2] = this.h;
        new Object[4][3] = this.i;
        int var1 = Arrays.hashCode(new Object[4]);
        int var2 = super.hashCode();
        return ((var2 * var2) + var1);
    }

    public String toString() {
        String var1 = x$a.b.j(this, false);
        return var1;
    }
}
