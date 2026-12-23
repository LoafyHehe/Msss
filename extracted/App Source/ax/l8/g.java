// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.j;
import ax.j8.c;
import ax.x0.d;
import ax.y8.d;
import java.util.List;

public class g {

    private final Class a;
    private final List b;
    private final d c;
    private final d d;
    private final String e;

    public g(Class p0, Class p1, Class p2, List p3, d p4, d p5) {
        new Object();
        new Object().a = p0;
        new Object().b = p3;
        new Object().c = p4;
        new Object().d = p5;
        new StringBuilder("Failed DecodePath{");
        String var7 = p0.getSimpleName();
        StringBuilder var8 = new StringBuilder("Failed DecodePath{").append(var7);
        StringBuilder var9 = new StringBuilder("Failed DecodePath{").append("->");
        String var10 = p1.getSimpleName();
        StringBuilder var11 = new StringBuilder("Failed DecodePath{").append(var10);
        StringBuilder var12 = new StringBuilder("Failed DecodePath{").append("->");
        String var13 = p2.getSimpleName();
        StringBuilder var14 = new StringBuilder("Failed DecodePath{").append(var13);
        StringBuilder var15 = new StringBuilder("Failed DecodePath{").append("}");
        String var16 = new StringBuilder("Failed DecodePath{").toString();
        new Object().e = var16;
        return;
    }

    private s b(c p0, int p1, int p2, j p3) {
        Object var1 = this.d.b();
        s var2 = this.c(p0, p1, p2, p3, var1);
        boolean var3 = this.d.a(var1);
        return var2;
        boolean var5 = this.d.a(var1);
        throw var1;
    }

    private s c(c p0, int p1, int p2, j p3, List p4) {
        int var1 = this.b.size();
        if (0 >= var1) {
            // jump to target [offset 65]
        }
        Object var5 = this.b.get(0);
        Object var6 = p0.a();
        boolean var7 = var5.a(var6, p3);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 41]
        }
        Object var11 = p0.a();
        s var12 = var5.b(var11, p1, p2, p3);
        boolean var13 = Log.isLoggable("DecodePath", 2);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder("Failed to decode data for ");
        StringBuilder var18 = new StringBuilder("Failed to decode data for ").append(var5);
        String var19 = new StringBuilder("Failed to decode data for ").toString();
        int var20 = Log.v("DecodePath", var19, var11);
        boolean var21 = p4.add(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return var12;
        new ArrayList(p4);
        new o(this.e, new ArrayList(p4));
        throw new o(this.e, new ArrayList(p4));
    }

    public s a(c p0, int p1, int p2, j p3, g$a p4) {
        s var1 = this.b(p0, p1, p2, p3);
        s var2 = p4.a(var1);
        s var3 = this.c.a(var2);
        return var3;
    }

    public String toString() {
        new StringBuilder("DecodePath{ dataClass=");
        StringBuilder var2 = new StringBuilder("DecodePath{ dataClass=").append(this.a);
        StringBuilder var3 = new StringBuilder("DecodePath{ dataClass=").append(", decoders=");
        StringBuilder var4 = new StringBuilder("DecodePath{ dataClass=").append(this.b);
        StringBuilder var5 = new StringBuilder("DecodePath{ dataClass=").append(", transcoder=");
        StringBuilder var6 = new StringBuilder("DecodePath{ dataClass=").append(this.c);
        StringBuilder var7 = new StringBuilder("DecodePath{ dataClass=").append(125);
        String var8 = new StringBuilder("DecodePath{ dataClass=").toString();
        return var8;
    }
}
