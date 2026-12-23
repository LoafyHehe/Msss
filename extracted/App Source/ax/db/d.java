// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.db.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.db;

import java.nio.ByteBuffer;

public class d {

    private byte a;
    private byte b;
    boolean c;
    byte d;
    byte e;

    private d() {
        new Object();
        return;
    }

    public static d c(ByteBuffer p0) {
        new d();
        ByteBuffer var2 = p0.order(ByteOrder.LITTLE_ENDIAN);
        byte var3 = p0.get();
        new d().a = r2;
        new d().b = var3;
        byte var6 = p0.get();
        if (var6 != 128) {
            // jump to target [offset 4]
        }
        new d().c = 0;
        byte var11 = p0.get();
        new d().d = var11;
        byte var13 = p0.get();
        new d().e = var13;
        return new d();
    }

    public byte a() {
        return this.b;
    }

    public byte b() {
        return this.a;
    }

    public String toString() {
        new StringBuilder("ScsiInquiryResponse [peripheralQualifier=");
        StringBuilder var2 = new StringBuilder("ScsiInquiryResponse [peripheralQualifier=").append(this.a);
        StringBuilder var3 = new StringBuilder("ScsiInquiryResponse [peripheralQualifier=").append(", peripheralDeviceType=");
        StringBuilder var4 = new StringBuilder("ScsiInquiryResponse [peripheralQualifier=").append(this.b);
        StringBuilder var5 = new StringBuilder("ScsiInquiryResponse [peripheralQualifier=").append(", removableMedia=");
        StringBuilder var6 = new StringBuilder("ScsiInquiryResponse [peripheralQualifier=").append(this.c);
        StringBuilder var7 = new StringBuilder("ScsiInquiryResponse [peripheralQualifier=").append(", spcVersion=");
        StringBuilder var8 = new StringBuilder("ScsiInquiryResponse [peripheralQualifier=").append(this.d);
        StringBuilder var9 = new StringBuilder("ScsiInquiryResponse [peripheralQualifier=").append(", responseDataFormat=");
        String var10 = y5.l(new StringBuilder("ScsiInquiryResponse [peripheralQualifier="), this.e, "]");
        return var10;
    }
}
