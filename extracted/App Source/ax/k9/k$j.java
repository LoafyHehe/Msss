// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.k$j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import org.xml.sax.Attributes;
import org.xmlpull.v1.XmlPullParser;

class k$j implements Attributes {

    private XmlPullParser a;
    final k b;

    public k$j(k p0, XmlPullParser p1) {
        this.b = p0;
        new Object();
        new Object().a = p1;
        return;
    }

    public int getIndex(String p0) {
        return -1;
    }

    public int getIndex(String p0, String p1) {
        return -1;
    }

    public int getLength() {
        int var1 = this.a.getAttributeCount();
        return var1;
    }

    public String getLocalName(int p0) {
        String var1 = this.a.getAttributeName(p0);
        return var1;
    }

    public String getQName(int p0) {
        String var1 = this.a.getAttributeName(p0);
        String var2 = this.a.getAttributePrefix(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 29]
        }
        new StringBuilder();
        String var7 = this.a.getAttributePrefix(p0);
        StringBuilder var8 = new StringBuilder().append(var7);
        StringBuilder var9 = new StringBuilder().append(58);
        StringBuilder var10 = new StringBuilder().append(var1);
        String var11 = new StringBuilder().toString();
        return var11;
        return var1;
    }

    public String getType(int p0) {
        return 0;
    }

    public String getType(String p0) {
        return 0;
    }

    public String getType(String p0, String p1) {
        return 0;
    }

    public String getURI(int p0) {
        String var1 = this.a.getAttributeNamespace(p0);
        return var1;
    }

    public String getValue(int p0) {
        String var1 = this.a.getAttributeValue(p0);
        return var1;
    }

    public String getValue(String p0) {
        return 0;
    }

    public String getValue(String p0, String p1) {
        return 0;
    }
}
