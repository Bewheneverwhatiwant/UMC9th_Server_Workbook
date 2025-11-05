package com.example.umc9th.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUser is a Querydsl query type for User
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUser extends EntityPathBase<User> {

    private static final long serialVersionUID = 1492346426L;

    public static final QUser user = new QUser("user");

    public final StringPath address = createString("address");

    public final ListPath<AlarmAgree, QAlarmAgree> alarmAgrees = this.<AlarmAgree, QAlarmAgree>createList("alarmAgrees", AlarmAgree.class, QAlarmAgree.class, PathInits.DIRECT2);

    public final DatePath<java.time.LocalDate> birth = createDate("birth", java.time.LocalDate.class);

    public final ListPath<ConditionAgree, QConditionAgree> conditionAgrees = this.<ConditionAgree, QConditionAgree>createList("conditionAgrees", ConditionAgree.class, QConditionAgree.class, PathInits.DIRECT2);

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final StringPath email = createString("email");

    public final StringPath favFood = createString("favFood");

    public final StringPath gender = createString("gender");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final BooleanPath isDeleted = createBoolean("isDeleted");

    public final BooleanPath isPhoneVerify = createBoolean("isPhoneVerify");

    public final StringPath name = createString("name");

    public final StringPath nickname = createString("nickname");

    public final StringPath phone = createString("phone");

    public final NumberPath<Integer> point = createNumber("point", Integer.class);

    public final ListPath<PointHistory, QPointHistory> pointHistories = this.<PointHistory, QPointHistory>createList("pointHistories", PointHistory.class, QPointHistory.class, PathInits.DIRECT2);

    public final ListPath<Qna, QQna> qnas = this.<Qna, QQna>createList("qnas", Qna.class, QQna.class, PathInits.DIRECT2);

    public final ListPath<Review, QReview> reviews = this.<Review, QReview>createList("reviews", Review.class, QReview.class, PathInits.DIRECT2);

    public final DateTimePath<java.time.LocalDateTime> updatedAt = createDateTime("updatedAt", java.time.LocalDateTime.class);

    public final ListPath<UserMission, QUserMission> userMissions = this.<UserMission, QUserMission>createList("userMissions", UserMission.class, QUserMission.class, PathInits.DIRECT2);

    public QUser(String variable) {
        super(User.class, forVariable(variable));
    }

    public QUser(Path<? extends User> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUser(PathMetadata metadata) {
        super(User.class, metadata);
    }

}

