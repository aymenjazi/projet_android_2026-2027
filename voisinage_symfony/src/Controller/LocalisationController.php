<?php

namespace App\Controller;

use Symfony\Bundle\FrameworkBundle\Controller\AbstractController;
use Symfony\Component\HttpFoundation\JsonResponse;
use Symfony\Component\HttpFoundation\Request;
use Symfony\Component\Routing\Attribute\Route;
use Doctrine\ORM\EntityManagerInterface;
use App\Entity\Localisation;
use App\Repository\LocalisationRepository;

#[Route('/localisation')]
final class LocalisationController extends AbstractController
{
    public function __construct(private EntityManagerInterface $em,private LocalisationRepository $repo){}
    /*#[Route('/localisation', name: 'app_localisation')]
    public function index(): JsonResponse
    {
        return $this->json([
            'message' => 'Welcome to your new controller!',
            'path' => 'src/Controller/LocalisationController.php',
        ]);
    }*/
        #[Route("/{id}/get_Localisation",methods:['POST'])]
    public function getLocalisation(int $id):?JsonResponse{
        return $this->json($this->repo->finc($id));
    }
    #[Route("/insert_localisation",methods:['POST'])]
    public function insertLocalisation(Request $request):?JsonResponse{
        $T=$request->toArray();
        if($T["ville"]==null){
            return $this->json(['error'=>true,'message'=>'ville is empty']);
        }
        if($T["quartier"]==null){
            return $this->json(['error'=>true,'message'=>"quartier is missing"]);
        }
        if($T["latitude"]==null){
            return $this->json(['error'=>true,'message'=>"latitude is missing"]);
        }
        if($T["longitude"]==null){
            return $this->json(['error'=>true,'message'=>"login is missing"]);
        }
        $localisation=new Localisation();
        $localisation->setVille($T["ville"]);
        $localisation->setQuartier($T["quartier"]);
        $localisation->setLatitude($T["latitude"]);
        $localisation->setLongitude($T["longitude"]);
        $this->em->persist($localisation);
        try{
            $this->em->flush();
        }
        catch(Exception $e){
            return $this->json(['error'=>true,'message'=>$e->getMessage()]);
        }
        return $this->json(["message"=>"Localisation inserted successfully","id"=>$localisation->getId()],200);
    }
    #[Route('/update_localisation', methods: ['POST'])]
    public function update(
        Request $request,
        EntityManagerInterface $entityManager
    ): JsonResponse {

        $data = json_decode($request->getContent(), true);

        if (!is_array($data)) {
            return $this->json([
                'success' => false,
                'message' => 'Invalid JSON data'
            ], 400);
        }

        $userId = $data['user_id'] ?? null;
        $ville = trim($data['ville'] ?? '');
        $quartier = trim($data['quartier'] ?? '');

        if (!$userId || !is_numeric($userId)) {
            return $this->json([
                'success' => false,
                'message' => 'User ID is required'
            ], 400);
        }

        if ($ville === '') {
            return $this->json([
                'success' => false,
                'message' => 'City is required'
            ], 400);
        }

        $user = $entityManager->getRepository(User::class)->find($userId);

        if (!$user) {
            return $this->json([
                'success' => false,
                'message' => 'User not found'
            ], 404);
        }

        $location = $user->getLocalisation();

        if (!$location) {
            $location = new Localisation();
            $entityManager->persist($location);
        }

        $location->setVille($ville);
        $location->setQuartier($quartier !== '' ? $quartier : null);

        $user->setLocalisation($location);

        $entityManager->flush();

        return $this->json([
            'success' => true,
            'message' => 'Location updated successfully',
            'location' => [
                'ville' => $location->getVille(),
                'quartier' => $location->getQuartier()
            ]
        ]);
    }
}
