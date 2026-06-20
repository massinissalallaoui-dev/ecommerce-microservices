package com.ecommerce.paiment.Controller;

import Dto.PaimentRequest;
import com.ecommerce.paiment.Model.PaimentModel;
import com.ecommerce.paiment.Service.ServiceStripe;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/paiement")
public class PaymentController {
    private ServiceStripe serviceStripe;
    public PaymentController(ServiceStripe serviceStripe) {
        this.serviceStripe = serviceStripe;
    }
   @PostMapping("/cree")
    public ResponseEntity<Map<String, String>> creePaiment(@RequestBody PaimentRequest paiment) throws Exception {

       String Device = paiment.getDevice() == null ? "eur" : paiment.getDevice().toLowerCase(Locale.ROOT);
       Map<String, String> resultat = serviceStripe.CreateIntentPayment(paiment.getIdCommande(),Device);
       System.out.println("le paiment est lancer");
    return ResponseEntity.ok(resultat);
   }
    @GetMapping("/{id}")
    public ResponseEntity<?> recupererStatut(@PathVariable String id) throws Exception {
        return ResponseEntity.ok(serviceStripe.recupererIntentPaiement(id));
    }
@GetMapping("/test/{id}")
public ResponseEntity<?> testMontant(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(serviceStripe.ReturnTest(id));
}


}
