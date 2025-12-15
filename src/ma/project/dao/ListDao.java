package ma.project.dao;

import ma.project.bean.Identifiable;
import java.util.ArrayList;
import java.util.List;

public class ListDao<T extends Identifiable> implements Dao<T> {

	protected final List<T> items = new ArrayList<>();

	@Override
	public void create(T obj) {
		if (obj == null) {
			throw new IllegalArgumentException("L'objet ne peut pas être null");
		}
		items.add(obj);
	}

	@Override
	public T update(T obj) {
		if (obj == null) {
			throw new IllegalArgumentException("L'objet ne peut pas être null");
		}

		for (int i = 0; i < items.size(); i++) {
			T existing = items.get(i);
			if (existing.getId() == obj.getId()) {

				items.set(i, obj);
				return obj;
			}
		}
		return null;
	}

	@Override
	public boolean delete(int id) {

		return items.removeIf(o -> o.getId() == id);
	}

	@Override
	public T findById(int id) {

		return items.stream().filter(o -> o.getId() == id).findFirst().orElse(null);
	}

	@Override
	public List<T> findAll() {

		return new ArrayList<>(items);
	}

	public int count() {
		return items.size();
	}
}