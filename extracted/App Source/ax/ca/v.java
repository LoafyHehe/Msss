// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class v extends k1 {

    protected final String b;
    protected final String c;

    public v(boolean p0, String p1, String p2) {
        super(p0);
        if (p1 != null) {
            boolean var1 = Pattern.matches("[-_0-9a-zA-Z:]+", p1);
            if (var1) {
                this.b = p1;
                if (p2 != null) {
                    int var2 = p2.length();
                    if (var2 >= 40) {
                        int var3 = p2.length();
                        if (var3 <= 40) {
                        } else {
                            g.l("String 'modifiedBy' is longer than 40");
                            throw 0;
                            g.l("String 'modifiedBy' is shorter than 40");
                            throw 0;
                        }
                    }
                }
                this.c = p2;
                return;
            }
            g.l("String 'parentSharedFolderId' does not match pattern");
            throw 0;
        }
        g.l("Required value for 'parentSharedFolderId' is null");
        throw 0;
    }

    public String a() {
        String var1 = v$a.b.j(this, true);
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
            if (this.a == p0.a) {
                if (this.b != p0.b) {
                    boolean var4 = this.b.equals(p0.b);
                    if (!var4) { break; }
                }
                if (this.c != p0.c) {
                    if (this.c == null) { break; }
                    boolean var5 = this.c.equals(p0.c);
                    if (!var5) { break; }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        new Object[2][0] = this.b;
        new Object[2][1] = this.c;
        int var1 = Arrays.hashCode(new Object[2]);
        int var2 = super.hashCode();
        return ((var2 * var2) + var1);
    }

    public String toString() {
        String var1 = v$a.b.j(this, false);
        return var1;
    }
}
