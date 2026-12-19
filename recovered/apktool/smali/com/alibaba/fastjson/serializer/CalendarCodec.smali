.class public Lcom/alibaba/fastjson/serializer/CalendarCodec;
.super Ljava/lang/Object;
.source "CalendarCodec.java"

# interfaces
.implements Lcom/alibaba/fastjson/serializer/ObjectSerializer;
.implements Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;


# static fields
.field public static final instance:Lcom/alibaba/fastjson/serializer/CalendarCodec;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 16
    new-instance v0, Lcom/alibaba/fastjson/serializer/CalendarCodec;

    invoke-direct {v0}, Lcom/alibaba/fastjson/serializer/CalendarCodec;-><init>()V

    sput-object v0, Lcom/alibaba/fastjson/serializer/CalendarCodec;->instance:Lcom/alibaba/fastjson/serializer/CalendarCodec;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .param p1, "parser"    # Lcom/alibaba/fastjson/parser/DefaultJSONParser;
    .param p2, "type"    # Ljava/lang/reflect/Type;
    .param p3, "fieldName"    # Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/alibaba/fastjson/parser/DefaultJSONParser;",
            "Ljava/lang/reflect/Type;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 96
    sget-object v3, Lcom/alibaba/fastjson/parser/deserializer/DateDeserializer;->instance:Lcom/alibaba/fastjson/parser/deserializer/DateDeserializer;

    invoke-virtual {v3, p1, p2, p3}, Lcom/alibaba/fastjson/parser/deserializer/DateDeserializer;->deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 98
    .local v2, "value":Ljava/lang/Object;
    instance-of v3, v2, Ljava/util/Calendar;

    if-eqz v3, :cond_0

    .line 110
    .end local v2    # "value":Ljava/lang/Object;
    :goto_0
    return-object v2

    .restart local v2    # "value":Ljava/lang/Object;
    :cond_0
    move-object v1, v2

    .line 102
    check-cast v1, Ljava/util/Date;

    .line 103
    .local v1, "date":Ljava/util/Date;
    if-nez v1, :cond_1

    .line 104
    const/4 v2, 0x0

    goto :goto_0

    .line 107
    :cond_1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    .line 108
    .local v0, "calendar":Ljava/util/Calendar;
    invoke-virtual {v0, v1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    move-object v2, v0

    .line 110
    goto :goto_0
.end method

.method public getFastMatchToken()I
    .locals 1

    .prologue
    .line 114
    const/4 v0, 0x2

    return v0
.end method

.method public write(Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V
    .locals 18
    .param p1, "serializer"    # Lcom/alibaba/fastjson/serializer/JSONSerializer;
    .param p2, "object"    # Ljava/lang/Object;
    .param p3, "fieldName"    # Ljava/lang/Object;
    .param p4, "fieldType"    # Ljava/lang/reflect/Type;
    .param p5, "features"    # I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 20
    invoke-virtual/range {p1 .. p1}, Lcom/alibaba/fastjson/serializer/JSONSerializer;->getWriter()Lcom/alibaba/fastjson/serializer/SerializeWriter;

    move-result-object v9

    .line 22
    .local v9, "out":Lcom/alibaba/fastjson/serializer/SerializeWriter;
    if-nez p2, :cond_0

    .line 23
    invoke-virtual {v9}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->writeNull()V

    .line 92
    :goto_0
    return-void

    :cond_0
    move-object/from16 v2, p2

    .line 27
    check-cast v2, Ljava/util/Calendar;

    .line 29
    .local v2, "calendar":Ljava/util/Calendar;
    sget-object v13, Lcom/alibaba/fastjson/serializer/SerializerFeature;->UseISO8601DateFormat:Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-object/from16 v0, p1

    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/serializer/JSONSerializer;->isEnabled(Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z

    move-result v13

    if-eqz v13, :cond_7

    .line 30
    sget-object v13, Lcom/alibaba/fastjson/serializer/SerializerFeature;->UseSingleQuotes:Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-object/from16 v0, p1

    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/serializer/JSONSerializer;->isEnabled(Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z

    move-result v13

    if-eqz v13, :cond_1

    .line 31
    const/16 v13, 0x27

    invoke-virtual {v9, v13}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(C)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    .line 36
    :goto_1
    const/4 v13, 0x1

    invoke-virtual {v2, v13}, Ljava/util/Calendar;->get(I)I

    move-result v12

    .line 37
    .local v12, "year":I
    const/4 v13, 0x2

    invoke-virtual {v2, v13}, Ljava/util/Calendar;->get(I)I

    move-result v13

    add-int/lit8 v8, v13, 0x1

    .line 38
    .local v8, "month":I
    const/4 v13, 0x5

    invoke-virtual {v2, v13}, Ljava/util/Calendar;->get(I)I

    move-result v4

    .line 39
    .local v4, "day":I
    const/16 v13, 0xb

    invoke-virtual {v2, v13}, Ljava/util/Calendar;->get(I)I

    move-result v5

    .line 40
    .local v5, "hour":I
    const/16 v13, 0xc

    invoke-virtual {v2, v13}, Ljava/util/Calendar;->get(I)I

    move-result v7

    .line 41
    .local v7, "minute":I
    const/16 v13, 0xd

    invoke-virtual {v2, v13}, Ljava/util/Calendar;->get(I)I

    move-result v10

    .line 42
    .local v10, "second":I
    const/16 v13, 0xe

    invoke-virtual {v2, v13}, Ljava/util/Calendar;->get(I)I

    move-result v6

    .line 45
    .local v6, "millis":I
    if-eqz v6, :cond_2

    .line 46
    const-string v13, "0000-00-00T00:00:00.000"

    invoke-virtual {v13}, Ljava/lang/String;->toCharArray()[C

    move-result-object v1

    .line 47
    .local v1, "buf":[C
    const/16 v13, 0x17

    invoke-static {v6, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 48
    const/16 v13, 0x13

    invoke-static {v10, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 49
    const/16 v13, 0x10

    invoke-static {v7, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 50
    const/16 v13, 0xd

    invoke-static {v5, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 51
    const/16 v13, 0xa

    invoke-static {v4, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 52
    const/4 v13, 0x7

    invoke-static {v8, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 53
    const/4 v13, 0x4

    invoke-static {v12, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 72
    :goto_2
    invoke-virtual {v9, v1}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->write([C)V

    .line 74
    invoke-virtual {v2}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    move-result-object v13

    invoke-virtual {v13}, Ljava/util/TimeZone;->getRawOffset()I

    move-result v13

    const v14, 0x36ee80

    div-int v11, v13, v14

    .line 75
    .local v11, "timeZone":I
    if-nez v11, :cond_4

    .line 76
    const-string v13, "Z"

    invoke-virtual {v9, v13}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(Ljava/lang/CharSequence;)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    .line 83
    :goto_3
    sget-object v13, Lcom/alibaba/fastjson/serializer/SerializerFeature;->UseSingleQuotes:Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-object/from16 v0, p1

    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/serializer/JSONSerializer;->isEnabled(Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z

    move-result v13

    if-eqz v13, :cond_6

    .line 84
    const/16 v13, 0x27

    invoke-virtual {v9, v13}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(C)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    goto/16 :goto_0

    .line 33
    .end local v1    # "buf":[C
    .end local v4    # "day":I
    .end local v5    # "hour":I
    .end local v6    # "millis":I
    .end local v7    # "minute":I
    .end local v8    # "month":I
    .end local v10    # "second":I
    .end local v11    # "timeZone":I
    .end local v12    # "year":I
    :cond_1
    const/16 v13, 0x22

    invoke-virtual {v9, v13}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(C)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    goto :goto_1

    .line 56
    .restart local v4    # "day":I
    .restart local v5    # "hour":I
    .restart local v6    # "millis":I
    .restart local v7    # "minute":I
    .restart local v8    # "month":I
    .restart local v10    # "second":I
    .restart local v12    # "year":I
    :cond_2
    if-nez v10, :cond_3

    if-nez v7, :cond_3

    if-nez v5, :cond_3

    .line 57
    const-string v13, "0000-00-00"

    invoke-virtual {v13}, Ljava/lang/String;->toCharArray()[C

    move-result-object v1

    .line 58
    .restart local v1    # "buf":[C
    const/16 v13, 0xa

    invoke-static {v4, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 59
    const/4 v13, 0x7

    invoke-static {v8, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 60
    const/4 v13, 0x4

    invoke-static {v12, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    goto :goto_2

    .line 62
    .end local v1    # "buf":[C
    :cond_3
    const-string v13, "0000-00-00T00:00:00"

    invoke-virtual {v13}, Ljava/lang/String;->toCharArray()[C

    move-result-object v1

    .line 63
    .restart local v1    # "buf":[C
    const/16 v13, 0x13

    invoke-static {v10, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 64
    const/16 v13, 0x10

    invoke-static {v7, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 65
    const/16 v13, 0xd

    invoke-static {v5, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 66
    const/16 v13, 0xa

    invoke-static {v4, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 67
    const/4 v13, 0x7

    invoke-static {v8, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    .line 68
    const/4 v13, 0x4

    invoke-static {v12, v13, v1}, Lcom/alibaba/fastjson/util/IOUtils;->getChars(II[C)V

    goto :goto_2

    .line 77
    .restart local v11    # "timeZone":I
    :cond_4
    if-lez v11, :cond_5

    .line 78
    const-string v13, "+"

    invoke-virtual {v9, v13}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(Ljava/lang/CharSequence;)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    move-result-object v13

    const-string v14, "%02d"

    const/4 v15, 0x1

    new-array v15, v15, [Ljava/lang/Object;

    const/16 v16, 0x0

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    aput-object v17, v15, v16

    invoke-static {v14, v15}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(Ljava/lang/CharSequence;)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    move-result-object v13

    const-string v14, ":00"

    invoke-virtual {v13, v14}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(Ljava/lang/CharSequence;)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    goto :goto_3

    .line 80
    :cond_5
    const-string v13, "-"

    invoke-virtual {v9, v13}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(Ljava/lang/CharSequence;)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    move-result-object v13

    const-string v14, "%02d"

    const/4 v15, 0x1

    new-array v15, v15, [Ljava/lang/Object;

    const/16 v16, 0x0

    neg-int v0, v11

    move/from16 v17, v0

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    aput-object v17, v15, v16

    invoke-static {v14, v15}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(Ljava/lang/CharSequence;)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    move-result-object v13

    const-string v14, ":00"

    invoke-virtual {v13, v14}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(Ljava/lang/CharSequence;)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    goto/16 :goto_3

    .line 86
    :cond_6
    const/16 v13, 0x22

    invoke-virtual {v9, v13}, Lcom/alibaba/fastjson/serializer/SerializeWriter;->append(C)Lcom/alibaba/fastjson/serializer/SerializeWriter;

    goto/16 :goto_0

    .line 89
    .end local v1    # "buf":[C
    .end local v4    # "day":I
    .end local v5    # "hour":I
    .end local v6    # "millis":I
    .end local v7    # "minute":I
    .end local v8    # "month":I
    .end local v10    # "second":I
    .end local v11    # "timeZone":I
    .end local v12    # "year":I
    :cond_7
    invoke-virtual {v2}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    move-result-object v3

    .line 90
    .local v3, "date":Ljava/util/Date;
    move-object/from16 v0, p1

    invoke-virtual {v0, v3}, Lcom/alibaba/fastjson/serializer/JSONSerializer;->write(Ljava/lang/Object;)V

    goto/16 :goto_0
.end method
