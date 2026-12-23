# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/bd/h7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Landroidx/work/Worker;Lax/h6/c;)V
    .locals 0

    #@0
    .line 1
    const/4 p1, 0x2

    #@1
    .line 2
    iput-byte p1, p0, Lax/bd/h7;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/h7;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(Lax/bd/d1;B)V
    .locals 0

    #@0
    .line 10
    iput-byte p2, p0, Lax/bd/h7;->q:B

    #@2
    iput-object p1, p0, Lax/bd/h7;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/h7;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/h7;->X:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    #@7
    .line 8
    :try_start_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    #@9
    .line 10
    const-string v2, "Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`"

    .line 11
    #@b
    .line 12
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    #@e
    .line 15
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@f
    .line 16
    :catchall_0
    move-exception v0

    #@10
    .line 17
    check-cast v1, Lax/h6/c;

    .line 18
    #@12
    .line 19
    invoke-virtual {v1, v0}, Lax/h6/c;->j(Ljava/lang/Throwable;)Z

    .line 20
    .line 21
    #@15
    .line 22
    return-void

    #@16
    .line 23
    :pswitch_0
    check-cast v1, Lax/bd/z5;

    .line 24
    #@18
    .line 25
    invoke-virtual {v1}, Lax/bd/z5;->E()V

    .line 26
    .line 27
    #@1b
    .line 28
    return-void

    #@1c
    .line 29
    :pswitch_1
    check-cast v1, Lax/bd/k7;

    .line 30
    #@1e
    .line 31
    invoke-virtual {v1}, Lax/bd/k7;->o()V

    .line 32
    .line 33
    #@21
    .line 34
    return-void

    #@22
    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
