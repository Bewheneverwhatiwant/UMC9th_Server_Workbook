package com.example.umc9th.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QAlarmAgree is a Querydsl query type for AlarmAgree
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAlarmAgree extends EntityPathBase<AlarmAgree> {

    private static final long serialVersionUID = 1226604042L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QAlarmAgree alarmAgree = new QAlarmAgree("alarmAgree");

    public final QAlarm alarm;

    public final DateTimePath<java.time.LocalDateTime> grantedAt = createDateTime("grantedAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final QUser user;

    public QAlarmAgree(String variable) {
        this(AlarmAgree.class, forVariable(variable), INITS);
    }

    public QAlarmAgree(Path<? extends AlarmAgree> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QAlarmAgree(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QAlarmAgree(PathMetadata metadata, PathInits inits) {
        this(AlarmAgree.class, metadata, inits);
    }

    public QAlarmAgree(Class<? extends AlarmAgree> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.alarm = inits.isInitialized("alarm") ? new QAlarm(forProperty("alarm")) : null;
        this.user = inits.isInitialized("user") ? new QUser(forProperty("user")) : null;
    }

}

