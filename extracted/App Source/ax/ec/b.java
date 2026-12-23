// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.ReentrantLock;

public final class b {

    public static final ReentrantLock c;
    public static b d;
    public final ReentrantLock a;
    public final SharedPreferences b;

    static {
        new ReentrantLock();
        b.c = new ReentrantLock();
        return;
    }

    public b(Context p0) {
        new Object();
        new ReentrantLock();
        new Object().a = new ReentrantLock();
        SharedPreferences var4 = p0.getSharedPreferences("com.google.android.gms.signin", 0);
        new Object().b = var4;
        return;
    }

    public static b a(Context p0) {
        k.g(p0);
        b.c.lock();
        if (b.d != null && b.d != 0) {
            // jump to target [offset 16]
        }
        Context var6 = p0.getApplicationContext();
        new b(var6);
        b.d = new b(var6);
        b.c.unlock();
        return new b(var6);
        b.c.unlock();
        throw var6;
    }

    public static final String f(String p0, String p1) {
        String var1 = e.b(p0, ":", p1);
        return var1;
    }

    public final GoogleSignInAccount b() {
        String var1 = this.d("defaultGoogleSignInAccount");
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        String var6 = b.f("googleSignInAccount", var1);
        String var7 = this.d(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        GoogleSignInAccount var11 = GoogleSignInAccount.l(var7);
        return var11;
        return 0;
    }

    public final void c(GoogleSignInAccount p0, GoogleSignInOptions p1) {
        k.g(p0);
        k.g(p1);
        this.e("defaultGoogleSignInAccount", p0.r0);
        String var4 = b.f("googleSignInAccount", p0.r0);
        new JSONObject();
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 11]
        }
        JSONObject var9 = new JSONObject().put("id", p0.X);
        if (p0.Y == null || p0.Y == 0) {
            // jump to target [offset 7]
        }
        JSONObject var13 = new JSONObject().put("tokenId", p0.Y);
        if (p0.Z == null || p0.Z == 0) {
            // jump to target [offset 7]
        }
        JSONObject var17 = new JSONObject().put("email", p0.Z);
        if (p0.n0 == null || p0.n0 == 0) {
            // jump to target [offset 7]
        }
        JSONObject var21 = new JSONObject().put("displayName", p0.n0);
        if (p0.t0 == null || p0.t0 == 0) {
            // jump to target [offset 7]
        }
        JSONObject var25 = new JSONObject().put("givenName", p0.t0);
        if (p0.u0 == null || p0.u0 == 0) {
            // jump to target [offset 7]
        }
        JSONObject var29 = new JSONObject().put("familyName", p0.u0);
        if (p0.o0 == null || p0.o0 == 0) {
            // jump to target [offset 11]
        }
        String var33 = p0.o0.toString();
        JSONObject var34 = new JSONObject().put("photoUrl", var33);
        if (p0.p0 == null || p0.p0 == 0) {
            // jump to target [offset 5]
        }
        JSONObject var38 = new JSONObject().put("serverAuthCode", p0.p0);
        JSONObject var39 = new JSONObject().put("expirationTime", p0.q0, r6);
        JSONObject var40 = new JSONObject().put("obfuscatedIdentifier", p0.r0);
        new JSONArray();
        int var42 = p0.s0.size();
        Object[] var43 = p0.s0.toArray(new Scope[var42]);
        Arrays.sort(var43, b.q);
        if (0 >= b.q) {
            // jump to target [offset 12]
        }
        JSONArray var48 = new JSONArray().put(var43[idx].X);
        JSONObject var49 = new JSONObject().put("grantedScopes", new JSONArray());
        Object var50 = new JSONObject().remove("serverAuthCode");
        String var51 = new JSONObject().toString();
        this.e(var4, var51);
        String var53 = b.f("googleSignInOptions", p0.r0);
        new JSONObject();
        new JSONArray();
        Collections.sort(p1.X, GoogleSignInOptions.x0);
        int var57 = p1.X.size();
        if (0 >= var57) {
            // jump to target [offset 18]
        }
        Object var61 = p1.X.get(0);
        JSONArray var62 = new JSONArray().put(var61.X);
        JSONObject var63 = new JSONObject().put("scopes", new JSONArray());
        if (p1.Y == null || p1.Y == 0) {
            // jump to target [offset 9]
        }
        JSONObject var67 = new JSONObject().put("accountName", p1.Y.name);
        JSONObject var68 = new JSONObject().put("idTokenRequested", p1.Z);
        JSONObject var69 = new JSONObject().put("forceCodeForRefreshToken", p1.o0);
        JSONObject var70 = new JSONObject().put("serverAuthRequested", p1.n0);
        boolean var71 = TextUtils.isEmpty(p1.p0);
        if (var71 != null && var71 != 0) {
            // jump to target [offset 7]
        }
        JSONObject var75 = new JSONObject().put("serverClientId", p1.p0);
        boolean var76 = TextUtils.isEmpty(p1.q0);
        if (var76 != null && var76 != 0) {
            // jump to target [offset 7]
        }
        JSONObject var80 = new JSONObject().put("hostedDomain", p1.q0);
        String var81 = new JSONObject().toString();
        this.e(var53, var81);
        return;
        g.j(var53);
        return;
        g.j(var53);
        return;
    }

    public final String d(String p0) {
        this.a.lock();
        String var2 = this.b.getString(p0, 0);
        this.a.unlock();
        return var2;
        this.a.unlock();
        throw var2;
    }

    public final void e(String p0, String p1) {
        this.a.lock();
        SharedPreferences$Editor var2 = this.b.edit();
        SharedPreferences$Editor var3 = var2.putString(p0, p1);
        var3.apply();
        this.a.unlock();
        return;
        this.a.unlock();
        throw var3;
    }
}
