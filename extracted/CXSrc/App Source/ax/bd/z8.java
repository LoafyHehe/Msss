# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 1 methods • 0 annotations • max 3 registers

.class public final Lax/bd/z8;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:J


# direct methods
.method public constructor <init>(Lax/bd/b9;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/z8;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    invoke-virtual {p1}, Lax/bd/b9;->g()Lax/nc/c;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    #@c
    .line 13
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    .line 15
    #@f
    .line 16
    move-result-wide p1

    #@10
    .line 17
    iput-wide p1, p0, Lax/bd/z8;->b:J

    .line 18
    #@12
    .line 19
    return-void
.end method
