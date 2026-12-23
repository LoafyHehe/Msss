// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.k$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import org.xml.sax.Attributes;
import org.xml.sax.ext.DefaultHandler2;

class k$f extends DefaultHandler2 {

    final k a;

    private k$f(k p0) {
        this.a = p0;
        new DefaultHandler2();
        return;
    }

    public k$f(k p0, k$a p1) {
        new k$f(p0);
        return;
    }

    public void characters(char[] p0, int p1, int p2) {
        new String(p0, p1, p2);
        k.c(this.a, new String(p0, p1, p2));
        return;
    }

    public void endDocument() {
        k.e(this.a);
        return;
    }

    public void endElement(String p0, String p1, String p2) {
        k.d(this.a, p0, p1, p2);
        return;
    }

    public void processingInstruction(String p0, String p1) {
        new k$i(p1);
        Map var2 = k.f(this.a, new k$i(p1));
        k.g(this.a, p0, var2);
        return;
    }

    public void startDocument() {
        k.a(this.a);
        return;
    }

    public void startElement(String p0, String p1, String p2, Attributes p3) {
        k.b(this.a, p0, p1, p2, p3);
        return;
    }
}
