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
        super();
        return;
    }

    public static int c(int p0, int p1, int p2) {
        int var1 = n8.f(p0);
        return ((var1 + p1) + p2);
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
        v var1 = new v(p0);
        v var2 = var1.K();
        return var2;
    }

    public static Object o(ArrayList p0, int p1) {
        int var1 = p0.size();
        Object var2 = p0.get((var1 - p1));
        return var2;
    }

    public static String p(int p0, int p1, String p2) {
        int var1 = p2.length();
        String var2 = p2.substring(p1, (var1 - p0));
        return var2;
    }

    public static String q(String p0, int p1, SharedPreferences p2, String p3) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        String var2 = var1.toString();
        String var3 = p2.getString(var2, p3);
        return var3;
    }

    public static String r(String p0, Fragment p1, String p2) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        var1.append(p2);
        String var2 = var1.toString();
        return var2;
    }

    public static String s(String p0, String p1, String p2) {
        StringBuilder var1 = new StringBuilder();
        var1.append(p0);
        var1.append(p1);
        var1.append(p2);
        String var2 = var1.toString();
        return var2;
    }

    public static void t(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        var1.append(p0);
        String var2 = var1.toString();
        IllegalStateException var3 = new IllegalStateException(var2);
        throw var3;
    }

    public static void u(String p0) {
        IllegalStateException var1 = new IllegalStateException(p0);
        throw var1;
    }

    public static void v(String p0, int p1, Object p2, int p3, Object p4) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        var1.append(p2);
        var1.append(p3);
        var1.append(p4);
        String var2 = var1.toString();
        IllegalArgumentException var3 = new IllegalArgumentException(var2);
        throw var3;
    }

    public static void w(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        String var2 = p0.toString();
        var1.append(var2);
        String var3 = var1.toString();
        j var4 = new j(var3);
        throw var4;
    }

    public r a(q$a p0) {
        return this;
    }

    public r b(int p0) {
        return this;
    }

    public Object d(b0 p0) {
        switch (this.q) { /* cases omitted */ }
        t var1 = FirebaseSessionsRegistrar.a(p0);
        return var1;
        Set var2 = var1.h(d.class);
        if (c.b == null) {
            if (c.b == null) {
                c var3 = new c();
                c.b = var3;
            } else {
            }
            throw var4;
        }
        b var5 = new b(var2, c.b);
        return var5;
    }

    public void e(Exception p0) {
        int var1 = Log.e("FirebaseCrashlytics", "Error fetching settings.", p0);
        return;
    }

    public r g(boolean p0) {
        return this;
    }

    public n[] h(Uri p0, Map p1) {
        switch (this.q) { /* cases omitted */ }
        n[] var1 = e0.e();
        return var1;
        n[] var2 = e.e();
        return var2;
    }

    public void j(j$d p0, j p1) {
        p0.e();
        return;
    }
}
