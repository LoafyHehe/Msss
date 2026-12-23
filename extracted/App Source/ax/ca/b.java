// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class b {

    protected final String a;
    protected final boolean b;

    public b(String p0, boolean p1) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 21]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        new Object().a = p0;
        new Object().b = p1;
        return;
        g.l("String 'path' does not match pattern");
        throw 0;
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public String a() {
        String var1 = b$a.b.j(this, 1);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = p0.getClass();
        Class var10 = this.getClass();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 23]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 9]
        }
        if (this.b != p0.b) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.b);
        array[idx] = this.a;
        array[idx] = var1;
        int var4 = Arrays.hashCode(new Object[2]);
        return var4;
    }

    public String toString() {
        String var1 = b$a.b.j(this, 0);
        return var1;
    }
}
