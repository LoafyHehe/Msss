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
        new Object();
        new ArrayList();
        List var3 = DesugarCollections.synchronizedList(new ArrayList());
        new Object().b = var3;
        return;
    }

    public void a() {
        new ArrayList(this.b);
        int var2 = new ArrayList(this.b).size();
        if (0 >= var2) {
            // jump to target [offset 14]
        }
        Object var6 = new ArrayList(this.b).get(0);
        var6.a();
        return;
    }

    public void b(a$b p0) {
        this.a = this.a;
        new Thread(p0);
        new Thread(p0).setDaemon(1);
        new StringBuilder("NanoHttpd Request Processor (#");
        StringBuilder var5 = new StringBuilder("NanoHttpd Request Processor (#").append(this.a, r3);
        StringBuilder var6 = new StringBuilder("NanoHttpd Request Processor (#").append(")");
        String var7 = new StringBuilder("NanoHttpd Request Processor (#").toString();
        new Thread(p0).setName(var7);
        boolean var9 = this.b.add(p0);
        new Thread(p0).start();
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
