package re.bt3.dto;

import lombok.Data;

@Data
public class ImportExportRequest {

    private String sku;

    private Long quantity;

    private Long keeperId;
}