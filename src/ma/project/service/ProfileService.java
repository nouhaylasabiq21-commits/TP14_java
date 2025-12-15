package ma.project.service;

import ma.project.bean.Profile;
import ma.project.dao.Dao;
import ma.project.dao.ListDao;
import java.util.List;

public class ProfileService {

	private final Dao<Profile> dao = new ListDao<>();

	public Profile create(String code, String description) {

		if (code == null || code.trim().isEmpty()) {
			throw new IllegalArgumentException("Le code ne peut pas être vide");
		}

		Profile profile = new Profile(code, description);
		dao.create(profile);
		return profile;
	}

	public Profile update(Profile profile) {
		return dao.update(profile);
	}

	public boolean delete(int id) {
		return dao.delete(id);
	}

	public Profile findById(int id) {
		return dao.findById(id);
	}

	public List<Profile> findAll() {
		return dao.findAll();
	}

	public Profile findByCode(String code) {
		if (code == null)
			return null;

		return dao.findAll().stream().filter(p -> code.equals(p.getCode())).findFirst().orElse(null);
	}
}