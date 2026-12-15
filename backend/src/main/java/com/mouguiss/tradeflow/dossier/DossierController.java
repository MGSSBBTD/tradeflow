package com.mouguiss.tradeflow.dossier;

import com.mouguiss.tradeflow.dossier.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/dossiers")
@RequiredArgsConstructor
public class DossierController {

    private final DossierService dossierService;

    @GetMapping
    public PagedModel<DossierResume> lister(
            @RequestParam(required = false) StatutDossier statut,
            @PageableDefault(size = 20, sort = "dateCreation", direction = Sort.Direction.DESC) Pageable pageable) {
        return new PagedModel<>(dossierService.lister(statut, pageable));
    }

    @GetMapping("/{id}")
    public DossierDetail detail(@PathVariable Long id) {
        return dossierService.detail(id);
    }

    @PostMapping
    public ResponseEntity<DossierDetail> creer(@Valid @RequestBody CreerDossierRequest req) {
        DossierDetail cree = dossierService.creer(req);
        return ResponseEntity.created(URI.create("/api/dossiers/" + cree.id())).body(cree);
    }

    @PatchMapping("/{id}/statut")
    public DossierDetail changerStatut(@PathVariable Long id,
                                       @Valid @RequestBody ChangerStatutRequest req) {
        return dossierService.changerStatut(id, req);
    }
}