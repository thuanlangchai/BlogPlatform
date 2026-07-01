package com.minhthuan.blogplatform.domain.notification.mapper;

import com.minhthuan.blogplatform.domain.notification.dto.NotificationResponse;
import com.minhthuan.blogplatform.domain.notification.entity.Notification;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotificationMapper {
    @Mapping(source = "actor.fullName", target = "actorFullName")
    NotificationResponse toNotificationResponse(Notification notification);
}
