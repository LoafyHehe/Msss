// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

import java.util.ArrayList;

public class b implements d$a {

    public h a;
    public float b;
    public final ArrayList c;
    public final b$a d;
    public boolean e;

    public b() {
        super();
        this.a = null;
        this.b = 0;
        ArrayList var1 = new ArrayList();
        this.c = var1;
        this.e = false;
        return;
    }

    public b(c p0) {
        super();
        this.a = null;
        this.b = 0;
        ArrayList var1 = new ArrayList();
        this.c = var1;
        this.e = false;
        a var2 = new a(this, p0);
        this.d = var2;
        return;
    }

    public h a(boolean[] p0) {
        h var1 = this.f(p0, null);
        return var1;
    }

    public final void b(d p0, int p1) {
        h var1 = p0.j(p1);
        this.d.a(var1, 1065353216);
        h var2 = p0.j(p1);
        this.d.a(var2, -1082130432);
        return;
    }

    public final void c(h p0, h p1, h p2, int p3) {
        if (p3 != 0) {
            if (p3 < 0) {
            }
            this.b = ((float) (p3 * -1));
        }
        if (false) {
            this.d.a(p0, -1082130432);
            this.d.a(p1, 1065353216);
            this.d.a(p2, 1065353216);
            return;
        }
        this.d.a(p0, 1065353216);
        this.d.a(p1, -1082130432);
        this.d.a(p2, -1082130432);
        return;
    }

    public final void d(h p0, h p1, h p2, int p3) {
        if (p3 != 0) {
            if (p3 < 0) {
            }
            this.b = ((float) (p3 * -1));
        }
        if (false) {
            this.d.a(p0, -1082130432);
            this.d.a(p1, 1065353216);
            this.d.a(p2, -1082130432);
            return;
        }
        this.d.a(p0, 1065353216);
        this.d.a(p1, -1082130432);
        this.d.a(p2, 1065353216);
        return;
    }

    public boolean e() {
        if (this.a == null) {
            if (Float.compare(this.b, 0) == 0) {
                int var1 = this.d.b();
                if (var1 == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final h f(boolean[] p0, h p1) {
        int var1 = this.d.b();
        if (0 < var1) {
            float var2 = this.d.f(0);
            if (Float.compare(var2, 0) < 0) {
                h var3 = this.d.c(0);
                if (p0 != null) {
                    if (p0[var3.X]) { break; }
                }
                if (var3 != p1) {
                    if (var3.r0 != h$a.X) {
                        if (var3.r0 != h$a.Y) { break; }
                    }
                    if (Float.compare(var2, 0) < 0) {
                    }
                }
            }
            continue;
        }
        return null;
    }

    public final void g(h p0) {
        if (this.a != null) {
            this.d.a(this.a, -1082130432);
            this.a.Y = -1;
            this.a = null;
        }
        float var1 = this.d.j(p0, true);
        this.a = p0;
        if (Float.compare((var1 * -1082130432), 1065353216) == 0) {
            return;
        }
        this.b = (this.b / (var1 * -1082130432));
        this.d.k((var1 * -1082130432));
        return;
    }

    public final void h(d p0, h p1, boolean p2) {
        if (p1.o0) {
            float var1 = this.d.g(p1);
            this.b = ((p1.n0 * var1) + this.b);
            float var2 = this.d.j(p1, p2);
            if (p2) {
                p1.f(this);
            }
            int var3 = this.d.b();
            if (var3 == 0) {
                this.e = true;
                p0.a = true;
            }
        }
        return;
    }

    public void i(d p0, b p1, boolean p2) {
        float var1 = this.d.i(p1, p2);
        this.b = ((p1.b * var1) + this.b);
        if (p2) {
            p1.a.f(this);
        }
        if (this.a != null) {
            int var2 = this.d.b();
            if (var2 == 0) {
                this.e = true;
                p0.a = true;
            }
        }
        return;
    }

    public String toString() {
        if (this.a != null) {
            StringBuilder var1 = new StringBuilder("");
            var1.append(this.a);
            String var2 = var1.toString();
        }
        String var3 = var2.concat(" = ");
        if (Float.compare(this.b, 0) != 0) {
            StringBuilder var4 = new StringBuilder(var3);
            var4.append(this.b);
            String var5 = var4.toString();
        }
        int var6 = this.d.b();
        if (0 < var6) {
            h var7 = this.d.c(0);
            if (var7 != null) {
                float var8 = this.d.f(0);
                if (Float.compare(var8, 0) != 0) {
                    String var9 = var7.toString();
                    if (true) {
                        if (Float.compare(var8, 0) >= 0) { break; }
                        String var10 = var3.concat("- ");
                    } else {
                        if (Float.compare(var8, 0) > 0) {
                            String var11 = var3.concat(" + ");
                        } else {
                            String var12 = var3.concat(" - ");
                            continue;
                        }
                    }
                    if (Float.compare(var8, 1065353216) == 0) {
                        String var13 = var3.concat(var9);
                    } else {
                        StringBuilder var14 = new StringBuilder(var3);
                        var14.append(var8);
                        var14.append(" ");
                        var14.append(var9);
                        String var15 = var14.toString();
                    }
                }
            }
            continue;
        }
        if (true) {
            String var16 = var3.concat("0.0");
        }
        return var16;
    }
}
