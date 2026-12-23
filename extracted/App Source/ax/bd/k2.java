// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.SharedPreferences;
import android.util.Pair;
import android.util.SparseArray;

public final class k2 extends g4 {

    public static final Pair I0;
    public boolean A0;
    public final f2 B0;
    public final f2 C0;
    public final h2 D0;
    public final j2 E0;
    public final j2 F0;
    public final h2 G0;
    public final g2 H0;
    public SharedPreferences Y;
    public SharedPreferences Z;
    public i2 n0;
    public final h2 o0;
    public final j2 p0;
    public String q0;
    public boolean r0;
    public long s0;
    public final h2 t0;
    public final f2 u0;
    public final j2 v0;
    public final g2 w0;
    public final f2 x0;
    public final h2 y0;
    public final h2 z0;

    static {
        Long var1 = Long.valueOf(0L, r2);
        Pair var2 = new Pair("", var1);
        k2.I0 = var2;
        return;
    }

    public k2(d3 p0) {
        super(p0);
        h2 var1 = new h2(this, "session_timeout", 1800000L, r1);
        this.t0 = var1;
        f2 var2 = new f2(this, "start_new_session", true);
        this.u0 = var2;
        h2 var3 = new h2(this, "last_pause_time", 0L, "session_timeout");
        this.y0 = var3;
        h2 var4 = new h2(this, "session_id", 0L, "session_timeout");
        this.z0 = var4;
        j2 var5 = new j2(this, "non_personalized_ads");
        this.v0 = var5;
        g2 var6 = new g2(this, "last_received_uri_timestamps_by_source");
        this.w0 = var6;
        f2 var7 = new f2(this, "allow_remote_dynamite", false);
        this.x0 = var7;
        h2 var8 = new h2(this, "first_open_time", 0L, "session_timeout");
        this.o0 = var8;
        h2 var9 = new h2(this, "app_install_time", 0L, "session_timeout");
        j2 var10 = new j2(this, "app_instance_id");
        this.p0 = var10;
        f2 var11 = new f2(this, "app_backgrounded", false);
        this.B0 = var11;
        f2 var12 = new f2(this, "deep_link_retrieval_complete", false);
        this.C0 = var12;
        h2 var13 = new h2(this, "deep_link_retrieval_attempts", 0L, "session_timeout");
        this.D0 = var13;
        j2 var14 = new j2(this, "firebase_feature_rollouts");
        this.E0 = var14;
        j2 var15 = new j2(this, "deferred_attribution_cache");
        this.F0 = var15;
        h2 var16 = new h2(this, "deferred_attribution_cache_timestamp", 0L, "session_timeout");
        this.G0 = var16;
        g2 var17 = new g2(this, "default_event_parameters");
        this.H0 = var17;
        return;
    }

    public final boolean j() {
        return true;
    }

    public final SharedPreferences m() {
        this.i();
        this.k();
        k.g(this.Y);
        return this.Y;
    }

    public final SharedPreferences n() {
        this.i();
        this.k();
        if (this.Z == null) {
            String var1 = this.q.q.getPackageName();
            String var2 = String.valueOf(var1);
            d3.m(this.q.o0);
            String var3 = var2.concat("_preferences");
            this.q.o0.w0.b(var3, "Default prefs file");
            SharedPreferences var4 = this.q.q.getSharedPreferences(var3, 0);
            this.Z = var4;
        }
        return var4;
    }

    public final SparseArray o() {
        Bundle var1 = this.w0.a();
        int[] var2 = var1.getIntArray("uriSources");
        long[] var3 = var1.getLongArray("uriTimestamps");
        if (var2 != null) {
            if (var3 == null) {
            } else {
                if (var2.length != var3.length) {
                    d3.m(this.q.o0);
                    this.q.o0.o0.a("Trigger URI source and timestamp array lengths do not match");
                    SparseArray var4 = new SparseArray();
                    return var4;
                }
                SparseArray var5 = new SparseArray();
                if (0 < var2.length) {
                    Long var6 = Long.valueOf(var3[0], r6);
                    var5.put(var2[0], var6);
                    continue;
                }
                return var5;
            }
        }
        SparseArray var7 = new SparseArray();
        return var7;
    }

    public final l4 p() {
        this.i();
        SharedPreferences var1 = this.m();
        String var2 = var1.getString("consent_settings", "G1");
        SharedPreferences var3 = this.m();
        int var4 = var3.getInt("consent_source", 100);
        l4 var5 = l4.c(var4, var2);
        return var5;
    }

    public final boolean q(y7 p0) {
        this.i();
        SharedPreferences var1 = this.m();
        String var2 = var1.getString("stored_tcf_param", "");
        String var3 = p0.a();
        boolean var4 = var3.equals(var2);
        if (!var4) {
            SharedPreferences var5 = this.m();
            SharedPreferences$Editor var6 = var5.edit();
            SharedPreferences$Editor var7 = var6.putString("stored_tcf_param", var3);
            var6.apply();
            return true;
        }
        return false;
    }

    public final void r(boolean p0) {
        this.i();
        d3.m(this.q.o0);
        Boolean var1 = Boolean.valueOf(p0);
        this.q.o0.w0.b(var1, "App measurement setting deferred collection");
        SharedPreferences var2 = this.m();
        SharedPreferences$Editor var3 = var2.edit();
        SharedPreferences$Editor var4 = var3.putBoolean("deferred_analytics_collection", p0);
        var3.apply();
        return;
    }

    public final boolean s(long p0) {
        long var1 = this.t0.a();
        long var2 = this.y0.a();
        if (r2 > 0) {
            return true;
        }
        return false;
    }
}
