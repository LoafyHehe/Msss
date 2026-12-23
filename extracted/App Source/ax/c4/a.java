// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c4.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c4;

import ax.k3.o;
import java.util.ArrayDeque;

final class a implements c {

    private final byte[] a;
    private final ArrayDeque b;
    private final g c;
    private b d;
    private int e;
    private int f;
    private long g;

    public a() {
        super();
        this.a = new byte[8];
        ArrayDeque var1 = new ArrayDeque();
        this.b = var1;
        g var2 = new g();
        this.c = var2;
        return;
    }

    private long c(o p0) {
        p0.j();
        p0.n(this.a, 0, 4);
        int var1 = g.c(this.a[0]);
        if (var1 != -1) {
            if (var1 <= 4) {
                long var2 = g.a(this.a, var1, false);
                boolean var3 = this.d.c(((int) var2));
                if (var3) {
                    p0.k(var1);
                    return ((long) ((int) var2));
                }
            }
        }
        p0.k(1);
        continue;
    }

    private double d(o p0, int p1) {
        long var1 = this.e(p0, p1);
        if (p1 == 4) {
            float var2 = Float.intBitsToFloat(((int) var1));
            return ((double) var2);
        }
        double var3 = Double.longBitsToDouble(var1);
        return var3;
    }

    private long e(o p0, int p1) {
        p0.readFully(this.a, 0, p1);
        if (0 < p1) {
            continue;
        }
        return 0L;
    }

    private static String f(o p0, int p1) {
        if (p1 == 0) {
            return "";
        }
        p0.readFully(new byte[p1], 0, p1);
        if (p1 > 0) {
            if (new byte[p1][(p1 + -1)] == 0) {
                continue;
            }
        }
        String var1 = new String(new byte[p1], 0, p1);
        return var1;
    }

    public boolean a(o p0) {
        Object var1 = a.i(this.d);
        Object var2 = this.b.peek();
        if (var2 != null) {
            long var3 = p0.getPosition();
            long var4 = a$b.a(var2);
            if (Long.compare(var3, var4) >= 0) {
                Object var5 = this.b.pop();
                int var6 = a$b.b(var5);
                this.d.a(var6);
                return true;
            }
        }
        if (this.e == 0) {
            long var7 = this.c.d(p0, true, false, 4);
            if (Long.compare(var7, -2L) == 0) {
                long var8 = this.c(p0);
            }
            if (Long.compare(var8, -1L) == 0) {
                return false;
            }
            this.f = ((int) var8);
            this.e = 1;
        }
        if (1 == 1) {
            long var9 = this.c.d(p0, false, true, 8);
            this.g = var9;
            this.e = 2;
        }
        int var10 = this.d.b(this.f);
        if (var10 != 0) {
            if (var10 != 1) {
                if (var10 != 2) {
                    if (var10 != 3) {
                        if (var10 != 4) {
                            if (var10 == 5) {
                                if (Long.compare(this.g, 4L) == 0) { break; }
                                if (Long.compare(this.g, 8L) != 0) { break; }
                                StringBuilder var11 = new StringBuilder("Invalid float size: ");
                                var11.append(this.g);
                                String var12 = var11.toString();
                                a0 var13 = a0.a(var12, null);
                                throw var13;
                                double var14 = this.d(p0, ((int) this.g));
                                this.d.f(this.f, var14);
                                this.e = 0;
                                return true;
                            }
                            StringBuilder var15 = new StringBuilder("Invalid element type ");
                            var15.append(var10);
                            String var16 = var15.toString();
                            a0 var17 = a0.a(var16, null);
                            throw var17;
                        }
                        this.d.e(this.f, ((int) this.g), p0);
                        this.e = 0;
                        return true;
                    }
                    if (Long.compare(this.g, 2147483647L) <= 0) {
                        String var18 = a.f(p0, ((int) this.g));
                        this.d.d(this.f, var18);
                        this.e = 0;
                        return true;
                    }
                    StringBuilder var19 = new StringBuilder("String element size: ");
                    var19.append(this.g);
                    String var20 = var19.toString();
                    a0 var21 = a0.a(var20, null);
                    throw var21;
                }
                if (Long.compare(this.g, 8L) <= 0) {
                    long var22 = this.e(p0, ((int) this.g));
                    this.d.h(this.f, var22);
                    this.e = 0;
                    return true;
                }
                StringBuilder var23 = new StringBuilder("Invalid integer size: ");
                var23.append(this.g);
                String var24 = var23.toString();
                a0 var25 = a0.a(var24, null);
                throw var25;
            }
            long var26 = p0.getPosition();
            a$b var27 = new a$b(this.f, (this.g + var26), null);
            this.b.push(var27);
            this.d.g(this.f, var26, this.g);
            this.e = 0;
            return true;
        }
        p0.k(((int) this.g));
        this.e = 0;
        continue;
    }

    public void b(b p0) {
        this.d = p0;
        return;
    }

    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.e();
        return;
    }
}
