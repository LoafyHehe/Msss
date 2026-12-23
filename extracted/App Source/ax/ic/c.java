// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.accounts.Account;
import ax.dd.a;
import java.util.Map;
import java.util.Set;

public final class c {

    public final Account a;
    public final Set b;
    public final Set c;
    public final Map d;
    public final String e;
    public final String f;
    public final a g;
    public Integer h;

    public c(Account p0, Set p1, String p2, String p3) {
        new Object();
        new Object().a = p0;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        Set var6 = DesugarCollections.unmodifiableSet(p1);
        new Object().b = var6;
        new Object().d = Collections.EMPTY_MAP;
        new Object().e = p2;
        new Object().f = p3;
        new Object().g = a.q;
        new HashSet(var6);
        Collection var13 = Collections.EMPTY_MAP.values();
        Iterator var14 = var13.iterator();
        boolean var15 = var14.hasNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 16]
        }
        Object var19 = var14.next();
        Class var20 = var19.getClass();
        boolean var21 = new HashSet(var6).addAll(0);
        Set var22 = DesugarCollections.unmodifiableSet(new HashSet(var6));
        new Object().c = var22;
        return;
    }
}
