# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 5 methods • 0 annotations • max 3 registers

.class public final synthetic Lax/c3/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/k3/r;


# instance fields
.field public final synthetic X:Lax/j2/s;

.field public final synthetic q:Lax/c3/r;


# direct methods
.method public synthetic constructor <init>(Lax/c3/r;Lax/j2/s;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/c3/l;->q:Lax/c3/r;

    #@5
    iput-object p2, p0, Lax/c3/l;->X:Lax/j2/s;

    #@7
    return-void
.end method


# virtual methods
.method public final a(Lax/h4/q$a;)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public final b(I)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public final g(Z)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public final h(Landroid/net/Uri;Ljava/util/Map;)[Lax/k3/n;
    .locals 0

    #@0
    .line 1
    iget-object p1, p0, Lax/c3/l;->q:Lax/c3/r;

    .line 2
    #@2
    .line 3
    iget-object p2, p0, Lax/c3/l;->X:Lax/j2/s;

    .line 4
    #@4
    .line 5
    invoke-static {p1, p2}, Lax/c3/r;->h(Lax/c3/r;Lax/j2/s;)[Lax/k3/n;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object p1

    #@8
    .line 9
    return-object p1
.end method
