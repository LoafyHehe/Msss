// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

public final class a$a {

    public short a;
    public short b;
    public float c;
    public float d;
    public long e;
    public long f;
    public long g;
    public float h;
    public int i;

    public final float a(long p0) {
        if (Long.compare(p0, this.e) < 0) {
            return 0;
        }
        if (Long.compare(this.g, 0L) >= 0) {
            if (Long.compare(p0, this.g) >= 0) {
                float var1 = a.b((((float) (p0 - this.g)) / ((float) this.i)), 0, 1065353216);
                return ((var1 * this.h) + (1065353216 - this.h));
            }
        }
        float var2 = a.b((((float) (p0 - this.e)) / ((float) this.a)), 0, 1065353216);
        return (var2 * 1056964608);
    }
}
