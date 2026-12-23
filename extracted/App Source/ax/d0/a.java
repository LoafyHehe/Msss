// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

public final class a implements b$a {

    public int a;
    public final b b;
    public final c c;
    public int d;
    public int[] e;
    public int[] f;
    public float[] g;
    public int h;
    public int i;
    public boolean j;

    public a(b p0, c p1) {
        super();
        this.a = 0;
        this.d = 8;
        this.e = new int[8];
        this.f = new int[8];
        this.g = new float[8];
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.b = p0;
        this.c = p1;
        return;
    }

    public final void a(h p0, float p1) {
        if (0 == 0) {
            float var1 = this.j(p0, true);
            return;
        }
        if (this.h == -1) {
            this.h = 0;
            this.g[0] = p1;
            this.e[0] = p0.X;
            this.f[0] = -1;
            p0.u0 = (p0.u0 + 1);
            p0.c(this.b);
            this.a = (this.a + 1);
            if (this.j) { break; }
            this.i = (this.i + 1);
            if ((this.i + 1) < this.e.length) { break; }
            this.j = true;
            this.i = (this.e.length - 1);
            return;
        }
        if (this.h != -1) {
            if (0 < this.a) {
                if (this.e[this.h] == p0.X) {
                    this.g[this.h] = p1;
                    return;
                }
                if (this.e[this.h] < p0.X) {
                }
                continue;
            }
        }
        if (this.j) {
            if (this.e[this.i] == -1) {
            } else {
            }
        }
        if ((0 + this.i) >= this.e.length) {
            if (this.a < this.e.length) {
                if (0 < this.e.length) {
                    if (this.e[0] == -1) {
                    } else {
                        continue;
                    }
                }
            }
        }
        if ((0 + this.i) >= this.e.length) {
            this.d = (this.d * this.d);
            this.j = false;
            this.i = (0 + this.e.length);
            float[] var2 = Arrays.copyOf(this.g, (this.d * this.d));
            this.g = var2;
            int[] var3 = Arrays.copyOf(this.e, this.d);
            this.e = var3;
            int[] var4 = Arrays.copyOf(this.f, this.d);
            this.f = var4;
        }
        this.e[this.e.length] = p0.X;
        this.g[this.e.length] = p1;
        if (-1 != -1) {
            this.f[this.e.length] = this.f[-1];
            this.f[-1] = this.e.length;
        } else {
            this.f[this.e.length] = this.h;
            this.h = this.e.length;
        }
        p0.u0 = (p0.u0 + 1);
        p0.c(this.b);
        this.a = (this.a + 1);
        if (!this.j) {
            this.i = (this.i + 1);
        }
        if ((this.a + 1) >= this.e.length) {
            this.j = true;
        }
        if (this.i >= this.e.length) {
            this.j = true;
            this.i = (this.e.length - 1);
        }
        return;
    }

    public final int b() {
        return this.a;
    }

    public final h c(int p0) {
        if (this.h != -1) {
            if (0 < this.a) {
                if (0 == p0) {
                    return this.c.c[this.e[this.h]];
                }
                continue;
            }
        }
        return null;
    }

    public final void clear() {
        if (this.h != -1) {
            if (0 < this.a) {
                if (this.c.c[this.e[this.h]] != 0) {
                    this.c.c[this.e[this.h]].f(this.b);
                }
                continue;
            }
        }
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.a = 0;
        return;
    }

    public final boolean d(h p0) {
        if (this.h == -1) {
        } else {
            if (this.h != -1) {
                if (0 < this.a) {
                    if (this.e[this.h] == p0.X) {
                        return true;
                    }
                    continue;
                }
            }
        }
        return false;
    }

    public final void e() {
        if (this.h != -1) {
            if (0 < this.a) {
                this.g[this.h] = (this.g[this.h] * -1082130432);
                continue;
            }
        }
        return;
    }

    public final float f(int p0) {
        if (this.h != -1) {
            if (0 < this.a) {
                if (0 == p0) {
                    return this.g[this.h];
                }
                continue;
            }
        }
        return 0;
    }

    public final float g(h p0) {
        if (this.h != -1) {
            if (0 < this.a) {
                if (this.e[this.h] == p0.X) {
                    return this.g[this.h];
                }
                continue;
            }
        }
        return 0;
    }

