# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 3 registers

.class public final synthetic Lax/c3/k1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/mf/f;


# instance fields
.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/c3/k1;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-byte v0, p0, Lax/c3/k1;->q:B

    #@2
    packed-switch v0, :pswitch_data_0

    #@5
    check-cast p1, Lax/l2/a;

    #@7
    invoke-virtual {p1}, Lax/l2/a;->d()Landroid/os/Bundle;

    #@a
    move-result-object p1

    #@b
    return-object p1

    #@c
    :pswitch_0
    check-cast p1, Lax/j2/k0;

    #@e
    invoke-virtual {p1}, Lax/j2/k0;->g()Landroid/os/Bundle;

    #@11
    move-result-object p1

    #@12
    return-object p1

    #@13
    nop

    #@14
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
