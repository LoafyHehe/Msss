// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class p0 {

    protected final String a;
    protected final String b;
    protected final String c;
    protected final String d;
    protected final String e;

    public p0(String p0, String p1, String p2, String p3, String p4) {
        super();
        if (p0 != null) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            if (p3 != null) {
                boolean var1 = Pattern.matches("[-_0-9a-zA-Z:]+", p3);
                if (var1) {
                } else {
                    g.l("String 'parentSharedFolderId' does not match pattern");
                    throw 0;
                }
            }
            this.d = p3;
            this.e = p4;
            return;
        }
        g.l("Required value for 'name' is null");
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
        String var1 = p0$a.b.j(this, true);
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
                if (this.b == null) { break; }
                boolean var5 = this.b.equals(p0.b);
                if (!var5) { break; }
            }
            if (this.c != p0.c) {
                if (this.c == null) { break; }
                boolean var6 = this.c.equals(p0.c);
                if (!var6) { break; }
            }
            if (this.d != p0.d) {
                if (this.d == null) { break; }
                boolean var7 = this.d.equals(p0.d);
                if (!var7) { break; }
            }
            if (this.e != p0.e) {
                if (this.e != null) {
                    boolean var8 = this.e.equals(p0.e);
                    if (var8) {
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
        new Object[5][0] = this.a;
        new Object[5][1] = this.b;
        new Object[5][2] = this.c;
        new Object[5][3] = this.d;
        new Object[5][4] = this.e;
        int var1 = Arrays.hashCode(new Object[5]);
        return var1;
    }

    public String toString() {
        String var1 = p0$a.b.j(this, false);
        return var1;
    }
}
