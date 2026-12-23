// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

public final class h implements Runnable {

    public final int X;
    public final a$a Y;
    public final ComponentActivity$f q;

    public h(ComponentActivity$f p0, int p1, a$a p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public final void run() {
        Class var1 = this.q.getClass();
        Integer var2 = Integer.valueOf(this.X);
        Object var3 = this.q.a.get(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        Object var7 = this.q.e.get(var3);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 13]
        }
        this.q.g.remove(var3);
        Object var15 = this.q.f.put(var3, this.Y.a);
        return;
        boolean var17 = this.q.f.d.remove(var3);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        this.q.g.a.a(this.Y.a);
        return;
    }
}
