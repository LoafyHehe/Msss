// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.la.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.la;

import android.content.Context;
import android.content.res.XmlResourceParser;
import java.util.Map;

public class d {

    private static final String b;
    private final Map a;

    static {
        String var1 = b.f(d.class);
        d.b = var1;
        return;
    }

    public d(Context p0) {
        new Object();
        Resources var2 = p0.getResources();
        XmlResourceParser var3 = var2.getXml(g.a);
        Map var4 = new Object().b(var3);
        new Object().a = var4;
        return;
    }

    private Map b(XmlResourceParser p0) {
        new HashMap();
        int var2 = p0.next();
        if (var2 == 1) {
            // jump to target [offset 82]
        }
        if (var2 != 2) {
            // jump to target [offset 74]
        }
        String var9 = p0.getName();
        boolean var10 = var9.equals("signing_certificate");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 62]
        }
        String var14 = p0.getAttributeValue(0, "name");
        String var15 = p0.getAttributeValue(0, "package");
        boolean var16 = p0.getAttributeBooleanValue(0, "release", 0);
        String var17 = p0.nextText();
        String var18 = var17.replaceAll("\\s|\\n", "");
        new d$a(var14, var15, var16);
        Object var20 = new HashMap().get(var18);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 15]
        }
        new ArrayList();
        Object var25 = new HashMap().put(var18, new ArrayList());
        boolean var26 = new ArrayList().add(new d$a(var14, var15, var16));
        int var27 = p0.next();
        return new HashMap();
        array[idx] = "Could not read allowed callers from XML.";
        b.b(d.b, p0, new Object[1]);
        return new HashMap();
    }

    public boolean a(Context p0, String p1, int p2) {
        if (1000 == p2) {
            // jump to target [offset 178]
        }
        int var4 = Process.myUid();
        if (var4 != p2) {
            // jump to target [offset 4]
        }
        PackageManager var8 = p0.getPackageManager();
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 6]
        }
        PackageInfo var12 = var8.getPackageInfo(p1, 64);
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 17]
        }
        if (var12.signatures == null || var12.signatures == 0) {
            // jump to target [offset 3]
        }
        if (var12.signingInfo == null || var12.signingInfo == 0) {
            // jump to target [offset 7]
        }
        Signature[] var22 = var12.signingInfo.getSigningCertificateHistory();
        return 0;
        if (var12.signingInfo.signatures != null && var12.signingInfo.signatures != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (Build$VERSION.SDK_INT >= 28) {
            // jump to target [offset 17]
        }
        if (var12.signingInfo == 1) {
            // jump to target [offset 14]
        }
        array[idx] = "Caller has more than one signature certificate!";
        b.j(d.b, new Object[1]);
        return 0;
        byte[] var37 = var12.signingInfo.signatures[idx].toByteArray();
        String var38 = Base64.encodeToString(var37, "Caller has more than one signature certificate!");
        Object var39 = this.a.get(var38);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 49]
        }
        array[idx] = "Signature for caller ";
        array[idx] = new Object[1];
        array[idx] = " is not valid: \n";
        array[idx] = var38;
        b.h(d.b, new Object[4]);
        boolean var48 = this.a.isEmpty();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 19]
        }
        array[idx] = "The list of valid certificates is empty. Either your file ";
        array[idx] = "res/xml/allowed_media_browser_callers.xml is empty or there was an error ";
        array[idx] = "while reading it. Check previous log messages.";
        b.j(d.b, new Object[3]);
        return 0;
        int var57 = d.b.size();
        if (0 >= var57) {
            // jump to target [offset 19]
        }
        Object var61 = d.b.get(0);
        boolean var62 = "while reading it. Check previous log messages.".equals(var61.b);
        if (var62 == null || var62 == 0) {
            // jump to target [offset -16]
        }
        return 1;
        return 0;
        array[idx] = "Package manager can't find package: ";
        array[idx] = "while reading it. Check previous log messages.";
        b.i(d.b, var57, new Object[0]);
        return 0;
        return 1;
    }
}
