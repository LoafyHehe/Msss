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
        if (p0 <= 0) {
            // jump to target [offset 16]
        }
        this.b = p0;
        LinkedHashMap var6 = new LinkedHashMap(0, 1061158912, 1);
        this.a = var6;
        return;
        g.l("maxSize <= 0");
        throw 0;
    }

    private int d(String p0, Bitmap p1) {
        int var1 = p1.getRowBytes();
        int var2 = p1.getHeight();
        return var2;
    }

    private void e(int p0) {
        if (this.c < 0) {
            // jump to target [offset 80]
        }
        boolean var4 = this.a.isEmpty();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 9]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 68]
        }
        if (this.c <= p0) {
            // jump to target [offset 59]
        }
        boolean var14 = this.a.isEmpty();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        Set var18 = this.a.entrySet();
        Iterator var19 = var18.iterator();
        Object var20 = var19.next();
        if (var20 != null && var20 != 0) {
            // jump to target [offset 4]
        }
        return;
        Object var25 = var20.getKey();
        Object var26 = var20.getValue();
        Object var27 = this.a.remove(var25);
        int var28 = this.d(var25, var26);
        this.c = this.c;
        return;
        StringBuilder var31 = new StringBuilder();
        Class var32 = this.getClass();
        String var33 = var32.getName();
        StringBuilder var34 = var31.append(var33);
        StringBuilder var35 = var31.append(".sizeOf() is reporting inconsistent results!");
        String var36 = var31.toString();
        IllegalStateException var37 = new IllegalStateException(var36);
        throw var37;
        throw var37;
    }

    public final Bitmap a(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 16]
        }
        Object var4 = this.a.get(p0);
        return var4;
        throw var4;
        g.i("key == null");
        return 0;
    }

    public Collection b() {
        Set var1 = this.a.keySet();
        HashSet var2 = new HashSet(var1);
        return var2;
        throw var2;
    }

    public final boolean c(String p0, Bitmap p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 46]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 44]
        }
        int var7 = this.d(p0, p1);
        this.c = this.c;
        Object var9 = this.a.put(p0, p1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 14]
        }
        int var13 = this.d(p0, var9);
        this.c = this.c;
        this.e(this.b);
        return 1;
        throw 1;
        g.i("key == null || value == null");
        return 0;
    }

    public final Bitmap remove(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 29]
        }
        Object var4 = this.a.remove(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 14]
        }
        int var8 = this.d(p0, var4);
        this.c = this.c;
        return var4;
        throw var8;
        g.i("key == null");
        return 0;
    }

    public final String toString() {
        Integer var1 = Integer.valueOf(this.b);
        new Object[1][0] = var1;
        String var3 = String.format("LruCache[maxSize=%d]", new Object[1]);
        return var3;
        throw var3;
    }
}
