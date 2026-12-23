// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.cl.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.cl;

import android.graphics.Bitmap;
import ax.bl.a;
import java.util.Collection;
import java.util.LinkedHashMap;

public class b implements a {

    private final LinkedHashMap a;
    private final int b;
    private int c;

    public b(int p0) {
        super();
        if (p0 > 0) {
            this.b = p0;
            LinkedHashMap var1 = new LinkedHashMap(0, 1061158912, true);
            this.a = var1;
            return;
        }
        g.l("maxSize <= 0");
        throw 0;
    }

    private int d(String p0, Bitmap p1) {
        int var1 = p1.getRowBytes();
        int var2 = p1.getHeight();
        return (var2 * var1);
    }

    private void e(int p0) {
        if (this.c >= 0) {
            boolean var1 = this.a.isEmpty();
            if (var1) {
                if (this.c != 0) { break; }
            } else {
                if (this.c > p0) {
                    boolean var3 = this.a.isEmpty();
                    if (var3) {
                    } else {
                        Set var4 = this.a.entrySet();
                        Iterator var5 = var4.iterator();
                        Object var6 = var5.next();
                        if (var6 == null) {
                            return;
                        }
                        Object var7 = var6.getKey();
                        Object var8 = var6.getValue();
                        Object var9 = this.a.remove(var7);
                        int var10 = this.d(var7, var8);
                        this.c = (this.c - var10);
                        continue;
                    }
                }
                return;
                StringBuilder var11 = new StringBuilder();
                Class var12 = this.getClass();
                String var13 = var12.getName();
                var11.append(var13);
                var11.append(".sizeOf() is reporting inconsistent results!");
                String var14 = var11.toString();
                IllegalStateException var15 = new IllegalStateException(var14);
                throw var15;
            }
        }
        throw var2;
    }

    public final Bitmap a(String p0) {
        if (p0 != null) {
            Object var1 = this.a.get(p0);
            return var1;
            throw var2;
        }
        g.i("key == null");
        return null;
    }

    public Collection b() {
        Set var1 = this.a.keySet();
        HashSet var2 = new HashSet(var1);
        return var2;
        throw var3;
    }

    public final boolean c(String p0, Bitmap p1) {
        if (p0 != null) {
            if (p1 != null) {
                int var1 = this.d(p0, p1);
                this.c = (this.c + var1);
                Object var2 = this.a.put(p0, p1);
                if (var2 != null) {
                    int var3 = this.d(p0, var2);
                    this.c = (this.c - var3);
                } else {
                    this.e(this.b);
                    return true;
                }
                throw var4;
            }
        }
        g.i("key == null || value == null");
        return false;
    }

    public final Bitmap remove(String p0) {
        if (p0 != null) {
            Object var1 = this.a.remove(p0);
            if (var1 != null) {
                int var2 = this.d(p0, var1);
                this.c = (this.c - var2);
            } else {
                return var1;
            }
            throw var3;
        }
        g.i("key == null");
        return null;
    }

    public final String toString() {
        Integer var1 = Integer.valueOf(this.b);
        new Object[1][0] = var1;
        String var2 = String.format("LruCache[maxSize=%d]", new Object[1]);
        return var2;
        throw var3;
    }
}
