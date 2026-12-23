// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

import java.util.LinkedHashMap;

public class e {

    private final LinkedHashMap a;
    private final int b;
    private int c;
    private int d;

    public e(int p0) {
        new Object();
        new LinkedHashMap(100, 1061158912, 1);
        new Object().a = new LinkedHashMap(100, 1061158912, 1);
        new Object().d = 0;
        new Object().b = p0;
        new Object().c = p0;
        return;
    }

    private void f() {
        this.m(this.c);
        return;
    }

    public void b() {
        this.m(0);
        return;
    }

    public Object g(Object p0) {
        Object var1 = this.a.get(p0);
        return var1;
        throw var1;
    }

    public int h() {
        return this.d;
        throw this.d;
    }

    public int i(Object p0) {
        return 1;
    }

    public void j(Object p0, Object p1) {
        return;
    }

    public Object k(Object p0, Object p1) {
        int var1 = this.i(p1);
        if (var1 < this.c) {
            // jump to target [offset 10]
        }
        this.j(p0, p1);
        return 0;
        Object var7 = this.a.put(0, p1);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 11]
        }
        int var11 = this.i(p1);
        this.d = this.d;
        if (var7 == null || var7 == 0) {
            // jump to target [offset 11]
        }
        int var16 = this.i(var7);
        this.d = this.d;
        this.f();
        return var7;
        throw var7;
    }

    public Object l(Object p0) {
        Object var1 = this.a.remove(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        int var5 = this.i(var1);
        this.d = this.d;
        return var1;
        throw var1;
    }

    public void m(int p0) {
        if (this.d <= p0) {
            // jump to target [offset 46]
        }
        Set var4 = this.a.entrySet();
        Iterator var5 = var4.iterator();
        Object var6 = var5.next();
        Object var7 = var6.getValue();
        int var8 = this.i(var7);
        this.d = this.d;
        Object var10 = var6.getKey();
        Object var11 = this.a.remove(var10);
        this.j(var10, var7);
        return;
        throw p0;
    }
}
