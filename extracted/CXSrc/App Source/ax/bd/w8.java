# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 4 registers

.class public final Lax/bd/w8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/xc/d0;


# instance fields
.field public final X:Ljava/lang/Object;

.field public final q:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lax/xc/u3;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/w8;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/w8;->X:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lax/xc/o1;)V
    .locals 0

    #@0
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/bd/w8;->X:Ljava/lang/Object;

    #@5
    iput-object p2, p0, Lax/bd/w8;->q:Ljava/lang/Object;

    #@7
    return-void
.end method


# virtual methods
.method public a(Lax/xc/p;)Lax/xc/u3;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/w8;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/xc/u3;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/xc/u3;->c()Lax/xc/u3;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    iget-object v1, p0, Lax/bd/w8;->X:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    check-cast v1, Ljava/lang/String;

    .line 12
    #@c
    .line 13
    invoke-virtual {v0, v1, p1}, Lax/xc/u3;->f(Ljava/lang/String;Lax/xc/p;)V

    .line 14
    .line 15
    #@f
    .line 16
    return-object v0
.end method
