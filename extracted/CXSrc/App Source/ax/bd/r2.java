# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/bd/r2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lax/bd/u2;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lax/bd/u2;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/r2;->a:Lax/bd/u2;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/r2;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final synthetic call()Ljava/lang/Object;
    .locals 4

    #@0
    .line 1
    new-instance v0, Lax/xc/ie;

    .line 2
    #@2
    .line 3
    new-instance v1, Lax/bd/t2;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/r2;->a:Lax/bd/u2;

    .line 6
    #@6
    .line 7
    iget-object v3, p0, Lax/bd/r2;->b:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    invoke-direct {v1, v2, v3}, Lax/bd/t2;-><init>(Lax/bd/u2;Ljava/lang/String;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/xc/ie;-><init>(Lax/bd/t2;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-object v0
.end method
