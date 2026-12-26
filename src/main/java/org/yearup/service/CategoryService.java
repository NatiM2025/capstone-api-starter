package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }
    // get all categories
    public List<Category> getAllCategories()
    {
        return categoryRepository.findAll();
    }
    // get category by id
    public Category getById(int categoryId)
    {
        return categoryRepository.findById(categoryId).orElse(null);
    }
    // create a new category
    public Category create(Category category)
    {
        return categoryRepository.save(category);
    }
    // update category and return the updated category
    public Category update(int categoryId, Category category)
    {
        Category category1 =categoryRepository.findById(categoryId).orElse(null);
        if (category1 == null){
            return null;
        }
        category1.setName(category.getName());
        category1.setDescription(category.getDescription());
        return categoryRepository.save(category1);
    }
    // delete category
    public void delete(int categoryId)
    {
        categoryRepository.deleteById(categoryId);
    }
}
