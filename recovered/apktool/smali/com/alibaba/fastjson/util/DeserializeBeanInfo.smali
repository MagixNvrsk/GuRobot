.class public Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
.super Ljava/lang/Object;
.source "DeserializeBeanInfo.java"


# instance fields
.field private buildMethod:Ljava/lang/reflect/Method;

.field private final builderClass:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class",
            "<*>;"
        }
    .end annotation
.end field

.field private final clazz:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class",
            "<*>;"
        }
    .end annotation
.end field

.field private creatorConstructor:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor",
            "<*>;"
        }
    .end annotation
.end field

.field private defaultConstructor:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor",
            "<*>;"
        }
    .end annotation
.end field

.field private factoryMethod:Ljava/lang/reflect/Method;

.field private final fieldList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Lcom/alibaba/fastjson/util/FieldInfo;",
            ">;"
        }
    .end annotation
.end field

.field private parserFeatures:I

.field private final sortedFieldList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Lcom/alibaba/fastjson/util/FieldInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class",
            "<*>;)V"
        }
    .end annotation

    .prologue
    .line 40
    .local p1, "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    invoke-static {p1}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->getBuilderClass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 41
    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class",
            "<*>;",
            "Ljava/lang/Class",
            "<*>;)V"
        }
    .end annotation

    .prologue
    .line 44
    .local p1, "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    .local p2, "builderClass":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->fieldList:Ljava/util/List;

    .line 35
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->sortedFieldList:Ljava/util/List;

    .line 37
    const/4 v0, 0x0

    iput v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->parserFeatures:I

    .line 45
    iput-object p1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->clazz:Ljava/lang/Class;

    .line 46
    iput-object p2, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->builderClass:Ljava/lang/Class;

    .line 47
    invoke-static {p1}, Lcom/alibaba/fastjson/util/TypeUtils;->getParserFeatures(Ljava/lang/Class;)I

    move-result v0

    iput v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->parserFeatures:I

    .line 48
    return-void
.end method

