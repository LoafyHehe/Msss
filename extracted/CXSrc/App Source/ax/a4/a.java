# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 10 registers

.class public final Lax/a4/a;
.super Lax/a4/b;
.source "SourceFile"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:[B


# direct methods
.method private constructor <init>(J[BJ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/a4/b;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-wide p4, p0, Lax/a4/a;->a:J

    .line 5
    #@5
    .line 6
    iput-wide p1, p0, Lax/a4/a;->b:J

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/a4/a;->c:[B

    .line 9
    #@9
    .line 10
    return-void
.end method

.method public static d(Lax/m2/a0;IJ)Lax/a4/a;
    .locals 6

    #@0
    .line 1
    invoke-virtual {p0}, Lax/m2/a0;->O()J

    .line 2
    .line 3
    #@3
    .line 4
    move-result-wide v1

    #@4
    .line 5
    add-int/lit8 p1, p1, -0x4

    .line 6
    #@6
    .line 7
    new-array v3, p1, [B

    .line 8
    #@8
    .line 9
    const/4 v0, 0x0

    #@9
    .line 10
    invoke-virtual {p0, v3, v0, p1}, Lax/m2/a0;->q([BII)V

    .line 11
    .line 12
    #@c
    .line 13
    new-instance v0, Lax/a4/a;

    .line 14
    #@e
    .line 15
    move-wide v4, p2

    #@f
    .line 16
    invoke-direct/range {v0 .. v5}, Lax/a4/a;-><init>(J[BJ)V

    .line 17
    .line 18
    #@12
    .line 19
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 4

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    const-string v1, "SCTE-35 PrivateCommand { ptsAdjustment="

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    iget-wide v1, p0, Lax/a4/a;->a:J

    .line 9
    #@9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    #@c
    .line 13
    const-string v1, ", identifier= "

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    #@11
    .line 18
    iget-wide v1, p0, Lax/a4/a;->b:J

    .line 19
    #@13
    .line 20
    const-string v3, " }"

    .line 21
    #@15
    .line 22
    invoke-static {v0, v1, v2, v3}, Lax/ag/a0;->b(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v0

    #@19
    .line 26
    return-object v0
.end method
