//package com.iuova.iuova_backend.mapper;
//
//import com.iuova.iuova_backend.model.dto.response.QuoteResponse;
//import com.iuova.iuova_backend.model.entity.Quotation;
//
//public class QuoteMapper {
//
//    public static QuoteResponse toResponse(Quotation q) {
//
//        return new QuoteResponse(
//                q.getId(),
//                q.getUnitPrice(),
//                q.getQuantity(),
//                q.getLeadTimeDays(),
//                q.getNotes(),
//                q.getRequest().getId(),
//                q.getRequest().getTitle(),
//                q.getVendor().getId(),
//                q.getVendor().getCompanyName(),
//                q.getAccepted()
//        );
//    }
//}