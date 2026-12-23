# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/ag/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p3, p0, Lax/ag/q;->q:B

    #@2
    iput-object p1, p0, Lax/ag/q;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/ag/q;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    #@0
    .line 1
    iget-byte v0, p0, Lax/ag/q;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/ag/q;->Y:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/ag/q;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v2, Lax/u2/i$a;

    .line 11
    #@b
    .line 12
    check-cast v1, Lax/s2/b;

    .line 13
    #@d
    .line 14
    invoke-static {v2, v1}, Lax/u2/i$a;->d(Lax/u2/i$a;Lax/s2/b;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void

    #@11
    .line 18
    :pswitch_0
    check-cast v2, Lax/t2/y0;

    .line 19
    #@13
    .line 20
    check-cast v1, Landroid/media/metrics/NetworkEvent;

    .line 21
    #@15
    .line 22
    invoke-static {v2, v1}, Lax/t2/y0;->B0(Lax/t2/y0;Landroid/media/metrics/NetworkEvent;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :pswitch_1
    check-cast v2, Ljava/util/Map$Entry;

    .line 27
    #@1b
    .line 28
    check-cast v1, Lax/wg/a;

    .line 29
    #@1d
    .line 30
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v0

    #@21
    .line 34
    check-cast v0, Lax/wg/b;

    .line 35
    #@23
    .line 36
    invoke-interface {v0, v1}, Lax/wg/b;->a(Lax/wg/a;)V

    .line 37
    .line 38
    #@26
    .line 39
    const/4 v0, 0x0

    #@27
    .line 40
    throw v0

    #@28
    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
