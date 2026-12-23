// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import ax.xc.r0;

public final class u extends r0 {

    public final v q;

    public u(v p0, Context p1) {
        this.q = p0;
        new r0(p1, "google_app_measurement.db");
        return;
    }

    public final SQLiteDatabase getWritableDatabase() {
        if (r6 != null && r6 != 0) {
            // jump to target [offset 3]
        }
        long var4 = SystemClock.elapsedRealtime();
        if (r8 < 0) {
            // jump to target [offset 75]
        }
        SQLiteDatabase var8 = super.getWritableDatabase();
        return var8;
        Class var10 = var8.getClass();
        long var11 = SystemClock.elapsedRealtime();
        var8.a = var11;
        d3.m(this.q.q.o0);
        this.q.q.o0.o0.a("Opening the database failed, dropping and recreating it");
        File var15 = this.q.q.q.getDatabasePath("google_app_measurement.db");
        boolean var16 = var15.delete();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 14]
        }
        d3.m(this.q.q.o0);
        this.q.q.o0.o0.b("google_app_measurement.db", "Failed to delete corrupted db file");
        SQLiteDatabase var22 = super.getWritableDatabase();
        var8.a = 0L;
        return var22;
        d3.m(this.q.q.o0);
        this.q.q.o0.o0.b(var8, "Failed to open freshly created database");
        throw var8;
        new SQLiteException("Database open failed");
        throw new SQLiteException("Database open failed");
    }

    public final void onCreate(SQLiteDatabase p0) {
        d3.m(this.q.q.o0);
        w.b(this.q.q.o0, p0);
        return;
    }

    public final void onDowngrade(SQLiteDatabase p0, int p1, int p2) {
        return;
    }

    public final void onOpen(SQLiteDatabase p0) {
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "events", "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NO", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", v.o0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "events_snapshot", "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp I", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampli", 0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "conditional_properties", "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active", "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event", 0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", v.q0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_t", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", v.r0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", v.t0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", 0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", v.s0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY", "app_id,audience_id,filter_id,event_name,data", v.u0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMA", "app_id,audience_id,filter_id,property_name,data", v.v0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", 0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "app2", "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));", "app_id,first_open_count", v.w0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "main_event_params", "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,event_id,children_to_process,main_event", 0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "default_event_params", "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,parameters", 0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "consent_settings", "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));", "app_id,consent_state", v.x0);
        fd.a();
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "trigger_uris", "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);", "app_id,trigger_uri,source,timestamp_millis", v.y0);
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "upload_queue", "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NUL", "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp", v.p0);
        Object var36 = dc.X.q.get();
        Class var37 = var36.getClass();
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "no_data_mode_events", "CREATE TABLE IF NOT EXISTS no_data_mode_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, data BLOB NOT NULL, timestamp_millis INTEGER NOT NULL);", "app_id,name,data,timestamp_millis", 0);
        return;
    }

    public final void onUpgrade(SQLiteDatabase p0, int p1, int p2) {
        return;
    }
}
