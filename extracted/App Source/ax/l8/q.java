// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.j;
import ax.j8.c;
import ax.x0.d;
import java.util.List;

public class q {

    private final Class a;
    private final d b;
    private final List c;
    private final String d;

    public q(Class p0, Class p1, Class p2, List p3, d p4) {
        new Object();
        new Object().a = p0;
        new Object().b = p4;
        Collection var4 = h.c(p3);
        new Object().c = var4;
        new StringBuilder("Failed LoadPath{");
        String var7 = p0.getSimpleName();
        StringBuilder var8 = new StringBuilder("Failed LoadPath{").append(var7);
        StringBuilder var9 = new StringBuilder("Failed LoadPath{").append("->");
        String var10 = p1.getSimpleName();
        StringBuilder var11 = new StringBuilder("Failed LoadPath{").append(var10);
        StringBuilder var12 = new StringBuilder("Failed LoadPath{").append("->");
        String var13 = p2.getSimpleName();
        StringBuilder var14 = new StringBuilder("Failed LoadPath{").append(var13);
        StringBuilder var15 = new StringBuilder("Failed LoadPath{").append("}");
        String var16 = new StringBuilder("Failed LoadPath{").toString();
        new Object().d = var16;
        return;
    }

    private s b(c p0, j p1, int p2, int p3, g$a p4, List p5) {
        int var1 = this.c.size();
        if (0 >= var1) {
            // jump to target [offset 33]
        }
        Object var5 = this.c.get(0);
        s var6 = var5.a(p0, p2, p3, p1, p4);
        boolean var7 = p5.add(var6);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return var6;
        new ArrayList(p5);
        new o(this.d, new ArrayList(p5));
        throw new o(this.d, new ArrayList(p5));
    }

    public s a(c p0, j p1, int p2, int p3, g$a p4) {
        Object var1 = this.b.b();
        s var2 = this.b(p0, p1, p2, p3, p4, var1);
        boolean var3 = this.b.a(var1);
        return var2;
        boolean var5 = this.b.a(var1);
        throw var1;
    }

    public String toString() {
        new StringBuilder("LoadPath{decodePaths=");
        int var2 = this.c.size();
        Object[] var3 = this.c.toArray(new g[var2]);
        String var4 = Arrays.toString(var3);
        StringBuilder var5 = new StringBuilder("LoadPath{decodePaths=").append(var4);
        StringBuilder var6 = new StringBuilder("LoadPath{decodePaths=").append(125);
        String var7 = new StringBuilder("LoadPath{decodePaths=").toString();
        return var7;
    }
}
