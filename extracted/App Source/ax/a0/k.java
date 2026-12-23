// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

import ax.b0.b;
import ax.b0.c;
import java.util.Map;

public class k {

    private int a;
    private final c b;
    private final b c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    public k(int p0) {
        super();
        this.a = p0;
        if (p0 > 0) {
            c var1 = new c();
            this.b = var1;
            Object var2 = new Object();
            this.c = var2;
            return;
        }
        g.l("maxSize <= 0");
        throw 0;
    }

    private final int f(Object p0, Object p1) {
        int var1 = this.g(p0, p1);
        if (var1 >= 0) {
        } else {
        }
        if (0 != 0) {
            return var1;
        }
        StringBuilder var2 = new StringBuilder("Negative size: ");
        var2.append(p0);
        var2.append(61);
        var2.append(p1);
        String var3 = var2.toString();
        IllegalStateException var4 = new IllegalStateException(var3);
        throw var4;
    }

    public Object a(Object p0) {
        Class var1 = p0.getClass();
        return null;
    }

    public void b(boolean p0, Object p1, Object p2, Object p3) {
        Class var1 = p1.getClass();
        Class var2 = p2.getClass();
        return;
    }

    public final Object c(Object p0) {
        Class var1 = p0.getClass();
        Class var2 = this.b.getClass();
        Object var3 = this.b.a.get(p0);
        if (var3 != null) {
            this.h = (this.h + this.h);
            return var3;
        } else {
            this.i = (this.i + this.i);
            Object var5 = this.a(p0);
            if (var5 == null) {
                return null;
            }
            this.f = (this.f + this.f);
            Object var6 = this.b.a.put(p0, var5);
            if (var6 != null) {
                Object var7 = this.b.a.put(p0, var6);
            } else {
                int var9 = this.f(p0, var5);
                this.d = (this.d + var9);
                if (var6 != null) {
                    this.b(false, p0, var5, var6);
                    return var6;
                }
                this.i(this.a);
                return var5;
            }
            throw var8;
        }
        throw var4;
    }

    public final Object d(Object p0, Object p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        this.e = (this.e + this.e);
        int var3 = this.f(p0, p1);
        this.d = (this.d + var3);
        Object var4 = this.b.a.put(p0, p1);
        if (var4 != null) {
            int var5 = this.f(p0, var4);
            this.d = (this.d - var5);
        } else {
            if (var4 != null) {
                this.b(false, p0, var4, p1);
            }
            this.i(this.a);
            return var4;
        }
        throw var6;
    }

    public final Object e(Object p0) {
        Class var1 = p0.getClass();
        Class var2 = this.b.getClass();
        Object var3 = this.b.a.remove(p0);
        if (var3 != null) {
            int var4 = this.f(p0, var3);
            this.d = (this.d - var4);
        } else {
            if (var3 != null) {
                this.b(false, p0, var3, null);
            }
            return var3;
        }
        throw var5;
    }

    public int g(Object p0, Object p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        return 1;
    }

    public final Map h() {
        Set var1 = this.b.a.entrySet();
        Class var2 = var1.getClass();
        int var3 = var1.size();
        LinkedHashMap var4 = new LinkedHashMap(var3);
        Set var5 = this.b.a.entrySet();
        Class var6 = var5.getClass();
        Iterator var7 = var5.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            Object var10 = var9.getKey();
            Object var11 = var9.getValue();
            Object var12 = var4.put(var10, var11);
            continue;
        } else {
            return var4;
        }
        throw var13;
    }

    public void i(int p0) {
        if (this.d >= 0) {
            boolean var1 = this.b.a.isEmpty();
            if (var1) {
                if (this.d != 0) { break; }
            } else {
                if (this.d > p0) {
                    boolean var3 = this.b.a.isEmpty();
                    if (var3) {
                    } else {
                        Set var4 = this.b.a.entrySet();
                        Class var5 = var4.getClass();
                        if ((var4 instanceof List)) {
                            boolean var6 = var4.isEmpty();
                            if (var6) {
                            } else {
                                Object var7 = var4.get(0);
                                Iterator var8 = var4.iterator();
                                boolean var9 = var8.hasNext();
                                if (var9) { break; }
                                continue;
                                Object var10 = var8.next();
                            }
                        }
                        if (var10 == null) {
                            return;
                        }
                        Object var11 = var10.getKey();
                        Object var12 = var10.getValue();
                        Class var13 = this.b.getClass();
                        Class var14 = var11.getClass();
                        Object var15 = this.b.a.remove(var11);
                        int var16 = this.f(var11, var12);
                        this.d = (this.d - var16);
                        this.g = (this.g + 1);
                        this.b(true, var11, var12, null);
                        continue;
                    }
                }
                return;
                IllegalStateException var17 = new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
                throw var17;
            }
        }
        throw var2;
    }

    public String toString() {
        if ((this.i + this.h) != 0) {
        } else {
            StringBuilder var2 = new StringBuilder("LruCache[maxSize=");
            var2.append(this.a);
            var2.append(",hits=");
            var2.append(this.h);
            var2.append(",misses=");
            var2.append(this.i);
            var2.append(",hitRate=");
            var2.append(0);
            var2.append("%]");
            String var3 = var2.toString();
            return var3;
        }
        throw var1;
    }
}
