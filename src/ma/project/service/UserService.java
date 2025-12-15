package ma.project.service;

import ma.project.bean.Utilisateur;
import ma.project.bean.Profile;
import ma.project.dao.Dao;
import ma.project.dao.ListDao;
import java.util.List;
import java.util.stream.Collectors;

public class UserService {
	private final Dao<Utilisateur> dao = new ListDao<>();

	public Utilisateur create(String login, String password, Profile profile) {

		if (login == null || login.trim().isEmpty()) {
			throw new IllegalArgumentException("Le login ne peut pas être vide");
		}
		if (password == null || password.trim().isEmpty()) {
			throw new IllegalArgumentException("Le mot de passe ne peut pas être vide");
		}
		if (profile == null) {
			throw new IllegalArgumentException("Le profil ne peut pas être null");
		}

		Utilisateur utilisateur = new Utilisateur(login, password, profile);
		dao.create(utilisateur);
		return utilisateur;
	}

	public Utilisateur update(Utilisateur utilisateur) {
		return dao.update(utilisateur);
	}

	public boolean delete(int id) {
		return dao.delete(id);
	}

	public Utilisateur findById(int id) {
		return dao.findById(id);
	}

	public List<Utilisateur> findAll() {
		return dao.findAll();
	}

	public List<Utilisateur> findByProfile(Profile profile) {
		if (profile == null) {
			return List.of();
		}

		return dao.findAll().stream().filter(u -> u.getProfile().getId() == profile.getId())
				.collect(Collectors.toList());
	}

	public Utilisateur findByLogin(String login) {
		if (login == null)
			return null;

		return dao.findAll().stream().filter(u -> login.equals(u.getLogin())).findFirst().orElse(null);
	}

	public Utilisateur authenticate(String login, String password) {
		Utilisateur user = findByLogin(login);
		if (user != null && password.equals(user.getPassword())) {
			return user;
		}
		return null;
	}
}