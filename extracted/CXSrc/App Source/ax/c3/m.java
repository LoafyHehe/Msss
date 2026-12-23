# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 3 registers

.class public final synthetic Lax/c3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/mf/u;


# instance fields
.field public final synthetic X:Lax/o2/f$a;

.field public final synthetic q:Ljava/lang/Class;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;Lax/o2/f$a;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/c3/m;->q:Ljava/lang/Class;

    #@5
    iput-object p2, p0, Lax/c3/m;->X:Lax/o2/f$a;

    #@7
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/m;->q:Ljava/lang/Class;

    #@2
    iget-object v1, p0, Lax/c3/m;->X:Lax/o2/f$a;

    #@4
    invoke-static {v0, v1}, Lax/c3/r$a;->a(Ljava/lang/Class;Lax/o2/f$a;)Lax/c3/d0$a;

    #@7
    move-result-object v0

    #@8
    return-object v0
.end method
