# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 3 annotations • max 3 registers

.class public final Lax/a0/b$a;
.super Lax/a0/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/a0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/a0/e<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final synthetic Z:Lax/a0/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/a0/b<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/a0/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    #@0
    .line 1
    iput-object p1, p0, Lax/a0/b$a;->Z:Lax/a0/b;

    .line 2
    #@2
    .line 3
    iget p1, p1, Lax/a0/b;->Y:I

    .line 4
    #@4
    .line 5
    invoke-direct {p0, p1}, Lax/a0/e;-><init>(I)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/b$a;->Z:Lax/a0/b;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    aget-object p1, v0, p1

    .line 6
    #@6
    .line 7
    return-object p1
.end method

.method public final b(I)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/b$a;->Z:Lax/a0/b;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/a0/b;->g(I)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method
