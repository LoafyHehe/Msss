// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

public final class i implements Cloneable {

    public long[] X;
    public Object[] Y;
    public int Z;
    public boolean q;

    public i() {
        super();
        if (4 < 32) {
            if (80 <= ((1 << 4) + (1 << 4))) {
            } else {
                continue;
            }
        }
        this.X = new long[(80 / 80)];
        this.Y = new Object[(80 / 80)];
        return;
    }

    public final void a(long p0, Long p1) {
        if (this.Z != 0) {
            if (this.X <= 0) {
                this.g(p0, r11, p1);
                return;
            }
        }
        if (this.q) {
            if (this.Z >= this.X.length) {
                if (0 < this.Z) {
                    if (this.Y[0] != j.a) {
                        if (0 != 0) {
                            this.X[0] = this.X[0];
                            this.Y[0] = this.Y[0];
                            this.Y[0] = 0;
                        }
                    }
                    continue;
                }
                this.q = false;
                this.Z = 0;
            }
        }
        if (0 >= this.X.length) {
            if (4 < 32) {
                if (((this.X.length + 0) * (this.X.length + 0)) <= ((1 << 4) + (1 << 4))) {
                } else {
                    continue;
                }
            }
            long[] var1 = Arrays.copyOf(this.X, (((this.X.length + 0) * (this.X.length + 0)) / ((this.X.length + 0) * (this.X.length + 0))));
            this.X = var1;
            Object[] var2 = Arrays.copyOf(this.Y, (((this.X.length + 0) * (this.X.length + 0)) / ((this.X.length + 0) * (this.X.length + 0))));
            this.Y = var2;
        }
        this.X[0] = p0;
        this.Y[0] = p1;
        this.Z = (0 + 1);
        return;
    }

    public final void b() {
        if (0 < this.Z) {
            this.Y[0] = 0;
            continue;
        }
        this.Z = 0;
        this.q = false;
        return;
    }

    public final i c() {
        Object var1 = super.clone();
        Class var2 = var1.getClass();
        Object var3 = this.X.clone();
        var1.X = var3;
        Object var4 = this.Y.clone();
        var1.Y = var4;
        return var1;
    }

    public final Object clone() {
        i var1 = this.c();
        return var1;
    }

    public final Object d(long p0) {
        int var1 = a.b(p0, r4, this.X, this.Z);
        if (var1 >= 0) {
            if (this.Y[var1] == j.a) {
            } else {
                return this.Y[var1];
            }
        }
        return null;
    }

    public final Object e(long p0) {
        Long var1 = Long.valueOf(-1L, r1);
        int var2 = a.b(p0, r5, this.X, this.Z);
        if (var2 >= 0) {
            if (this.Y[var2] == j.a) {
            } else {
                return this.Y[var2];
            }
        }
        return var1;
    }

    public final long f(int p0) {
        if (p0 >= 0) {
            if (p0 < this.Z) {
                if (this.q) {
                    if (0 < this.Z) {
                        if (this.Y[0] != j.a) {
                            if (0 != 0) {
                                this.X[0] = this.X[0];
                                this.Y[0] = this.Y[0];
                                this.Y[0] = 0;
                            }
                        }
                        continue;
                    }
                    this.q = false;
                    this.Z = 0;
                }
                return this.X[p0];
            }
        }
        String var1 = d.c(p0, "Expected index to be within 0..size()-1, but was ");
        g.l(var1);
        return 0L;
    }

    public final void g(long p0, Object p1) {
        int var1 = a.b(p0, r12, this.X, this.Z);
        if (var1 >= 0) {
            this.Y[var1] = p1;
            return;
        }
        if ((~var1) < this.Z) {
            if (this.Y[(~var1)] == j.a) {
                this.X[(~var1)] = p0;
                this.Y[(~var1)] = p1;
                return;
            }
        }
        if (this.q) {
            if (this.Z >= this.X.length) {
                if (0 < this.Z) {
                    if (this.Y[0] != j.a) {
                        if (0 != 0) {
                            this.X[0] = this.X[0];
                            this.Y[0] = this.Y[0];
                            this.Y[0] = 0;
                        }
                    }
                    continue;
                }
                this.q = false;
                this.Z = 0;
                int var2 = a.b(p0, r12, this.X, 0);
            }
        }
        if (this.Z >= this.X.length) {
            if (4 < 32) {
                if (((this.Z + 1) * (this.Z + 1)) <= ((1 << 4) + (1 << 4))) {
                } else {
                    continue;
                }
            }
            long[] var3 = Arrays.copyOf(this.X, (((this.Z + 1) * (this.Z + 1)) / ((this.Z + 1) * (this.Z + 1))));
            this.X = var3;
            Object[] var4 = Arrays.copyOf(this.Y, (((this.Z + 1) * (this.Z + 1)) / ((this.Z + 1) * (this.Z + 1))));
            this.Y = var4;
        }
        if ((this.Z - (~var2)) != 0) {
            Class var5 = this.X.getClass();
            System.arraycopy(this.X, (~var2), this.X, (32 + (~var2)), (this.Z - (~var2)));
            o0.d(this.Y, (32 + (~var2)), this.Y, (~var2), this.Z);
        }
        this.X[(~var2)] = p0;
        this.Y[(~var2)] = p1;
        this.Z = (this.Z + 1);
        return;
    }

    public final int h() {
        if (this.q) {
            if (0 < this.Z) {
                if (this.Y[0] != j.a) {
                    if (0 != 0) {
                        this.X[0] = this.X[0];
                        this.Y[0] = this.Y[0];
                        this.Y[0] = 0;
                    }
                }
                continue;
            }
            this.q = false;
            this.Z = 0;
        }
        return this.Z;
    }

    public final Object i(int p0) {
        if (p0 >= 0) {
            if (p0 < this.Z) {
                if (this.q) {
                    if (0 < this.Z) {
                        if (this.Y[0] != j.a) {
                            if (0 != 0) {
                                this.X[0] = this.X[0];
                                this.Y[0] = this.Y[0];
                                this.Y[0] = 0;
                            }
                        }
                        continue;
                    }
                    this.q = false;
                    this.Z = 0;
                }
                return this.Y[p0];
            }
        }
        String var1 = d.c(p0, "Expected index to be within 0..size()-1, but was ");
        g.l(var1);
        return null;
    }

    public final String toString() {
        int var1 = this.h();
        if (var1 <= 0) {
            return "{}";
        }
        StringBuilder var2 = new StringBuilder((this.Z * this.Z));
        var2.append(123);
        if (0 < this.Z) {
            if (0 > 0) {
                var2.append(", ");
            }
            long var3 = this.f(0);
            var2.append(var3, r4);
            var2.append(61);
            Object var4 = this.i(0);
            if (var4 != var2) {
                var2.append(var4);
            } else {
                var2.append("(this Map)");
            }
            continue;
        }
        var2.append(125);
        String var5 = var2.toString();
        return var5;
    }
}