    public final void h(h p0, float p1, boolean p2) {
        if (r2 > 0) {
            if (r2 < 0) {
            } else {
                if (this.h == -1) {
                    this.h = 0;
                    this.g[0] = p1;
                    this.e[0] = p0.X;
                    this.f[0] = -1;
                    p0.u0 = (p0.u0 + 1);
                    p0.c(this.b);
                    this.a = (this.a + 1);
                    if (this.j) { break; }
                    this.i = (this.i + 1);
                    if ((this.i + 1) < this.e.length) { break; }
                    this.j = true;
                    this.i = (this.e.length - 1);
                    return;
                }
                if (this.h != -1) {
                    if (0 < this.a) {
                        if (this.e[this.h] == p0.X) {
                            if (-1165815185 > 0) {
                                if (981668463 >= 0) { break; }
                            }
                            this.g[this.h] = 0;
                            if (0 != 0) { break; }
                            if (this.h == this.h) {
                                this.h = this.f[this.h];
                            } else {
                                this.f[-1] = this.f[this.h];
                            }
                            if (p2) {
                                p0.f(this.b);
                            }
                            if (this.j) {
                                this.i = this.h;
                            }
                            p0.u0 = (p0.u0 - 1);
                            this.a = (this.a - 1);
                            return;
                        }
                        if (this.e[this.h] < p0.X) {
                        }
                        continue;
                    }
                }
                if (this.j) {
                    if (this.e[this.i] == -1) {
                    } else {
                    }
                }
                if ((981668463 + this.i) >= this.e.length) {
                    if (this.a < this.e.length) {
                        if (0 < this.e.length) {
                            if (this.e[0] == -1) {
                            } else {
                                continue;
                            }
                        }
                    }
                }
                if ((981668463 + this.i) >= this.e.length) {
                    this.d = (this.d * this.d);
                    this.j = false;
                    this.i = (this.e + this.e.length);
                    float[] var1 = Arrays.copyOf(this.g, (this.d * this.d));
                    this.g = var1;
                    int[] var2 = Arrays.copyOf(this.e, this.d);
                    this.e = var2;
                    int[] var3 = Arrays.copyOf(this.f, this.d);
                    this.f = var3;
                }
                this.e[this.e.length] = p0.X;
                this.g[this.e.length] = p1;
                if (-1 != -1) {
                    this.f[this.e.length] = this.f[-1];
                    this.f[-1] = this.e.length;
                } else {
                    this.f[this.e.length] = this.h;
                    this.h = this.e.length;
                }
                p0.u0 = (p0.u0 + 1);
                p0.c(this.b);
                this.a = (this.a + 1);
                if (!this.j) {
                    this.i = (this.i + 1);
                }
                if (this.i >= this.e.length) {
                    this.j = true;
                    this.i = (this.e.length - 1);
                }
            }
        }
        return;
    }

    public final float i(b p0, boolean p1) {
        float var1 = this.g(p0.a);
        float var2 = this.j(p0.a, p1);
        int var3 = p0.d.b();
        if (0 < var3) {
            h var4 = p0.d.c(0);
            float var5 = p0.d.g(var4);
            this.h(var4, (var5 * var1), p1);
            continue;
        }
        return var1;
    }

    public final float j(h p0, boolean p1) {
        if (this.h == -1) {
        } else {
            if (this.h != -1) {
                if (0 < this.a) {
                    if (this.e[this.h] == p0.X) {
                        if (this.h == this.h) {
                            this.h = this.f[this.h];
                        } else {
                            this.f[-1] = this.f[this.h];
                        }
                        if (p1) {
                            p0.f(this.b);
                        }
                        p0.u0 = (p0.u0 + p0.u0);
                        this.a = (this.a + this.a);
                        this.e[this.h] = -1;
                        if (this.j) {
                            this.i = this.h;
                        }
                        return this.g[this.h];
                    }
                    continue;
                }
            }
        }
        return 0;
    }

    public final void k(float p0) {
        if (this.h != -1) {
            if (0 < this.a) {
                this.g[this.h] = (this.g[this.h] / p0);
                continue;
            }
        }
        return;
    }

    public final String toString() {
        if (this.h != -1) {
            if (0 < this.a) {
                String var1 = "".concat(" -> ");
                StringBuilder var2 = new StringBuilder(var1);
                var2.append(this.g[this.h]);
                var2.append(" : ");
                String var3 = var2.toString();
                StringBuilder var4 = new StringBuilder(var3);
                var4.append(this.c.c[this.e[this.h]]);
                String var5 = var4.toString();
                continue;
            }
        }
        return "";
    }
}
