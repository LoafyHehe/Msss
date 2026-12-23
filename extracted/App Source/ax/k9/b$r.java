// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import java.util.List;

class b$r {

    private List a;

    public b$r() {
        new Object();
        new Object().a = 0;
        return;
    }

    public void a(b$p p0) {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 9]
        }
        new ArrayList();
        this.a = new ArrayList();
        int var6 = this.a.size();
        if (0 >= var6) {
            // jump to target [offset 27]
        }
        Object var10 = this.a.get(0);
        if (var10.a.b <= p0.a.b) {
            // jump to target [offset 8]
        }
        this.a.add(0, p0);
        return;
        boolean var16 = p0.a.b.add(p0);
        return;
    }

    public void b(b$r p0) {
        if (p0.a != null && p0.a != 0) {
            // jump to target [offset 3]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 15]
        }
        int var7 = p0.a.size();
        new ArrayList(var7);
        this.a = new ArrayList(var7);
        Iterator var10 = p0.a.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 12]
        }
        Object var15 = var10.next();
        this.a(var15);
        return;
    }

    public List c() {
        return this.a;
    }

    public boolean d() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.a.isEmpty();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void e(b$u p0) {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        Iterator var4 = this.a.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 16]
        }
        Object var9 = var4.next();
        if (var9.c != p0) {
            // jump to target [offset -14]
        }
        var4.remove();
        return;
    }

    public int f() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 7]
        }
        int var4 = this.a.size();
        return var4;
        return 0;
    }

    public String toString() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 5]
        }
        return "";
        new StringBuilder();
        Iterator var6 = this.a.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 21]
        }
        Object var11 = var6.next();
        String var12 = var11.toString();
        StringBuilder var13 = new StringBuilder().append(var12);
        StringBuilder var14 = new StringBuilder().append(10);
        String var15 = new StringBuilder().toString();
        return var15;
    }
}
