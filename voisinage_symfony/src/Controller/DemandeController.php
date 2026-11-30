<?php

namespace App\Controller;

use Symfony\Bundle\FrameworkBundle\Controller\AbstractController;
use Symfony\Component\HttpFoundation\JsonResponse;
use Symfony\Component\HttpFoundation\Request;
use Symfony\Component\Routing\Attribute\Route;
use Doctrine\ORM\EntityManagerInterface;
use App\Repository\DemandeRepository;
use App\Entity\Demande;
use App\Entity\Annonce;
use App\Entity\User;
use App\Entity\Localisation;
use App\Entity\Categorie;
#[Route('/demande')]
final class DemandeController extends AbstractController
{
    public function __construct(private DemandeRepository $rep,private EntityManagerInterface $em){}
    /*#[Route('/demande', name: 'app_demande')]
    public function index(): JsonResponse
    {
        return $this->json([
            'message' => 'Welcome to your new controller!',
            'path' => 'src/Controller/DemandeController.php',
        ]);
    }*/
    #[Route("/insert_demande",methods:['POST'])]
    public function insertDemande(Request $request):?JsonResponse{
        $T=$request->toArray();
        if($T["annonce"]==null){
            return $this->json(['error'=>true,'message'=>'annonce is missing']);
        }
        if($T["u"]==null){
            return $this->json(['error'=>true,'message'=>"client is missing"]);
        }
        else{
            if($T["annonce"]["u"]["id"]==$T["u"]["id"]){
                return this->json(['error'=>true,'message'=>'you are the owner']);
            }
        }
        if($T["annonce"]["typeTransaction"]!="VENTE"){
            if($T["dateDebut"]==null){
                return $this->json(['error'=>true,'message'=>"Date debut is missing"]);
            }
            if($T["dateFin"]==null){
                return $this->json(['error'=>true,'message'=>"prix is missing"]);
            }
        }
        if($T["message"]==null){
            return $this->json(['error'=>true,'message'=>"etat_objet is missing"]);
        }
        $demande=new Demande();
        $annonce=$this->em->getRepository(Annonce::class)->find($T["annonce"]["id"]);
        $demande->setAnnonce($annonce);
        $user=$this->em->getRepository(User::class)->find($T["u"]["id"]);
        $demande->setUser($user);
        $demande->setMessage($T["message"]);
        $demande->setStatus("en attente"); 
        $this->em->persist($demande);
        try{
            $this->em->flush();
        }
        catch(Exception $e){
            return $this->json(['error'=>true,'message'=>$e->getMessage()]);
        }
        return $this->json(["success"=>true,"message"=>"Demande inserted successfully"],200);
    }
     #[Route("/{id}/get_demandes_by_annonce_id",methods:['GET'])]
    public function getDemandesByAnnonceId(int $id):?JsonResponse{
        $demandes=$this->rep->findByAnnonceId($id);
        return $this->json($demandes);
    }

}
