// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class g0 {

    protected final String a;

    public g0(String p0) {
        super();
        if (p0 != null) {
            int var1 = p0.length();
            if (var1 >= 1) {
                this.a = p0;
                return;
            }
            g.l("String 'cursor' is shorter than 1");
            throw 0;
        }
        g.l("Required value for 'cursor' is null");
        throw 0;
    }

    public String a() {
        String var1 = g0$a.b.j(this, true);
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
                if (var4) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[1][0] = this.a;
        int var1 = Arrays.hashCode(new Object[1]);
        return var1;
    }

    public String toString() {
        String var1 = g0$a.b.j(this, false);
        return var1;
    }
}
