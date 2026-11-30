<?php

namespace App\Controller;

use Symfony\Bundle\FrameworkBundle\Controller\AbstractController;
use Symfony\Component\HttpFoundation\JsonResponse;
use Symfony\Component\HttpFoundation\Request;
use Symfony\Component\Routing\Attribute\Route;
use App\Entity\User;
use App\Repository\UserRepository;
use Doctrine\ORM\EntityManagerInterface;

#[Route('/user')]
final class UserController extends AbstractController
{
    public function __construct(private EntityManagerInterface $em,private UserRepository $repo){}
    /*#[Route('/user', name: 'app_user')]
    public function index(): JsonResponse
    {
        return $this->json([
            'message' => 'Welcome to your new controller!',
            'path' => 'src/Controller/UserController.php',
        ]);
    }*/
    #[Route("/{id}/get_user",methods:['POST'])]
    public function getUserById(int $id):?JsonResponse{
        $user=$this->repo->find($id);
        return $this->json($user);
    }
    #[Route('/login', methods: ['POST'])]
    public function login(Request $request): JsonResponse {
        $data = json_decode($request->getContent(), true);
        if (!is_array($data)) {
            return $this->json([
                'success' => false,
                'message' => 'Invalid JSON data'
            ], 400);
        }
        $login = trim($data['login'] ?? '');
        $password = $data['password'] ?? '';
        if ($login === '' || $password === '') {
            return $this->json([
                'success' => false,
                'message' => 'Login and password are required'
            ], 400);
        }
        // Find user by login
        $user = $this->repo->findOneBy(['login' => $login]);
        if (!$user || !password_verify(
            $password,
            $user->getMotDePasseHash()
        )) {
            return $this->json([
                'success' => false,
                'message' => 'Incorrect login or password'
            ], 401);
        }
        // Retrieve the user's location
        /*$location = $user->getLocalisation();
        $ville = $location ? $location->getVille() : null;
        $quartier = $location ? $location->getQuartier() : null;*/
        return $this->json([
            'success' => true,
            'message' => 'Login successful',

            'user' => [
                'id' => $user->getId(),
                'nom' => $user->getNom(),
                'prenom' => $user->getPrenom(),
                'email' => $user->getEmail(),
                'login' => $user->getLogin(),
                'telephone' => $user->getTelephone(),
                'photo' => $user->getPhoto(),
                'role' => $user->getRole(),
                // Location information
                //'ville' => $ville,
                //'quartier' => $quartier
            ]
        ]);
    }
    #[Route("/insert_user",methods:['POST'])]
    public function insertUser(Request $request):?JsonResponse{
        $data = json_decode($request->getContent(), true);

        if (!is_array($data)) {
            return $this->json(['success' => false, 'message' => 'Invalid JSON'], 400);
        }

        $nom = trim($data['nom'] ?? '');
        $prenom = trim($data['prenom'] ?? '');
        $email = trim($data['email'] ?? '');
        $telephone = trim($data['telephone'] ?? '');
        $login = trim($data['login'] ?? '');
        $password = $data['password'] ?? '';
        $confirmPassword = $data['confirmPassword'] ?? '';

        if (!$nom || !$prenom || !$email || !$telephone || !$login || !$password || !$confirmPassword) {
            return $this->json(['success' => false, 'message' => 'All fields are required'], 400);
        }

        if (!filter_var($email, FILTER_VALIDATE_EMAIL)) {
            return $this->json(['success' => false, 'message' => 'Invalid email'], 400);
        }

        if (strlen($password) < 8) {
            return $this->json(['success' => false, 'message' => 'Password must contain at least 8 characters'], 400);
        }

        if ($password !== $confirmPassword) {
            return $this->json(['success' => false, 'message' => 'Passwords do not match'], 400);
        }

        $existingUser = $this->repo->findOneBy(['email' => $email]);

        if ($existingUser) {
            return $this->json(['success' => false, 'message' => 'Email already exists'], 409);
        }

        $user = new User();
        $user->setNom($nom);
        $user->setPrenom($prenom);
        $user->setEmail($email);
        $user->setTelephone($telephone);
        $user->setLogin($login);
        $user->setMotDePasseHash(password_hash($password, PASSWORD_DEFAULT));
        $user->setRole('utilisateur');

        $this->em->persist($user);
        $this->em->flush();

        return $this->json([
            'success' => true,
            'message' => 'Account created successfully'
        ], 201);
    }
        #[Route('/update_user', methods: ['POST'])]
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

        if (!$userId || !is_numeric($userId)) {
            return $this->json([
                'success' => false,
                'message' => 'User ID is required'
            ], 400);
        }

        $user = $entityManager->getRepository(User::class)
            ->find($userId);

