# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 2 registers

.class public abstract Lax/b2/q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/HashMap;

.field public final b:Ljava/util/LinkedHashSet;

.field public volatile c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/b2/q;->a:Ljava/util/HashMap;

    .line 10
    #@a
    .line 11
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 12
    #@c
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object v0, p0, Lax/b2/q;->b:Ljava/util/LinkedHashSet;

    .line 17
    #@11
    .line 18
    const/4 v0, 0x0

    #@12
    .line 19
    iput-boolean v0, p0, Lax/b2/q;->c:Z

    .line 20
    #@14
    .line 21
    return-void
.end method

.method public static a(Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    instance-of v0, p0, Ljava/io/Closeable;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    :try_start_0
    check-cast p0, Ljava/io/Closeable;

    .line 6
    #@6
    .line 7
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    #@9
    .line 10
    return-void

    #@a
    .line 11
    :catch_0
    move-exception p0

    #@b
    .line 12
    invoke-static {p0}, Lax/d0/g;->j(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    #@e
    .line 15
    :cond_0
    return-void
.end method


# virtual methods
.method public b()V
    .locals 0

    #@0
    .line 1
    return-void
.end method
