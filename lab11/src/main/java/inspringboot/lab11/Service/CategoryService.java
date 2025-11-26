package inspringboot.lab11.Service;

import inspringboot.lab11.Model.Category;
import inspringboot.lab11.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    public void addCategory(Category category) {
        category.setCreatedAt(LocalDate.now());
        categoryRepository.save(category);
    }

    public Boolean updateCategory(Integer id, Category category) {
        Category old = categoryRepository.findCategoryById(id);
        if (old == null)
            return false;

        old.setName(category.getName());
        old.setDescription(category.getDescription());
        categoryRepository.save(old);
        return true;
    }

    public Boolean deleteCategory(Integer id) {
        Category category = categoryRepository.findCategoryById(id);
        if (category == null)
            return false;

        categoryRepository.delete(category);
        return true;
    }
}
