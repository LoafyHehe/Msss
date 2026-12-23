// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import com.google.android.gms.auth.api.signin.RevocationBoundService;

public final class s extends o {

    public final RevocationBoundService e;

    public s(RevocationBoundService p0) {
        new c("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        new c("com.google.android.gms.auth.api.signin.internal.IRevocationService").e = p0;
        return;
    }

    public final void r() {
        int var1 = Binder.getCallingUid();
        boolean var2 = h.a(this.e, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return;
        int var7 = Binder.getCallingUid();
        String var8 = u.j("Calling UID ", var7, " is not Google Play services.");
        new SecurityException(var8);
        throw new SecurityException(var8);
    }
}
