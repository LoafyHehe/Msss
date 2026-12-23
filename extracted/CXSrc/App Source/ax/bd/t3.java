# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 4 registers

.class public final Lax/bd/t3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lax/bd/e4;


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/h0;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/t3;->a:Lax/bd/e4;

    .line 5
    #@5
    .line 6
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
    iget-object v0, p0, Lax/bd/t3;->a:Lax/bd/e4;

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
    iget-object v0, v0, Lax/bd/b9;->q0:Lax/bd/f6;

    .line 9
    #@9
    .line 10
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 14
    .line 15
    #@f
    .line 16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 17
    #@11
    .line 18
    const-string v1, "Unexpected call on client side"

    .line 19
    #@13
    .line 20
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    #@16
    .line 23
    throw v0
.end method
