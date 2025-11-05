package com.example.umc9th.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCondition is a Querydsl query type for Condition
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCondition extends EntityPathBase<Condition> {

    private static final long serialVersionUID = 1980964876L;

    public static final QCondition condition = new QCondition("condition");

    public final ListPath<ConditionAgree, QConditionAgree> conditionAgrees = this.<ConditionAgree, QConditionAgree>createList("conditionAgrees", ConditionAgree.class, QConditionAgree.class, PathInits.DIRECT2);

    public final StringPath content = createString("content");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final BooleanPath isEssential = createBoolean("isEssential");

    public final StringPath title = createString("title");

    public QCondition(String variable) {
        super(Condition.class, forVariable(variable));
    }

    public QCondition(Path<? extends Condition> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCondition(PathMetadata metadata) {
        super(Condition.class, metadata);
    }

}

