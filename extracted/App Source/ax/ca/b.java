// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class b {

    protected final String a;
    protected final boolean b;

    public b(String p0, boolean p1) {
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)", p0);
            if (var1) {
                this.a = p0;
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
        String var1 = b$a.b.j(this, true);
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
            if (this.b == p0.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.b);
        new Object[2][0] = this.a;
        new Object[2][1] = var1;
        int var2 = Arrays.hashCode(new Object[2]);
        return var2;
    }

    public String toString() {
        String var1 = b$a.b.j(this, false);
        return var1;
    }
}
