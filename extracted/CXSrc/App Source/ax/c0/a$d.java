# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 2 annotations • max 3 registers

.class public final Lax/c0/a$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# static fields
.field public static final d:Lax/c0/a$d;


# instance fields
.field public final a:Ljava/lang/Runnable;

.field public final b:Ljava/util/concurrent/Executor;

.field public c:Lax/c0/a$d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/c0/a$d;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1, v1}, Lax/c0/a$d;-><init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/c0/a$d;->d:Lax/c0/a$d;

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c0/a$d;->a:Ljava/lang/Runnable;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c0/a$d;->b:Ljava/util/concurrent/Executor;

    .line 7
    #@7
    .line 8
    return-void
.end method
