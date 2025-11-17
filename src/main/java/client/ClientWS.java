package client;


import proxy.BanqueWS;
import proxy.BanqueService;
import proxy.Compte;

public class ClientWS {
    public static void main(String[] args) {


        BanqueWS stub = new BanqueWS();


        BanqueService proxy = stub.getBanqueServicePort();

        System.out.println("--- 1. Test de la Conversion ---");
        double montant = 250.0;
        double resConversion = proxy.conversionEuroToDH(montant);
        System.out.println(montant + " EUR = " + resConversion + " DH");

        System.out.println("\n--- 2. Test de GetCompte (Code 2) ---");
        long codeCompte = 2L;
        Compte compte1 = proxy.getCompte(codeCompte);
        System.out.println("Infos Compte " + codeCompte + " : Solde = " + compte1.getSolde());

        System.out.println("\n--- 3. Test de GetComptes (Liste) ---");
        for (Compte c : proxy.getComptes()) {
            git init
            git add .
            git commit -m "first commit"
            git branch -M main
            git remote add origin https://github.com/rayenmahroug/tp2microserviceclientWS.git
            git push -u origin main
            System.out.println("   > Compte " + c.getCode() + ", Solde: " + c.getSolde());
        }
    }
}