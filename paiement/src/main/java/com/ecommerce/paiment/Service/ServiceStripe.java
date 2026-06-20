package com.ecommerce.paiment.Service;

import Dto.ResponseCommande;
import com.ecommerce.paiment.Client.CommandeClient;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


@Service
public class ServiceStripe {
    @Autowired
    private CommandeClient commandeClient;

    public Map<String,String>  CreateIntentPayment(Long commandeId ,String device) throws Exception
    {
        ResponseCommande response =commandeClient.getMontant(commandeId);
        double montant=response.getMontantTotal();
        UUID utilisateurId=response.getUtilisateurId();
        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()

                .setCurrency("eur")
                .setAmount((long) montant*1000)
                .putMetadata("commandeId",commandeId.toString())
                .putMetadata("utilisateurId",utilisateurId.toString())
                .build();
        PaymentIntent Intent=PaymentIntent.create(params);
        Map<String,String>  res=new HashMap<>();
         res.put("paymentId",Intent.getId());
        res.put("ClientSecret",Intent.getClientSecret());
        res.put("status",Intent.getStatus());
        return res;
    }
    public PaymentIntent recupererIntentPaiement(String id) throws Exception {
        return PaymentIntent.retrieve(id);
    }
    public ResponseCommande ReturnTest(Long id){

        ResponseCommande response =commandeClient.getMontant(id);
        return response;


    }

}
