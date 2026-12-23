// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.RectF;

class g$b {

    float a;
    float b;
    float c;
    float d;

    public g$b(float p0, float p1, float p2, float p3) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        return;
    }

    public g$b(g$b p0) {
        new Object();
        new Object().a = p0.a;
        new Object().b = p0.b;
        new Object().c = p0.c;
        new Object().d = p0.d;
        return;
    }

    public static g$b a(float p0, float p1, float p2, float p3) {
        new g$b(p0, p1, p2, p3);
        return new g$b(p0, p1, p2, p3);
    }

    public float b() {
        return this.a;
    }

    public float c() {
        return this.b;
    }

    public RectF d() {
        float var1 = this.b();
        float var2 = this.c();
        new RectF(this.a, this.b, var1, var2);
        return new RectF(this.a, this.b, var1, var2);
    }

    public void e(g$b p0) {
        if (this.a >= 0) {
            // jump to target [offset 4]
        }
        this.a = p0.a;
        if (this.b >= 0) {
            // jump to target [offset 4]
        }
        this.b = p0.b;
        float var9 = p0.b();
        float var10 = this.b();
        if (var9 <= 0) {
            // jump to target [offset 11]
        }
        float var14 = p0.b();
        this.c = var14;
        float var16 = p0.c();
        float var17 = this.c();
        if (var16 <= 0) {
            // jump to target [offset 11]
        }
        float var21 = p0.c();
        this.d = var21;
        return;
    }

    public String toString() {
        new StringBuilder("[");
        StringBuilder var2 = new StringBuilder("[").append(this.a);
        StringBuilder var3 = new StringBuilder("[").append(" ");
        StringBuilder var4 = new StringBuilder("[").append(this.b);
        StringBuilder var5 = new StringBuilder("[").append(" ");
        StringBuilder var6 = new StringBuilder("[").append(this.c);
        StringBuilder var7 = new StringBuilder("[").append(" ");
        StringBuilder var8 = new StringBuilder("[").append(this.d);
        StringBuilder var9 = new StringBuilder("[").append("]");
        String var10 = new StringBuilder("[").toString();
        return var10;
    }
}
