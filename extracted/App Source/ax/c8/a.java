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
        super();
        ArrayList var1 = new ArrayList();
        this.q = var1;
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
        if ((this.q instanceof List)) {
            Object var1 = this.q.get(p0);
            return var1;
        }
        if (p0 >= 0) {
            Iterator var2 = this.iterator();
            boolean var3 = var2.hasNext();
            if (var3) {
                if (p0 == 0) {
                    Object var4 = var2.next();
                    return var4;
                }
                Object var5 = var2.next();
                continue;
            }
            b.e();
            return null;
        }
        b.e();
        return null;
    }

    public String h() {
        a var1 = new a();
        int var2 = this.size();
        if (0 < var2) {
            BoxJsonObject var3 = this.g(0);
            d var4 = var3.B();
            a var5 = var1.B(var4);
            continue;
        }
        String var6 = var1.toString();
        return var6;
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
