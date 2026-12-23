// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class g {

    protected final String a;
    protected final String b;

    public g(String p0) {
        this(p0, null);
        return;
    }

    public g(String p0, String p1) {
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p0);
            if (var1) {
                this.a = p0;
                if (p1 != null) {
                    int var2 = p1.length();
                    if (var2 >= 9) {
                        boolean var3 = Pattern.matches("[0-9a-f]+", p1);
                        if (var3) {
                        } else {
                            g.l("String 'parentRev' does not match pattern");
                            throw 0;
                            g.l("String 'parentRev' is shorter than 9");
                            throw 0;
                        }
                    }
                }
                this.b = p1;
                return;
            }
            g.l("String 'path' does not match pattern");
            throw 0;
        }
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public String a() {
        String var1 = g$a.b.j(this, true);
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
                if (this.b != null) {
                    boolean var5 = this.b.equals(p0.b);
                    if (var5) {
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
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var1 = Arrays.hashCode(new Object[2]);
        return var1;
    }

    public String toString() {
        String var1 = g$a.b.j(this, false);
        return var1;
    }
}
