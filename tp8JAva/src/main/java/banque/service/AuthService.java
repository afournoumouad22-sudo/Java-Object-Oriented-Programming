package banque.service;




import javax.naming.AuthenticationException;

import banque.entities.Role;
import banque.entities.User;
import banque.repository.UserRepository;

public class AuthService {
    private UserRepository user;
    private User connecte;
    
    public AuthService(UserRepository user) {
        this.user = user;
    }
    public AuthService(){
        
    }
    public void login(String email, String motPasse) throws AuthenticationException{
        User utilisateur = user.findByEmail(email);
        
        if(utilisateur == null){
            throw new AuthenticationException("Mot de passe ou email incorrect");
        }
        
        if(!utilisateur.getPassword().equals(motPasse)){
            throw new AuthenticationException("Mot de passe ou email incorrect");
        }

        this.connecte = utilisateur;
        System.out.println("Connexion reussi");
       
    }

    public  User logout() throws AuthenticationException{
        if(connecte == null){
            throw new AuthenticationException("Accune utilisateur connecter");
        }
        connecte = null;
        return connecte;
    }
    public void exigerAdmin() throws AuthenticationException{
        if(connecte == null || connecte.getRole().equals("admin")){
            throw new AuthenticationException("Acces refuse");
        }

    }   

    public void createUser(String email, String motDePasse, Role role) throws AuthenticationException{
       exigerAdmin();
        if(user.findByEmail(email) != null){
            throw new AuthenticationException("Email deja utiliser");
        }
        if(motDePasse.length() < 6){
            throw new AuthenticationException("Mot de passe trop (6 caracteres minimum)");

        }
       User utilisateur = new User(email, motDePasse, role);
       user.save(utilisateur);
    }
    public User getConnecte() {
        return connecte;
    }


}
