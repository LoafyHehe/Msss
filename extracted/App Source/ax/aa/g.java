// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import java.util.List;

public final class g {

    public static final g c;
    private g$c a;
    private List b;

    static {
        g var1 = new g();
        g var2 = var1.d(g$c.X);
        g.c = var2;
        return;
    }

    private g() {
        super();
        return;
    }

    public static List a(g p0) {
        return p0.b;
    }

    public static g b(List p0) {
        if (p0 != null) {
            int var1 = p0.size();
            if (var1 >= 1) {
                Iterator var2 = p0.iterator();
                boolean var3 = var2.hasNext();
                if (var3) {
                    Object var4 = var2.next();
                    if (var4 != null) {
                        int var5 = var4.length();
                        if (var5 >= 1) {
                            boolean var6 = Pattern.matches("(/|ptid:).*", var4);
                            if (var6) {
                                continue;
                            }
                            g.l("Stringan item in list does not match pattern");
                            return null;
                        }
                        g.l("Stringan item in list is shorter than 1");
                        return null;
                    }
                    g.l("An item in list is null");
                    return null;
                }
                g var7 = new g();
                g var8 = var7.e(g$c.q, p0);
                return var8;
            }
            g.l("List has fewer than 1 items");
            return null;
        }
        g.l("Value is null");
        return null;
    }

    private g d(g$c p0) {
        g var1 = new g();
        var1.a = p0;
        return var1;
    }

    private g e(g$c p0, List p1) {
        g var1 = new g();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public g$c c() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof g)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (g$a.a[var1] != 1) {
                if (g$a.a[var1] != 2) {
                    return false;
                }
                return true;
            }
            if (this.b != p0.b) {
                boolean var2 = this.b.equals(p0.b);
                if (var2) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var1 = Arrays.hashCode(new Object[2]);
        return var1;
    }

    public String toString() {
        String var1 = g$b.b.j(this, false);
        return var1;
    }
}
