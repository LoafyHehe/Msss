// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.d0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class d0 implements Iterable {

    final Set X;
    final Set q;

    public d0() {
        super();
        LinkedHashSet var1 = new LinkedHashSet();
        this.q = var1;
        LinkedHashSet var2 = new LinkedHashSet();
        this.X = var2;
        return;
    }

    private boolean h(d0 p0) {
        boolean var1 = this.q.equals(p0.q);
        if (var1) {
            boolean var2 = this.X.equals(p0.X);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public boolean add(Object p0) {
        boolean var1 = this.q.add(p0);
        return var1;
    }

    public void clear() {
        this.q.clear();
        return;
    }

    public boolean contains(Object p0) {
        boolean var1 = this.q.contains(p0);
        if (!var1) {
            boolean var2 = this.X.contains(p0);
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public void e() {
        this.X.clear();
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            if ((p0 instanceof d0)) {
                boolean var1 = this.h(p0);
                if (var1) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public void g(d0 p0) {
        this.q.clear();
        boolean var1 = this.q.addAll(p0.q);
        this.X.clear();
        boolean var2 = this.X.addAll(p0.X);
        return;
    }

    public int hashCode() {
        int var1 = this.q.hashCode();
        int var2 = this.X.hashCode();
        return (var1 ^ var2);
    }

    public void i() {
        boolean var1 = this.q.addAll(this.X);
        this.X.clear();
        return;
    }

    public boolean isEmpty() {
        boolean var1 = this.q.isEmpty();
        if (var1) {
            boolean var2 = this.X.isEmpty();
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public Iterator iterator() {
        Iterator var1 = this.q.iterator();
        return var1;
    }

    public Map j(Set p0) {
        LinkedHashMap var1 = new LinkedHashMap();
        Iterator var2 = this.X.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = p0.contains(var4);
            if (var5) { continue; }
            boolean var6 = this.q.contains(var4);
            if (var6) { continue; }
            Object var7 = var1.put(var4, Boolean.FALSE);
            continue;
        }
        Iterator var8 = this.q.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            boolean var11 = p0.contains(var10);
            if (var11) { continue; }
            Object var12 = var1.put(var10, Boolean.FALSE);
            continue;
        }
        Iterator var13 = p0.iterator();
        boolean var14 = var13.hasNext();
        if (var14) {
            Object var15 = var13.next();
            boolean var16 = this.q.contains(var15);
            if (var16) { continue; }
            boolean var17 = this.X.contains(var15);
            if (var17) { continue; }
            Object var18 = var1.put(var15, Boolean.TRUE);
            continue;
        }
        Set var19 = var1.entrySet();
        Iterator var20 = var19.iterator();
        boolean var21 = var20.hasNext();
        if (var21) {
            Object var22 = var20.next();
            Object var23 = var22.getKey();
            Object var24 = var22.getValue();
            boolean var25 = var24.booleanValue();
            if (var25) {
                boolean var26 = this.X.add(var23);
                continue;
            }
            boolean var27 = this.X.remove(var23);
            continue;
        }
        return var1;
    }

    public boolean remove(Object p0) {
        boolean var1 = this.q.remove(p0);
        return var1;
    }

    public int size() {
        int var1 = this.q.size();
        int var2 = this.X.size();
        return (var2 + var1);
    }

    public String toString() {
        int var1 = this.size();
        if (var1 <= 0) {
            return "size=0, items=[]";
        }
        int var2 = this.size();
        StringBuilder var3 = new StringBuilder((var2 * var2));
        var3.append("Selection{");
        StringBuilder var4 = new StringBuilder("primary{size=");
        int var5 = this.q.size();
        var4.append(var5);
        String var6 = var4.toString();
        var3.append(var6);
        StringBuilder var7 = new StringBuilder(", entries=");
        var7.append(this.q);
        String var8 = var7.toString();
        var3.append(var8);
        StringBuilder var9 = new StringBuilder("}, provisional{size=");
        int var10 = this.X.size();
        var9.append(var10);
        String var11 = var9.toString();
        var3.append(var11);
        StringBuilder var12 = new StringBuilder(", entries=");
        var12.append(this.X);
        String var13 = var12.toString();
        var3.append(var13);
        var3.append("}}");
        String var14 = var3.toString();
        return var14;
    }
}
