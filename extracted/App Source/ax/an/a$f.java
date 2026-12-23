// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.an.a$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.an;

import java.util.List;

public class a$f implements a$a {

    private long a;
    private final List b;

    public a$f() {
        super();
        ArrayList var2 = new ArrayList();
        List var3 = DesugarCollections.synchronizedList(var2);
        this.b = var3;
        return;
    }

    public void a() {
        ArrayList var1 = new ArrayList(this.b);
        int var2 = var1.size();
        if (0 >= var2) {
            // jump to target [offset 14]
        }
        Object var6 = var1.get(0);
        var6.a();
        return;
    }

    public void b(a$b p0) {
        this.a = this.a;
        Thread var2 = new Thread(p0);
        var2.setDaemon(1);
        StringBuilder var4 = new StringBuilder("NanoHttpd Request Processor (#");
        StringBuilder var5 = var4.append(this.a, r3);
        StringBuilder var6 = var4.append(")");
        String var7 = var4.toString();
        var2.setName(var7);
        boolean var9 = this.b.add(p0);
        var2.start();
        return;
    }

    public void c(a$b p0) {
        boolean var1 = this.b.remove(p0);
        return;
    }

    public List d() {
        return this.b;
    }
}
