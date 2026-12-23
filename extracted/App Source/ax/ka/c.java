// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

class c extends g {

    private final String Z;

    public c(String p0) {
        new g();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        new g().Z = p0;
        return;
        g.i("string is null");
        throw 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 4]
        }
        return 1;
        if (1 != null && 1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = this.getClass();
        Class var10 = 1.getClass();
        if (var9 == var10) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var15 = this.Z.equals(1.Z);
        return var15;
    }

    public double h() {
        double var1 = Double.parseDouble(this.Z);
        return var1;
    }

    public int hashCode() {
        int var1 = this.Z.hashCode();
        return var1;
    }

    public String toString() {
        return this.Z;
    }

    public void z(h p0) {
        p0.b(this.Z);
        return;
    }
}
