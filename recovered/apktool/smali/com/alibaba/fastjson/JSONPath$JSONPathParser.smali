.class Lcom/alibaba/fastjson/JSONPath$JSONPathParser;
.super Ljava/lang/Object;
.source "JSONPath.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/alibaba/fastjson/JSONPath;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "JSONPathParser"
.end annotation


# instance fields
.field private ch:C

.field private level:I

.field private final path:Ljava/lang/String;

.field private pos:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .param p1, "path"    # Ljava/lang/String;

    .prologue
    .line 307
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 308
    iput-object p1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    .line 309
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 310
    return-void
.end method

.method static isDigitFirst(C)Z
    .locals 1
    .param p0, "ch"    # C

    .prologue
    .line 756
    const/16 v0, 0x2d

    if-eq p0, v0, :cond_0

    const/16 v0, 0x2b

    if-eq p0, v0, :cond_0

    const/16 v0, 0x30

    if-lt p0, v0, :cond_1

    const/16 v0, 0x39

    if-gt p0, v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method


# virtual methods
.method accept(C)V
    .locals 3
    .param p1, "expect"    # C

    .prologue
    .line 872
    iget-char v0, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    if-eq v0, p1, :cond_0

    .line 873
    new-instance v0, Lcom/alibaba/fastjson/JSONPathException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "expect \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ", but \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "\'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONPathException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 876
    :cond_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v0

    if-nez v0, :cond_1

    .line 877
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 879
    :cond_1
    return-void
.end method

