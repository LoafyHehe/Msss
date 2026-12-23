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
        new Pair("", var1);
        k2.I0 = new Pair("", var1);
        return;
    }

    public k2(d3 p0) {
        new g4(p0);
        new h2(new g4(p0), "session_timeout", 1800000L, r1);
        new g4(p0).t0 = new h2(new g4(p0), "session_timeout", 1800000L, r1);
        new f2(new g4(p0), "start_new_session", 1);
        new g4(p0).u0 = new f2(new g4(p0), "start_new_session", 1);
        new h2(new g4(p0), "last_pause_time", 0L, "session_timeout");
        new g4(p0).y0 = new h2(new g4(p0), "last_pause_time", 0L, "session_timeout");
        new h2(new g4(p0), "session_id", 0L, "session_timeout");
        new g4(p0).z0 = new h2(new g4(p0), "session_id", 0L, "session_timeout");
        new j2(new g4(p0), "non_personalized_ads");
        new g4(p0).v0 = new j2(new g4(p0), "non_personalized_ads");
        new g2(new g4(p0), "last_received_uri_timestamps_by_source");
        new g4(p0).w0 = new g2(new g4(p0), "last_received_uri_timestamps_by_source");
        new f2(new g4(p0), "allow_remote_dynamite", 0);
        new g4(p0).x0 = new f2(new g4(p0), "allow_remote_dynamite", 0);
        new h2(new g4(p0), "first_open_time", 0L, "session_timeout");
        new g4(p0).o0 = new h2(new g4(p0), "first_open_time", 0L, "session_timeout");
        new h2(new g4(p0), "app_install_time", 0L, "session_timeout");
        new j2(new g4(p0), "app_instance_id");
        new g4(p0).p0 = new j2(new g4(p0), "app_instance_id");
        new f2(new g4(p0), "app_backgrounded", 0);
        new g4(p0).B0 = new f2(new g4(p0), "app_backgrounded", 0);
        new f2(new g4(p0), "deep_link_retrieval_complete", 0);
        new g4(p0).C0 = new f2(new g4(p0), "deep_link_retrieval_complete", 0);
        new h2(new g4(p0), "deep_link_retrieval_attempts", 0L, "session_timeout");
        new g4(p0).D0 = new h2(new g4(p0), "deep_link_retrieval_attempts", 0L, "session_timeout");
        new j2(new g4(p0), "firebase_feature_rollouts");
        new g4(p0).E0 = new j2(new g4(p0), "firebase_feature_rollouts");
        new j2(new g4(p0), "deferred_attribution_cache");
        new g4(p0).F0 = new j2(new g4(p0), "deferred_attribution_cache");
        new h2(new g4(p0), "deferred_attribution_cache_timestamp", 0L, "session_timeout");
        new g4(p0).G0 = new h2(new g4(p0), "deferred_attribution_cache_timestamp", 0L, "session_timeout");
        new g2(new g4(p0), "default_event_parameters");
        new g4(p0).H0 = new g2(new g4(p0), "default_event_parameters");
        return;
    }

    public final boolean j() {
        return 1;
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
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 43]
        }
        String var6 = this.q.q.getPackageName();
        String var7 = String.valueOf(var6);
        d3.m(this.q.o0);
        String var9 = var7.concat("_preferences");
        this.q.o0.w0.b(var9, "Default prefs file");
        SharedPreferences var11 = this.q.q.getSharedPreferences(var9, 0);
        this.Z = var11;
        return var11;
    }

    public final SparseArray o() {
        Bundle var1 = this.w0.a();
        int[] var2 = var1.getIntArray("uriSources");
        long[] var3 = var1.getLongArray("uriTimestamps");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 55]
        }
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        if (r3 == "uriTimestamps") {
            // jump to target [offset 24]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Trigger URI source and timestamp array lengths do not match");
        new SparseArray();
        return new SparseArray();
        new SparseArray();
        if (0 >= r4) {
            // jump to target [offset 16]
        }
        Long var21 = Long.valueOf(new SparseArray()[idx], r6);
        new SparseArray().put("Trigger URI source and timestamp array lengths do not match"[idx], var21);
        return new SparseArray();
        new SparseArray();
        return new SparseArray();
    }

    public final l4 p() {
        this.i();
        SharedPreferences var2 = this.m();
        String var3 = var2.getString("consent_settings", "G1");
        SharedPreferences var4 = this.m();
        int var5 = var4.getInt("consent_source", 100);
        l4 var6 = l4.c(var5, var3);
        return var6;
    }

    public final boolean q(y7 p0) {
        this.i();
        SharedPreferences var2 = this.m();
        String var3 = var2.getString("stored_tcf_param", "");
        String var4 = p0.a();
        boolean var5 = var4.equals(var3);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 18]
        }
        SharedPreferences var9 = this.m();
        SharedPreferences$Editor var10 = var9.edit();
        SharedPreferences$Editor var11 = var10.putString("stored_tcf_param", var4);
        var10.apply();
        return 1;
        return 0;
    }

    public final void r(boolean p0) {
        this.i();
        d3.m(this.q.o0);
        Boolean var3 = Boolean.valueOf(p0);
        this.q.o0.w0.b(var3, "App measurement setting deferred collection");
        SharedPreferences var5 = this.m();
        SharedPreferences$Editor var6 = var5.edit();
        SharedPreferences$Editor var7 = var6.putBoolean("deferred_analytics_collection", p0);
        var6.apply();
        return;
    }

    public final boolean s(long p0) {
        long var1 = this.t0.a();
        long var2 = this.y0.a();
        if (r2 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
