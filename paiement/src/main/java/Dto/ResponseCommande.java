package Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
public class ResponseCommande {
 private UUID utilisateurId;

 private Double montantTotal;
}