        if (!$user) {
            return $this->json([
                'success' => false,
                'message' => 'User not found'
            ], 404);
        }

        $nom = trim($data['nom'] ?? '');
        $prenom = trim($data['prenom'] ?? '');
        $email = trim($data['email'] ?? '');
        $login = trim($data['login'] ?? '');
        $telephone = trim($data['telephone'] ?? '');

        if ($nom === '' || $prenom === '' ||
            $email === '' || $login === '') {
            return $this->json([
                'success' => false,
                'message' => 'Please complete all required fields'
            ], 400);
        }

        if (!filter_var($email, FILTER_VALIDATE_EMAIL)) {
            return $this->json([
                'success' => false,
                'message' => 'Invalid email address'
            ], 400);
        }

        // Check whether another user already uses this email
        $existingEmail = $entityManager->getRepository(User::class)
            ->findOneBy(['email' => $email]);

        if ($existingEmail && $existingEmail->getId() !== $user->getId()) {
            return $this->json([
                'success' => false,
                'message' => 'Email already exists'
            ], 409);
        }

        // Check whether another user already uses this username
        $existingLogin = $entityManager->getRepository(User::class)
            ->findOneBy(['login' => $login]);

        if ($existingLogin && $existingLogin->getId() !== $user->getId()) {
            return $this->json([
                'success' => false,
                'message' => 'Username already exists'
            ], 409);
        }

        // Update user information
        $user->setNom($nom);
        $user->setPrenom($prenom);
        $user->setEmail($email);
        $user->setLogin($login);
        $user->setTelephone($telephone);

        // Save changes in MySQL
        $entityManager->flush();

        return $this->json([
            'success' => true,
            'message' => 'Profile updated successfully',
            'user' => [
                'id' => $user->getId(),
                'nom' => $user->getNom(),
                'prenom' => $user->getPrenom(),
                'email' => $user->getEmail(),
                'login' => $user->getLogin(),
                'telephone' => $user->getTelephone()
            ]
        ]);
    }
    #[Route(
        '/add_photo',
        methods: ['POST']
    )]
    public function upload(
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
        $imageBase64 = $data['image_base64'] ?? null;

        if (!$userId || !is_numeric($userId) || !$imageBase64) {
            return $this->json([
                'success' => false,
                'message' => 'User ID and image are required'
            ], 400);
        }

        $user = $entityManager
            ->getRepository(User::class)
            ->find((int) $userId);

        if (!$user) {
            return $this->json([
                'success' => false,
                'message' => 'User not found'
            ], 404);
        }

        // Decode Base64 image
        $imageData = base64_decode($imageBase64, true);

        if ($imageData === false) {
            return $this->json([
                'success' => false,
                'message' => 'Invalid image encoding'
            ], 400);
        }

        // Check that the uploaded data is really an image
        $imageInfo = @getimagesizefromstring($imageData);

        if ($imageInfo === false) {
            return $this->json([
                'success' => false,
                'message' => 'The uploaded file is not a valid image'
            ], 400);
        }

        // Accept JPEG, PNG and WebP only
        $allowedTypes = [
            IMAGETYPE_JPEG => 'jpg',
            IMAGETYPE_PNG => 'png',
            IMAGETYPE_WEBP => 'webp'
        ];

        $imageType = $imageInfo[2];

        if (!isset($allowedTypes[$imageType])) {
            return $this->json([
                'success' => false,
                'message' => 'Only JPG, PNG and WebP images are accepted'
            ], 400);
        }

        // Limit image size to 5 MB
        if (strlen($imageData) > 5 * 1024 * 1024) {
            return $this->json([
                'success' => false,
                'message' => 'Image is too large (maximum 5 MB)'
            ], 400);
        }

        $extension = $allowedTypes[$imageType];

        // Create a unique filename
        $filename = bin2hex(random_bytes(16)) . '.' . $extension;

        // Save image in public/uploads/profiles
        $uploadDirectory = $this->getParameter('kernel.project_dir')
            . '/public/uploads/profiles';

        if (!is_dir($uploadDirectory)) {
            mkdir($uploadDirectory, 0755, true);
        }

        $filePath = $uploadDirectory . '/' . $filename;

        if (file_put_contents($filePath, $imageData) === false) {
            return $this->json([
                'success' => false,
                'message' => 'Could not save the image'
            ], 500);
        }

        // Save relative image path in the database
        $relativePath = '/uploads/profiles/' . $filename;

        $user->setPhoto($relativePath);

        $entityManager->flush();

        return $this->json([
            'success' => true,
            'message' => 'Profile photo uploaded successfully',
            'photo' => $relativePath
        ]);
    }
}

