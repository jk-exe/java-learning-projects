package employeeproject;

import java.util.List;

public interface CrudOperationInterface<T> {
	void add(T obj,int id)throws DuplicateException;
	void update(int id,String sname);
	void delete(int id);
	void view(List<T> list);
}