.method buildArraySegement(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONPath$Segement;
    .locals 22
    .param p1, "indexText"    # Ljava/lang/String;

    .prologue
    .line 906
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v9

    .line 907
    .local v9, "indexTextLen":I
    const/16 v19, 0x0

    move-object/from16 v0, p1

    move/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v6

    .line 908
    .local v6, "firstChar":C
    add-int/lit8 v19, v9, -0x1

    move-object/from16 v0, p1

    move/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v13

    .line 910
    .local v13, "lastChar":C
    const/16 v19, 0x2c

    move-object/from16 v0, p1

    move/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v4

    .line 912
    .local v4, "commaIndex":I
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v19

    const/16 v20, 0x2

    move/from16 v0, v19

    move/from16 v1, v20

    if-le v0, v1, :cond_2

    const/16 v19, 0x27

    move/from16 v0, v19

    if-ne v6, v0, :cond_2

    const/16 v19, 0x27

    move/from16 v0, v19

    if-ne v13, v0, :cond_2

    .line 914
    const/16 v19, -0x1

    move/from16 v0, v19

    if-ne v4, v0, :cond_0

    .line 915
    const/16 v19, 0x1

    add-int/lit8 v20, v9, -0x1

    move-object/from16 v0, p1

    move/from16 v1, v19

    move/from16 v2, v20

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v14

    .line 916
    .local v14, "propertyName":Ljava/lang/String;
    new-instance v19, Lcom/alibaba/fastjson/JSONPath$PropertySegement;

    move-object/from16 v0, v19

    invoke-direct {v0, v14}, Lcom/alibaba/fastjson/JSONPath$PropertySegement;-><init>(Ljava/lang/String;)V

    .line 982
    .end local v14    # "propertyName":Ljava/lang/String;
    :goto_0
    return-object v19

    .line 919
    :cond_0
    const-string v19, ","

    move-object/from16 v0, p1

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v11

    .line 920
    .local v11, "indexesText":[Ljava/lang/String;
    array-length v0, v11

    move/from16 v19, v0

    move/from16 v0, v19

    new-array v15, v0, [Ljava/lang/String;

    .line 921
    .local v15, "propertyNames":[Ljava/lang/String;
    const/4 v7, 0x0

    .local v7, "i":I
    :goto_1
    array-length v0, v11

    move/from16 v19, v0

    move/from16 v0, v19

    if-ge v7, v0, :cond_1

    .line 922
    aget-object v12, v11, v7

    .line 923
    .local v12, "indexesTextItem":Ljava/lang/String;
    const/16 v19, 0x1

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v20

    add-int/lit8 v20, v20, -0x1

    move/from16 v0, v19

    move/from16 v1, v20

    invoke-virtual {v12, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v19

    aput-object v19, v15, v7

    .line 921
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    .line 926
    .end local v12    # "indexesTextItem":Ljava/lang/String;
    :cond_1
    new-instance v19, Lcom/alibaba/fastjson/JSONPath$MultiPropertySegement;

    move-object/from16 v0, v19

    invoke-direct {v0, v15}, Lcom/alibaba/fastjson/JSONPath$MultiPropertySegement;-><init>([Ljava/lang/String;)V

    goto :goto_0

    .line 929
    .end local v7    # "i":I
    .end local v11    # "indexesText":[Ljava/lang/String;
    .end local v15    # "propertyNames":[Ljava/lang/String;
    :cond_2
    const/16 v19, 0x3a

    move-object/from16 v0, p1

    move/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v3

    .line 930
    .local v3, "colonIndex":I
    const/16 v19, -0x1

    move/from16 v0, v19

    if-ne v4, v0, :cond_3

    const/16 v19, -0x1

    move/from16 v0, v19

    if-ne v3, v0, :cond_3

    .line 931
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v8

    .line 932
    .local v8, "index":I
    new-instance v19, Lcom/alibaba/fastjson/JSONPath$ArrayAccessSegement;

    move-object/from16 v0, v19

    invoke-direct {v0, v8}, Lcom/alibaba/fastjson/JSONPath$ArrayAccessSegement;-><init>(I)V

    goto :goto_0

    .line 935
    .end local v8    # "index":I
    :cond_3
    const/16 v19, -0x1

    move/from16 v0, v19

    if-eq v4, v0, :cond_5

    .line 936
    const-string v19, ","

    move-object/from16 v0, p1

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v11

    .line 937
    .restart local v11    # "indexesText":[Ljava/lang/String;
    array-length v0, v11

    move/from16 v19, v0

    move/from16 v0, v19

    new-array v10, v0, [I

    .line 938
    .local v10, "indexes":[I
    const/4 v7, 0x0

    .restart local v7    # "i":I
    :goto_2
    array-length v0, v11

    move/from16 v19, v0

    move/from16 v0, v19

    if-ge v7, v0, :cond_4

    .line 939
    aget-object v19, v11, v7

    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v19

    aput v19, v10, v7

    .line 938
    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    .line 941
    :cond_4
    new-instance v19, Lcom/alibaba/fastjson/JSONPath$MultiIndexSegement;

    move-object/from16 v0, v19

    invoke-direct {v0, v10}, Lcom/alibaba/fastjson/JSONPath$MultiIndexSegement;-><init>([I)V

    goto/16 :goto_0

    .line 944
    .end local v7    # "i":I
    .end local v10    # "indexes":[I
    .end local v11    # "indexesText":[Ljava/lang/String;
    :cond_5
    const/16 v19, -0x1

    move/from16 v0, v19

    if-eq v3, v0, :cond_d

    .line 945
    const-string v19, ":"

    move-object/from16 v0, p1

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v11

    .line 946
    .restart local v11    # "indexesText":[Ljava/lang/String;
    array-length v0, v11

    move/from16 v19, v0

    move/from16 v0, v19

    new-array v10, v0, [I

    .line 947
    .restart local v10    # "indexes":[I
    const/4 v7, 0x0

    .restart local v7    # "i":I
    :goto_3
    array-length v0, v11

    move/from16 v19, v0

    move/from16 v0, v19

    if-ge v7, v0, :cond_8

    .line 948
    aget-object v18, v11, v7

    .line 949
    .local v18, "str":Ljava/lang/String;
    invoke-virtual/range {v18 .. v18}, Ljava/lang/String;->isEmpty()Z

    move-result v19

    if-eqz v19, :cond_7

    .line 950
    if-nez v7, :cond_6

    .line 951
    const/16 v19, 0x0

    aput v19, v10, v7

    .line 947
    :goto_4
    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    .line 953
    :cond_6
    new-instance v19, Ljava/lang/UnsupportedOperationException;

    invoke-direct/range {v19 .. v19}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v19

    .line 956
    :cond_7
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v19

    aput v19, v10, v7

    goto :goto_4

    .line 960
    .end local v18    # "str":Ljava/lang/String;
    :cond_8
    const/16 v19, 0x0

    aget v16, v10, v19

    .line 962
    .local v16, "start":I
    array-length v0, v10

    move/from16 v19, v0

    const/16 v20, 0x1

    move/from16 v0, v19

    move/from16 v1, v20

    if-le v0, v1, :cond_9

    .line 963
    const/16 v19, 0x1

    aget v5, v10, v19

    .line 968
    .local v5, "end":I
    :goto_5
    array-length v0, v10

    move/from16 v19, v0

    const/16 v20, 0x3

    move/from16 v0, v19

    move/from16 v1, v20

    if-ne v0, v1, :cond_a

    .line 969
    const/16 v19, 0x2

    aget v17, v10, v19

    .line 974
    .local v17, "step":I
    :goto_6
    if-ltz v5, :cond_b

    move/from16 v0, v16

    if-ge v5, v0, :cond_b

    .line 975
    new-instance v19, Ljava/lang/UnsupportedOperationException;

    new-instance v20, Ljava/lang/StringBuilder;

    invoke-direct/range {v20 .. v20}, Ljava/lang/StringBuilder;-><init>()V

    const-string v21, "end must greater than or equals start. start "

    invoke-virtual/range {v20 .. v21}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v20

    move-object/from16 v0, v20

    move/from16 v1, v16

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v20

    const-string v21, ",  end "

    invoke-virtual/range {v20 .. v21}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v20

    move-object/from16 v0, v20

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v20

    invoke-virtual/range {v20 .. v20}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v20

    invoke-direct/range {v19 .. v20}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v19

    .line 965
    .end local v5    # "end":I
    .end local v17    # "step":I
    :cond_9
    const/4 v5, -0x1

    .restart local v5    # "end":I
    goto :goto_5

    .line 971
    :cond_a
    const/16 v17, 0x1

    .restart local v17    # "step":I
    goto :goto_6

    .line 979
    :cond_b
    if-gtz v17, :cond_c

    .line 980
    new-instance v19, Ljava/lang/UnsupportedOperationException;

    new-instance v20, Ljava/lang/StringBuilder;

    invoke-direct/range {v20 .. v20}, Ljava/lang/StringBuilder;-><init>()V

    const-string v21, "step must greater than zero : "

    invoke-virtual/range {v20 .. v21}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v20

    move-object/from16 v0, v20

    move/from16 v1, v17

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v20

    invoke-virtual/range {v20 .. v20}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v20

    invoke-direct/range {v19 .. v20}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v19

    .line 982
    :cond_c
    new-instance v19, Lcom/alibaba/fastjson/JSONPath$RangeSegement;

    move-object/from16 v0, v19

    move/from16 v1, v16

    move/from16 v2, v17

    invoke-direct {v0, v1, v5, v2}, Lcom/alibaba/fastjson/JSONPath$RangeSegement;-><init>(III)V

    goto/16 :goto_0

    .line 985
    .end local v5    # "end":I
    .end local v7    # "i":I
    .end local v10    # "indexes":[I
    .end local v11    # "indexesText":[Ljava/lang/String;
    .end local v16    # "start":I
    .end local v17    # "step":I
    :cond_d
    new-instance v19, Ljava/lang/UnsupportedOperationException;

    invoke-direct/range {v19 .. v19}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v19
.end method

.method public explain()[Lcom/alibaba/fastjson/JSONPath$Segement;
    .locals 6

    .prologue
    const/4 v5, 0x0

    .line 882
    iget-object v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    if-eqz v3, :cond_0

    iget-object v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 883
    :cond_0
    new-instance v3, Ljava/lang/IllegalArgumentException;

    invoke-direct {v3}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v3

    .line 886
    :cond_1
    const/16 v3, 0x8

    new-array v1, v3, [Lcom/alibaba/fastjson/JSONPath$Segement;

    .line 889
    .local v1, "segements":[Lcom/alibaba/fastjson/JSONPath$Segement;
    :goto_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readSegement()Lcom/alibaba/fastjson/JSONPath$Segement;

    move-result-object v2

    .line 890
    .local v2, "segment":Lcom/alibaba/fastjson/JSONPath$Segement;
    if-nez v2, :cond_2

    .line 896
    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->level:I

    array-length v4, v1

    if-ne v3, v4, :cond_3

    .line 902
    .end local v1    # "segements":[Lcom/alibaba/fastjson/JSONPath$Segement;
    :goto_1
    return-object v1

    .line 893
    .restart local v1    # "segements":[Lcom/alibaba/fastjson/JSONPath$Segement;
    :cond_2
    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->level:I

    add-int/lit8 v4, v3, 0x1

    iput v4, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->level:I

    aput-object v2, v1, v3

    goto :goto_0

    .line 900
    :cond_3
    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->level:I

    new-array v0, v3, [Lcom/alibaba/fastjson/JSONPath$Segement;

    .line 901
    .local v0, "result":[Lcom/alibaba/fastjson/JSONPath$Segement;
    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->level:I

    invoke-static {v1, v5, v0, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object v1, v0

    .line 902
    goto :goto_1
.end method

.method isEOF()Z
    .locals 2

    .prologue
    .line 317
    iget v0, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    iget-object v1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method next()V
    .locals 3

    .prologue
    .line 313
    iget-object v0, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    iget v1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    iput-char v0, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    .line 314
    return-void
.end method

.method parseArrayAccess(Z)Lcom/alibaba/fastjson/JSONPath$Segement;
    .locals 40
    .param p1, "acceptBracket"    # Z

    .prologue
    .line 405
    if-eqz p1, :cond_0

    .line 406
    const/16 v6, 0x5b

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 409
    :cond_0
    const/16 v30, 0x0

    .line 411
    .local v30, "predicateFlag":Z
    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x3f

    if-ne v6, v7, :cond_2

    .line 412
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 413
    const/16 v6, 0x28

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 414
    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x40

    if-ne v6, v7, :cond_1

    .line 415
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 416
    const/16 v6, 0x2e

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 419
    :cond_1
    const/16 v30, 0x1

    .line 422
    :cond_2
    if-nez v30, :cond_3

    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v6}, Lcom/alibaba/fastjson/util/IOUtils;->firstIdentifier(C)Z

    move-result v6

    if-eqz v6, :cond_3e

    .line 423
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readName()Ljava/lang/String;

    move-result-object v5

    .line 425
    .local v5, "propertyName":Ljava/lang/String;
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->skipWhitespace()V

    .line 427
    if-eqz v30, :cond_6

    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x29

    if-ne v6, v7, :cond_6

    .line 428
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 429
    if-eqz p1, :cond_4

    .line 430
    const/16 v6, 0x5d

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 433
    :cond_4
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$NotNullSegement;

    invoke-direct {v6, v5}, Lcom/alibaba/fastjson/JSONPath$NotNullSegement;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    .line 712
    .end local v5    # "propertyName":Ljava/lang/String;
    :cond_5
    :goto_0
    return-object v31

    .line 436
    .restart local v5    # "propertyName":Ljava/lang/String;
    :cond_6
    if-eqz p1, :cond_7

    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x5d

    if-ne v6, v7, :cond_7

    .line 437
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 438
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$NotNullSegement;

    invoke-direct {v6, v5}, Lcom/alibaba/fastjson/JSONPath$NotNullSegement;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto :goto_0

    .line 441
    :cond_7
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readOp()Lcom/alibaba/fastjson/JSONPath$Operator;

    move-result-object v28

    .line 443
    .local v28, "op":Lcom/alibaba/fastjson/JSONPath$Operator;
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->skipWhitespace()V

    .line 445
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->BETWEEN:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-eq v0, v6, :cond_8

    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_BETWEEN:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_e

    .line 446
    :cond_8
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_BETWEEN:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_9

    const/4 v10, 0x1

    .line 448
    .local v10, "not":Z
    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readValue()Ljava/lang/Object;

    move-result-object v33

    .line 450
    .local v33, "startValue":Ljava/lang/Object;
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readName()Ljava/lang/String;

    move-result-object v27

    .line 452
    .local v27, "name":Ljava/lang/String;
    const-string v6, "and"

    move-object/from16 v0, v27

    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_a

    .line 453
    new-instance v6, Lcom/alibaba/fastjson/JSONPathException;

    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-direct {v6, v7}, Lcom/alibaba/fastjson/JSONPathException;-><init>(Ljava/lang/String;)V

    throw v6

    .line 446
    .end local v10    # "not":Z
    .end local v27    # "name":Ljava/lang/String;
    .end local v33    # "startValue":Ljava/lang/Object;
    :cond_9
    const/4 v10, 0x0

    goto :goto_1

    .line 456
    .restart local v10    # "not":Z
    .restart local v27    # "name":Ljava/lang/String;
    .restart local v33    # "startValue":Ljava/lang/Object;
    :cond_a
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readValue()Ljava/lang/Object;

    move-result-object v19

    .line 458
    .local v19, "endValue":Ljava/lang/Object;
    if-eqz v33, :cond_b

    if-nez v19, :cond_c

    .line 459
    :cond_b
    new-instance v6, Lcom/alibaba/fastjson/JSONPathException;

    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-direct {v6, v7}, Lcom/alibaba/fastjson/JSONPathException;-><init>(Ljava/lang/String;)V

    throw v6

    .line 462
    :cond_c
    invoke-virtual/range {v33 .. v33}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-static {v6}, Lcom/alibaba/fastjson/JSONPath;->isInt(Ljava/lang/Class;)Z

    move-result v6

    if-eqz v6, :cond_d

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-static {v6}, Lcom/alibaba/fastjson/JSONPath;->isInt(Ljava/lang/Class;)Z

    move-result v6

    if-eqz v6, :cond_d

    .line 463
    new-instance v4, Lcom/alibaba/fastjson/JSONPath$IntBetweenSegement;

    check-cast v33, Ljava/lang/Number;

    .end local v33    # "startValue":Ljava/lang/Object;
    invoke-virtual/range {v33 .. v33}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    check-cast v19, Ljava/lang/Number;

    .line 464
    .end local v19    # "endValue":Ljava/lang/Object;
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    invoke-direct/range {v4 .. v10}, Lcom/alibaba/fastjson/JSONPath$IntBetweenSegement;-><init>(Ljava/lang/String;JJZ)V

    .line 465
    .local v4, "filter":Lcom/alibaba/fastjson/JSONPath$Filter;
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    move-object/from16 v0, v31

    invoke-direct {v0, v4}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 468
    .end local v4    # "filter":Lcom/alibaba/fastjson/JSONPath$Filter;
    .restart local v19    # "endValue":Ljava/lang/Object;
    .restart local v33    # "startValue":Ljava/lang/Object;
    :cond_d
    new-instance v6, Lcom/alibaba/fastjson/JSONPathException;

    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-direct {v6, v7}, Lcom/alibaba/fastjson/JSONPathException;-><init>(Ljava/lang/String;)V

    throw v6

    .line 471
    .end local v10    # "not":Z
    .end local v19    # "endValue":Ljava/lang/Object;
    .end local v27    # "name":Ljava/lang/String;
    .end local v33    # "startValue":Ljava/lang/Object;
    :cond_e
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->IN:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-eq v0, v6, :cond_f

    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_IN:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_24

    .line 472
    :cond_f
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_IN:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_13

    const/4 v10, 0x1

    .line 473
    .restart local v10    # "not":Z
    :goto_2
    const/16 v6, 0x28

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 475
    new-instance v38, Ljava/util/ArrayList;

    invoke-direct/range {v38 .. v38}, Ljava/util/ArrayList;-><init>()V

    .line 477
    .local v38, "valueList":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Object;>;"
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readValue()Ljava/lang/Object;

    move-result-object v36

    .line 478
    .local v36, "value":Ljava/lang/Object;
    move-object/from16 v0, v38

    move-object/from16 v1, v36

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 481
    :goto_3
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->skipWhitespace()V

    .line 482
    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x2c

    if-eq v6, v7, :cond_14

    .line 491
    const/16 v6, 0x29

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 492
    if-eqz v30, :cond_10

    .line 493
    const/16 v6, 0x29

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 496
    :cond_10
    if-eqz p1, :cond_11

    .line 497
    const/16 v6, 0x5d

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 501
    :cond_11
    const/16 v22, 0x1

    .line 502
    .local v22, "isInt":Z
    const/16 v23, 0x1

    .line 503
    .local v23, "isIntObj":Z
    const/16 v24, 0x1

    .line 504
    .local v24, "isString":Z
    invoke-interface/range {v38 .. v38}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_12
    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_17

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v25

    .line 505
    .local v25, "item":Ljava/lang/Object;
    if-nez v25, :cond_15

    .line 506
    if-eqz v22, :cond_12

    .line 507
    const/16 v22, 0x0

    goto :goto_4

    .line 472
    .end local v10    # "not":Z
    .end local v22    # "isInt":Z
    .end local v23    # "isIntObj":Z
    .end local v24    # "isString":Z
    .end local v25    # "item":Ljava/lang/Object;
    .end local v36    # "value":Ljava/lang/Object;
    .end local v38    # "valueList":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Object;>;"
    :cond_13
    const/4 v10, 0x0

    goto :goto_2

    .line 485
    .restart local v10    # "not":Z
    .restart local v36    # "value":Ljava/lang/Object;
    .restart local v38    # "valueList":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Object;>;"
    :cond_14
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 487
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readValue()Ljava/lang/Object;

    move-result-object v36

    .line 488
    move-object/from16 v0, v38

    move-object/from16 v1, v36

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 512
    .restart local v22    # "isInt":Z
    .restart local v23    # "isIntObj":Z
    .restart local v24    # "isString":Z
    .restart local v25    # "item":Ljava/lang/Object;
    :cond_15
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v17

    .line 513
    .local v17, "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    if-eqz v22, :cond_16

    const-class v7, Ljava/lang/Byte;

    move-object/from16 v0, v17

    if-eq v0, v7, :cond_16

    const-class v7, Ljava/lang/Short;

    move-object/from16 v0, v17

    if-eq v0, v7, :cond_16

    const-class v7, Ljava/lang/Integer;

    move-object/from16 v0, v17

    if-eq v0, v7, :cond_16

    const-class v7, Ljava/lang/Long;

    move-object/from16 v0, v17

    if-eq v0, v7, :cond_16

    .line 515
    const/16 v22, 0x0

    .line 516
    const/16 v23, 0x0

    .line 519
    :cond_16
    if-eqz v24, :cond_12

    const-class v7, Ljava/lang/String;

    move-object/from16 v0, v17

    if-eq v0, v7, :cond_12

    .line 520
    const/16 v24, 0x0

    goto :goto_4

    .line 524
    .end local v17    # "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    .end local v25    # "item":Ljava/lang/Object;
    :cond_17
    invoke-interface/range {v38 .. v38}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_19

    const/4 v6, 0x0

    move-object/from16 v0, v38

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_19

    .line 525
    if-eqz v10, :cond_18

    .line 526
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$NotNullSegement;

    invoke-direct {v6, v5}, Lcom/alibaba/fastjson/JSONPath$NotNullSegement;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 528
    :cond_18
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$NullSegement;

    invoke-direct {v6, v5}, Lcom/alibaba/fastjson/JSONPath$NullSegement;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 532
    :cond_19
    if-eqz v22, :cond_1d

    .line 533
    invoke-interface/range {v38 .. v38}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_1b

    .line 534
    const/4 v6, 0x0

    move-object/from16 v0, v38

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v36

    .line 535
    .local v36, "value":J
    if-eqz v10, :cond_1a

    sget-object v21, Lcom/alibaba/fastjson/JSONPath$Operator;->NE:Lcom/alibaba/fastjson/JSONPath$Operator;

    .line 536
    .local v21, "intOp":Lcom/alibaba/fastjson/JSONPath$Operator;
    :goto_5
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$IntOpSegement;

    move-wide/from16 v0, v36

    move-object/from16 v2, v21

    invoke-direct {v6, v5, v0, v1, v2}, Lcom/alibaba/fastjson/JSONPath$IntOpSegement;-><init>(Ljava/lang/String;JLcom/alibaba/fastjson/JSONPath$Operator;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 535
    .end local v21    # "intOp":Lcom/alibaba/fastjson/JSONPath$Operator;
    :cond_1a
    sget-object v21, Lcom/alibaba/fastjson/JSONPath$Operator;->EQ:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_5

    .line 539
    .local v36, "value":Ljava/lang/Object;
    :cond_1b
    invoke-interface/range {v38 .. v38}, Ljava/util/List;->size()I

    move-result v6

    new-array v0, v6, [J

    move-object/from16 v39, v0

    .line 540
    .local v39, "values":[J
    const/16 v20, 0x0

    .local v20, "i":I
    :goto_6
    move-object/from16 v0, v39

    array-length v6, v0

    move/from16 v0, v20

    if-ge v0, v6, :cond_1c

    .line 541
    move-object/from16 v0, v38

    move/from16 v1, v20

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    aput-wide v6, v39, v20

    .line 540
    add-int/lit8 v20, v20, 0x1

    goto :goto_6

    .line 544
    :cond_1c
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$IntInSegement;

    move-object/from16 v0, v39

    invoke-direct {v6, v5, v0, v10}, Lcom/alibaba/fastjson/JSONPath$IntInSegement;-><init>(Ljava/lang/String;[JZ)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 547
    .end local v20    # "i":I
    .end local v39    # "values":[J
    :cond_1d
    if-eqz v24, :cond_20

    .line 548
    invoke-interface/range {v38 .. v38}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_1f

    .line 549
    const/4 v6, 0x0

    move-object/from16 v0, v38

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v36

    .end local v36    # "value":Ljava/lang/Object;
    check-cast v36, Ljava/lang/String;

    .line 551
    .local v36, "value":Ljava/lang/String;
    if-eqz v10, :cond_1e

    sget-object v21, Lcom/alibaba/fastjson/JSONPath$Operator;->NE:Lcom/alibaba/fastjson/JSONPath$Operator;

    .line 552
    .restart local v21    # "intOp":Lcom/alibaba/fastjson/JSONPath$Operator;
    :goto_7
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$StringOpSegement;

    move-object/from16 v0, v36

    move-object/from16 v1, v21

    invoke-direct {v6, v5, v0, v1}, Lcom/alibaba/fastjson/JSONPath$StringOpSegement;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/fastjson/JSONPath$Operator;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 551
    .end local v21    # "intOp":Lcom/alibaba/fastjson/JSONPath$Operator;
    :cond_1e
    sget-object v21, Lcom/alibaba/fastjson/JSONPath$Operator;->EQ:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_7

    .line 555
    .local v36, "value":Ljava/lang/Object;
    :cond_1f
    invoke-interface/range {v38 .. v38}, Ljava/util/List;->size()I

    move-result v6

    new-array v0, v6, [Ljava/lang/String;

    move-object/from16 v39, v0

    .line 556
    .local v39, "values":[Ljava/lang/String;
    invoke-interface/range {v38 .. v39}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 558
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$StringInSegement;

    move-object/from16 v0, v39

    invoke-direct {v6, v5, v0, v10}, Lcom/alibaba/fastjson/JSONPath$StringInSegement;-><init>(Ljava/lang/String;[Ljava/lang/String;Z)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 561
    .end local v39    # "values":[Ljava/lang/String;
    :cond_20
    if-eqz v23, :cond_23

    .line 562
    invoke-interface/range {v38 .. v38}, Ljava/util/List;->size()I

    move-result v6

    new-array v0, v6, [Ljava/lang/Long;

    move-object/from16 v39, v0

    .line 563
    .local v39, "values":[Ljava/lang/Long;
    const/16 v20, 0x0

    .restart local v20    # "i":I
    :goto_8
    move-object/from16 v0, v39

    array-length v6, v0

    move/from16 v0, v20

    if-ge v0, v6, :cond_22

    .line 564
    move-object/from16 v0, v38

    move/from16 v1, v20

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Ljava/lang/Number;

    .line 565
    .local v25, "item":Ljava/lang/Number;
    if-eqz v25, :cond_21

    .line 566
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    aput-object v6, v39, v20

    .line 563
    :cond_21
    add-int/lit8 v20, v20, 0x1

    goto :goto_8

    .line 570
    .end local v25    # "item":Ljava/lang/Number;
    :cond_22
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$IntObjInSegement;

    move-object/from16 v0, v39

    invoke-direct {v6, v5, v0, v10}, Lcom/alibaba/fastjson/JSONPath$IntObjInSegement;-><init>(Ljava/lang/String;[Ljava/lang/Long;Z)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 573
    .end local v20    # "i":I
    .end local v39    # "values":[Ljava/lang/Long;
    :cond_23
    new-instance v6, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v6}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v6

    .line 576
    .end local v10    # "not":Z
    .end local v22    # "isInt":Z
    .end local v23    # "isIntObj":Z
    .end local v24    # "isString":Z
    .end local v36    # "value":Ljava/lang/Object;
    .end local v38    # "valueList":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Object;>;"
    :cond_24
    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x27

    if-eq v6, v7, :cond_25

    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x22

    if-ne v6, v7, :cond_36

    .line 577
    :cond_25
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readString()Ljava/lang/String;

    move-result-object v34

    .line 578
    .local v34, "strValue":Ljava/lang/String;
    if-eqz v30, :cond_26

    .line 579
    const/16 v6, 0x29

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 582
    :cond_26
    if-eqz p1, :cond_27

    .line 583
    const/16 v6, 0x5d

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 586
    :cond_27
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->RLIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_28

    .line 587
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$RlikeSegement;

    const/4 v7, 0x0

    move-object/from16 v0, v34

    invoke-direct {v6, v5, v0, v7}, Lcom/alibaba/fastjson/JSONPath$RlikeSegement;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 590
    :cond_28
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_RLIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_29

    .line 591
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$RlikeSegement;

    const/4 v7, 0x1

    move-object/from16 v0, v34

    invoke-direct {v6, v5, v0, v7}, Lcom/alibaba/fastjson/JSONPath$RlikeSegement;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 594
    :cond_29
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->LIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-eq v0, v6, :cond_2a

    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_LIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_2c

    .line 595
    :cond_2a
    :goto_9
    const-string v6, "%%"

    move-object/from16 v0, v34

    invoke-virtual {v0, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v6

    const/4 v7, -0x1

    if-eq v6, v7, :cond_2b

    .line 596
    const-string v6, "%%"

    const-string v7, "%"

    move-object/from16 v0, v34

    invoke-virtual {v0, v6, v7}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v34

    goto :goto_9

    .line 599
    :cond_2b
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_LIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_2d

    const/4 v10, 0x1

    .line 601
    .restart local v10    # "not":Z
    :goto_a
    const/16 v6, 0x25

    move-object/from16 v0, v34

    invoke-virtual {v0, v6}, Ljava/lang/String;->indexOf(I)I

    move-result v29

    .line 602
    .local v29, "p0":I
    const/4 v6, -0x1

    move/from16 v0, v29

    if-ne v0, v6, :cond_2f

    .line 603
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->LIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_2e

    .line 604
    sget-object v28, Lcom/alibaba/fastjson/JSONPath$Operator;->EQ:Lcom/alibaba/fastjson/JSONPath$Operator;

    .line 647
    .end local v10    # "not":Z
    .end local v29    # "p0":I
    :cond_2c
    :goto_b
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$StringOpSegement;

    move-object/from16 v0, v34

    move-object/from16 v1, v28

    invoke-direct {v6, v5, v0, v1}, Lcom/alibaba/fastjson/JSONPath$StringOpSegement;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/fastjson/JSONPath$Operator;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 599
    :cond_2d
    const/4 v10, 0x0

    goto :goto_a

    .line 606
    .restart local v10    # "not":Z
    .restart local v29    # "p0":I
    :cond_2e
    sget-object v28, Lcom/alibaba/fastjson/JSONPath$Operator;->NE:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_b

    .line 609
    :cond_2f
    const-string v6, "%"

    move-object/from16 v0, v34

    invoke-virtual {v0, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v26

    .line 611
    .local v26, "items":[Ljava/lang/String;
    const/4 v13, 0x0

    .line 612
    .local v13, "startsWithValue":Ljava/lang/String;
    const/4 v14, 0x0

    .line 613
    .local v14, "endsWithValue":Ljava/lang/String;
    const/4 v15, 0x0

    .line 614
    .local v15, "containsValues":[Ljava/lang/String;
    if-nez v29, :cond_32

    .line 615
    invoke-virtual/range {v34 .. v34}, Ljava/lang/String;->length()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    move-object/from16 v0, v34

    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    const/16 v7, 0x25

    if-ne v6, v7, :cond_31

    .line 616
    move-object/from16 v0, v26

    array-length v6, v0

    add-int/lit8 v6, v6, -0x1

    new-array v15, v6, [Ljava/lang/String;

    .line 617
    const/4 v6, 0x1

    const/4 v7, 0x0

    array-length v8, v15

    move-object/from16 v0, v26

    invoke-static {v0, v6, v15, v7, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 641
    :cond_30
    :goto_c
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v11, Lcom/alibaba/fastjson/JSONPath$MatchSegement;

    move-object v12, v5

    move/from16 v16, v10

    invoke-direct/range {v11 .. v16}, Lcom/alibaba/fastjson/JSONPath$MatchSegement;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z)V

    move-object/from16 v0, v31

    invoke-direct {v0, v11}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 619
    :cond_31
    move-object/from16 v0, v26

    array-length v6, v0

    add-int/lit8 v6, v6, -0x1

    aget-object v14, v26, v6

    .line 620
    move-object/from16 v0, v26

    array-length v6, v0

    const/4 v7, 0x2

    if-le v6, v7, :cond_30

    .line 621
    move-object/from16 v0, v26

    array-length v6, v0

    add-int/lit8 v6, v6, -0x2

    new-array v15, v6, [Ljava/lang/String;

    .line 622
    const/4 v6, 0x1

    const/4 v7, 0x0

    array-length v8, v15

    move-object/from16 v0, v26

    invoke-static {v0, v6, v15, v7, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_c

    .line 625
    :cond_32
    invoke-virtual/range {v34 .. v34}, Ljava/lang/String;->length()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    move-object/from16 v0, v34

    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    const/16 v7, 0x25

    if-ne v6, v7, :cond_33

    .line 626
    move-object/from16 v15, v26

    goto :goto_c

    .line 628
    :cond_33
    move-object/from16 v0, v26

    array-length v6, v0

    const/4 v7, 0x1

    if-ne v6, v7, :cond_34

    .line 629
    const/4 v6, 0x0

    aget-object v13, v26, v6

    goto :goto_c

    .line 630
    :cond_34
    move-object/from16 v0, v26

    array-length v6, v0

    const/4 v7, 0x2

    if-ne v6, v7, :cond_35

    .line 631
    const/4 v6, 0x0

    aget-object v13, v26, v6

    .line 632
    const/4 v6, 0x1

    aget-object v14, v26, v6

    goto :goto_c

    .line 634
    :cond_35
    const/4 v6, 0x0

    aget-object v13, v26, v6

    .line 635
    move-object/from16 v0, v26

    array-length v6, v0

    add-int/lit8 v6, v6, -0x1

    aget-object v14, v26, v6

    .line 636
    move-object/from16 v0, v26

    array-length v6, v0

    add-int/lit8 v6, v6, -0x2

    new-array v15, v6, [Ljava/lang/String;

    .line 637
    const/4 v6, 0x1

    const/4 v7, 0x0

    array-length v8, v15

    move-object/from16 v0, v26

    invoke-static {v0, v6, v15, v7, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_c

    .line 650
    .end local v10    # "not":Z
    .end local v13    # "startsWithValue":Ljava/lang/String;
    .end local v14    # "endsWithValue":Ljava/lang/String;
    .end local v15    # "containsValues":[Ljava/lang/String;
    .end local v26    # "items":[Ljava/lang/String;
    .end local v29    # "p0":I
    .end local v34    # "strValue":Ljava/lang/String;
    :cond_36
    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isDigitFirst(C)Z

    move-result v6

    if-eqz v6, :cond_39

    .line 651
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readLongValue()J

    move-result-wide v36

    .line 653
    .local v36, "value":J
    if-eqz v30, :cond_37

    .line 654
    const/16 v6, 0x29

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 657
    :cond_37
    if-eqz p1, :cond_38

    .line 658
    const/16 v6, 0x5d

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 661
    :cond_38
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$IntOpSegement;

    move-wide/from16 v0, v36

    move-object/from16 v2, v28

    invoke-direct {v6, v5, v0, v1, v2}, Lcom/alibaba/fastjson/JSONPath$IntOpSegement;-><init>(Ljava/lang/String;JLcom/alibaba/fastjson/JSONPath$Operator;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 664
    .end local v36    # "value":J
    :cond_39
    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x6e

    if-ne v6, v7, :cond_3d

    .line 665
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readName()Ljava/lang/String;

    move-result-object v27

    .line 666
    .restart local v27    # "name":Ljava/lang/String;
    const-string v6, "null"

    move-object/from16 v0, v27

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3d

    .line 667
    if-eqz v30, :cond_3a

    .line 668
    const/16 v6, 0x29

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 670
    :cond_3a
    const/16 v6, 0x5d

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 672
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->EQ:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_3b

    .line 673
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$NullSegement;

    invoke-direct {v6, v5}, Lcom/alibaba/fastjson/JSONPath$NullSegement;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 676
    :cond_3b
    sget-object v6, Lcom/alibaba/fastjson/JSONPath$Operator;->NE:Lcom/alibaba/fastjson/JSONPath$Operator;

    move-object/from16 v0, v28

    if-ne v0, v6, :cond_3c

    .line 677
    new-instance v31, Lcom/alibaba/fastjson/JSONPath$FilterSegement;

    new-instance v6, Lcom/alibaba/fastjson/JSONPath$NotNullSegement;

    invoke-direct {v6, v5}, Lcom/alibaba/fastjson/JSONPath$NotNullSegement;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v6}, Lcom/alibaba/fastjson/JSONPath$FilterSegement;-><init>(Lcom/alibaba/fastjson/JSONPath$Filter;)V

    goto/16 :goto_0

    .line 680
    :cond_3c
    new-instance v6, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v6}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v6

    .line 684
    .end local v27    # "name":Ljava/lang/String;
    :cond_3d
    new-instance v6, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v6}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v6

    .line 688
    .end local v5    # "propertyName":Ljava/lang/String;
    .end local v28    # "op":Lcom/alibaba/fastjson/JSONPath$Operator;
    :cond_3e
    move-object/from16 v0, p0

    iget v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    add-int/lit8 v32, v6, -0x1

    .line 689
    .local v32, "start":I
    :goto_d
    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x5d

    if-eq v6, v7, :cond_3f

    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x2f

    if-eq v6, v7, :cond_3f

    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v6

    if-nez v6, :cond_3f

    .line 690
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    goto :goto_d

    .line 694
    :cond_3f
    if-eqz p1, :cond_40

    .line 695
    move-object/from16 v0, p0

    iget v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    add-int/lit8 v18, v6, -0x1

    .line 704
    .local v18, "end":I
    :goto_e
    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    move/from16 v0, v32

    move/from16 v1, v18

    invoke-virtual {v6, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v35

    .line 706
    .local v35, "text":Ljava/lang/String;
    move-object/from16 v0, p0

    move-object/from16 v1, v35

    invoke-virtual {v0, v1}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->buildArraySegement(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONPath$Segement;

    move-result-object v31

    .line 708
    .local v31, "segment":Lcom/alibaba/fastjson/JSONPath$Segement;
    if-eqz p1, :cond_5

    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v6

    if-nez v6, :cond_5

    .line 709
    const/16 v6, 0x5d

    move-object/from16 v0, p0

    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    goto/16 :goto_0

    .line 697
    .end local v18    # "end":I
    .end local v31    # "segment":Lcom/alibaba/fastjson/JSONPath$Segement;
    .end local v35    # "text":Ljava/lang/String;
    :cond_40
    move-object/from16 v0, p0

    iget-char v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v7, 0x2f

    if-ne v6, v7, :cond_41

    .line 698
    move-object/from16 v0, p0

    iget v6, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    add-int/lit8 v18, v6, -0x1

    .restart local v18    # "end":I
    goto :goto_e

    .line 700
    .end local v18    # "end":I
    :cond_41
    move-object/from16 v0, p0

    iget v0, v0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    move/from16 v18, v0

    .restart local v18    # "end":I
    goto :goto_e
.end method

.method protected readLongValue()J
    .locals 7

    .prologue
    .line 716
    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    add-int/lit8 v0, v3, -0x1

    .line 717
    .local v0, "beginIndex":I
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v6, 0x2b

    if-eq v3, v6, :cond_0

    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v6, 0x2d

    if-ne v3, v6, :cond_1

    .line 718
    :cond_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 721
    :cond_1
    :goto_0
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v6, 0x30

    if-lt v3, v6, :cond_2

    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v6, 0x39

    if-gt v3, v6, :cond_2

    .line 722
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    goto :goto_0

    .line 725
    :cond_2
    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    add-int/lit8 v1, v3, -0x1

    .line 726
    .local v1, "endIndex":I
    iget-object v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-virtual {v3, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 727
    .local v2, "text":Ljava/lang/String;
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v4

    .line 728
    .local v4, "value":J
    return-wide v4
.end method

.method readName()Ljava/lang/String;
    .locals 6

    .prologue
    .line 823
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->skipWhitespace()V

    .line 825
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v3}, Lcom/alibaba/fastjson/util/IOUtils;->firstIdentifier(C)Z

    move-result v3

    if-nez v3, :cond_0

    .line 826
    new-instance v3, Lcom/alibaba/fastjson/JSONPathException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "illeal jsonpath syntax. "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Lcom/alibaba/fastjson/JSONPathException;-><init>(Ljava/lang/String;)V

    throw v3

    .line 829
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 830
    .local v0, "buf":Ljava/lang/StringBuffer;
    :goto_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v3

    if-nez v3, :cond_2

    .line 831
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v4, 0x5c

    if-ne v3, v4, :cond_1

    .line 832
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 833
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 834
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    goto :goto_0

    .line 838
    :cond_1
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v3}, Lcom/alibaba/fastjson/util/IOUtils;->isIdent(C)Z

    move-result v1

    .line 839
    .local v1, "identifierFlag":Z
    if-nez v1, :cond_4

    .line 846
    .end local v1    # "identifierFlag":Z
    :cond_2
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v3

    if-eqz v3, :cond_3

    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v3}, Lcom/alibaba/fastjson/util/IOUtils;->isIdent(C)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 847
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 850
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    .line 852
    .local v2, "propertyName":Ljava/lang/String;
    return-object v2

    .line 842
    .end local v2    # "propertyName":Ljava/lang/String;
    .restart local v1    # "identifierFlag":Z
    :cond_4
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 843
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    goto :goto_0
.end method

.method protected readOp()Lcom/alibaba/fastjson/JSONPath$Operator;
    .locals 5

    .prologue
    const/16 v4, 0x3d

    .line 760
    const/4 v1, 0x0

    .line 761
    .local v1, "op":Lcom/alibaba/fastjson/JSONPath$Operator;
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    if-ne v2, v4, :cond_2

    .line 762
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 763
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->EQ:Lcom/alibaba/fastjson/JSONPath$Operator;

    .line 786
    :cond_0
    :goto_0
    if-nez v1, :cond_1

    .line 787
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readName()Ljava/lang/String;

    move-result-object v0

    .line 789
    .local v0, "name":Ljava/lang/String;
    const-string v2, "not"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_b

    .line 790
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->skipWhitespace()V

    .line 792
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readName()Ljava/lang/String;

    move-result-object v0

    .line 794
    const-string v2, "like"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 795
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_LIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    .line 819
    .end local v0    # "name":Ljava/lang/String;
    :cond_1
    :goto_1
    return-object v1

    .line 764
    :cond_2
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x21

    if-ne v2, v3, :cond_3

    .line 765
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 766
    invoke-virtual {p0, v4}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 767
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->NE:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_0

    .line 768
    :cond_3
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x3c

    if-ne v2, v3, :cond_5

    .line 769
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 770
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    if-ne v2, v4, :cond_4

    .line 771
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 772
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->LE:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_0

    .line 774
    :cond_4
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->LT:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_0

    .line 776
    :cond_5
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x3e

    if-ne v2, v3, :cond_0

    .line 777
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 778
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    if-ne v2, v4, :cond_6

    .line 779
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 780
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->GE:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_0

    .line 782
    :cond_6
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->GT:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_0

    .line 796
    .restart local v0    # "name":Ljava/lang/String;
    :cond_7
    const-string v2, "rlike"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_8

    .line 797
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_RLIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_1

    .line 798
    :cond_8
    const-string v2, "in"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_9

    .line 799
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_IN:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_1

    .line 800
    :cond_9
    const-string v2, "between"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_a

    .line 801
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->NOT_BETWEEN:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_1

    .line 803
    :cond_a
    new-instance v2, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v2}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v2

    .line 806
    :cond_b
    const-string v2, "like"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_c

    .line 807
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->LIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_1

    .line 808
    :cond_c
    const-string v2, "rlike"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 809
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->RLIKE:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto :goto_1

    .line 810
    :cond_d
    const-string v2, "in"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_e

    .line 811
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->IN:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto/16 :goto_1

    .line 812
    :cond_e
    const-string v2, "between"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_f

    .line 813
    sget-object v1, Lcom/alibaba/fastjson/JSONPath$Operator;->BETWEEN:Lcom/alibaba/fastjson/JSONPath$Operator;

    goto/16 :goto_1

    .line 815
    :cond_f
    new-instance v2, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v2}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v2
.end method

.method readSegement()Lcom/alibaba/fastjson/JSONPath$Segement;
    .locals 5

    .prologue
    const/4 v4, 0x1

    .line 321
    iget v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->level:I

    if-nez v2, :cond_4

    iget-object v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-ne v2, v4, :cond_4

    .line 322
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v2}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isDigitFirst(C)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 323
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    add-int/lit8 v0, v2, -0x30

    .line 324
    .local v0, "index":I
    new-instance v2, Lcom/alibaba/fastjson/JSONPath$ArrayAccessSegement;

    invoke-direct {v2, v0}, Lcom/alibaba/fastjson/JSONPath$ArrayAccessSegement;-><init>(I)V

    .line 390
    .end local v0    # "index":I
    :goto_0
    return-object v2

    .line 325
    :cond_0
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x61

    if-lt v2, v3, :cond_1

    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x7a

    if-le v2, v3, :cond_2

    :cond_1
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x41

    if-lt v2, v3, :cond_4

    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x5a

    if-gt v2, v3, :cond_4

    .line 326
    :cond_2
    new-instance v2, Lcom/alibaba/fastjson/JSONPath$PropertySegement;

    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v3}, Ljava/lang/Character;->toString(C)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/alibaba/fastjson/JSONPath$PropertySegement;-><init>(Ljava/lang/String;)V

    goto :goto_0

    .line 337
    :cond_3
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x24

    if-ne v2, v3, :cond_5

    .line 338
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 329
    :cond_4
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v2

    if-nez v2, :cond_11

    .line 330
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->skipWhitespace()V

    .line 332
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x40

    if-ne v2, v3, :cond_3

    .line 333
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 334
    sget-object v2, Lcom/alibaba/fastjson/JSONPath$SelfSegement;->instance:Lcom/alibaba/fastjson/JSONPath$SelfSegement;

    goto :goto_0

    .line 342
    :cond_5
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x2e

    if-eq v2, v3, :cond_6

    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x2f

    if-ne v2, v3, :cond_e

    .line 343
    :cond_6
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 344
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x2a

    if-ne v2, v3, :cond_8

    .line 345
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v2

    if-nez v2, :cond_7

    .line 346
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 349
    :cond_7
    sget-object v2, Lcom/alibaba/fastjson/JSONPath$WildCardSegement;->instance:Lcom/alibaba/fastjson/JSONPath$WildCardSegement;

    goto :goto_0

    .line 352
    :cond_8
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v2}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isDigitFirst(C)Z

    move-result v2

    if-eqz v2, :cond_9

    .line 353
    const/4 v2, 0x0

    invoke-virtual {p0, v2}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->parseArrayAccess(Z)Lcom/alibaba/fastjson/JSONPath$Segement;

    move-result-object v2

    goto :goto_0

    .line 356
    :cond_9
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readName()Ljava/lang/String;

    move-result-object v1

    .line 357
    .local v1, "propertyName":Ljava/lang/String;
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x28

    if-ne v2, v3, :cond_d

    .line 358
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 359
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x29

    if-ne v2, v3, :cond_c

    .line 360
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v2

    if-nez v2, :cond_a

    .line 361
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 364
    :cond_a
    const-string v2, "size"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b

    .line 365
    sget-object v2, Lcom/alibaba/fastjson/JSONPath$SizeSegement;->instance:Lcom/alibaba/fastjson/JSONPath$SizeSegement;

    goto/16 :goto_0

    .line 368
    :cond_b
    new-instance v2, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v2}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v2

    .line 371
    :cond_c
    new-instance v2, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v2}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v2

    .line 374
    :cond_d
    new-instance v2, Lcom/alibaba/fastjson/JSONPath$PropertySegement;

    invoke-direct {v2, v1}, Lcom/alibaba/fastjson/JSONPath$PropertySegement;-><init>(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 377
    .end local v1    # "propertyName":Ljava/lang/String;
    :cond_e
    iget-char v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v3, 0x5b

    if-ne v2, v3, :cond_f

    .line 378
    invoke-virtual {p0, v4}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->parseArrayAccess(Z)Lcom/alibaba/fastjson/JSONPath$Segement;

    move-result-object v2

    goto/16 :goto_0

    .line 381
    :cond_f
    iget v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->level:I

    if-nez v2, :cond_10

    .line 382
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readName()Ljava/lang/String;

    move-result-object v1

    .line 384
    .restart local v1    # "propertyName":Ljava/lang/String;
    new-instance v2, Lcom/alibaba/fastjson/JSONPath$PropertySegement;

    invoke-direct {v2, v1}, Lcom/alibaba/fastjson/JSONPath$PropertySegement;-><init>(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 387
    .end local v1    # "propertyName":Ljava/lang/String;
    :cond_10
    new-instance v2, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v2}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v2

    .line 390
    :cond_11
    const/4 v2, 0x0

    goto/16 :goto_0
.end method

.method readString()Ljava/lang/String;
    .locals 5

    .prologue
    .line 856
    iget-char v1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    .line 857
    .local v1, "quoate":C
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    .line 859
    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    add-int/lit8 v0, v3, -0x1

    .line 860
    .local v0, "beginIndex":I
    :goto_0
    iget-char v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    if-eq v3, v1, :cond_0

    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v3

    if-nez v3, :cond_0

    .line 861
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    goto :goto_0

    .line 864
    :cond_0
    iget-object v4, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isEOF()Z

    move-result v3

    if-eqz v3, :cond_1

    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    :goto_1
    invoke-virtual {v4, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 866
    .local v2, "strValue":Ljava/lang/String;
    invoke-virtual {p0, v1}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->accept(C)V

    .line 868
    return-object v2

    .line 864
    .end local v2    # "strValue":Ljava/lang/String;
    :cond_1
    iget v3, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->pos:I

    add-int/lit8 v3, v3, -0x1

    goto :goto_1
.end method

.method protected readValue()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 732
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->skipWhitespace()V

    .line 734
    iget-char v1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    invoke-static {v1}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->isDigitFirst(C)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 735
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readLongValue()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 746
    :goto_0
    return-object v1

    .line 738
    :cond_0
    iget-char v1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v2, 0x22

    if-eq v1, v2, :cond_1

    iget-char v1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v2, 0x27

    if-ne v1, v2, :cond_2

    .line 739
    :cond_1
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    .line 742
    :cond_2
    iget-char v1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    const/16 v2, 0x6e

    if-ne v1, v2, :cond_4

    .line 743
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->readName()Ljava/lang/String;

    move-result-object v0

    .line 745
    .local v0, "name":Ljava/lang/String;
    const-string v1, "null"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 746
    const/4 v1, 0x0

    goto :goto_0

    .line 748
    :cond_3
    new-instance v1, Lcom/alibaba/fastjson/JSONPathException;

    iget-object v2, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->path:Ljava/lang/String;

    invoke-direct {v1, v2}, Lcom/alibaba/fastjson/JSONPathException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 752
    .end local v0    # "name":Ljava/lang/String;
    :cond_4
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v1
.end method

.method public final skipWhitespace()V
    .locals 2

    .prologue
    .line 395
    :goto_0
    iget-char v0, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    sget-object v1, Lcom/alibaba/fastjson/util/IOUtils;->whitespaceFlags:[Z

    array-length v1, v1

    if-ge v0, v1, :cond_0

    sget-object v0, Lcom/alibaba/fastjson/util/IOUtils;->whitespaceFlags:[Z

    iget-char v1, p0, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->ch:C

    aget-boolean v0, v0, v1

    if-eqz v0, :cond_0

    .line 396
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONPath$JSONPathParser;->next()V

    goto :goto_0

    .line 402
    :cond_0
    return-void
.end method
