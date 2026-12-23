// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g5.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g5;

import java.util.List;

public final class b$b {

    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public b$b(String p0, String p1, String p2, List p3, List p4) {
        Class var1 = p3.getClass();
        Class var2 = p4.getClass();
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        return;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 4]
        }
        return 1;
        if ((1 instanceof b$b) != null && (1 instanceof b$b) != 0) {
            // jump to target [offset 3]
        }
        boolean var8 = this.a.equals(1.a);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        boolean var12 = this.b.equals(1.b);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        boolean var16 = this.c.equals(1.c);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        boolean var20 = j.a(this.d, 1.d);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var25 = j.a(this.e, 0.e);
        return var25;
    }

    public final int hashCode() {
        int var1 = this.a.hashCode();
        int var2 = l.b(var1, 31, this.b);
        int var3 = l.b(var2, 31, this.c);
        int var4 = this.d.hashCode();
        int var5 = this.e.hashCode();
        return var5;
    }

    public final String toString() {
        new StringBuilder("ForeignKey{referenceTable='");
        StringBuilder var2 = new StringBuilder("ForeignKey{referenceTable='").append(this.a);
        StringBuilder var3 = new StringBuilder("ForeignKey{referenceTable='").append("', onDelete='");
        StringBuilder var4 = new StringBuilder("ForeignKey{referenceTable='").append(this.b);
        StringBuilder var5 = new StringBuilder("ForeignKey{referenceTable='").append(" +', onUpdate='");
        StringBuilder var6 = new StringBuilder("ForeignKey{referenceTable='").append(this.c);
        StringBuilder var7 = new StringBuilder("ForeignKey{referenceTable='").append("', columnNames=");
        StringBuilder var8 = new StringBuilder("ForeignKey{referenceTable='").append(this.d);
        StringBuilder var9 = new StringBuilder("ForeignKey{referenceTable='").append(", referenceColumnNames=");
        StringBuilder var10 = new StringBuilder("ForeignKey{referenceTable='").append(this.e);
        StringBuilder var11 = new StringBuilder("ForeignKey{referenceTable='").append(125);
        String var12 = new StringBuilder("ForeignKey{referenceTable='").toString();
        return var12;
    }
}
