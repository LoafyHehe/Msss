# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 5 methods • 0 annotations • max 3 registers

.class public abstract Lax/a4/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/j2/y$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Lax/j2/s;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return-object v0
.end method

.method public final b(Lax/j2/x$b;)V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final c()[B
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    const-string v1, "SCTE-35 splice command: type="

    .line 10
    #@a
    .line 11
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    return-object v0
.end method
