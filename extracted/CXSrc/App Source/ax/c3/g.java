# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/c3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/d0$c;


# instance fields
.field public final synthetic a:Lax/c3/h;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lax/c3/h;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/c3/g;->a:Lax/c3/h;

    #@5
    iput-object p2, p0, Lax/c3/g;->b:Ljava/lang/Object;

    #@7
    return-void
.end method


# virtual methods
.method public final a(Lax/c3/d0;Lax/j2/i0;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/g;->a:Lax/c3/h;

    #@2
    iget-object v1, p0, Lax/c3/g;->b:Ljava/lang/Object;

    #@4
    invoke-static {v0, v1, p1, p2}, Lax/c3/h;->D(Lax/c3/h;Ljava/lang/Object;Lax/c3/d0;Lax/j2/i0;)V

    #@7
    return-void
.end method
