package com.ecommerce.paiment.Controller;

import com.ecommerce.paiment.Client.CommandeClient;
import com.ecommerce.paiment.Client.NotificationClient;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/webhook")
public class ControllerWebhook {
    @Autowired
    private CommandeClient commandeClient;

    @Autowired
    private NotificationClient notificationClient;

    @Value("${stripe.webhook-secret}")
    private String webhookSecret;

    @PostMapping
    public ResponseEntity<String> handleWebhook(
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String sigHeader) {

        try {

            // Vérifier signature Stripe
            Event event = Webhook.constructEvent(
                    payload,
                    sigHeader,
                    webhookSecret
            );

            System.out.println("Webhook reçu : " + event.getType());

            switch (event.getType()) {

                case "payment_intent.succeeded":

                    PaymentIntent paymentIntent =
                            (PaymentIntent) event
                                    .getDataObjectDeserializer()
                                    .getObject()
                                    .orElse(null);

                    if (paymentIntent != null) {
                        System.out.println("💰 Paiement réussi ID = "
                                + paymentIntent.getId());

                            String commandeId =
                                    paymentIntent.getMetadata().get("commandeId");
                            commandeClient.validerCommande(Long.parseLong(commandeId));
                            String utilisateurId=paymentIntent.getMetadata().get("utilisateurId");
                             notificationClient.envoyerNotif(UUID.fromString(utilisateurId));
                            System.out.println("Commande ID = " + commandeId);
                    }

                    break;

                case "payment_intent.payment_failed":

                    System.out.println("⛔ Paiement échoué");

                    break;

                default:
                    System.out.println("⚠️ Événement ignoré : "
                            + event.getType());

            }

            return ResponseEntity.ok("Webhook traité");

        } catch (Exception e) {

            System.out.println("Webhook erreur : " + e.getMessage());

            return ResponseEntity.status(400)
                    .body("Webhook erreur");
        }
    }
}
