# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 0 annotations • max 1 registers

.class public final Lax/b6/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    const-string v0, "WorkConstraintsTracker"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/w5/g;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    sput-object v0, Lax/b6/e;->a:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    return-void
.end method
