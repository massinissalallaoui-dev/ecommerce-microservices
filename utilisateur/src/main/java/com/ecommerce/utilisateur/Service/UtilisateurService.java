package com.ecommerce.utilisateur.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.ecommerce.utilisateur.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.ecommerce.utilisateur.Repository.*;
import com.ecommerce.utilisateur.model.*;
import com.ecommerce.utilisateur.Dto.*;
import com.ecommerce.utilisateur.exception.*;

@Service
@RequiredArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public List<ResponseUtilisateur> getAllUtilisateurs() {
        List<UtilisateurModel> users = utilisateurRepository.findAll();
        return users.stream()
                .map(user -> new ResponseUtilisateur(
                        user.getId(),
                        user.getNom(),
                        user.getEmail()
                ))
                .collect(Collectors.toList());
    }

    public ResponseUtilisateur createUtilisateur(CreationUtilisateurRequest request) {
        if (utilisateurRepository.findByEmail(request.getEmail().toLowerCase().trim()).isPresent()) {
            throw new EmailDejaExsistantException("Email deja relie a un compte ");
        }

        UtilisateurModel user = new UtilisateurModel();
        user.setNom(request.getNom());
        user.setEmail(request.getEmail().toLowerCase().trim());
        user.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        user.setRole("user");
        utilisateurRepository.save(user);

        return new ResponseUtilisateur(
                user.getId(),
                user.getNom(),
                user.getEmail()
        );
    }

    public ResponseUtilisateur updateUtilisateur(UUID id, UpdateUtilisateurRequest utilisateurModifie) {
        UtilisateurModel user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new UtilisateurNonTrouveException("il nexiste pas un utilisateur avec cette ID"));

        user.setNom(utilisateurModifie.getNom());
        user.setEmail(utilisateurModifie.getEmail().toLowerCase().trim());
        utilisateurRepository.save(user);

        return new ResponseUtilisateur(
                user.getId(),
                user.getNom(),
                user.getEmail()
        );
    }

    public ResponseUtilisateur getUtilisateurById(UUID id) {
        UtilisateurModel user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new UtilisateurNonTrouveException(
                        "Utilisateur avec l'id " + id + " introuvable"
                ));

        return new ResponseUtilisateur(
                user.getId(),
                user.getNom(),
                user.getEmail()
        );
    }

    public void deleteUtilisateur(UUID id) {
        UtilisateurModel user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new UtilisateurNonTrouveException(
                        "Utilisateur avec l'id " + id + " n'existe pas"
                ));
        utilisateurRepository.delete(user);
    }

    public String login(LoginRequest request) {
        UtilisateurModel user = utilisateurRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UtilisateurNonTrouveException("email ou motdepasse incorrect"));

        if (!passwordEncoder.matches(request.getMotDePasse(), user.getMotDePasse())) {
            throw new UtilisateurNonTrouveException("email ou motdepasse incorrect");
        }

        String role = user.getRole();
        UUID id = user.getId();

        return jwtUtil.generateToken(user.getEmail(), role, id);
    }

    public ResponseUtilisateur getUtilisateurByEmail(String email) {
        UtilisateurModel u = utilisateurRepository.findByEmail(email.toLowerCase().trim())
                .orElseThrow(() -> new UtilisateurNonTrouveException("Compte non trouvé"));

        return new ResponseUtilisateur(u.getId(), u.getNom(), u.getEmail());
    }

    public void updateMotdePasse(UUID id, Passwordupdate req) {
        UtilisateurModel user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new UtilisateurNonTrouveException("il nexiste pas un utilisateur avec cette ID"));

        if (!passwordEncoder.matches(req.getAncienMotDePasse(), user.getMotDePasse())) {
            throw new UtilisateurNonTrouveException("email ou motdepasse incorrect");
        }

        user.setMotDePasse(passwordEncoder.encode(req.getNouveauMotDePasse()));
        utilisateurRepository.save(user);
    }
}
