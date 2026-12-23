// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import java.util.List;

public class e {

    protected final String a;
    protected final List b;

    public e(String p0, List p1) {
        super();
        if (p0 != null) {
            int var1 = p0.length();
            if (var1 >= 1) {
                boolean var2 = Pattern.matches("(/|ptid:).*", p0);
                if (var2) {
                    this.a = p0;
                    if (p1 != null) {
                        Iterator var3 = p1.iterator();
                        boolean var4 = var3.hasNext();
                        if (var4) {
                            Object var5 = var3.next();
                            if (var5 != null) {
                                continue;
                            }
                            g.l("An item in list 'fields' is null");
                            throw 0;
                        }
                        this.b = p1;
                        return;
                    }
                    g.l("Required value for 'fields' is null");
                    throw 0;
                }
                g.l("String 'templateId' does not match pattern");
                throw 0;
            }
            g.l("String 'templateId' is shorter than 1");
            throw 0;
        }
        g.l("Required value for 'templateId' is null");
        throw 0;
    }

    public String a() {
        String var1 = e$a.b.j(this, true);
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
                if (var5) {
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
        String var1 = e$a.b.j(this, false);
        return var1;
    }
}
