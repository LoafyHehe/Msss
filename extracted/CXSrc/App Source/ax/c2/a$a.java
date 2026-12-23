# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 2 annotations • max 1 registers

.class public final Lax/c2/a$a;
.super Lax/c2/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:Lax/c2/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c2/a$a;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/c2/a;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/c2/a$a;->b:Lax/c2/a$a;

    .line 7
    #@7
    .line 8
    return-void
.end method
