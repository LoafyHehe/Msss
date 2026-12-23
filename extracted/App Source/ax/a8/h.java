// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a8.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a8;

import com.box.androidsdk.content.requests.BoxRequest;
import java.util.ArrayList;
import java.util.concurrent.FutureTask;

public class h extends FutureTask {

    protected ArrayList X;
    protected final BoxRequest q;

    public h(Class p0, BoxRequest p1) {
        h$a var1 = new h$a(p1);
        super(var1);
        ArrayList var2 = new ArrayList();
        this.X = var2;
        this.q = p1;
        return;
    }

    public h a(h$b p0) {
        boolean var1 = this.X.add(p0);
        return this;
        throw var2;
    }

    public void done() {
        Object var1 = this.get();
        if (var3 != null) {
            BoxException var6 = new BoxException("Unable to retrieve response from FutureTask.", var3);
            BoxResponse var7 = new BoxResponse(var2, var6, this.q);
        }
        int var8 = this.X.size();
        if (0 < var8) {
            Object var9 = this.X.get(0);
            var9.a(var7);
            continue;
        }
        return;
        throw var2;
    }
}
