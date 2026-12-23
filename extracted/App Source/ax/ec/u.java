// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.os.Bundle;
import ax.e2.c;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

public final class u implements a$a {

    public final SignInHubActivity q;

    public u(SignInHubActivity p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final c C(int p0, Bundle p1) {
        Set var1 = d.a();
        new f(this.q, var1);
        return new f(this.q, var1);
    }

    public final void y(c p0, Object p1) {
        this.q.setResult(this.q.Z, this.q.n0);
        this.q.finish();
        return;
    }

    public final void z(c p0) {
        return;
    }
}
