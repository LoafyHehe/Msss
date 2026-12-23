// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c8.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c8;

import com.box.androidsdk.content.models.BoxJsonObject;
import java.util.Collection;
import java.util.Iterator;

public class a implements Collection {

    protected final Collection q;

    public a() {
        new Object();
        new ArrayList();
        new Object().q = new ArrayList();
        return;
    }

    public boolean add(Object p0) {
        boolean var1 = this.e(p0);
        return var1;
    }

    public boolean addAll(Collection p0) {
        boolean var1 = this.q.addAll(p0);
        return var1;
    }

    public void clear() {
        this.q.clear();
        return;
    }

    public boolean contains(Object p0) {
        boolean var1 = this.q.contains(p0);
        return var1;
    }

    public boolean containsAll(Collection p0) {
        boolean var1 = this.q.containsAll(p0);
        return var1;
    }

    public boolean e(BoxJsonObject p0) {
        boolean var1 = this.q.add(p0);
        return var1;
    }

    public boolean equals(Object p0) {
        boolean var1 = this.q.equals(p0);
        return var1;
    }

    public BoxJsonObject g(int p0) {
        if ((this.q instanceof List) == null || (this.q instanceof List) == 0) {
            // jump to target [offset 11]
        }
        Object var4 = this.q.get(p0);
        return var4;
        if (var4 < 0) {
            // jump to target [offset 29]
        }
        Iterator var9 = this.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 15]
        }
        if (var4 != null && var4 != 0) {
            // jump to target [offset 9]
        }
        Object var17 = var9.next();
        return var17;
        Object var19 = var9.next();
        b.e();
        return 0;
        b.e();
        return 0;
    }

    public String h() {
        new a();
        int var2 = this.size();
        if (0 >= var2) {
            // jump to target [offset 16]
        }
        BoxJsonObject var6 = this.g(0);
        d var7 = var6.B();
        a var8 = new a().B(var7);
        String var9 = new a().toString();
        return var9;
    }

    public int hashCode() {
        int var1 = this.q.hashCode();
        return var1;
    }

    public boolean isEmpty() {
        boolean var1 = this.q.isEmpty();
        return var1;
    }

    public Iterator iterator() {
        Iterator var1 = this.q.iterator();
        return var1;
    }

    public boolean remove(Object p0) {
        boolean var1 = this.q.remove(p0);
        return var1;
    }

    public boolean removeAll(Collection p0) {
        boolean var1 = this.q.removeAll(p0);
        return var1;
    }

    public boolean retainAll(Collection p0) {
        boolean var1 = this.q.retainAll(p0);
        return var1;
    }

    public int size() {
        int var1 = this.q.size();
        return var1;
    }

    public Object[] toArray() {
        Object[] var1 = this.q.toArray();
        return var1;
    }

    public Object[] toArray(Object[] p0) {
        Object[] var1 = this.q.toArray(p0);
        return var1;
    }
}
