# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 1 methods • 3 annotations • max 4 registers

.class final Lax/c3/h$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lax/c3/d0;

.field public final b:Lax/c3/d0$c;

.field public final c:Lax/c3/h$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/c3/h<",
            "TT;>.a;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/c3/d0;Lax/c3/d0$c;Lax/c3/h$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/c3/d0;",
            "Lax/c3/d0$c;",
            "Lax/c3/h<",
            "TT;>.a;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/h$b;->a:Lax/c3/d0;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c3/h$b;->b:Lax/c3/d0$c;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/c3/h$b;->c:Lax/c3/h$a;

    .line 9
    #@9
    .line 10
    return-void
.end method
