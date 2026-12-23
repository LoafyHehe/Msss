# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 3 registers

.class public final synthetic Lax/b2/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/savedstate/a$b;


# instance fields
.field public final synthetic a:B

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p2, p0, Lax/b2/m;->a:B

    #@2
    iput-object p1, p0, Lax/b2/m;->b:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/b2/m;->a:B

    #@2
    iget-object v1, p0, Lax/b2/m;->b:Ljava/lang/Object;

    #@4
    packed-switch v0, :pswitch_data_0

    #@7
    check-cast v1, Landroidx/activity/ComponentActivity;

    #@9
    invoke-static {v1}, Landroidx/activity/ComponentActivity;->C(Landroidx/activity/ComponentActivity;)Landroid/os/Bundle;

    #@c
    move-result-object v0

    #@d
    return-object v0

    #@e
    :pswitch_0
    check-cast v1, Landroidx/lifecycle/m;

    #@10
    invoke-static {v1}, Landroidx/lifecycle/m;->a(Landroidx/lifecycle/m;)Landroid/os/Bundle;

    #@13
    move-result-object v0

    #@14
    return-object v0

    #@15
    nop

    #@16
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