.method public static computeSetters(Ljava/lang/Class;Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    .locals 44
    .param p1, "type"    # Ljava/lang/reflect/Type;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class",
            "<*>;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lcom/alibaba/fastjson/util/DeserializeBeanInfo;"
        }
    .end annotation

    .prologue
    .line 131
    .local p0, "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    new-instance v22, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;

    move-object/from16 v0, v22

    move-object/from16 v1, p0

    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;-><init>(Ljava/lang/Class;)V

    .line 133
    .local v22, "beanInfo":Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    invoke-virtual/range {v22 .. v22}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->getBuilderClass()Ljava/lang/Class;

    move-result-object v27

    .line 135
    .local v27, "builderClass":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    if-nez v27, :cond_5

    move-object/from16 v3, p0

    :goto_0
    invoke-static {v3}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->getDefaultConstructor(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v32

    .line 136
    .local v32, "defaultConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    if-eqz v32, :cond_6

    .line 137
    invoke-static/range {v32 .. v32}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    .line 138
    move-object/from16 v0, v22

    move-object/from16 v1, v32

    invoke-virtual {v0, v1}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->setDefaultConstructor(Ljava/lang/reflect/Constructor;)V

    .line 208
    :cond_0
    if-eqz v27, :cond_18

    .line 209
    const/16 v42, 0x0

    .line 211
    .local v42, "withPrefix":Ljava/lang/String;
    const-class v3, Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;

    move-object/from16 v0, v27

    invoke-virtual {v0, v3}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v25

    check-cast v25, Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;

    .line 212
    .local v25, "builderAnno":Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;
    if-eqz v25, :cond_1

    .line 213
    invoke-interface/range {v25 .. v25}, Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;->withPrefix()Ljava/lang/String;

    move-result-object v42

    .line 216
    :cond_1
    if-eqz v42, :cond_2

    invoke-virtual/range {v42 .. v42}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_3

    .line 217
    :cond_2
    const-string v42, "with"

    .line 220
    :cond_3
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    move-result-object v4

    array-length v0, v4

    move/from16 v18, v0

    const/4 v3, 0x0

    :goto_1
    move/from16 v0, v18

    if-ge v3, v0, :cond_12

    aget-object v12, v4, v3

    .line 221
    .local v12, "method":Ljava/lang/reflect/Method;
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v10

    invoke-static {v10}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v10

    if-eqz v10, :cond_f

    .line 220
    :cond_4
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    .end local v12    # "method":Ljava/lang/reflect/Method;
    .end local v25    # "builderAnno":Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;
    .end local v32    # "defaultConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    .end local v42    # "withPrefix":Ljava/lang/String;
    :cond_5
    move-object/from16 v3, v27

    .line 135
    goto :goto_0

    .line 139
    .restart local v32    # "defaultConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    :cond_6
    if-nez v32, :cond_0

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Class;->isInterface()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Class;->getModifiers()I

    move-result v3

    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v3

    if-nez v3, :cond_0

    .line 140
    invoke-static/range {p0 .. p0}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->getCreatorConstructor(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v31

    .line 141
    .local v31, "creatorConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    if-eqz v31, :cond_a

    .line 142
    invoke-static/range {v31 .. v31}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    .line 143
    move-object/from16 v0, v22

    move-object/from16 v1, v31

    invoke-virtual {v0, v1}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->setCreatorConstructor(Ljava/lang/reflect/Constructor;)V

    .line 145
    const/16 v35, 0x0

    .local v35, "i":I
    :goto_3
    invoke-virtual/range {v31 .. v31}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v3

    array-length v3, v3

    move/from16 v0, v35

    if-ge v0, v3, :cond_30

    .line 146
    invoke-virtual/range {v31 .. v31}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    move-result-object v3

    aget-object v40, v3, v35

    .line 147
    .local v40, "paramAnnotations":[Ljava/lang/annotation/Annotation;
    const/16 v34, 0x0

    .line 148
    .local v34, "fieldAnnotation":Lcom/alibaba/fastjson/annotation/JSONField;
    move-object/from16 v0, v40

    array-length v4, v0

    const/4 v3, 0x0

    :goto_4
    if-ge v3, v4, :cond_7

    aget-object v39, v40, v3

    .line 149
    .local v39, "paramAnnotation":Ljava/lang/annotation/Annotation;
    move-object/from16 v0, v39

    instance-of v10, v0, Lcom/alibaba/fastjson/annotation/JSONField;

    if-eqz v10, :cond_8

    move-object/from16 v34, v39

    .line 150
    check-cast v34, Lcom/alibaba/fastjson/annotation/JSONField;

    .line 154
    .end local v39    # "paramAnnotation":Ljava/lang/annotation/Annotation;
    :cond_7
    if-nez v34, :cond_9

    .line 155
    new-instance v3, Lcom/alibaba/fastjson/JSONException;

    const-string v4, "illegal json creator"

    invoke-direct {v3, v4}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v3

    .line 148
    .restart local v39    # "paramAnnotation":Ljava/lang/annotation/Annotation;
    :cond_8
    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    .line 158
    .end local v39    # "paramAnnotation":Ljava/lang/annotation/Annotation;
    :cond_9
    invoke-virtual/range {v31 .. v31}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v3

    aget-object v5, v3, v35

    .line 159
    .local v5, "fieldClass":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    invoke-virtual/range {v31 .. v31}, Ljava/lang/reflect/Constructor;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    move-result-object v3

    aget-object v6, v3, v35

    .line 160
    .local v6, "fieldType":Ljava/lang/reflect/Type;
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v0, p0

    invoke-static {v0, v3}, Lcom/alibaba/fastjson/util/TypeUtils;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 161
    .local v7, "field":Ljava/lang/reflect/Field;
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->ordinal()I

    move-result v8

    .line 162
    .local v8, "ordinal":I
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->serialzeFeatures()[Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-result-object v3

    invoke-static {v3}, Lcom/alibaba/fastjson/serializer/SerializerFeature;->of([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I

    move-result v9

    .line 163
    .local v9, "serialzeFeatures":I
    new-instance v2, Lcom/alibaba/fastjson/util/FieldInfo;

    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, p0

    invoke-direct/range {v2 .. v9}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/lang/reflect/Field;II)V

    .line 165
    .local v2, "fieldInfo":Lcom/alibaba/fastjson/util/FieldInfo;
    move-object/from16 v0, v22

    invoke-virtual {v0, v2}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    .line 145
    add-int/lit8 v35, v35, 0x1

    goto :goto_3

    .line 170
    .end local v2    # "fieldInfo":Lcom/alibaba/fastjson/util/FieldInfo;
    .end local v5    # "fieldClass":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    .end local v6    # "fieldType":Ljava/lang/reflect/Type;
    .end local v7    # "field":Ljava/lang/reflect/Field;
    .end local v8    # "ordinal":I
    .end local v9    # "serialzeFeatures":I
    .end local v34    # "fieldAnnotation":Lcom/alibaba/fastjson/annotation/JSONField;
    .end local v35    # "i":I
    .end local v40    # "paramAnnotations":[Ljava/lang/annotation/Annotation;
    :cond_a
    invoke-static/range {p0 .. p0}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->getFactoryMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v33

    .line 171
    .local v33, "factoryMethod":Ljava/lang/reflect/Method;
    if-eqz v33, :cond_e

    .line 172
    invoke-static/range {v33 .. v33}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    .line 173
    move-object/from16 v0, v22

    move-object/from16 v1, v33

    invoke-virtual {v0, v1}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->setFactoryMethod(Ljava/lang/reflect/Method;)V

    .line 175
    const/16 v35, 0x0

    .restart local v35    # "i":I
    :goto_5
    invoke-virtual/range {v33 .. v33}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v3

    array-length v3, v3

    move/from16 v0, v35

    if-ge v0, v3, :cond_30

    .line 176
    invoke-virtual/range {v33 .. v33}, Ljava/lang/reflect/Method;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    move-result-object v3

    aget-object v40, v3, v35

    .line 177
    .restart local v40    # "paramAnnotations":[Ljava/lang/annotation/Annotation;
    const/16 v34, 0x0

    .line 178
    .restart local v34    # "fieldAnnotation":Lcom/alibaba/fastjson/annotation/JSONField;
    move-object/from16 v0, v40

    array-length v4, v0

    const/4 v3, 0x0

    :goto_6
    if-ge v3, v4, :cond_b

    aget-object v39, v40, v3

    .line 179
    .restart local v39    # "paramAnnotation":Ljava/lang/annotation/Annotation;
    move-object/from16 v0, v39

    instance-of v10, v0, Lcom/alibaba/fastjson/annotation/JSONField;

    if-eqz v10, :cond_c

    move-object/from16 v34, v39

    .line 180
    check-cast v34, Lcom/alibaba/fastjson/annotation/JSONField;

    .line 184
    .end local v39    # "paramAnnotation":Ljava/lang/annotation/Annotation;
    :cond_b
    if-nez v34, :cond_d

    .line 185
    new-instance v3, Lcom/alibaba/fastjson/JSONException;

    const-string v4, "illegal json creator"

    invoke-direct {v3, v4}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v3

    .line 178
    .restart local v39    # "paramAnnotation":Ljava/lang/annotation/Annotation;
    :cond_c
    add-int/lit8 v3, v3, 0x1

    goto :goto_6

    .line 188
    .end local v39    # "paramAnnotation":Ljava/lang/annotation/Annotation;
    :cond_d
    invoke-virtual/range {v33 .. v33}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v3

    aget-object v5, v3, v35

    .line 189
    .restart local v5    # "fieldClass":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    invoke-virtual/range {v33 .. v33}, Ljava/lang/reflect/Method;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    move-result-object v3

    aget-object v6, v3, v35

    .line 190
    .restart local v6    # "fieldType":Ljava/lang/reflect/Type;
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v0, p0

    invoke-static {v0, v3}, Lcom/alibaba/fastjson/util/TypeUtils;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 191
    .restart local v7    # "field":Ljava/lang/reflect/Field;
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->ordinal()I

    move-result v8

    .line 192
    .restart local v8    # "ordinal":I
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->serialzeFeatures()[Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-result-object v3

    invoke-static {v3}, Lcom/alibaba/fastjson/serializer/SerializerFeature;->of([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I

    move-result v9

    .line 193
    .restart local v9    # "serialzeFeatures":I
    new-instance v2, Lcom/alibaba/fastjson/util/FieldInfo;

    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, p0

    invoke-direct/range {v2 .. v9}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/lang/reflect/Field;II)V

    .line 200
    .restart local v2    # "fieldInfo":Lcom/alibaba/fastjson/util/FieldInfo;
    move-object/from16 v0, v22

    invoke-virtual {v0, v2}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    .line 175
    add-int/lit8 v35, v35, 0x1

    goto :goto_5

    .line 205
    .end local v2    # "fieldInfo":Lcom/alibaba/fastjson/util/FieldInfo;
    .end local v5    # "fieldClass":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    .end local v6    # "fieldType":Ljava/lang/reflect/Type;
    .end local v7    # "field":Ljava/lang/reflect/Field;
    .end local v8    # "ordinal":I
    .end local v9    # "serialzeFeatures":I
    .end local v34    # "fieldAnnotation":Lcom/alibaba/fastjson/annotation/JSONField;
    .end local v35    # "i":I
    .end local v40    # "paramAnnotations":[Ljava/lang/annotation/Annotation;
    :cond_e
    new-instance v3, Lcom/alibaba/fastjson/JSONException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "default constructor not found. "

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move-object/from16 v0, p0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v3

    .line 225
    .end local v31    # "creatorConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    .end local v33    # "factoryMethod":Ljava/lang/reflect/Method;
    .restart local v12    # "method":Ljava/lang/reflect/Method;
    .restart local v25    # "builderAnno":Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;
    .restart local v42    # "withPrefix":Ljava/lang/String;
    :cond_f
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v10

    move-object/from16 v0, v27

    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    .line 229
    const/4 v8, 0x0

    .restart local v8    # "ordinal":I
    const/4 v9, 0x0

    .line 231
    .restart local v9    # "serialzeFeatures":I
    const-class v10, Lcom/alibaba/fastjson/annotation/JSONField;

    invoke-virtual {v12, v10}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v21

    check-cast v21, Lcom/alibaba/fastjson/annotation/JSONField;

    .line 233
    .local v21, "annotation":Lcom/alibaba/fastjson/annotation/JSONField;
    if-nez v21, :cond_10

    .line 234
    move-object/from16 v0, p0

    invoke-static {v0, v12}, Lcom/alibaba/fastjson/util/TypeUtils;->getSupperMethodAnnotation(Ljava/lang/Class;Ljava/lang/reflect/Method;)Lcom/alibaba/fastjson/annotation/JSONField;

    move-result-object v21

    .line 237
    :cond_10
    if-eqz v21, :cond_11

    .line 238
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->deserialize()Z

    move-result v10

    if-eqz v10, :cond_4

    .line 242
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->ordinal()I

    move-result v8

    .line 243
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->serialzeFeatures()[Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-result-object v10

    invoke-static {v10}, Lcom/alibaba/fastjson/serializer/SerializerFeature;->of([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I

    move-result v9

    .line 245
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-eqz v10, :cond_11

    .line 246
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v11

    .line 247
    .local v11, "propertyName":Ljava/lang/String;
    new-instance v10, Lcom/alibaba/fastjson/util/FieldInfo;

    const/4 v13, 0x0

    move-object/from16 v14, p0

    move-object/from16 v15, p1

    move/from16 v16, v8

    move/from16 v17, v9

    invoke-direct/range {v10 .. v17}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Class;Ljava/lang/reflect/Type;II)V

    move-object/from16 v0, v22

    invoke-virtual {v0, v10}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    .line 248
    invoke-static {v12}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    goto/16 :goto_2

    .line 253
    .end local v11    # "propertyName":Ljava/lang/String;
    :cond_11
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v38

    .line 254
    .local v38, "methodName":Ljava/lang/String;
    move-object/from16 v0, v38

    move-object/from16 v1, v42

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_4

    .line 258
    invoke-virtual/range {v38 .. v38}, Ljava/lang/String;->length()I

    move-result v10

    invoke-virtual/range {v42 .. v42}, Ljava/lang/String;->length()I

    move-result v13

    if-le v10, v13, :cond_4

    .line 262
    invoke-virtual/range {v42 .. v42}, Ljava/lang/String;->length()I

    move-result v10

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    move-result v28

    .line 264
    .local v28, "c0":C
    invoke-static/range {v28 .. v28}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v10

    if-eqz v10, :cond_4

    .line 268
    new-instance v41, Ljava/lang/StringBuilder;

    invoke-virtual/range {v42 .. v42}, Ljava/lang/String;->length()I

    move-result v10

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v0, v41

    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 269
    .local v41, "properNameBuilder":Ljava/lang/StringBuilder;
    const/4 v10, 0x0

    invoke-static/range {v28 .. v28}, Ljava/lang/Character;->toLowerCase(C)C

    move-result v13

    move-object/from16 v0, v41

    invoke-virtual {v0, v10, v13}, Ljava/lang/StringBuilder;->setCharAt(IC)V

    .line 271
    invoke-virtual/range {v41 .. v41}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 273
    .restart local v11    # "propertyName":Ljava/lang/String;
    new-instance v10, Lcom/alibaba/fastjson/util/FieldInfo;

    const/4 v13, 0x0

    move-object/from16 v14, p0

    move-object/from16 v15, p1

    move/from16 v16, v8

    move/from16 v17, v9

    invoke-direct/range {v10 .. v17}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Class;Ljava/lang/reflect/Type;II)V

    move-object/from16 v0, v22

    invoke-virtual {v0, v10}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    .line 274
    invoke-static {v12}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    goto/16 :goto_2

    .line 277
    .end local v8    # "ordinal":I
    .end local v9    # "serialzeFeatures":I
    .end local v11    # "propertyName":Ljava/lang/String;
    .end local v12    # "method":Ljava/lang/reflect/Method;
    .end local v21    # "annotation":Lcom/alibaba/fastjson/annotation/JSONField;
    .end local v28    # "c0":C
    .end local v38    # "methodName":Ljava/lang/String;
    .end local v41    # "properNameBuilder":Ljava/lang/StringBuilder;
    :cond_12
    if-eqz v27, :cond_18

    .line 278
    const-class v3, Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;

    move-object/from16 v0, v27

    invoke-virtual {v0, v3}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v26

    check-cast v26, Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;

    .line 280
    .local v26, "builderAnnotation":Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;
    const/16 v24, 0x0

    .line 281
    .local v24, "buildMethodName":Ljava/lang/String;
    if-eqz v26, :cond_13

    .line 282
    invoke-interface/range {v26 .. v26}, Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;->buildMethod()Ljava/lang/String;

    move-result-object v24

    .line 285
    :cond_13
    if-eqz v24, :cond_14

    invoke-virtual/range {v24 .. v24}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_15

    .line 286
    :cond_14
    const-string v24, "build"

    .line 289
    :cond_15
    const/16 v23, 0x0

    .line 291
    .local v23, "buildMethod":Ljava/lang/reflect/Method;
    const/4 v3, 0x0

    :try_start_0
    new-array v3, v3, [Ljava/lang/Class;

    move-object/from16 v0, v27

    move-object/from16 v1, v24

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_2

    move-result-object v23

    .line 298
    :goto_7
    if-nez v23, :cond_16

    .line 300
    :try_start_1
    const-string v3, "create"

    const/4 v4, 0x0

    new-array v4, v4, [Ljava/lang/Class;

    move-object/from16 v0, v27

    invoke-virtual {v0, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    move-result-object v23

    .line 308
    :cond_16
    :goto_8
    if-nez v23, :cond_17

    .line 309
    new-instance v3, Lcom/alibaba/fastjson/JSONException;

    const-string v4, "buildMethod not found."

    invoke-direct {v3, v4}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v3

    .line 312
    :cond_17
    invoke-virtual/range {v22 .. v23}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->setBuildMethod(Ljava/lang/reflect/Method;)V

    .line 313
    invoke-static/range {v23 .. v23}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    .line 317
    .end local v23    # "buildMethod":Ljava/lang/reflect/Method;
    .end local v24    # "buildMethodName":Ljava/lang/String;
    .end local v25    # "builderAnno":Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;
    .end local v26    # "builderAnnotation":Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;
    .end local v42    # "withPrefix":Ljava/lang/String;
    :cond_18
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    move-result-object v4

    array-length v0, v4

    move/from16 v43, v0

    const/4 v3, 0x0

    :goto_9
    move/from16 v0, v43

    if-ge v3, v0, :cond_25

    aget-object v12, v4, v3

    .line 318
    .restart local v12    # "method":Ljava/lang/reflect/Method;
    const/4 v8, 0x0

    .restart local v8    # "ordinal":I
    const/4 v9, 0x0

    .line 319
    .restart local v9    # "serialzeFeatures":I
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v38

    .line 320
    .restart local v38    # "methodName":Ljava/lang/String;
    invoke-virtual/range {v38 .. v38}, Ljava/lang/String;->length()I

    move-result v10

    const/4 v13, 0x4

    if-ge v10, v13, :cond_1a

    .line 317
    :cond_19
    :goto_a
    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    .line 324
    :cond_1a
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v10

    invoke-static {v10}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v10

    if-nez v10, :cond_19

    .line 329
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v10

    sget-object v13, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    invoke-virtual {v10, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1b

    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v10

    move-object/from16 v0, p0

    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_19

    .line 333
    :cond_1b
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v10

    array-length v10, v10

    const/4 v13, 0x1

    if-ne v10, v13, :cond_19

    .line 337
    const-class v10, Lcom/alibaba/fastjson/annotation/JSONField;

    invoke-virtual {v12, v10}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v21

    check-cast v21, Lcom/alibaba/fastjson/annotation/JSONField;

    .line 339
    .restart local v21    # "annotation":Lcom/alibaba/fastjson/annotation/JSONField;
    if-nez v21, :cond_1c

    .line 340
    move-object/from16 v0, p0

    invoke-static {v0, v12}, Lcom/alibaba/fastjson/util/TypeUtils;->getSupperMethodAnnotation(Ljava/lang/Class;Ljava/lang/reflect/Method;)Lcom/alibaba/fastjson/annotation/JSONField;

    move-result-object v21

    .line 343
    :cond_1c
    if-eqz v21, :cond_1d

    .line 344
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->deserialize()Z

    move-result v10

    if-eqz v10, :cond_19

    .line 348
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->ordinal()I

    move-result v8

    .line 349
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->serialzeFeatures()[Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-result-object v10

    invoke-static {v10}, Lcom/alibaba/fastjson/serializer/SerializerFeature;->of([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I

    move-result v9

    .line 351
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-eqz v10, :cond_1d

    .line 352
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v11

    .line 353
    .restart local v11    # "propertyName":Ljava/lang/String;
    new-instance v10, Lcom/alibaba/fastjson/util/FieldInfo;

    const/4 v13, 0x0

    move-object/from16 v14, p0

    move-object/from16 v15, p1

    move/from16 v16, v8

    move/from16 v17, v9

    invoke-direct/range {v10 .. v17}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Class;Ljava/lang/reflect/Type;II)V

    move-object/from16 v0, v22

    invoke-virtual {v0, v10}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    .line 354
    invoke-static {v12}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    goto :goto_a

    .line 359
    .end local v11    # "propertyName":Ljava/lang/String;
    :cond_1d
    const-string v10, "set"

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_19

    .line 363
    const/4 v10, 0x3

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    move-result v29

    .line 366
    .local v29, "c3":C
    invoke-static/range {v29 .. v29}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v10

    if-nez v10, :cond_1e

    const/16 v10, 0x200

    move/from16 v0, v29

    if-le v0, v10, :cond_21

    .line 369
    :cond_1e
    sget-boolean v10, Lcom/alibaba/fastjson/util/TypeUtils;->compatibleWithJavaBean:Z

    if-eqz v10, :cond_20

    .line 370
    const/4 v10, 0x3

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lcom/alibaba/fastjson/util/TypeUtils;->decapitalize(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .restart local v11    # "propertyName":Ljava/lang/String;
    move-object v14, v11

    .line 384
    .end local v11    # "propertyName":Ljava/lang/String;
    :goto_b
    move-object/from16 v0, p0

    invoke-static {v0, v14}, Lcom/alibaba/fastjson/util/TypeUtils;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 385
    .restart local v7    # "field":Ljava/lang/reflect/Field;
    if-nez v7, :cond_1f

    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v10

    const/4 v13, 0x0

    aget-object v10, v10, v13

    sget-object v13, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-ne v10, v13, :cond_1f

    .line 386
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "is"

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const/4 v13, 0x0

    invoke-virtual {v14, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    invoke-static {v13}, Ljava/lang/Character;->toUpperCase(C)C

    move-result v13

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v10

    const/4 v13, 0x1

    invoke-virtual {v14, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v36

    .line 387
    .local v36, "isFieldName":Ljava/lang/String;
    move-object/from16 v0, p0

    move-object/from16 v1, v36

    invoke-static {v0, v1}, Lcom/alibaba/fastjson/util/TypeUtils;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 390
    .end local v36    # "isFieldName":Ljava/lang/String;
    :cond_1f
    if-eqz v7, :cond_24

    .line 391
    const-class v10, Lcom/alibaba/fastjson/annotation/JSONField;

    invoke-virtual {v7, v10}, Ljava/lang/reflect/Field;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v34

    check-cast v34, Lcom/alibaba/fastjson/annotation/JSONField;

    .line 393
    .restart local v34    # "fieldAnnotation":Lcom/alibaba/fastjson/annotation/JSONField;
    if-eqz v34, :cond_24

    .line 394
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->ordinal()I

    move-result v8

    .line 395
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->serialzeFeatures()[Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-result-object v10

    invoke-static {v10}, Lcom/alibaba/fastjson/serializer/SerializerFeature;->of([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I

    move-result v9

    .line 397
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-eqz v10, :cond_24

    .line 398
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v11

    .line 399
    .restart local v11    # "propertyName":Ljava/lang/String;
    new-instance v10, Lcom/alibaba/fastjson/util/FieldInfo;

    move-object v13, v7

    move-object/from16 v14, p0

    move-object/from16 v15, p1

    move/from16 v16, v8

    move/from16 v17, v9

    invoke-direct/range {v10 .. v17}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Class;Ljava/lang/reflect/Type;II)V

    move-object/from16 v0, v22

    invoke-virtual {v0, v10}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    goto/16 :goto_a

    .line 372
    .end local v7    # "field":Ljava/lang/reflect/Field;
    .end local v11    # "propertyName":Ljava/lang/String;
    .end local v34    # "fieldAnnotation":Lcom/alibaba/fastjson/annotation/JSONField;
    :cond_20
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v13, 0x3

    move-object/from16 v0, v38

    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    invoke-static {v13}, Ljava/lang/Character;->toLowerCase(C)C

    move-result v13

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v10

    const/4 v13, 0x4

    move-object/from16 v0, v38

    invoke-virtual {v0, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .restart local v11    # "propertyName":Ljava/lang/String;
    move-object v14, v11

    goto/16 :goto_b

    .line 374
    .end local v11    # "propertyName":Ljava/lang/String;
    :cond_21
    const/16 v10, 0x5f

    move/from16 v0, v29

    if-ne v0, v10, :cond_22

    .line 375
    const/4 v10, 0x4

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    .restart local v11    # "propertyName":Ljava/lang/String;
    move-object v14, v11

    goto/16 :goto_b

    .line 376
    .end local v11    # "propertyName":Ljava/lang/String;
    :cond_22
    const/16 v10, 0x66

    move/from16 v0, v29

    if-ne v0, v10, :cond_23

    .line 377
    const/4 v10, 0x3

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    .restart local v11    # "propertyName":Ljava/lang/String;
    move-object v14, v11

    goto/16 :goto_b

    .line 378
    .end local v11    # "propertyName":Ljava/lang/String;
    :cond_23
    invoke-virtual/range {v38 .. v38}, Ljava/lang/String;->length()I

    move-result v10

    const/4 v13, 0x5

    if-lt v10, v13, :cond_19

    const/4 v10, 0x4

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    invoke-static {v10}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v10

    if-eqz v10, :cond_19

    .line 379
    const/4 v10, 0x3

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lcom/alibaba/fastjson/util/TypeUtils;->decapitalize(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    move-object v14, v11

    goto/16 :goto_b

    .line 407
    .restart local v7    # "field":Ljava/lang/reflect/Field;
    :cond_24
    new-instance v13, Lcom/alibaba/fastjson/util/FieldInfo;

    const/16 v16, 0x0

    move-object v15, v12

    move-object/from16 v17, p0

    move-object/from16 v18, p1

    move/from16 v19, v8

    move/from16 v20, v9

    invoke-direct/range {v13 .. v20}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Class;Ljava/lang/reflect/Type;II)V

    move-object/from16 v0, v22

    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    .line 408
    invoke-static {v12}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    goto/16 :goto_a

    .line 411
    .end local v7    # "field":Ljava/lang/reflect/Field;
    .end local v8    # "ordinal":I
    .end local v9    # "serialzeFeatures":I
    .end local v12    # "method":Ljava/lang/reflect/Method;
    .end local v21    # "annotation":Lcom/alibaba/fastjson/annotation/JSONField;
    .end local v29    # "c3":C
    .end local v38    # "methodName":Ljava/lang/String;
    :cond_25
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Class;->getFields()[Ljava/lang/reflect/Field;

    move-result-object v4

    array-length v10, v4

    const/4 v3, 0x0

    :goto_c
    if-ge v3, v10, :cond_2b

    aget-object v7, v4, v3

    .line 412
    .restart local v7    # "field":Ljava/lang/reflect/Field;
    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v13

    invoke-static {v13}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v13

    if-eqz v13, :cond_27

    .line 411
    :cond_26
    :goto_d
    add-int/lit8 v3, v3, 0x1

    goto :goto_c

    .line 416
    :cond_27
    const/16 v30, 0x0

    .line 417
    .local v30, "contains":Z
    invoke-virtual/range {v22 .. v22}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->getFieldList()Ljava/util/List;

    move-result-object v13

    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :cond_28
    :goto_e
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_29

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v37

    check-cast v37, Lcom/alibaba/fastjson/util/FieldInfo;

    .line 418
    .local v37, "item":Lcom/alibaba/fastjson/util/FieldInfo;
    invoke-virtual/range {v37 .. v37}, Lcom/alibaba/fastjson/util/FieldInfo;->getName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_28

    .line 419
    const/16 v30, 0x1

    .line 420
    goto :goto_e

    .line 424
    .end local v37    # "item":Lcom/alibaba/fastjson/util/FieldInfo;
    :cond_29
    if-nez v30, :cond_26

    .line 428
    const/4 v8, 0x0

    .restart local v8    # "ordinal":I
    const/4 v9, 0x0

    .line 429
    .restart local v9    # "serialzeFeatures":I
    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v11

    .line 431
    .restart local v11    # "propertyName":Ljava/lang/String;
    const-class v13, Lcom/alibaba/fastjson/annotation/JSONField;

    invoke-virtual {v7, v13}, Ljava/lang/reflect/Field;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v34

    check-cast v34, Lcom/alibaba/fastjson/annotation/JSONField;

    .line 433
    .restart local v34    # "fieldAnnotation":Lcom/alibaba/fastjson/annotation/JSONField;
    if-eqz v34, :cond_2a

    .line 434
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->ordinal()I

    move-result v8

    .line 435
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->serialzeFeatures()[Lcom/alibaba/fastjson/serializer/SerializerFeature;

    move-result-object v13

    invoke-static {v13}, Lcom/alibaba/fastjson/serializer/SerializerFeature;->of([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I

    move-result v9

    .line 437
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v13

    if-eqz v13, :cond_2a

    .line 438
    invoke-interface/range {v34 .. v34}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v11

    .line 441
    :cond_2a
    new-instance v13, Lcom/alibaba/fastjson/util/FieldInfo;

    const/4 v15, 0x0

    move-object v14, v11

    move-object/from16 v16, v7

    move-object/from16 v17, p0

    move-object/from16 v18, p1

    move/from16 v19, v8

    move/from16 v20, v9

    invoke-direct/range {v13 .. v20}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Class;Ljava/lang/reflect/Type;II)V

    move-object/from16 v0, v22

    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    goto :goto_d

    .line 444
    .end local v7    # "field":Ljava/lang/reflect/Field;
    .end local v8    # "ordinal":I
    .end local v9    # "serialzeFeatures":I
    .end local v11    # "propertyName":Ljava/lang/String;
    .end local v30    # "contains":Z
    .end local v34    # "fieldAnnotation":Lcom/alibaba/fastjson/annotation/JSONField;
    :cond_2b
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    move-result-object v4

    array-length v0, v4

    move/from16 v16, v0

    const/4 v3, 0x0

    :goto_f
    move/from16 v0, v16

    if-ge v3, v0, :cond_30

    aget-object v12, v4, v3

    .line 445
    .restart local v12    # "method":Ljava/lang/reflect/Method;
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v38

    .line 446
    .restart local v38    # "methodName":Ljava/lang/String;
    invoke-virtual/range {v38 .. v38}, Ljava/lang/String;->length()I

    move-result v10

    const/4 v13, 0x4

    if-ge v10, v13, :cond_2d

    .line 444
    :cond_2c
    :goto_10
    add-int/lit8 v3, v3, 0x1

    goto :goto_f

    .line 450
    :cond_2d
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v10

    invoke-static {v10}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v10

    if-nez v10, :cond_2c

    .line 454
    const-string v10, "get"

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_2c

    const/4 v10, 0x3

    move-object/from16 v0, v38

    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    invoke-static {v10}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v10

    if-eqz v10, :cond_2c

    .line 455
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v10

    array-length v10, v10

    if-nez v10, :cond_2c

    .line 459
    const-class v10, Ljava/util/Collection;

    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v13

    invoke-virtual {v10, v13}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v10

    if-nez v10, :cond_2e

    const-class v10, Ljava/util/Map;

    .line 460
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v13

    invoke-virtual {v10, v13}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v10

    if-nez v10, :cond_2e

    const-class v10, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 461
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v13

    if-eq v10, v13, :cond_2e

    const-class v10, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 462
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v13

    if-eq v10, v13, :cond_2e

    const-class v10, Ljava/util/concurrent/atomic/AtomicLong;

    .line 463
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v13

    if-ne v10, v13, :cond_2c

    .line 467
    :cond_2e
    const-class v10, Lcom/alibaba/fastjson/annotation/JSONField;

    invoke-virtual {v12, v10}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v21

    check-cast v21, Lcom/alibaba/fastjson/annotation/JSONField;

    .line 468
    .restart local v21    # "annotation":Lcom/alibaba/fastjson/annotation/JSONField;
    if-eqz v21, :cond_2f

    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_2f

    .line 469
    invoke-interface/range {v21 .. v21}, Lcom/alibaba/fastjson/annotation/JSONField;->name()Ljava/lang/String;

    move-result-object v11

    .line 474
    .restart local v11    # "propertyName":Ljava/lang/String;
    :goto_11
    move-object/from16 v0, v22

    invoke-virtual {v0, v11}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->getField(Ljava/lang/String;)Lcom/alibaba/fastjson/util/FieldInfo;

    move-result-object v2

    .line 475
    .restart local v2    # "fieldInfo":Lcom/alibaba/fastjson/util/FieldInfo;
    if-nez v2, :cond_2c

    .line 479
    new-instance v10, Lcom/alibaba/fastjson/util/FieldInfo;

    const/4 v13, 0x0

    move-object/from16 v14, p0

    move-object/from16 v15, p1

    invoke-direct/range {v10 .. v15}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Class;Ljava/lang/reflect/Type;)V

    move-object/from16 v0, v22

    invoke-virtual {v0, v10}, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->add(Lcom/alibaba/fastjson/util/FieldInfo;)Z

    .line 480
    invoke-static {v12}, Lcom/alibaba/fastjson/util/TypeUtils;->setAccessible(Ljava/lang/reflect/AccessibleObject;)V

    goto/16 :goto_10

    .line 471
    .end local v2    # "fieldInfo":Lcom/alibaba/fastjson/util/FieldInfo;
    .end local v11    # "propertyName":Ljava/lang/String;
    :cond_2f
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v13, 0x3

    move-object/from16 v0, v38

    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    invoke-static {v13}, Ljava/lang/Character;->toLowerCase(C)C

    move-result v13

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v10

    const/4 v13, 0x4

    move-object/from16 v0, v38

    invoke-virtual {v0, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .restart local v11    # "propertyName":Ljava/lang/String;
    goto :goto_11

    .line 485
    .end local v11    # "propertyName":Ljava/lang/String;
    .end local v12    # "method":Ljava/lang/reflect/Method;
    .end local v21    # "annotation":Lcom/alibaba/fastjson/annotation/JSONField;
    .end local v38    # "methodName":Ljava/lang/String;
    :cond_30
    return-object v22

    .line 303
    .restart local v23    # "buildMethod":Ljava/lang/reflect/Method;
    .restart local v24    # "buildMethodName":Ljava/lang/String;
    .restart local v25    # "builderAnno":Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;
    .restart local v26    # "builderAnnotation":Lcom/alibaba/fastjson/annotation/JSONPOJOBuilder;
    .restart local v42    # "withPrefix":Ljava/lang/String;
    :catch_0
    move-exception v3

    goto/16 :goto_8

    .line 301
    :catch_1
    move-exception v3

    goto/16 :goto_8

    .line 294
    :catch_2
    move-exception v3

    goto/16 :goto_7

    .line 292
    :catch_3
    move-exception v3

    goto/16 :goto_7
.end method

.method public static getBuilderClass(Ljava/lang/Class;)Ljava/lang/Class;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class",
            "<*>;)",
            "Ljava/lang/Class",
            "<*>;"
        }
    .end annotation

    .prologue
    .local p0, "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    const/4 v2, 0x0

    .line 563
    const-class v3, Lcom/alibaba/fastjson/annotation/JSONType;

    invoke-virtual {p0, v3}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v1

    check-cast v1, Lcom/alibaba/fastjson/annotation/JSONType;

    .line 564
    .local v1, "type":Lcom/alibaba/fastjson/annotation/JSONType;
    if-nez v1, :cond_1

    move-object v0, v2

    .line 574
    :cond_0
    :goto_0
    return-object v0

    .line 568
    :cond_1
    invoke-interface {v1}, Lcom/alibaba/fastjson/annotation/JSONType;->builder()Ljava/lang/Class;

    move-result-object v0

    .line 570
    .local v0, "builderClass":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    const-class v3, Ljava/lang/Void;

    if-ne v0, v3, :cond_0

    move-object v0, v2

    .line 571
    goto :goto_0
.end method

.method public static getCreatorConstructor(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class",
            "<*>;)",
            "Ljava/lang/reflect/Constructor",
            "<*>;"
        }
    .end annotation

    .prologue
    .line 517
    .local p0, "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    const/4 v2, 0x0

    .line 519
    .local v2, "creatorConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object v4

    array-length v5, v4

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v5, :cond_1

    aget-object v1, v4, v3

    .line 520
    .local v1, "constructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    const-class v6, Lcom/alibaba/fastjson/annotation/JSONCreator;

    invoke-virtual {v1, v6}, Ljava/lang/reflect/Constructor;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v0

    check-cast v0, Lcom/alibaba/fastjson/annotation/JSONCreator;

    .line 521
    .local v0, "annotation":Lcom/alibaba/fastjson/annotation/JSONCreator;
    if-eqz v0, :cond_2

    .line 522
    if-eqz v2, :cond_0

    .line 523
    new-instance v3, Lcom/alibaba/fastjson/JSONException;

    const-string v4, "multi-json creator"

    invoke-direct {v3, v4}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v3

    .line 526
    :cond_0
    move-object v2, v1

    .line 530
    .end local v0    # "annotation":Lcom/alibaba/fastjson/annotation/JSONCreator;
    .end local v1    # "constructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    :cond_1
    return-object v2

    .line 519
    .restart local v0    # "annotation":Lcom/alibaba/fastjson/annotation/JSONCreator;
    .restart local v1    # "constructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0
.end method

.method public static getDefaultConstructor(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class",
            "<*>;)",
            "Ljava/lang/reflect/Constructor",
            "<*>;"
        }
    .end annotation

    .prologue
    .local p0, "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    const/4 v3, 0x0

    .line 489
    invoke-virtual {p0}, Ljava/lang/Class;->getModifiers()I

    move-result v2

    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 490
    const/4 v1, 0x0

    .line 513
    :cond_0
    :goto_0
    return-object v1

    .line 493
    :cond_1
    const/4 v1, 0x0

    .line 494
    .local v1, "defaultConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object v4

    array-length v5, v4

    move v2, v3

    :goto_1
    if-ge v2, v5, :cond_2

    aget-object v0, v4, v2

    .line 495
    .local v0, "constructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    invoke-virtual {v0}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v6

    array-length v6, v6

    if-nez v6, :cond_3

    .line 496
    move-object v1, v0

    .line 501
    .end local v0    # "constructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    :cond_2
    if-nez v1, :cond_0

    .line 502
    invoke-virtual {p0}, Ljava/lang/Class;->isMemberClass()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Ljava/lang/Class;->getModifiers()I

    move-result v2

    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v2

    if-nez v2, :cond_0

    .line 503
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object v4

    array-length v5, v4

    move v2, v3

    :goto_2
    if-ge v2, v5, :cond_0

    aget-object v0, v4, v2

    .line 504
    .restart local v0    # "constructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    invoke-virtual {v0}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v6

    array-length v6, v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_4

    .line 505
    invoke-virtual {v0}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v6

    aget-object v6, v6, v3

    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    .line 506
    move-object v1, v0

    .line 507
    goto :goto_0

    .line 494
    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 503
    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_2
.end method

.method public static getFactoryMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class",
            "<*>;)",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    .prologue
    .line 534
    .local p0, "clazz":Ljava/lang/Class;, "Ljava/lang/Class<*>;"
    const/4 v1, 0x0

    .line 536
    .local v1, "factoryMethod":Ljava/lang/reflect/Method;
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object v4

    array-length v5, v4

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v5, :cond_3

    aget-object v2, v4, v3

    .line 537
    .local v2, "method":Ljava/lang/reflect/Method;
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v6

    invoke-static {v6}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v6

    if-nez v6, :cond_1

    .line 536
    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 541
    :cond_1
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {p0, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6

    if-eqz v6, :cond_0

    .line 545
    const-class v6, Lcom/alibaba/fastjson/annotation/JSONCreator;

    invoke-virtual {v2, v6}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v0

    check-cast v0, Lcom/alibaba/fastjson/annotation/JSONCreator;

    .line 546
    .local v0, "annotation":Lcom/alibaba/fastjson/annotation/JSONCreator;
    if-eqz v0, :cond_0

    .line 547
    if-eqz v1, :cond_2

    .line 548
    new-instance v3, Lcom/alibaba/fastjson/JSONException;

    const-string v4, "multi-json creator"

    invoke-direct {v3, v4}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v3

    .line 551
    :cond_2
    move-object v1, v2

    .line 555
    .end local v0    # "annotation":Lcom/alibaba/fastjson/annotation/JSONCreator;
    .end local v2    # "method":Ljava/lang/reflect/Method;
    :cond_3
    return-object v1
.end method


# virtual methods
.method public add(Lcom/alibaba/fastjson/util/FieldInfo;)Z
    .locals 4
    .param p1, "field"    # Lcom/alibaba/fastjson/util/FieldInfo;

    .prologue
    .line 109
    iget-object v1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->fieldList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/alibaba/fastjson/util/FieldInfo;

    .line 110
    .local v0, "item":Lcom/alibaba/fastjson/util/FieldInfo;
    invoke-virtual {v0}, Lcom/alibaba/fastjson/util/FieldInfo;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/alibaba/fastjson/util/FieldInfo;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 111
    invoke-virtual {v0}, Lcom/alibaba/fastjson/util/FieldInfo;->isGetOnly()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p1}, Lcom/alibaba/fastjson/util/FieldInfo;->isGetOnly()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 115
    :cond_1
    invoke-virtual {v0}, Lcom/alibaba/fastjson/util/FieldInfo;->getFieldClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {p1}, Lcom/alibaba/fastjson/util/FieldInfo;->getFieldClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 116
    iget-object v1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->fieldList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 123
    .end local v0    # "item":Lcom/alibaba/fastjson/util/FieldInfo;
    :cond_2
    iget-object v1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->fieldList:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 124
    iget-object v1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->sortedFieldList:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    iget-object v1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->sortedFieldList:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 127
    const/4 v1, 0x1

    :goto_0
    return v1

    .line 120
    .restart local v0    # "item":Lcom/alibaba/fastjson/util/FieldInfo;
    :cond_3
    const/4 v1, 0x0

    goto :goto_0
.end method

.method public getBuildMethod()Ljava/lang/reflect/Method;
    .locals 1

    .prologue
    .line 75
    iget-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->buildMethod:Ljava/lang/reflect/Method;

    return-object v0
.end method

.method public getBuilderClass()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class",
            "<*>;"
        }
    .end annotation

    .prologue
    .line 87
    iget-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->builderClass:Ljava/lang/Class;

    return-object v0
.end method

.method public getClazz()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class",
            "<*>;"
        }
    .end annotation

    .prologue
    .line 83
    iget-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->clazz:Ljava/lang/Class;

    return-object v0
.end method

.method public getCreatorConstructor()Ljava/lang/reflect/Constructor;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/reflect/Constructor",
            "<*>;"
        }
    .end annotation

    .prologue
    .line 59
    iget-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->creatorConstructor:Ljava/lang/reflect/Constructor;

    return-object v0
.end method

.method public getDefaultConstructor()Ljava/lang/reflect/Constructor;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/reflect/Constructor",
            "<*>;"
        }
    .end annotation

    .prologue
    .line 51
    iget-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->defaultConstructor:Ljava/lang/reflect/Constructor;

    return-object v0
.end method

.method public getFactoryMethod()Ljava/lang/reflect/Method;
    .locals 1

    .prologue
    .line 67
    iget-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->factoryMethod:Ljava/lang/reflect/Method;

    return-object v0
.end method

.method public getField(Ljava/lang/String;)Lcom/alibaba/fastjson/util/FieldInfo;
    .locals 3
    .param p1, "propertyName"    # Ljava/lang/String;

    .prologue
    .line 99
    iget-object v1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->fieldList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/alibaba/fastjson/util/FieldInfo;

    .line 100
    .local v0, "item":Lcom/alibaba/fastjson/util/FieldInfo;
    invoke-virtual {v0}, Lcom/alibaba/fastjson/util/FieldInfo;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 105
    .end local v0    # "item":Lcom/alibaba/fastjson/util/FieldInfo;
    :goto_0
    return-object v0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public getFieldList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List",
            "<",
            "Lcom/alibaba/fastjson/util/FieldInfo;",
            ">;"
        }
    .end annotation

    .prologue
    .line 91
    iget-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->fieldList:Ljava/util/List;

    return-object v0
.end method

.method public getParserFeatures()I
    .locals 1

    .prologue
    .line 559
    iget v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->parserFeatures:I

    return v0
.end method

.method public getSortedFieldList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List",
            "<",
            "Lcom/alibaba/fastjson/util/FieldInfo;",
            ">;"
        }
    .end annotation

    .prologue
    .line 95
    iget-object v0, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->sortedFieldList:Ljava/util/List;

    return-object v0
.end method

.method public setBuildMethod(Ljava/lang/reflect/Method;)V
    .locals 0
    .param p1, "buildMethod"    # Ljava/lang/reflect/Method;

    .prologue
    .line 79
    iput-object p1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->buildMethod:Ljava/lang/reflect/Method;

    .line 80
    return-void
.end method

.method public setCreatorConstructor(Ljava/lang/reflect/Constructor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Constructor",
            "<*>;)V"
        }
    .end annotation

    .prologue
    .line 63
    .local p1, "createConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    iput-object p1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->creatorConstructor:Ljava/lang/reflect/Constructor;

    .line 64
    return-void
.end method

.method public setDefaultConstructor(Ljava/lang/reflect/Constructor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Constructor",
            "<*>;)V"
        }
    .end annotation

    .prologue
    .line 55
    .local p1, "defaultConstructor":Ljava/lang/reflect/Constructor;, "Ljava/lang/reflect/Constructor<*>;"
    iput-object p1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->defaultConstructor:Ljava/lang/reflect/Constructor;

    .line 56
    return-void
.end method

.method public setFactoryMethod(Ljava/lang/reflect/Method;)V
    .locals 0
    .param p1, "factoryMethod"    # Ljava/lang/reflect/Method;

    .prologue
    .line 71
    iput-object p1, p0, Lcom/alibaba/fastjson/util/DeserializeBeanInfo;->factoryMethod:Ljava/lang/reflect/Method;

    .line 72
    return-void
.end method
