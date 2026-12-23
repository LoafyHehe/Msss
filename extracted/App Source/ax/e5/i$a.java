// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.i$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import android.content.Context;
import ax.ag.a;
import ax.f5.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

public final class i$a {

    public final Context a;
    public final String b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public Executor f;
    public Executor g;
    public a h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final i$d l;
    public final LinkedHashSet m;
    public HashSet n;

    public i$a(Context p0, String p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new ArrayList();
        new Object().c = new ArrayList();
        new ArrayList();
        new Object().d = new ArrayList();
        new ArrayList();
        new Object().e = new ArrayList();
        new Object().j = 1;
        new i$d();
        new Object().l = new i$d();
        new LinkedHashSet();
        new Object().m = new LinkedHashSet();
        return;
    }

    public final void a(a[] p0) {
        if (this.n != null && this.n != 0) {
            // jump to target [offset 9]
        }
        new HashSet();
        this.n = new HashSet();
        if (0 >= new HashSet()) {
            // jump to target [offset 35]
        }
        Class var9 = this.n.getClass();
        Integer var10 = Integer.valueOf(p0[idx].a);
        boolean var11 = this.n.add(var10);
        Class var12 = this.n.getClass();
        Integer var13 = Integer.valueOf(p0[idx].b);
        boolean var14 = this.n.add(var13);
        Object[] var15 = Arrays.copyOf(p0, new HashSet());
        this.l.a(var15);
        return;
    }
}
