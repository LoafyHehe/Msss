# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 2 annotations • max 3 registers

.class public final Lax/c0/a$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final c:Lax/c0/a$b;

.field public static final d:Lax/c0/a$b;


# instance fields
.field public final a:Z

.field public final b:Ljava/lang/Throwable;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    #@0
    .line 1
    sget-boolean v0, Lax/c0/a;->Z:Z

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    #@5
    .line 6
    sput-object v1, Lax/c0/a$b;->d:Lax/c0/a$b;

    .line 7
    #@7
    .line 8
    sput-object v1, Lax/c0/a$b;->c:Lax/c0/a$b;

    .line 9
    #@9
    .line 10
    return-void

    #@a
    .line 11
    :cond_0
    new-instance v0, Lax/c0/a$b;

    .line 12
    #@c
    .line 13
    const/4 v2, 0x0

    #@d
    .line 14
    invoke-direct {v0, v2, v1}, Lax/c0/a$b;-><init>(ZLjava/lang/Throwable;)V

    .line 15
    .line 16
    #@10
    .line 17
    sput-object v0, Lax/c0/a$b;->d:Lax/c0/a$b;

    .line 18
    #@12
    .line 19
    new-instance v0, Lax/c0/a$b;

    .line 20
    #@14
    .line 21
    const/4 v2, 0x1

    #@15
    .line 22
    invoke-direct {v0, v2, v1}, Lax/c0/a$b;-><init>(ZLjava/lang/Throwable;)V

    .line 23
    .line 24
    #@18
    .line 25
    sput-object v0, Lax/c0/a$b;->c:Lax/c0/a$b;

    .line 26
    #@1a
    .line 27
    return-void
.end method

.method public constructor <init>(ZLjava/lang/Throwable;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-boolean p1, p0, Lax/c0/a$b;->a:Z

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c0/a$b;->b:Ljava/lang/Throwable;

    .line 7
    #@7
    .line 8
    return-void
.end method
