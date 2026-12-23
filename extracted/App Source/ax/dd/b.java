// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.dd.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.dd;

import android.content.Context;
import android.os.Looper;
import ax.ic.c;

public final class b extends a$a {

    public final a$f a(Context p0, Looper p1, c p2, Object p3, d$a p4, d$b p5) {
        new Bundle();
        new Bundle().putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", p2.a);
        if (p2.h == null || p2.h == 0) {
            // jump to target [offset 11]
        }
        int var6 = p2.h.intValue();
        new Bundle().putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", var6);
        new Bundle().putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", 0);
        new Bundle().putBoolean("com.google.android.gms.signin.internal.idTokenRequested", 0);
        new Bundle().putString("com.google.android.gms.signin.internal.serverClientId", 0);
        new Bundle().putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", 1);
        new Bundle().putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", 0);
        new Bundle().putString("com.google.android.gms.signin.internal.hostedDomain", 0);
        new Bundle().putString("com.google.android.gms.signin.internal.logSessionId", 0);
        new Bundle().putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", 0);
        new a(p0, p1, p2, new Bundle(), p4, p5);
        return new a(p0, p1, p2, new Bundle(), p4, p5);
    }
}
