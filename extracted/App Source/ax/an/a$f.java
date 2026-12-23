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
        ArrayList var1 = new ArrayList();
        List var2 = DesugarCollections.synchronizedList(var1);
        this.b = var2;
        return;
    }

    public void a() {
        ArrayList var1 = new ArrayList(this.b);
        int var2 = var1.size();
        if (0 < var2) {
            Object var3 = var1.get(0);
            var3.a();
            continue;
        }
        return;
    }

    public void b(a$b p0) {
        this.a = (this.a + 1L);
        Thread var1 = new Thread(p0);
        var1.setDaemon(true);
        StringBuilder var2 = new StringBuilder("NanoHttpd Request Processor (#");
        var2.append(this.a, r3);
        var2.append(")");
        String var3 = var2.toString();
        var1.setName(var3);
        boolean var4 = this.b.add(p0);
        var1.start();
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
