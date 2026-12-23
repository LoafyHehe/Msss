// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.kb.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.kb;

final class a extends c {

    private final Integer a;
    private final Object b;
    private final e c;

    public a(Integer p0, Object p1, e p2, f p3, d p4) {
        new c();
        new c().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 15]
        }
        new c().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        new c().c = p2;
        return;
        g.i("Null priority");
        throw 0;
        g.i("Null payload");
        throw 0;
    }

    public Integer a() {
        return this.a;
    }

    public d b() {
        return 0;
    }

    public Object c() {
        return this.b;
    }

    public e d() {
        return this.c;
    }

    public f e() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof c) == null || (p0 instanceof c) == 0) {
            // jump to target [offset 56]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 9]
        }
        Integer var11 = p0.a();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 44]
        }
        Integer var15 = p0.a();
        boolean var16 = var11.equals(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 33]
        }
        Object var20 = p0.c();
        boolean var21 = this.b.equals(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 21]
        }
        e var25 = p0.d();
        boolean var26 = this.c.equals(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 9]
        }
        f var30 = p0.e();
        d var31 = p0.b();
        return 1;
        return 0;
    }

    public int hashCode() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 4]
        }
        int var4 = 0.hashCode();
        int var5 = this.b.hashCode();
        int var6 = this.c.hashCode();
        return var4;
    }

    public String toString() {
        new StringBuilder("Event{code=");
        StringBuilder var2 = new StringBuilder("Event{code=").append(this.a);
        StringBuilder var3 = new StringBuilder("Event{code=").append(", payload=");
        StringBuilder var4 = new StringBuilder("Event{code=").append(this.b);
        StringBuilder var5 = new StringBuilder("Event{code=").append(", priority=");
        StringBuilder var6 = new StringBuilder("Event{code=").append(this.c);
        StringBuilder var7 = new StringBuilder("Event{code=").append(", productData=null, eventContext=null}");
        String var8 = new StringBuilder("Event{code=").toString();
        return var8;
    }
}
