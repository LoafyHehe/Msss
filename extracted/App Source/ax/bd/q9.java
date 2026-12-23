// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.k5;

public final class q9 {

    public k5 a;
    public Long b;
    public long c;
    public final e d;

    public q9(e p0) {
        super();
        this.d = p0;
        return;
    }

    public final k5 a(k5 p0, String p1) {
        String var1 = p0.t();
        List var2 = p0.q();
        e9 var3 = this.d.X.j0();
        n5 var4 = e9.q(p0, "_eid");
        if (var4 == null) {
        } else {
            Serializable var5 = e9.x(var4);
        }
        if (var5 != null) {
            boolean var6 = var1.equals("_ep");
            if (var6) {
                e9 var7 = this.d.X.j0();
                n5 var8 = e9.q(p0, "_en");
                if (var8 == null) {
                } else {
                    Serializable var9 = e9.x(var8);
                }
                boolean var10 = TextUtils.isEmpty(var9);
                if (var10) {
                    d3.m(this.d.q.o0);
                    this.d.q.o0.p0.b(var5, "Extra parameter without an event name. eventId");
                    return null;
                }
                if (this.a != null) {
                    if (this.b != null) {
                        long var11 = var5.longValue();
                        long var12 = this.b.longValue();
                        if (this.b != null) {
                        } else {
                        }
                    }
                }
                b9.T(this.d.X.Y);
                this.d.X.Y.i();
                this.d.X.Y.j();
                SQLiteDatabase var13 = this.d.X.Y.Z();
                String var14 = var5.toString();
                Cursor var15 = var13.rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", var14);
                boolean var16 = var15.moveToFirst();
                if (!var16) {
                    d3.m(this.d.X.Y.q.o0);
                    this.d.X.Y.q.o0.w0.a("Main event not found");
                    var15.close();
                } else {
                    byte[] var19 = var15.getBlob(0);
                    long var20 = var15.getLong(1);
                    Long var21 = Long.valueOf(var20, r16);
                    j5 var22 = k5.A();
                    c9 var23 = e9.Q(var22, var19);
                    g9 var24 = var23.i();
                    Pair var25 = Pair.create(var24, var21);
                    var15.close();
                    continue;
                    d3.m(this.d.X.Y.q.o0);
                    v1 var27 = w1.m(p1);
                    this.d.X.Y.q.o0.o0.d("Failed to merge main event. appId, eventId", var27, var5, var26);
                    var15.close();
                }
                d3.m(this.d.X.Y.q.o0);
                this.d.X.Y.q.o0.o0.b(var31, "Error selecting main event");
                if (var15 == null) { continue; }
                continue;
                if (0 != 0) {
                    if (0.first == null) {
                    } else {
                        this.a = 0.first;
                        long var32 = 0.second.longValue();
                        this.c = var32;
                        e9 var33 = this.d.X.j0();
                        Serializable var34 = e9.r(this.a, "_eid");
                        this.b = var34;
                        this.c = (this.c + -1L);
                        if (var34 <= 0) {
                            b9.T(this.d.X.Y);
                            this.d.X.Y.i();
                            d3.m(this.d.X.Y.q.o0);
                            this.d.X.Y.q.o0.w0.b(p1, "Clearing complex main event info. appId");
                            SQLiteDatabase var35 = this.d.X.Y.Z();
                            var35.execSQL("delete from main_event_params where app_id=?", var35);
                            d3.m(this.d.X.Y.q.o0);
                            this.d.X.Y.q.o0.o0.b(var36, "Error clearing complex main event");
                        } else {
                            b9.T(this.d.X.Y);
                            this.d.X.Y.B(p1, var5, this.c, r12, this.a);
                        }
                        ArrayList var37 = new ArrayList();
                        List var38 = this.a.q();
                        Iterator var39 = var38.iterator();
                        boolean var40 = var39.hasNext();
                        if (var40) {
                            Object var41 = var39.next();
                            e9 var42 = this.d.X.j0();
                            String var43 = var41.r();
                            n5 var44 = e9.q(p0, var43);
                            if (var44 != null) { continue; }
                            boolean var45 = var37.add(var41);
                            continue;
                        }
                        boolean var46 = var37.isEmpty();
                        if (!var46) {
                            boolean var47 = var37.addAll(var2);
                        } else {
                            d3.m(this.d.q.o0);
                            this.d.q.o0.p0.b(var9, "No unique parameters in main event. eventName");
                        }
                    }
                }
                d3.m(this.d.q.o0);
                this.d.q.o0.p0.c("Extra parameter without existing main event. eventName, eventId", var9, var5);
                return null;
                if (var15 != null) {
                    var15.close();
                }
                throw var17;
            }
            this.b = var5;
            this.a = p0;
            e9 var48 = this.d.X.j0();
            Long var49 = Long.valueOf(0L, r18);
            n5 var50 = e9.q(p0, "_epc");
            if (var50 == null) {
            } else {
                Serializable var51 = e9.x(var50);
            }
            if (var51 == null) {
            } else {
            }
            long var52 = var51.longValue();
            this.c = var52;
            if (var51 <= 0) {
                d3.m(this.d.q.o0);
                this.d.q.o0.p0.b(var1, "Complex event with zero extra param count. eventName");
            } else {
                b9.T(this.d.X.Y);
                this.d.X.Y.B(p1, var5, this.c, var6, p0);
            }
        }
        c9 var53 = p0.k();
        var53.g();
        var53.X.G(var1);
        var53.g();
        var53.X.E();
        var53.g();
        var53.X.D(var2);
        g9 var54 = var53.i();
        return var54;
    }
}
