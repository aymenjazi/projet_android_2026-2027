<?php

namespace App\Controller;

use Symfony\Bundle\FrameworkBundle\Controller\AbstractController;
use Symfony\Component\HttpFoundation\JsonResponse;
use Symfony\Component\HttpFoundation\Request;
use Symfony\Component\Routing\Attribute\Route;
use App\Repository\AnnonceRepository;
use App\Entity\Annonce;
use App\Entity\Localisation;
use App\Entity\User;
use App\Entity\Categorie;
use Doctrine\ORM\EntityManagerInterface;
use App\Repository\UserRepository;
use App\Repository\CategorieRepository;
use App\Repository\LocalisationRepository;

#[Route("/annonce")]
final class AnnonceController extends AbstractController
{
    
    public function __construct(private AnnonceRepository $annonce_repository,private EntityManagerInterface $em){

    }
    /*#[Route('/annonce', name: 'app_annonce')]
    public function index(): JsonResponse
    {
        return $this->json([
            'message' => 'Welcome to your new controller!',
            'path' => 'src/Controller/AnnonceController.php',
        ]);
    }*/
    #[Route("/get_annonces",methods:['GET'])]
    public function getAllAnnonces():?JsonResponse{
        $annonces=$this->annonce_repository->findAll();
        return $this->json($annonces);
    }
    #[Route("/{id}/get_annonce_by_id",methods:['GET'])]
    public function getAnnoncesById(int $id):?JsonResponse{
        $annonces=$this->annonce_repository->find($id);
        return $this->json($annonces);
    }
    #[Route("/{libelle}/get_annonces_par_libelle",methods:['GET'])]
    public function getAnnoncesByCategorieLibelle(string $libelle):?JsonResponse{
        $annonces=$this->annonce_repository->findByCategorieLibelle($libelle);
        return $this->json($annonces);
    }
    #[Route("/{type_transaction}/get_annonces_par_libelle",methods:['GET'])]
    public function getAnnoncesByTypeTransaction(string $type_transaction):?JsonResponse{
        $annonces=$this->annonce_repository->findByTypeTransaction($type_transaction);
        return $this->json($annonces);
    }
    #[Route("/{etat_objet}/get_annonces_par_etat_objet",methods:['GET'])]
    public function getAnnoncesByEtatObjet(string $etat_objet):?JsonResponse{
        $annonces=$this->annonce_repository->findByEtatObjet($etat_objet);
        
        return $this->json($annonces);
    }
    #[Route("/{prix}/get_annonces_par_prix",methods:['GET'])]
    public function getAnnoncesByPrix(string $prix):?JsonResponse{
        $annonces=$this->annonces_repository->findByPrix($prix);
        return $this->json($annonces);
    }
        #[Route(
        '/insert_annonce',
        methods: ['POST']
    )]
    public function createAnnonce(
        Request $request,
        EntityManagerInterface $entityManager,
        UserRepository $userRepository,
        LocalisationRepository $localisationRepository,
        CategorieRepository $categorieRepository
    ): JsonResponse {

        $data = json_decode($request->getContent(), true);

        if (!is_array($data)) {
            return $this->json([
                'success' => false,
                'message' => 'Invalid JSON data'
            ], 400);
        }

        // Get user
        $userId = $data['user_id'] ?? null;

        $user = $userRepository->find($userId);

        if (!$user) {
            return $this->json([
                'success' => false,
                'message' => 'User not found'
            ], 404);
        }

        // Get category
        $categorieId = $data['categorie_id'] ?? null;

        $categorie = $categorieRepository->find($categorieId);

        if (!$categorie) {
            return $this->json([
                'success' => false,
                'message' => 'Category not found'
            ], 404);
        }
        // Get Localisation
        $LocalisationId = $data['localisation'] ?? null;

        $localisation = $localisationRepository->find($LocalisationId);

        if (!$localisation) {
            return $this->json([
                'success' => false,
                'message' => 'Location not found'
            ], 404);
        }
        // Required fields
        $titre = trim($data['titre'] ?? '');
        $description = trim($data['description'] ?? '');
        $transaction = strtoupper(
            trim($data['type_transaction'] ?? '')
        );

        $etat = strtoupper(
            trim($data['etat_objet'] ?? '')
        );

        if ($titre === '' || $description === '') {
            return $this->json([
                'success' => false,
                'message' => 'Title and description are required'
            ], 400);
        }

        // Validate transaction type
        $allowedTransactions = [
            'VENTE',
            'LOCATION',
            'PRET'
        ];

        if (!in_array($transaction, $allowedTransactions, true)) {
            return $this->json([
                'success' => false,
                'message' => 'Invalid transaction type'
            ], 400);
        }

        // Validate object condition
        $allowedConditions = [
            'NEUF',
            'TRES_BON',
            'BON',
            'MOYEN',
            'ABIME'
        ];

        if (!in_array($etat, $allowedConditions, true)) {
            return $this->json([
                'success' => false,
                'message' => 'Invalid object condition'
            ], 400);
        }

        // Handle price
        $prix = null;

        if ($transaction === 'PRET') {
            $prix = 0;
        } else {

            $prixInput = $data['prix'] ?? null;

            if ($transaction === 'VENTE' &&
                ($prixInput === null || $prixInput === '')) {

                return $this->json([
                    'success' => false,
                    'message' => 'Price is required for sale'
                ], 400);
            }

            if ($prixInput !== null && $prixInput !== '') {

                if (!is_numeric($prixInput) || (float) $prixInput < 0) {
                    return $this->json([
                        'success' => false,
                        'message' => 'Invalid price'
                    ], 400);
                }

                $prix = (float) $prixInput;
            }
        }

        // Create announcement
        $annonce = new Annonce();

        $annonce->setUser($user);
        $annonce->setCategorie($categorie);

        $annonce->setTitre($titre);
        $annonce->setDescription($description);

        $annonce->setTypeTransaction($transaction);
        $annonce->setPrix($prixInput);

        $annonce->setEtatObjet($etat);

        $annonce->setDisponibilite(
            $data['disponibilite'] ?? 'DISPONIBLE'
        );

        /*$annonce->setVille($data['ville'] ?? null);
        $annonce->setQuartier($data['quartier'] ?? null);

        if (isset($data['latitude']) && $data['latitude'] !== '') {
            $annonce->setLatitude((float) $data['latitude']);
        }

        if (isset($data['longitude']) && $data['longitude'] !== '') {
            $annonce->setLongitude((float) $data['longitude']);
        }*/
        $annonce->setLocalisation($localisation);

        $entityManager->persist($annonce);
        $entityManager->flush();

        return $this->json([
            'success' => true,
            'message' => 'Announcement created successfully',
            'annonce_id' => $annonce->getId()
        ], 201);
    }
    /*#[Route("/insert_annonce",methods:['POST'])]
    public function insertAnnonce(Request $request):?JsonResponse{
        $T=$request->toArray();
        $annonce=new Annonce();
        if($T["titre"]==null){
            return $this->json(['error'=>true,'message'=>'titre is empty']);
        }
        if($T["description"]==null){
            return $this->json(['error'=>true,'message'=>"description is missing"]);
        }
        if($T["type_transaction"]==null){
            return $this->json(['error'=>true,'message'=>"type de transaction is missing"]);
        }
        if($T["prix"]==null){
            return $this->json(['error'=>true,'message'=>"prix is missing"]);
        }
        if($T["etat_objet"]==null){
            return $this->json(['error'=>true,'message'=>"etat_objet is missing"]);
        }
        if($T["disponibilite"]==null){
            return $this->json(['error'=>true,'message'=>"disponibilite is missing"]);
        }
        if($T["localisation"]==null){
            return $this->json(['error'=>true,'message'=>"localisation is missing"]);
        }
        $localisation=$this->em->getRepository(Localisation::class)->find($T["localisation"]["id"]);
        if($localisation==null){
            return $this->json(['error'=>true,'message'=>"localisation unavailable"]);
        }
        if($T["u"]==null){
            return $this->json(['error'=>true,'message'=>"user is missing"]);
        }
        $user=$this->em->getRepository(User::class)->find($T["u"]["id"]);
        if($user==null){
            return $this->json(['error'=>true,'message'=>"User unavailable"]);
        }
        if($T["c"]==null){
            return $this->json(['error'=>true,'message'=>"categorie is missing"]);
        }
        $categorie=$this->em->getRepository(Categorie::class)->find($T["c"]["id"]);
        if($categorie==null){
            return $this->json(['error'=>true,'message'=>"categorie unavailable"]);
        }
        $annonce->setTitre($T["titre"]);
        $annonce->setDescription($T["description"]);
        $annonce->setTypeTransaction($T["type_transaction"]);
        $annonce->setPrix($T["prix"]);
        $annonce->setEtatObjet($T["etat_objet"]);
        $annonce->setDisponibilite($T["disponibilite"]);
        $annonce->setCategorie($categorie);
        $annonce->setUser($user);
        $annonce->setLocalisation($localisation);
        $this->em->persist($annonce);
        try{
            $this->em->flush();
        }
        catch(Exception $e){
            return $this->json(['error'=>true,'message'=>$e->getMessage()]);
        }
        return $this->json(["success"=>true,"message"=>"Annonce inserted successfully"],500);
    }*/
}
