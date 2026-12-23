# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 1 methods • 0 annotations • max 5 registers

.class public final Lax/bd/o8;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/Map;

.field public final c:Lax/bd/i6;

.field public final d:Lax/xc/g6;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Lax/bd/i6;Lax/xc/g6;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/o8;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/o8;->b:Ljava/util/Map;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/o8;->c:Lax/bd/i6;

    .line 9
    #@9
    .line 10
    iput-object p4, p0, Lax/bd/o8;->d:Lax/xc/g6;

    .line 11
    #@b
    .line 12
    return-void
.end method
