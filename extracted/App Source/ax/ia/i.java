// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

public class i {

    protected final String a;
    protected final String b;

    public i(String p0, String p1) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 15]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        new Object().b = p1;
        return;
        g.l("Required value for 'name' is null");
        throw 0;
        g.l("Required value for 'id' is null");
        throw 0;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }
}
