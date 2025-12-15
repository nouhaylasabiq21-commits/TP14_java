package ma.project.test;

import ma.project.bean.Profile;
import ma.project.bean.Utilisateur;
import ma.project.service.ProfileService;
import ma.project.service.UserService;

import java.util.List;

public class TestApp {
	public static void main(String[] args) {
		System.out.println(" DEBUT DU TEST DE L'APPLICATION CRUD \n");

		ProfileService ps = new ProfileService();
		UserService us = new UserService();

		System.out.println("1. CRÉATION DES PROFILS ET UTILISATEURS");

		Profile mn = ps.create("MN", "Manager");
		Profile cp = ps.create("CP", "Chef de projet");
		Profile dv = ps.create("DV", "Développeur");

		System.out.println("Profils créés :");
		System.out.println("- " + mn);
		System.out.println("- " + cp);
		System.out.println("- " + dv);

		Utilisateur u1 = us.create("youssef", "pwd1", mn);
		Utilisateur u2 = us.create("fatima", "pwd2", cp);
		Utilisateur u3 = us.create("omar", "pwd3", mn);
		Utilisateur u4 = us.create("sara", "pwd4", dv);

		System.out.println("\nUtilisateurs créés :");
		us.findAll().forEach(u -> System.out.println("- " + u));

		System.out.println("\n\n2. LECTURE ET RECHERCHES");

		System.out.println("\nTous les profils :");
		ps.findAll().forEach(System.out::println);

		System.out.println("\nTous les utilisateurs :");
		us.findAll().forEach(System.out::println);

		System.out.println("\nRecherche de profil ID=1 : " + ps.findById(1));
		System.out.println("Recherche d'utilisateur ID=2 : " + us.findById(2));

		System.out.println("\nRecherche de profil par code 'MN' : " + ps.findByCode("MN"));

		System.out.println("Recherche d'utilisateur par login 'omar' : " + us.findByLogin("omar"));

		System.out.println("\n\n3. MISE À JOUR");

		mn.setDescription("Manager senior");
		ps.update(mn);
		System.out.println("Profil MN mis à jour : " + ps.findById(1));

		Utilisateur userToUpdate = us.findById(2);
		if (userToUpdate != null) {
			userToUpdate.setPassword("nouveauMotDePasse");
			us.update(userToUpdate);
			System.out.println("Utilisateur ID=2 mis à jour : " + us.findById(2));
		}

		System.out.println("\n\n4. SUPPRESSION");

		boolean deleted = us.delete(1);
		System.out.println("Suppression de l'utilisateur ID=1 : " + (deleted ? "SUCCÈS" : "ÉCHEC"));

		deleted = ps.delete(cp.getId());
		System.out.println("Suppression du profil ID=" + cp.getId() + " : " + (deleted ? "SUCCÈS" : "ÉCHEC"));

		System.out.println("\n\n5. LOGIQUE MÉTIER");

		System.out.println("\nUtilisateurs ayant le profil Manager :");
		List<Utilisateur> managers = us.findByProfile(mn);
		managers.forEach(System.out::println);

		System.out.println("\nTest d'authentification :");
		System.out.println(
				"Authentification de omar : " + (us.authenticate("omar", "pwd3") != null ? "SUCCÈS" : "ÉCHEC"));
		System.out.println("Authentification avec mauvais mot de passe : "
				+ (us.authenticate("omar", "wrong") != null ? "SUCCÈS" : "ÉCHEC"));

		System.out.println("\n\n6. ÉTAT FINAL");

		System.out.println("\nProfils restants (" + ps.findAll().size() + ") :");
		ps.findAll().forEach(System.out::println);

		System.out.println("\nUtilisateurs restants (" + us.findAll().size() + ") :");
		us.findAll().forEach(System.out::println);
	}
}