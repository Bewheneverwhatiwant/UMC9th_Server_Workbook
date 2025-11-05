package com.example.umc9th.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QRestaurantMission is a Querydsl query type for RestaurantMission
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRestaurantMission extends EntityPathBase<RestaurantMission> {

    private static final long serialVersionUID = 640569728L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QRestaurantMission restaurantMission = new QRestaurantMission("restaurantMission");

    public final DatePath<java.time.LocalDate> expireDate = createDate("expireDate", java.time.LocalDate.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final QMission mission;

    public final QRestaurant restaurant;

    public QRestaurantMission(String variable) {
        this(RestaurantMission.class, forVariable(variable), INITS);
    }

    public QRestaurantMission(Path<? extends RestaurantMission> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QRestaurantMission(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QRestaurantMission(PathMetadata metadata, PathInits inits) {
        this(RestaurantMission.class, metadata, inits);
    }

    public QRestaurantMission(Class<? extends RestaurantMission> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.mission = inits.isInitialized("mission") ? new QMission(forProperty("mission")) : null;
        this.restaurant = inits.isInitialized("restaurant") ? new QRestaurant(forProperty("restaurant"), inits.get("restaurant")) : null;
    }

}

