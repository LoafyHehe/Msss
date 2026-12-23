# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 4 registers

.class public final Lax/bd/w3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lax/bd/l9;

.field public final synthetic b:Landroid/os/Bundle;

.field public final synthetic c:Lax/bd/e4;


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/l9;Landroid/os/Bundle;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/w3;->a:Lax/bd/l9;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/w3;->b:Landroid/os/Bundle;

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/bd/w3;->c:Lax/bd/e4;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final synthetic call()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/w3;->c:Lax/bd/e4;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v1, p0, Lax/bd/w3;->a:Lax/bd/l9;

    .line 9
    #@9
    .line 10
    iget-object v2, p0, Lax/bd/w3;->b:Landroid/os/Bundle;

    .line 11
    #@b
    .line 12
    invoke-virtual {v0, v2, v1}, Lax/bd/b9;->c0(Landroid/os/Bundle;Lax/bd/l9;)Ljava/util/List;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v0

    #@f
    .line 16
    return-object v0
.end method
