//package com.iuova.iuova_backend.mapper;
//
//import com.iuova.iuova_backend.model.dto.response.RFQResponse;
//import com.iuova.iuova_backend.model.entity.Request;
//
//public class RFQMapper {
//
//    public static RFQResponse toResponse(Request request) {
//
//        return new RFQResponse(
//                request.getId(),
//                request.getTitle(),
//                request.getDescription(),
//                request.getCategory(),
//                request.getMaterial(),
//                request.getQuantity(),
//                request.getTimeline(),
//                request.getCreatedAt()
//        );
//    }
//}