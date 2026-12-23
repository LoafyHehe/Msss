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
        LinkedHashSet var2 = new LinkedHashSet();
        this.q = var2;
        LinkedHashSet var4 = new LinkedHashSet();
        this.X = var4;
        return;
    }

    private boolean h(d0 p0) {
        boolean var1 = this.q.equals(p0.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        boolean var5 = this.X.equals(p0.X);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 13]
        }
        boolean var5 = this.X.contains(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void e() {
        this.X.clear();
        return;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            // jump to target [offset 17]
        }
        if ((p0 instanceof d0) == null || (p0 instanceof d0) == 0) {
            // jump to target [offset 11]
        }
        boolean var7 = this.h(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void g(d0 p0) {
        this.q.clear();
        boolean var2 = this.q.addAll(p0.q);
        this.X.clear();
        boolean var4 = this.X.addAll(p0.X);
        return;
    }

    public int hashCode() {
        int var1 = this.q.hashCode();
        int var2 = this.X.hashCode();
        return var1;
    }

    public void i() {
        boolean var1 = this.q.addAll(this.X);
        this.X.clear();
        return;
    }

    public boolean isEmpty() {
        boolean var1 = this.q.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        boolean var5 = this.X.isEmpty();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public Iterator iterator() {
        Iterator var1 = this.q.iterator();
        return var1;
    }

    public Map j(Set p0) {
        LinkedHashMap var1 = new LinkedHashMap();
        Iterator var2 = this.X.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 26]
        }
        Object var7 = var2.next();
        boolean var8 = p0.contains(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset -14]
        }
        boolean var12 = this.q.contains(var7);
        if (var12 != null && var12 != 0) {
            // jump to target [offset -22]
        }
        Object var16 = var1.put(var7, Boolean.FALSE);
        Iterator var17 = this.q.iterator();
        boolean var18 = var17.hasNext();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 18]
        }
        Object var22 = var17.next();
        boolean var23 = p0.contains(var22);
        if (var23 != null && var23 != 0) {
            // jump to target [offset -14]
        }
        Object var27 = var1.put(var22, Boolean.FALSE);
        Iterator var28 = p0.iterator();
        boolean var29 = var28.hasNext();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 28]
        }
        Object var33 = var28.next();
        boolean var34 = this.q.contains(var33);
        if (var34 != null && var34 != 0) {
            // jump to target [offset -16]
        }
        boolean var38 = this.X.contains(var33);
        if (var38 != null && var38 != 0) {
            // jump to target [offset -24]
        }
        Object var42 = var1.put(var33, Boolean.TRUE);
        Set var43 = var1.entrySet();
        Iterator var44 = var43.iterator();
        boolean var45 = var44.hasNext();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 34]
        }
        Object var49 = var44.next();
        Object var50 = var49.getKey();
        Object var51 = var49.getValue();
        boolean var52 = var51.booleanValue();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 6]
        }
        boolean var56 = this.X.add(var50);
        boolean var57 = this.X.remove(var50);
        return var1;
    }

    public boolean remove(Object p0) {
        boolean var1 = this.q.remove(p0);
        return var1;
    }

    public int size() {
        int var1 = this.q.size();
        int var2 = this.X.size();
        return var2;
    }

    public String toString() {
        int var1 = this.size();
        if (var1 > 0) {
            // jump to target [offset 5]
        }
        return "size=0, items=[]";
        int var6 = this.size();
        StringBuilder var7 = new StringBuilder(var6);
        StringBuilder var8 = var7.append("Selection{");
        StringBuilder var9 = new StringBuilder("primary{size=");
        int var10 = this.q.size();
        StringBuilder var11 = var9.append(var10);
        String var12 = var9.toString();
        StringBuilder var13 = var7.append(var12);
        StringBuilder var14 = new StringBuilder(", entries=");
        StringBuilder var15 = var14.append(this.q);
        String var16 = var14.toString();
        StringBuilder var17 = var7.append(var16);
        StringBuilder var18 = new StringBuilder("}, provisional{size=");
        int var19 = this.X.size();
        StringBuilder var20 = var18.append(var19);
        String var21 = var18.toString();
        StringBuilder var22 = var7.append(var21);
        StringBuilder var23 = new StringBuilder(", entries=");
        StringBuilder var24 = var23.append(this.X);
        String var25 = var23.toString();
        StringBuilder var26 = var7.append(var25);
        StringBuilder var27 = var7.append("}}");
        String var28 = var7.toString();
        return var28;
    }
}
