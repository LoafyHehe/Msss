// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.h;
import ax.i8.j;
import java.security.MessageDigest;
import java.util.Map;

class l implements h {

    private final Object b;
    private final int c;
    private final int d;
    private final Class e;
    private final Class f;
    private final h g;
    private final Map h;
    private final j i;
    private int j;

    public l(Object p0, h p1, int p2, int p3, Map p4, Class p5, Class p6, j p7) {
        new Object();
        Object var2 = h.d(p0);
        new Object().b = var2;
        Object var4 = h.e(p1, "Signature must not be null");
        new Object().g = var4;
        new Object().c = p2;
        new Object().d = p3;
        Object var8 = h.d(p4);
        new Object().h = var8;
        Object var10 = h.e(p5, "Resource class must not be null");
        new Object().e = var10;
        Object var12 = h.e(p6, "Transcode class must not be null");
        new Object().f = var12;
        Object var14 = h.d(p7);
        new Object().i = var14;
        return;
    }

    public void a(MessageDigest p0) {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof l) == null || (p0 instanceof l) == 0) {
            // jump to target [offset 78]
        }
        boolean var4 = this.b.equals(p0.b);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 66]
        }
        boolean var8 = this.g.equals(p0.g);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 56]
        }
        if (this.d != p0.d) {
            // jump to target [offset 50]
        }
        if (this.c != p0.c) {
            // jump to target [offset 44]
        }
        boolean var18 = this.h.equals(p0.h);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 34]
        }
        boolean var22 = this.e.equals(p0.e);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 24]
        }
        boolean var26 = this.f.equals(p0.f);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 14]
        }
        boolean var30 = this.i.equals(p0.i);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        if (this.j != null && this.j != 0) {
            // jump to target [offset 76]
        }
        int var4 = this.b.hashCode();
        this.j = var4;
        int var6 = this.g.hashCode();
        this.j = var6;
        int var8 = this.h.hashCode();
        this.j = var8;
        int var10 = this.e.hashCode();
        this.j = var10;
        int var12 = this.f.hashCode();
        this.j = var12;
        int var14 = this.i.hashCode();
        this.j = var14;
        return var14;
        return var12;
    }

    public String toString() {
        new StringBuilder("EngineKey{model=");
        StringBuilder var2 = new StringBuilder("EngineKey{model=").append(this.b);
        StringBuilder var3 = new StringBuilder("EngineKey{model=").append(", width=");
        StringBuilder var4 = new StringBuilder("EngineKey{model=").append(this.c);
        StringBuilder var5 = new StringBuilder("EngineKey{model=").append(", height=");
        StringBuilder var6 = new StringBuilder("EngineKey{model=").append(this.d);
        StringBuilder var7 = new StringBuilder("EngineKey{model=").append(", resourceClass=");
        StringBuilder var8 = new StringBuilder("EngineKey{model=").append(this.e);
        StringBuilder var9 = new StringBuilder("EngineKey{model=").append(", transcodeClass=");
        StringBuilder var10 = new StringBuilder("EngineKey{model=").append(this.f);
        StringBuilder var11 = new StringBuilder("EngineKey{model=").append(", signature=");
        StringBuilder var12 = new StringBuilder("EngineKey{model=").append(this.g);
        StringBuilder var13 = new StringBuilder("EngineKey{model=").append(", hashCode=");
        StringBuilder var14 = new StringBuilder("EngineKey{model=").append(this.j);
        StringBuilder var15 = new StringBuilder("EngineKey{model=").append(", transformations=");
        StringBuilder var16 = new StringBuilder("EngineKey{model=").append(this.h);
        StringBuilder var17 = new StringBuilder("EngineKey{model=").append(", options=");
        StringBuilder var18 = new StringBuilder("EngineKey{model=").append(this.i);
        StringBuilder var19 = new StringBuilder("EngineKey{model=").append(125);
        String var20 = new StringBuilder("EngineKey{model=").toString();
        return var20;
    }
}
