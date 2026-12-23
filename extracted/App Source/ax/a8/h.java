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
        new h$a(p1);
        new FutureTask(new h$a(p1));
        new ArrayList();
        new FutureTask(new h$a(p1)).X = new ArrayList();
        new FutureTask(new h$a(p1)).q = p1;
        return;
    }

    public h a(h$b p0) {
        boolean var1 = this.X.add(p0);
        return this;
        throw p0;
    }

    public void done() {
        Object var1 = this.get();
        if (0 == null || 0 == 0) {
            // jump to target [offset 16]
        }
        new BoxException("Unable to retrieve response from FutureTask.", 0);
        new BoxResponse(0, new BoxException("Unable to retrieve response from FutureTask.", 0), this.q);
        int var7 = this.X.size();
        if (0 >= var7) {
            // jump to target [offset 14]
        }
        Object var11 = this.X.get(0);
        var11.a(new BoxResponse(0, new BoxException("Unable to retrieve response from FutureTask.", 0), this.q));
        return;
        throw this.X;
    }
}
