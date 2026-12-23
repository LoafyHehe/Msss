# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bd/c3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/b6;


# instance fields
.field public final synthetic a:Lax/bd/d3;


# direct methods
.method public synthetic constructor <init>(Lax/bd/d3;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/c3;->a:Lax/bd/d3;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final synthetic b(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V
    .locals 0

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/c3;->a:Lax/bd/d3;

    .line 2
    #@2
    .line 3
    invoke-virtual {p1, p2, p3, p4}, Lax/bd/d3;->i(ILjava/lang/Throwable;[B)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method
