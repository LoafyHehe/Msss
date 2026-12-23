// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f8.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f8;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import ax.c9.f;
import ax.d9.b;
import ax.l8.i;
import java.util.Map;

public class e extends ContextWrapper {

    static final k h;
    private final Handler a;
    private final h b;
    private final b c;
    private final f d;
    private final Map e;
    private final i f;
    private final int g;

    static {
        new b();
        e.h = new b();
        return;
    }

    public e(Context p0, h p1, b p2, f p3, Map p4, i p5, int p6) {
        Context var1 = p0.getApplicationContext();
        new ContextWrapper(var1);
        new ContextWrapper(var1).b = p1;
        new ContextWrapper(var1).c = p2;
        new ContextWrapper(var1).d = p3;
        new ContextWrapper(var1).e = p4;
        new ContextWrapper(var1).f = p5;
        new ContextWrapper(var1).g = p6;
        Looper var9 = Looper.getMainLooper();
        new Handler(var9);
        new ContextWrapper(var1).a = new Handler(var9);
        return;
    }

    public f a() {
        return this.d;
    }

    public k b(Class p0) {
        Object var1 = this.e.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 43]
        }
        Set var5 = this.e.entrySet();
        Iterator var6 = var5.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 27]
        }
        Object var11 = var6.next();
        Object var12 = var11.getKey();
        boolean var13 = var12.isAssignableFrom(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset -22]
        }
        Object var17 = var11.getValue();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 5]
        }
        return e.h;
        return var17;
    }

    public i c() {
        return this.f;
    }

    public int d() {
        return this.g;
    }

    public Handler e() {
        return this.a;
    }

    public h f() {
        return this.b;
    }
}
