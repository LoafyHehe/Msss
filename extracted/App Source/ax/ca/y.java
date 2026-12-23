// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class y extends k1 {

    protected final String b;
    protected final String c;
    protected final boolean d;
    protected final boolean e;

    public y(boolean p0, String p1, String p2, boolean p3, boolean p4) {
        super(p0);
        if (p1 != null) {
            boolean var1 = Pattern.matches("[-_0-9a-zA-Z:]+", p1);
            if (var1) {
            } else {
                g.l("String 'parentSharedFolderId' does not match pattern");
                throw 0;
            }
        }
        this.b = p1;
        if (p2 != null) {
            boolean var2 = Pattern.matches("[-_0-9a-zA-Z:]+", p2);
            if (var2) {
            } else {
                g.l("String 'sharedFolderId' does not match pattern");
                throw 0;
            }
        }
        this.c = p2;
        this.d = p3;
        this.e = p4;
        return;
    }

    public String a() {
        String var1 = y$a.b.j(this, true);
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
                    if (this.b == null) { break; }
                    boolean var4 = this.b.equals(p0.b);
                    if (!var4) { break; }
                }
                if (this.c != p0.c) {
                    if (this.c == null) { break; }
                    boolean var5 = this.c.equals(p0.c);
                    if (!var5) { break; }
                }
                if (this.d == p0.d) {
                    if (this.e == p0.e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.d);
        Boolean var2 = Boolean.valueOf(this.e);
        new Object[4][0] = this.b;
        new Object[4][1] = this.c;
        new Object[4][2] = var1;
        new Object[4][3] = var2;
        int var3 = Arrays.hashCode(new Object[4]);
        int var4 = super.hashCode();
        return ((var4 * var4) + var3);
    }

    public String toString() {
        String var1 = y$a.b.j(this, false);
        return var1;
    }
}
