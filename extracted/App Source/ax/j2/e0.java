// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import java.util.PriorityQueue;

public final class e0 {

    private final Object a;
    private final PriorityQueue b;
    private int c;

    public e0() {
        new Object();
        new Object();
        new Object().a = new Object();
        Comparator var4 = Collections.reverseOrder();
        new PriorityQueue(10, var4);
        new Object().b = new PriorityQueue(10, var4);
        new Object().c = -2147483648;
        return;
    }

    public void a(int p0) {
        Integer var1 = Integer.valueOf(p0);
        boolean var2 = this.b.add(var1);
        int var3 = Math.max(this.c, p0);
        this.c = var3;
        return;
        throw var3;
    }

    public void b(int p0) {
        Integer var1 = Integer.valueOf(p0);
        boolean var2 = this.b.remove(var1);
        boolean var3 = this.b.isEmpty();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 5]
        }
        Object var7 = this.b.peek();
        Object var8 = l0.i(var7);
        int var9 = var8.intValue();
        this.c = var9;
        this.a.notifyAll();
        return;
        throw this.a;
    }
}
