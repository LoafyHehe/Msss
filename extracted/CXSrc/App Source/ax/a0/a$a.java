# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 3 annotations • max 3 registers

.class public final Lax/a0/a$a;
.super Ljava/util/AbstractSet;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/a0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractSet<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic q:Lax/a0/a;


# direct methods
.method public constructor <init>(Lax/a0/a;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/a0/a$a;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    #@0
    .line 1
    new-instance v0, Lax/a0/a$d;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a0/a$a;->q:Lax/a0/a;

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Lax/a0/a$d;-><init>(Lax/a0/a;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method public final size()I
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$a;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    iget v0, v0, Lax/a0/s;->Y:I

    .line 4
    #@4
    .line 5
    return v0
.end method
