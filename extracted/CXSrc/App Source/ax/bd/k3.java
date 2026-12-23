# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/bd/k3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lax/bd/e4;


# direct methods
.method public constructor <init>(Lax/bd/e4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/k3;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/k3;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/k3;->c:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/bd/k3;->d:Lax/bd/e4;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/k3;->d:Lax/bd/e4;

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
    iget-object v0, v0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 9
    #@9
    .line 10
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object v1, p0, Lax/bd/k3;->b:Ljava/lang/String;

    .line 14
    #@e
    .line 15
    iget-object v2, p0, Lax/bd/k3;->c:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    iget-object v3, p0, Lax/bd/k3;->a:Ljava/lang/String;

    .line 18
    #@12
    .line 19
    invoke-virtual {v0, v3, v1, v2}, Lax/bd/v;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v0

    #@16
    .line 23
    return-object v0
.end method
