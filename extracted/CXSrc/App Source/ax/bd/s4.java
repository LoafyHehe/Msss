# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 3 registers

.class public final synthetic Lax/bd/s4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/d1;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/q6;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/s4;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/bd/s4;->X:Lax/bd/d1;

    .line 11
    #@b
    .line 12
    return-void
.end method

.method public synthetic constructor <init>(Lax/bd/z5;)V
    .locals 1

    #@0
    const/4 v0, 0x0

    #@1
    iput-byte v0, p0, Lax/bd/s4;->q:B

    #@3
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p1, p0, Lax/bd/s4;->X:Lax/bd/d1;

    #@8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/s4;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/s4;->X:Lax/bd/d1;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/bd/q6;

    .line 9
    #@9
    .line 10
    const/4 v1, 0x0

    #@a
    .line 11
    iput-object v1, v0, Lax/bd/q6;->s0:Lax/bd/j6;

    .line 12
    #@c
    .line 13
    return-void

    #@d
    .line 14
    :pswitch_0
    iget-object v0, p0, Lax/bd/s4;->X:Lax/bd/d1;

    .line 15
    #@f
    .line 16
    check-cast v0, Lax/bd/z5;

    .line 17
    #@11
    .line 18
    invoke-virtual {v0}, Lax/bd/z5;->E()V

    .line 19
    .line 20
    #@14
    .line 21
    return-void

    #@15
    .line 22
    nop

    #@16
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
