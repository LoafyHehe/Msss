# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bg/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic Z:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p4, p0, Lax/bg/j;->q:B

    #@2
    iput-object p1, p0, Lax/bg/j;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bg/j;->Y:Ljava/lang/Object;

    #@6
    iput-object p3, p0, Lax/bg/j;->Z:Ljava/lang/Object;

    #@8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@b
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-byte v0, p0, Lax/bg/j;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bg/j;->Z:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bg/j;->Y:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    iget-object v3, p0, Lax/bg/j;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    #@b
    .line 12
    check-cast v3, Lax/n/e;

    .line 13
    #@d
    .line 14
    check-cast v2, Lcom/alphainventor/filemanager/file/k;

    .line 15
    #@f
    .line 16
    check-cast v1, Ljava/util/List;

    .line 17
    #@11
    .line 18
    invoke-static {v3, v2, v1}, Lax/d7/q1;->E(Lax/n/e;Lcom/alphainventor/filemanager/file/k;Ljava/util/List;)V

    .line 19
    .line 20
    #@14
    .line 21
    return-void

    #@15
    .line 22
    :pswitch_0
    check-cast v3, Lax/bg/o;

    .line 23
    #@17
    .line 24
    check-cast v2, Ljava/lang/Runnable;

    .line 25
    #@19
    .line 26
    check-cast v1, Lax/bg/p$a;

    .line 27
    #@1b
    .line 28
    iget-object v0, v3, Lax/bg/o;->q:Ljava/util/concurrent/ExecutorService;

    .line 29
    #@1d
    .line 30
    new-instance v3, Lax/bg/e;

    .line 31
    #@1f
    .line 32
    const/4 v4, 0x0

    #@20
    .line 33
    invoke-direct {v3, v2, v1, v4}, Lax/bg/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 34
    .line 35
    #@23
    .line 36
    invoke-interface {v0, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    #@26
    .line 39
    return-void

    #@27
    .line 40
    nop

    #@28
    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
