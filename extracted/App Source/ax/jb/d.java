// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jb.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jb;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbRequest;
import java.nio.ByteBuffer;

class d implements b {

    private UsbDeviceConnection a;
    private UsbRequest b;
    private UsbRequest c;
    private ByteBuffer d;

    public d(UsbDeviceConnection p0, UsbEndpoint p1, UsbEndpoint p2) {
        new Object();
        ByteBuffer var2 = ByteBuffer.allocate(131072);
        new Object().d = var2;
        new Object().a = p0;
        new UsbRequest();
        boolean var6 = new UsbRequest().initialize(p0, p1);
        new Object().b = new UsbRequest();
        new UsbRequest();
        boolean var9 = new UsbRequest().initialize(p0, p2);
        new Object().c = new UsbRequest();
        return;
    }

    public int a(ByteBuffer p0) {
        int var1 = p0.remaining();
        Buffer var2 = this.d.clear();
        Buffer var3 = this.d.limit(var1);
        boolean var4 = this.c.queue(this.d, var1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 50]
        }
        UsbRequest var8 = this.a.requestWait();
        if (var8 != this.c) {
            // jump to target [offset 22]
        }
        Buffer var12 = this.d.flip();
        ByteBuffer var13 = p0.put(this.d);
        int var14 = this.d.limit();
        return var14;
        new StringBuilder(this.d);
        StringBuilder var17 = new StringBuilder(this.d).append(var8);
        String var18 = new StringBuilder(this.d).toString();
        new IOException(var18);
        throw new IOException(var18);
        new IOException("Error queueing request.");
        throw new IOException("Error queueing request.");
        throw new IOException("Error queueing request.");
    }

    public int b(ByteBuffer p0) {
        int var1 = p0.remaining();
        int var2 = p0.position();
        Buffer var3 = this.d.clear();
        ByteBuffer var4 = this.d.put(p0);
        boolean var5 = this.b.queue(this.d, var1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 50]
        }
        UsbRequest var9 = this.a.requestWait();
        if (var9 != this.b) {
            // jump to target [offset 22]
        }
        int var13 = this.d.position();
        Buffer var14 = p0.position(var2);
        int var15 = this.d.position();
        return var15;
        new StringBuilder(var13);
        StringBuilder var18 = new StringBuilder(var13).append(var9);
        String var19 = new StringBuilder(var13).toString();
        new IOException(var19);
        throw new IOException(var19);
        new IOException("Error queueing request.");
        throw new IOException("Error queueing request.");
        throw new IOException("Error queueing request.");
    }
}
