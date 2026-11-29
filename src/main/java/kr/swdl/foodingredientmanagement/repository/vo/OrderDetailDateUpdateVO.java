package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailDateUpdateVO {

    private Long orderDetailId;

    private Timestamp manufactureAt;

    private Timestamp storeAt;

    private Long storeId;
}