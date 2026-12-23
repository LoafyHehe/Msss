// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c4.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c4;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.media.MediaRouter2;
import android.net.Uri;
import android.os.storage.StorageVolume;
import androidx.fragment.app.Fragment;
import ax.ag.b0;
import ax.ag.f;
import ax.fd.e;
import ax.k3.n;
import ax.k3.r;
import ax.p5.j;
import ax.xs.v;
import java.util.ArrayList;
import java.util.Map;

public final class d implements r, e, f, j$e {

    public final byte q;

    public d(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static int c(int p0, int p1, int p2) {
        int var1 = n8.f(p0);
        return var1;
    }

    public static int f(Configuration p0) {
        return p0.fontWeightAdjustment;
    }

    public static int i(Insets p0) {
        return p0.right;
    }

    public static MediaRouter2 k(Object p0) {
        return p0;
    }

    public static NsdManager$ServiceInfoCallback l(Object p0) {
        return p0;
    }

    public static StorageVolume m(Object p0) {
        return p0;
    }

    public static v n(String p0) {
        new v(p0);
        v var2 = new v(p0).K();
        return var2;
    }

    public static Object o(ArrayList p0, int p1) {
        int var1 = p0.size();
        Object var2 = p0.get(var1);
        return var2;
    }

    public static String p(int p0, int p1, String p2) {
        int var1 = p2.length();
        String var2 = p2.substring(p1, var1);
        return var2;
    }

    public static String q(String p0, int p1, SharedPreferences p2, String p3) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        String var3 = new StringBuilder(p0).toString();
        String var4 = p2.getString(var3, p3);
        return var4;
    }

    public static String r(String p0, Fragment p1, String p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        String var4 = new StringBuilder(p0).toString();
        return var4;
    }

    public static String s(String p0, String p1, String p2) {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(p0);
        StringBuilder var3 = new StringBuilder().append(p1);
        StringBuilder var4 = new StringBuilder().append(p2);
        String var5 = new StringBuilder().toString();
        return var5;
    }

    public static void t(Object p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        new IllegalStateException(var3);
        throw new IllegalStateException(var3);
    }

    public static void u(String p0) {
        new IllegalStateException(p0);
        throw new IllegalStateException(p0);
    }

    public static void v(String p0, int p1, Object p2, int p3, Object p4) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        StringBuilder var4 = new StringBuilder(p0).append(p3);
        StringBuilder var5 = new StringBuilder(p0).append(p4);
        String var6 = new StringBuilder(p0).toString();
        new IllegalArgumentException(var6);
        throw new IllegalArgumentException(var6);
    }

    public static void w(Object p0, String p1) {
        new StringBuilder(p1);
        String var2 = p0.toString();
        StringBuilder var3 = new StringBuilder(p1).append(var2);
        String var4 = new StringBuilder(p1).toString();
        new j(var4);
        throw new j(var4);
    }

    public r a(q$a p0) {
        return this;
    }

    public r b(int p0) {
        return this;
    }

    public Object d(b0 p0) {
        t var1 = FirebaseSessionsRegistrar.a(p0);
        return var1;
        Set var3 = var1.h(d.class);
        if (c.b != null && c.b != 0) {
            // jump to target [offset 23]
        }
        if (c.b != null && c.b != 0) {
            // jump to target [offset 12]
        }
        new c();
        c.b = new c();
        throw var3;
        new b(var3, new c());
        return new b(var3, new c());
    }

    public void e(Exception p0) {
        int var1 = Log.e("FirebaseCrashlytics", "Error fetching settings.", p0);
        return;
    }

    public r g(boolean p0) {
        return this;
    }

    public n[] h(Uri p0, Map p1) {
        n[] var1 = e0.e();
        return var1;
        n[] var3 = e.e();
        return var3;
    }

    public void j(j$d p0, j p1) {
        p0.e();
        return;
    }
}
