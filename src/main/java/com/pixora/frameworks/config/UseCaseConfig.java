package com.pixora.frameworks.config;

import com.pixora.adapters.infrastructure.persistence.mapper.*;
import com.pixora.adapters.infrastructure.persistence.repository.*;
import com.pixora.domain.repository.*;
import com.pixora.domain.service.AlbumValidator;
import com.pixora.domain.service.PhotoValidator;
import com.pixora.domain.service.TagValidator;
import com.pixora.usecase.mapper.AlbumUseCaseMapper;
import com.pixora.usecase.mapper.PartagePermissionUseCaseMapper;
import com.pixora.usecase.mapper.PhotoUseCaseMapper;
import com.pixora.usecase.mapper.TagUseCaseMapper;
import com.pixora.usecase.port.out.PhotoEventPublisher;
import com.pixora.usecase.service.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    // ---------- MAPPERS & VALIDATORS ----------

    @Bean
    public AlbumUseCaseMapper albumUseCaseMapper() {
        return new AlbumUseCaseMapper();
    }

    @Bean
    public PhotoUseCaseMapper photoUseCaseMapper() {
        return new PhotoUseCaseMapper();
    }

    @Bean
    public PartagePermissionUseCaseMapper partagePermissionUseCaseMapper() {
        return new PartagePermissionUseCaseMapper();
    }

    @Bean
    public TagUseCaseMapper tagUseCaseMapper() {
        return new TagUseCaseMapper();
    }

    @Bean
    public AlbumValidator albumValidator() {
        return new AlbumValidator();
    }

    @Bean
    public PhotoValidator photoValidator() {
        return new PhotoValidator();
    }

    @Bean
    public TagValidator tagValidator() {
        return new TagValidator();
    }

    @Bean
    public AlbumJpaMapper albumJpaMapper() {
        return new AlbumJpaMapper();
    }

    @Bean
    public PhotoJpaMapper photoJpaMapper() {
        return new PhotoJpaMapper();
    }

    @Bean
    public UtilisateurJpaMapper utilisateurJpaMapper() {
        return new UtilisateurJpaMapper();
    }

    @Bean
    public FavoriJpaMapper favoriJpaMapper() {
        return new FavoriJpaMapper();
    }

    @Bean
    public PartagePermissionJpaMapper partagePermissionJpaMapper() {
        return new PartagePermissionJpaMapper();
    }

    @Bean
    public TagJpaMapper tagJpaMapper() {
        return new TagJpaMapper();
    }

    // ---------- REPOSITORIES (ports out) ----------

    @Bean
    public AlbumRepository albumRepository(
            SpringDataAlbumRepository springRepo,
            AlbumJpaMapper mapper
    ) {
        return new JpaAlbumRepository(springRepo, mapper);
    }

    @Bean
    public PhotoRepository photoRepository(
            SpringDataPhotoRepository springRepo,
            PhotoJpaMapper mapper
    ) {
        return new JpaPhotoRepository(springRepo, mapper);
    }

    @Bean
    public UtilisateurRepository utilisateurRepository(
            SpringDataUtilisateurRepository springRepo,
            UtilisateurJpaMapper mapper
    ) {
        return new JpaUtilisateurRepository(springRepo, mapper);
    }

    @Bean
    public FavoriRepository favoriRepository(
            SpringDataFavoriRepository springRepo,
            FavoriJpaMapper mapper
    ) {
        return new JpaFavoriRepository(springRepo, mapper);
    }

    @Bean
    public PartagePermissionRepository partagePermissionRepository(
            SpringDataPartagePermissionRepository springRepo,
            PartagePermissionJpaMapper mapper
    ) {
        return new JpaPartagePermissionRepository(springRepo, mapper);
    }

    @Bean
    public TagRepository tagRepository(
            SpringDataTagRepository repo,
            TagJpaMapper mapper
    ) {
        return new JpaTagRepository(repo, mapper);
    }

    // ---------- ALBUMS ----------

    @Bean
    public CreerAlbumUseCase creerAlbumUseCase(
            AlbumRepository repo,
            AlbumValidator validator
    ) {
        return new CreerAlbumUseCase(repo, validator);
    }

    @Bean
    public ListerAlbumsUseCase listerAlbumsUseCase(AlbumRepository repo) {
        return new ListerAlbumsUseCase(repo);
    }

    @Bean
    public RecupererAlbumParIdUseCase recupererAlbumParIdUseCase(AlbumRepository repo) {
        return new RecupererAlbumParIdUseCase(repo);
    }

    @Bean
    public SupprimerAlbumUseCase supprimerAlbumUseCase(AlbumRepository repo) {
        return new SupprimerAlbumUseCase(repo);
    }

    @Bean
    public ModifierAlbumUseCase modifierAlbumUseCase(AlbumRepository repo) {
        return new ModifierAlbumUseCase(repo);
    }

    @Bean
    public PatchAlbumUseCase patchAlbumUseCase(AlbumRepository repo) {
        return new PatchAlbumUseCase(repo);
    }

    // ---------- PHOTOS ----------

    @Bean
    public RechercherPhotosUseCase rechercherPhotosUseCase(PhotoRepository repo) {
        return new RechercherPhotosUseCase(repo);
    }

    @Bean
    public ImporterPhotoUseCase importerPhotoUseCase(
            PhotoRepository repo,
            PhotoEventPublisher photoEventPublisher
    ) {
        return new ImporterPhotoUseCase(repo, photoEventPublisher);
    }

    @Bean
    public SupprimerPhotoUseCase supprimerPhotoUseCase(PhotoRepository repo) {
        return new SupprimerPhotoUseCase(repo);
    }

    @Bean
    public ModifierPhotoUseCase modifierPhotoUseCase(PhotoRepository repo) {
        return new ModifierPhotoUseCase(repo);
    }

    @Bean
    public PatchPhotoUseCase patchPhotoUseCase(PhotoRepository repo) {
        return new PatchPhotoUseCase(repo);
    }

    @Bean
    public HandlePhotoUploadedEventUseCase handlePhotoUploadedEventUseCase() {
        return new HandlePhotoUploadedEventUseCase();
    }

    // ---------- UTILISATEURS ----------

    @Bean
    public CreerUtilisateurUseCase creerUtilisateurUseCase(UtilisateurRepository repo) {
        return new CreerUtilisateurUseCase(repo);
    }

    @Bean
    public ListerUtilisateursUseCase listerUtilisateursUseCase(UtilisateurRepository repo) {
        return new ListerUtilisateursUseCase(repo);
    }

    @Bean
    public RecupererUtilisateurParIdUseCase recupererUtilisateurParIdUseCase(UtilisateurRepository repo) {
        return new RecupererUtilisateurParIdUseCase(repo);
    }

    @Bean
    public ModifierUtilisateurUseCase modifierUtilisateurUseCase(UtilisateurRepository repo) {
        return new ModifierUtilisateurUseCase(repo);
    }

    @Bean
    public PatchUtilisateurUseCase patchUtilisateurUseCase(UtilisateurRepository repo) {
        return new PatchUtilisateurUseCase(repo);
    }

    @Bean
    public SupprimerUtilisateurUseCase supprimerUtilisateurUseCase(UtilisateurRepository repo) {
        return new SupprimerUtilisateurUseCase(repo);
    }

    // ---------- FAVORIS ----------

    @Bean
    public AjouterFavoriUseCase ajouterFavoriUseCase(FavoriRepository repo) {
        return new AjouterFavoriUseCase(repo);
    }

    @Bean
    public RetirerFavoriUseCase retirerFavoriUseCase(FavoriRepository repo) {
        return new RetirerFavoriUseCase(repo);
    }

    @Bean
    public ListerFavorisUseCase listerFavorisUseCase(FavoriRepository repo) {
        return new ListerFavorisUseCase(repo);
    }

    @Bean
    public ModifierFavoriUseCase modifierFavoriUseCase(FavoriRepository repo) {
        return new ModifierFavoriUseCase(repo);
    }

    @Bean
    public PatchFavoriUseCase patchFavoriUseCase(FavoriRepository repo) {
        return new PatchFavoriUseCase(repo);
    }

    // ---------- PARTAGES ----------

    @Bean
    public PartagerAlbumUseCase partagerAlbumUseCase(PartagePermissionRepository repo) {
        return new PartagerAlbumUseCase(repo);
    }

    @Bean
    public ListerPartagesAlbumUseCase listerPartagesAlbumUseCase(PartagePermissionRepository repo) {
        return new ListerPartagesAlbumUseCase(repo);
    }

    @Bean
    public RetirerPartageUseCase retirerPartageUseCase(PartagePermissionRepository repo) {
        return new RetirerPartageUseCase(repo);
    }

    @Bean
    public ModifierPartagePermissionUseCase modifierPartagePermissionUseCase(
            PartagePermissionRepository repo
    ) {
        return new ModifierPartagePermissionUseCase(repo);
    }

    @Bean
    public PatchPartagePermissionUseCase patchPartagePermissionUseCase(
            PartagePermissionRepository repo
    ) {
        return new PatchPartagePermissionUseCase(repo);
    }

    // ---------- TAGS ----------

    @Bean
    public CreerTagUseCase creerTagUseCase(
            TagRepository repo,
            TagValidator validator
    ) {
        return new CreerTagUseCase(repo, validator);
    }

    @Bean
    public ListerTagsUseCase listerTagsUseCase(TagRepository repo) {
        return new ListerTagsUseCase(repo);
    }

    @Bean
    public SupprimerTagUseCase supprimerTagUseCase(TagRepository repo) {
        return new SupprimerTagUseCase(repo);
    }

    @Bean
    public ModifierTagUseCase modifierTagUseCase(TagRepository repo) {
        return new ModifierTagUseCase(repo);
    }

    @Bean
    public PatchTagUseCase patchTagUseCase(TagRepository repo) {
        return new PatchTagUseCase(repo);
    }
}
