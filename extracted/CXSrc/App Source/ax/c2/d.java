# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 1 methods • 1 annotations • max 3 registers

.class public final Lax/c2/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lax/b2/q;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lax/wp/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/wp/l<",
            "Lax/c2/a;",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;Lax/wp/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lax/wp/l<",
            "-",
            "Lax/c2/a;",
            "+TT;>;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c2/d;->a:Ljava/lang/Class;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c2/d;->b:Lax/wp/l;

    .line 7
    #@7
    .line 8
    return-void
.end method
