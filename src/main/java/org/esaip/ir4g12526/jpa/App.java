package org.esaip.ir4g12526.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.esaip.ir4g12526.jpa.bo.Client;
import org.esaip.ir4g12526.jpa.bo.Emprunt;
import org.esaip.ir4g12526.jpa.bo.Livre;

import java.time.LocalDate;

public class App {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tp-biblio");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Client client = new Client("SYLLA", "Séga");

        Emprunt emprunt = new Emprunt(LocalDate.now(), LocalDate.now(), 1, client);
        //em.persist(client);
        em.persist(emprunt);

        /*Emprunt emprunt = em.find(Emprunt.class, 1);
        if (emprunt != null) {
            System.out.println("Emprunt " + emprunt.getLivres());
        }*/

        Livre livre = em.find(Livre.class, 1);
        if (livre != null) {
            System.out.println(livre.getEmprunts());
        }

        em.getTransaction().commit();
        em.close();
        emf.close();
    }
}
