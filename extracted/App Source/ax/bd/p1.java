// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

public final class p1 {

    public static final AtomicReference b;
    public static final AtomicReference c;
    public static final AtomicReference d;
    public final q4 a;

    static {
        AtomicReference var1 = new AtomicReference();
        p1.b = var1;
        AtomicReference var2 = new AtomicReference();
        p1.c = var2;
        AtomicReference var3 = new AtomicReference();
        p1.d = var3;
        return;
    }

    public p1(q4 p0) {
        super();
        this.a = p0;
        return;
    }

    public static final String g(String p0, String[] p1, String[] p2, AtomicReference p3) {
        k.g(p3);
        if (p1.length == p2.length) {
        } else {
        }
        k.a(false);
        if (0 < p1.length) {
            boolean var1 = Objects.equals(p0, p1[0]);
            if (var1) {
                Object var2 = p3.get();
                if (var2 == null) {
                    p3.set(new String[p2.length]);
                } else {
                    if (var2[0] == 0) {
                        StringBuilder var4 = new StringBuilder();
                        var4.append(p2[0]);
                        var4.append("(");
                        var4.append(p1[0]);
                        var4.append(")");
                        String var5 = var4.toString();
                        var2[0] = var5;
                    }
                    return var5;
                }
                throw var3;
            }
            continue;
        }
        return p0;
    }

    public final String a(String p0) {
        if (p0 == null) {
            return null;
        }
        boolean var1 = this.a.e();
        if (!var1) {
            return p0;
        }
        String var2 = p1.g(p0, m4.Z, m4.X, p1.b);
        return var2;
    }

    public final String b(String p0) {
        if (p0 == null) {
            return null;
        }
        boolean var1 = this.a.e();
        if (!var1) {
            return p0;
        }
        String var2 = p1.g(p0, n4.Y, n4.X, p1.c);
        return var2;
    }

    public final String c(String p0) {
        if (p0 == null) {
            return null;
        }
        boolean var1 = this.a.e();
        if (!var1) {
            return p0;
        }
        boolean var2 = p0.startsWith("_exp_");
        if (var2) {
            String var3 = e.b("experiment_id(", p0, ")");
            return var3;
        }
        String var4 = p1.g(p0, o4.Y, o4.X, p1.d);
        return var4;
    }

    public final String d(h0 p0) {
        boolean var1 = this.a.e();
        if (!var1) {
            String var2 = p0.toString();
            return var2;
        }
        StringBuilder var3 = new StringBuilder("origin=");
        var3.append(p0.Y);
        var3.append(",name=");
        String var4 = this.a(p0.q);
        var3.append(var4);
        var3.append(",params=");
        if (p0.X == null) {
        } else {
            boolean var5 = this.a.e();
            if (!var5) {
                String var6 = p0.X.q.toString();
            } else {
                Bundle var7 = p0.X.u();
                String var8 = this.e(var7);
            }
        }
        var3.append(var8);
        String var9 = var3.toString();
        return var9;
    }

    public final String e(Bundle p0) {
        if (p0 == null) {
            return null;
        }
        boolean var1 = this.a.e();
        if (!var1) {
            String var2 = p0.toString();
            return var2;
        }
        StringBuilder var3 = g.c("Bundle[{");
        Set var4 = p0.keySet();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6) {
            Object var7 = var5.next();
            int var8 = var3.length();
            if (var8 != 8) {
                var3.append(", ");
            }
            String var9 = this.b(var7);
            var3.append(var9);
            var3.append("=");
            Object var10 = p0.get(var7);
            if ((var10 instanceof Bundle)) {
                new Object[1][0] = var10;
                String var11 = this.f(new Object[1]);
            } else {
                if ((var10 instanceof Object[])) {
                    String var12 = this.f(var10);
                } else {
                    if ((var10 instanceof ArrayList)) {
                        Object[] var13 = var10.toArray();
                        String var14 = this.f(var13);
                    } else {
                        String var15 = String.valueOf(var10);
                    }
                }
            }
            var3.append(var15);
            continue;
        }
        var3.append("}]");
        String var16 = var3.toString();
        return var16;
    }

    public final String f(Object[] p0) {
        if (p0 == null) {
            return "[]";
        }
        StringBuilder var1 = g.c("[");
        if (0 < p0.length) {
            if ((p0[0] instanceof Bundle)) {
                String var2 = this.e(p0[0]);
            } else {
                String var3 = String.valueOf(p0[0]);
            }
            if (var3 != null) {
                int var4 = var1.length();
                if (var4 != 1) {
                    var1.append(", ");
                }
                var1.append(var3);
            }
            continue;
        }
        var1.append("]");
        String var5 = var1.toString();
        return var5;
    }
}
