# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 2 annotations • max 3 registers

.class public final Lax/c0/a$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/lang/Throwable;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    #@0
    .line 1
    new-instance v0, Lax/c0/a$c;

    .line 2
    #@2
    .line 3
    new-instance v1, Lax/c0/a$c$a;

    .line 4
    #@4
    .line 5
    const-string v2, "Failure occurred while trying to finish a future."

    .line 6
    #@6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-direct {v0, v1}, Lax/c0/a$c;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    #@c
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    sget-boolean v0, Lax/c0/a;->Z:Z

    .line 5
    #@5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/c0/a$c;->a:Ljava/lang/Throwable;

    .line 10
    #@a
    .line 11
    return-void
.end method
