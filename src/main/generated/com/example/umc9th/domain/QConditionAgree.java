package com.example.umc9th.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QConditionAgree is a Querydsl query type for ConditionAgree
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QConditionAgree extends EntityPathBase<ConditionAgree> {

    private static final long serialVersionUID = 287279616L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QConditionAgree conditionAgree = new QConditionAgree("conditionAgree");

    public final DateTimePath<java.time.LocalDateTime> agreedAt = createDateTime("agreedAt", java.time.LocalDateTime.class);

    public final QCondition condition;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final QUser user;

    public QConditionAgree(String variable) {
        this(ConditionAgree.class, forVariable(variable), INITS);
    }

    public QConditionAgree(Path<? extends ConditionAgree> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QConditionAgree(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QConditionAgree(PathMetadata metadata, PathInits inits) {
        this(ConditionAgree.class, metadata, inits);
    }

    public QConditionAgree(Class<? extends ConditionAgree> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.condition = inits.isInitialized("condition") ? new QCondition(forProperty("condition")) : null;
        this.user = inits.isInitialized("user") ? new QUser(forProperty("user")) : null;
    }

}

