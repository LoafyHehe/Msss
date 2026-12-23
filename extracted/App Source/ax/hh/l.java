// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hh.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hh;

public final class l {

    public final String a;
    public final byte b;

    public l(String p0, int p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final long a() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 5]
        }
        return 0L;
        if (0L != null && 0L != 0) {
            // jump to target [offset 5]
        }
        String var8 = this.a.trim();
        Long var9 = Long.valueOf(var8);
        long var10 = var9.longValue();
        return var10;
        String var12 = e.b("[Value: ", var10, "] cannot be converted to a long.");
        new IllegalArgumentException(var12, var9);
        throw new IllegalArgumentException(var12, var9);
    }
}
