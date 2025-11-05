package com.example.umc9th.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QMission is a Querydsl query type for Mission
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMission extends EntityPathBase<Mission> {

    private static final long serialVersionUID = -1792394051L;

    public static final QMission mission = new QMission("mission");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final DatePath<java.time.LocalDate> leftDate = createDate("leftDate", java.time.LocalDate.class);

    public final NumberPath<Integer> money = createNumber("money", Integer.class);

    public final NumberPath<Integer> point = createNumber("point", Integer.class);

    public final ListPath<PointHistory, QPointHistory> pointHistories = this.<PointHistory, QPointHistory>createList("pointHistories", PointHistory.class, QPointHistory.class, PathInits.DIRECT2);

    public final StringPath restaurant = createString("restaurant");

    public final ListPath<RestaurantMission, QRestaurantMission> restaurantMissions = this.<RestaurantMission, QRestaurantMission>createList("restaurantMissions", RestaurantMission.class, QRestaurantMission.class, PathInits.DIRECT2);

    public final ListPath<UserMission, QUserMission> userMissions = this.<UserMission, QUserMission>createList("userMissions", UserMission.class, QUserMission.class, PathInits.DIRECT2);

    public QMission(String variable) {
        super(Mission.class, forVariable(variable));
    }

    public QMission(Path<? extends Mission> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMission(PathMetadata metadata) {
        super(Mission.class, metadata);
    }

}

