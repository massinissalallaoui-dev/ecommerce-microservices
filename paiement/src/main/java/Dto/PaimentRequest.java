package Dto;

import lombok.Data;

@Data
public class PaimentRequest {
    private long idCommande;
    private String Device;
}
