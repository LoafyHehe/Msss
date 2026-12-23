// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

public final class f extends b {

    public h[] f;
    public h[] g;
    public int h;
    public f$b i;

    public final h a(boolean[] p0) {
        if (0 < this.h) {
            if (!(p0[this.f[0].X])) {
                this.i.a = this.f[0];
                if (-1 == -1) {
                    if (8 < 0) { break; }
                    if (Float.compare(this.i.a.q0[8], 0) <= 0) {
                        if (Float.compare(this.i.a.q0[8], 0) >= 0) {
                            continue;
                            if (8 < 0) { break; }
                            if (Float.compare(this.i.a.q0[8], this.f[-1].q0[8]) == 0) {
                                continue;
                            }
                            if (Float.compare(this.i.a.q0[8], this.f[-1].q0[8]) >= 0) { break; }
                        }
                    }
                }
            }
            continue;
        }
        if (-1 == -1) {
            return null;
        }
        return this.f[-1];
    }

    public final boolean e() {
        if (this.h == 0) {
            return true;
        }
        return false;
    }

    public final void i(d p0, b p1, boolean p2) {
        if (p1.a == null) {
            return;
        }
        int var1 = p1.d.b();
        if (0 < var1) {
            h var2 = p1.d.c(0);
            float var3 = p1.d.f(0);
            this.i.a = var2;
            if (var2.q) {
                if (0 < 9) {
                    this.i.a.q0[0] = ((p1.a.q0[0] * var3) + this.i.a.q0[0]);
                    float var4 = Math.abs(((p1.a.q0[0] * var3) + this.i.a.q0[0]));
                    if (Float.compare(var4, 953267991) < 0) {
                        this.i.a.q0[0] = 0;
                    }
                    continue;
                }
                if (false) { break; }
                this.i.b.k(this.i.a);
            } else {
                if (0 < 9) {
                    if (Float.compare(p1.a.q0[0], 0) != 0) {
                        float var5 = Math.abs((p1.a.q0[0] * var3));
                        if (Float.compare(var5, 953267991) < 0) {
                        }
                        this.i.a.q0[0] = 0;
                    } else {
                        this.i.a.q0[0] = 0;
                    }
                    continue;
                }
                this.j(var2);
            }
            this.b = ((p1.b * var3) + this.b);
            continue;
        }
        this.k(p1.a);
        return;
    }

    public final void j(h p0) {
        if ((this.h + 1) > this.f.length) {
            Object[] var1 = Arrays.copyOf(this.f, (this.f.length * 2));
            this.f = var1;
            Object[] var2 = Arrays.copyOf(var1, (var1.length * 2));
            this.g = var2;
        }
        this.f[this.h] = p0;
        this.h = (this.h + 1);
        if ((this.h + 1) > 1) {
            if (this.f[this.h].X > p0.X) {
                if (0 < this.h) {
                    this.g[0] = this.f[0];
                    continue;
                }
                Object var3 = new Object();
                Arrays.sort(this.g, 0, this.h, var3);
                if (0 < this.h) {
                    this.f[0] = this.g[0];
                    continue;
                }
            }
        }
        p0.q = true;
        p0.c(this);
        return;
    }

    public final void k(h p0) {
        if (0 < this.h) {
            if (this.f[0] == p0) {
                if (0 < (this.h + -1)) {
                    this.f[0] = this.f[(0 + 1)];
                    continue;
                }
                this.h = (this.h + -1);
                p0.q = false;
                return;
            }
            continue;
        }
        return;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder(" goal -> (");
        var1.append(this.b);
        var1.append(") : ");
        String var2 = var1.toString();
        if (0 < this.h) {
            this.i.a = this.f[0];
            StringBuilder var3 = new StringBuilder(var2);
            var3.append(this.i);
            var3.append(" ");
            String var4 = var3.toString();
            continue;
        }
        return var2;
    }
}
