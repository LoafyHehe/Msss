// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jb.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jb;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import java.nio.ByteBuffer;

class a implements b {

    private UsbDeviceConnection a;
    private UsbEndpoint b;
    private UsbEndpoint c;

    public a(UsbDeviceConnection p0, UsbEndpoint p1, UsbEndpoint p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    public int a(ByteBuffer p0) {
        byte[] var1 = p0.array();
        int var2 = p0.position();
        int var3 = p0.remaining();
        int var4 = this.a.bulkTransfer(this.c, var1, var2, var3, 5000);
        if (var4 < 0) {
            // jump to target [offset 11]
        }
        int var8 = p0.position();
        Buffer var9 = p0.position(var8);
        return var4;
        e.g("Could not read from device, result == -1");
        return 0;
    }

    public int b(ByteBuffer p0) {
        byte[] var1 = p0.array();
        int var2 = p0.position();
        int var3 = p0.remaining();
        int var4 = this.a.bulkTransfer(this.b, var1, var2, var3, 5000);
        if (var4 == -1) {
            // jump to target [offset 11]
        }
        int var8 = p0.position();
        Buffer var9 = p0.position(var8);
        return var4;
        e.g("Could not write to device, result == -1");
        return 0;
    }
}
