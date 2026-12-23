# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 3 registers

.class public final Lax/bd/e3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lax/bd/e4;


# direct methods
.method public constructor <init>(Lax/bd/e4;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/e3;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p1, p0, Lax/bd/e3;->b:Lax/bd/e4;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e3;->b:Lax/bd/e4;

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
    iget-object v1, p0, Lax/bd/e3;->a:Ljava/lang/String;

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, v1}, Lax/bd/v;->f0(Ljava/lang/String;)Ljava/util/List;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    return-object v0
.end method
