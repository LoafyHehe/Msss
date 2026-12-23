// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f2.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
public final class a {

    public static final Object f;
    public static a g;
    public final Context a;
    public final HashMap b;
    public final HashMap c;
    public final ArrayList d;
    public final a$a e;

    static {
        new Object();
        a.f = new Object();
        return;
    }

    public a(Context p0) {
        new Object();
        new HashMap();
        new Object().b = new HashMap();
        new HashMap();
        new Object().c = new HashMap();
        new ArrayList();
        new Object().d = new ArrayList();
        new Object().a = p0;
        Looper var9 = p0.getMainLooper();
        new a$a(new Object(), var9);
        new Object().e = new a$a(new Object(), var9);
        return;
    }

    public static a b(Context p0) {
        if (a.g != null && a.g != 0) {
            // jump to target [offset 16]
        }
        Context var4 = p0.getApplicationContext();
        new a(var4);
        a.g = new a(var4);
        return new a(var4);
        throw var4;
    }

    public final void a() {
        int var1 = this.d.size();
        if (var1 > 0) {
            // jump to target [offset 6]
        }
        return;
        Object[] var6 = this.d.toArray(new a$b[var1]);
        this.d.clear();
        if (0 >= var1) {
            // jump to target [offset -30]
        }
        int var11 = new a$b[var1][idx].b.size();
        if (0 >= var11) {
            // jump to target [offset 26]
        }
        Object var15 = new a$b[var1][idx].b.get(0);
        if (var15.d != null && var15.d != 0) {
            // jump to target [offset 11]
        }
        var15.b.onReceive(this.a, new a$b[var1][idx].a);
        throw var1;
    }

    public final void c(IntentFilter p0, BroadcastReceiver p1) {
        new a$c(p0, p1);
        Object var2 = this.b.get(p1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 15]
        }
        new ArrayList(1);
        Object var7 = this.b.put(p1, new ArrayList(1));
        boolean var8 = new ArrayList(1).add(new a$c(p0, p1));
        int var9 = p0.countActions();
        if (0 >= var9) {
            // jump to target [offset 32]
        }
        String var13 = p0.getAction(0);
        Object var14 = this.c.get(var13);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 12]
        }
        new ArrayList(1);
        Object var19 = this.c.put(var13, new ArrayList(1));
        boolean var20 = new ArrayList(1).add(new a$c(p0, p1));
        return;
        throw p0;
    }

    public final boolean d(Intent p0) {
        String var1 = p0.getAction();
        ContentResolver var2 = this.a.getContentResolver();
        String var3 = p0.resolveTypeIfNeeded(var2);
        Uri var4 = p0.getData();
        String var5 = p0.getScheme();
        Set var6 = p0.getCategories();
        int var7 = p0.getFlags();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 39]
        }
        new StringBuilder("Resolving type ");
        StringBuilder var15 = new StringBuilder("Resolving type ").append(var3);
        StringBuilder var16 = new StringBuilder("Resolving type ").append(" scheme ");
        StringBuilder var17 = new StringBuilder("Resolving type ").append(var5);
        StringBuilder var18 = new StringBuilder("Resolving type ").append(" of intent ");
        StringBuilder var19 = new StringBuilder("Resolving type ").append(p0);
        String var20 = new StringBuilder("Resolving type ").toString();
        int var21 = Log.v("LocalBroadcastManager", var20);
        String var22 = p0.getAction();
        Object var23 = this.c.get(var22);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 242]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder("Action list: ");
        StringBuilder var31 = new StringBuilder("Action list: ").append(var23);
        String var32 = new StringBuilder("Action list: ").toString();
        int var33 = Log.v("LocalBroadcastManager", var32);
        int var34 = var23.size();
        if (0 >= var34) {
            // jump to target [offset 168]
        }
        Object var38 = var23.get(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 26]
        }
        new StringBuilder();
        StringBuilder var43 = new StringBuilder().append("Matching against filter ");
        StringBuilder var44 = new StringBuilder().append(var38.a);
        String var45 = new StringBuilder().toString();
        int var46 = Log.v("LocalBroadcastManager", var45);
        if (var38.c == null || var38.c == 0) {
            // jump to target [offset 15]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        int var53 = Log.v("LocalBroadcastManager", "  Filter's target already added");
        int var54 = "LocalBroadcastManager".a.match(var1, var3, var5, var4, var6, "LocalBroadcastManager");
        if (var54 < 0) {
            // jump to target [offset 49]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 31]
        }
        new StringBuilder();
        StringBuilder var62 = new StringBuilder().append("  Filter matched!  match=0x");
        String var63 = Integer.toHexString(var54);
        StringBuilder var64 = new StringBuilder().append(var63);
        String var65 = new StringBuilder().toString();
        int var66 = Log.v("LocalBroadcastManager", var65);
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        boolean var71 = new ArrayList().add("LocalBroadcastManager");
        "LocalBroadcastManager".c = 1;
        if (0 == null || 0 == 0) {
            // jump to target [offset 50]
        }
        if (var54 == -4) {
            // jump to target [offset 23]
        }
        if (var54 == -3) {
            // jump to target [offset 17]
        }
        if (var54 == -2) {
            // jump to target [offset 11]
        }
        if (var54 == -1) {
            // jump to target [offset 5]
        }
        new StringBuilder();
        StringBuilder var89 = new StringBuilder().append("  Filter did not match: ");
        StringBuilder var90 = new StringBuilder().append("category");
        String var91 = new StringBuilder().toString();
        int var92 = Log.v("LocalBroadcastManager", var91);
        if (new ArrayList() == null || new ArrayList() == 0) {
            // jump to target [offset 47]
        }
        int var96 = new ArrayList().size();
        if (0 >= var96) {
            // jump to target [offset 14]
        }
        Object var100 = new ArrayList().get(0);
        var100.c = 0;
        new a$b(p0, new ArrayList());
        boolean var103 = this.d.add(new a$b(p0, new ArrayList()));
        boolean var104 = this.e.hasMessages(1);
        if (var104 != null && var104 != 0) {
            // jump to target [offset 7]
        }
        boolean var108 = this.e.sendEmptyMessage(1);
        return 1;
        return 0;
        throw this.e;
    }

    public final void e(BroadcastReceiver p0) {
        Object var1 = this.b.remove(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        return;
        int var6 = var1.size();
        if (var6 < 0) {
            // jump to target [offset 77]
        }
        Object var10 = var1.get(var6);
        var10.d = 1;
        int var12 = var10.a.countActions();
        if (0 >= var12) {
            // jump to target [offset 57]
        }
        String var16 = var10.a.getAction(0);
        Object var17 = this.c.get(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 38]
        }
        int var21 = var17.size();
        if (var21 < 0) {
            // jump to target [offset 20]
        }
        Object var25 = var17.get(var21);
        if (var25.b != p0) {
            // jump to target [offset 7]
        }
        var25.d = 1;
        Object var30 = var17.remove(var21);
        int var31 = var17.size();
        if (var31 > 0) {
            // jump to target [offset 7]
        }
        Object var35 = this.c.remove(var16);
        return;
        throw p0;
    }
}
