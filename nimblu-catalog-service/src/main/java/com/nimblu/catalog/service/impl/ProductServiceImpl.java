package com.nimblu.catalog.service.impl;
import java.util.List;
import org.springframework.stereotype.Service;
import com.nimblu.catalog.dto.request.ProductRequestDto;
import com.nimblu.catalog.dto.response.ProductResponseDto;
import com.nimblu.catalog.repository.AgeGroupRepository;
import com.nimblu.catalog.repository.CategoryRepository;
import com.nimblu.catalog.repository.ClassLevelRepository;
import com.nimblu.catalog.repository.ProductRepository;
import com.nimblu.catalog.repository.SubjectRepository;
import com.nimblu.catalog.service.ProductService;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.transaction.annotation.Transactional;
import com.nimblu.catalog.entity.Product;
import com.nimblu.catalog.entity.Category;
import com.nimblu.catalog.entity.AgeGroup;
import com.nimblu.catalog.entity.ClassLevel;
import com.nimblu.catalog.entity.Subject;
import com.nimblu.catalog.exception.ResourceNotFoundException;

@Service
public class ProductServiceImpl implements ProductService
{
	
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;
	private final AgeGroupRepository ageGroupRepository;
	private final ClassLevelRepository classLevelRepository;
	private final SubjectRepository subjectRepository;
	
	
	
 
	public ProductServiceImpl(
	        ProductRepository productRepository,
	        CategoryRepository categoryRepository,
	        AgeGroupRepository ageGroupRepository,
	        ClassLevelRepository classLevelRepository,
	        SubjectRepository subjectRepository) {

	    this.productRepository = productRepository;
	    this.categoryRepository = categoryRepository;
	    this.ageGroupRepository = ageGroupRepository;
	    this.classLevelRepository = classLevelRepository;
	    this.subjectRepository = subjectRepository;
	}
	    
	    
	    

	    @Override
	    @Transactional
	    public ProductResponseDto createProduct(ProductRequestDto request) {

	        Category category = categoryRepository.findById(request.getCategoryId())
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Category not found with ID: " + request.getCategoryId()
	                ));

	        Set<AgeGroup> ageGroups = new HashSet<>(
	                ageGroupRepository.findAllById(
	                        request.getAgeGroupIds() == null
	                                ? Set.of() : request.getAgeGroupIds()
	                )
	        );

	        Set<ClassLevel> classLevels = new HashSet<>(
	                classLevelRepository.findAllById(
	                        request.getClassLevelIds() == null
	                                ? Set.of() : request.getClassLevelIds()
	                )
	        );

	        Set<Subject> subjects = new HashSet<>(
	                subjectRepository.findAllById(
	                        request.getSubjectIds() == null
	                                ? Set.of() : request.getSubjectIds()
	                )
	        );

	        if (request.getAgeGroupIds() != null
	                && ageGroups.size() != request.getAgeGroupIds().size()) {
	            throw new ResourceNotFoundException("One or more age groups not found");
	        }

	        if (request.getClassLevelIds() != null
	                && classLevels.size() != request.getClassLevelIds().size()) {
	            throw new ResourceNotFoundException("One or more class levels not found");
	        }

	        if (request.getSubjectIds() != null
	                && subjects.size() != request.getSubjectIds().size()) {
	            throw new ResourceNotFoundException("One or more subjects not found");
	        }

	        Product product = new Product();

	        product.setProductCode("PRD-" + UUID.randomUUID()
	                .toString().substring(0, 8).toUpperCase());

	        String slug = request.getName().toLowerCase()
	                .trim()
	                .replaceAll("[^a-z0-9]+", "-")
	                .replaceAll("^-|-$", "");

	        product.setSlug(slug + "-" + UUID.randomUUID()
	                .toString().substring(0, 8));

	        product.setName(request.getName());
	        product.setShortDescription(request.getShortDescription());
	        product.setDescription(request.getDescription());
	        product.setPrice(request.getPrice());
	        product.setCategory(category);
	        product.setAgeGroups(ageGroups);
	        product.setClassLevels(classLevels);
	        product.setSubjects(subjects);
	        product.setPublished(false);

	        Product savedProduct = productRepository.save(product);

	        ProductResponseDto response = new ProductResponseDto();

	        response.setId(savedProduct.getId());
	        response.setProductCode(savedProduct.getProductCode());
	        response.setName(savedProduct.getName());
	        response.setSlug(savedProduct.getSlug());
	        response.setShortDescription(savedProduct.getShortDescription());
	        response.setDescription(savedProduct.getDescription());
	        response.setPrice(savedProduct.getPrice());
	        response.setCategoryId(category.getId());
	        response.setCategoryName(category.getName());

	        response.setAgeGroupIds(savedProduct.getAgeGroups().stream()
	                .map(AgeGroup::getId)
	                .collect(Collectors.toSet()));

	        response.setClassLevelIds(savedProduct.getClassLevels().stream()
	                .map(ClassLevel::getId)
	                .collect(Collectors.toSet()));

	        response.setSubjectIds(savedProduct.getSubjects().stream()
	                .map(Subject::getId)
	                .collect(Collectors.toSet()));

	        response.setPublished(savedProduct.isPublished());
	        response.setCreatedAt(savedProduct.getCreatedAt());
	        response.setUpdatedAt(savedProduct.getUpdatedAt());

	        return response;
	    }
	    
	    
	    
	    

	    @Override
	    @Transactional(readOnly = true)
	    public ProductResponseDto getProductByCode(String productCode) {

	        Product product = productRepository.findByProductCode(productCode)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Product not found with code: " + productCode
	                ));

	        ProductResponseDto response = new ProductResponseDto();

	        response.setId(product.getId());
	        response.setProductCode(product.getProductCode());
	        response.setName(product.getName());
	        response.setSlug(product.getSlug());
	        response.setShortDescription(product.getShortDescription());
	        response.setDescription(product.getDescription());
	        response.setPrice(product.getPrice());

	        response.setCategoryId(product.getCategory().getId());
	        response.setCategoryName(product.getCategory().getName());

	        response.setAgeGroupIds(product.getAgeGroups().stream()
	                .map(AgeGroup::getId)
	                .collect(Collectors.toSet()));

	        response.setClassLevelIds(product.getClassLevels().stream()
	                .map(ClassLevel::getId)
	                .collect(Collectors.toSet()));

	        response.setSubjectIds(product.getSubjects().stream()
	                .map(Subject::getId)
	                .collect(Collectors.toSet()));

	        response.setPublished(product.isPublished());
	        response.setCreatedAt(product.getCreatedAt());
	        response.setUpdatedAt(product.getUpdatedAt());

	        return response;
	    }
		
		
		
		

	    @Override
	    @Transactional(readOnly = true)
	    public ProductResponseDto getProductBySlug(String slug) {

	        Product product = productRepository.findBySlug(slug)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Product not found with slug: " + slug
	                ));

	        ProductResponseDto response = new ProductResponseDto();

	        response.setId(product.getId());
	        response.setProductCode(product.getProductCode());
	        response.setName(product.getName());
	        response.setSlug(product.getSlug());
	        response.setShortDescription(product.getShortDescription());
	        response.setDescription(product.getDescription());
	        response.setPrice(product.getPrice());

	        response.setCategoryId(product.getCategory().getId());
	        response.setCategoryName(product.getCategory().getName());

	        response.setAgeGroupIds(product.getAgeGroups().stream()
	                .map(AgeGroup::getId)
	                .collect(Collectors.toSet()));

	        response.setClassLevelIds(product.getClassLevels().stream()
	                .map(ClassLevel::getId)
	                .collect(Collectors.toSet()));

	        response.setSubjectIds(product.getSubjects().stream()
	                .map(Subject::getId)
	                .collect(Collectors.toSet()));

	        response.setPublished(product.isPublished());
	        response.setCreatedAt(product.getCreatedAt());
	        response.setUpdatedAt(product.getUpdatedAt());

	        return response;
	    }
	    
		
		
		
		

	    @Override
	    @Transactional(readOnly = true)
	    public List<ProductResponseDto> getAllProducts() 
	    {

	        List<Product> products = productRepository.findAll();

	        return products.stream()
	                .map(product -> {

	                    ProductResponseDto response = new ProductResponseDto();

	                    response.setId(product.getId());
	                    response.setProductCode(product.getProductCode());
	                    response.setName(product.getName());
	                    response.setSlug(product.getSlug());
	                    response.setShortDescription(product.getShortDescription());
	                    response.setDescription(product.getDescription());
	                    response.setPrice(product.getPrice());

	                    response.setCategoryId(product.getCategory().getId());
	                    response.setCategoryName(product.getCategory().getName());

	                    response.setAgeGroupIds(product.getAgeGroups().stream()
	                            .map(AgeGroup::getId)
	                            .collect(Collectors.toSet()));

	                    response.setClassLevelIds(product.getClassLevels().stream()
	                            .map(ClassLevel::getId)
	                            .collect(Collectors.toSet()));

	                    response.setSubjectIds(product.getSubjects().stream()
	                            .map(Subject::getId)
	                            .collect(Collectors.toSet()));

	                    response.setPublished(product.isPublished());
	                    response.setCreatedAt(product.getCreatedAt());
	                    response.setUpdatedAt(product.getUpdatedAt());

	                    return response;

	                }).toList();
	    }
		
		

	    @Override
	    @Transactional
	    public ProductResponseDto updateProduct(String productCode, ProductRequestDto request) {

	        Product product = productRepository.findByProductCode(productCode)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Product not found with code: " + productCode
	                ));

	        Category category = categoryRepository.findById(request.getCategoryId())
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Category not found with ID: " + request.getCategoryId()
	                ));

	        Set<AgeGroup> ageGroups = new HashSet<>(
	                ageGroupRepository.findAllById(
	                        request.getAgeGroupIds() == null
	                                ? Set.of() : request.getAgeGroupIds()
	                )
	        );

	        Set<ClassLevel> classLevels = new HashSet<>(
	                classLevelRepository.findAllById(
	                        request.getClassLevelIds() == null
	                                ? Set.of() : request.getClassLevelIds()
	                )
	        );

	        Set<Subject> subjects = new HashSet<>(
	                subjectRepository.findAllById(
	                        request.getSubjectIds() == null
	                                ? Set.of() : request.getSubjectIds()
	                )
	        );

	        if (request.getAgeGroupIds() != null
	                && ageGroups.size() != request.getAgeGroupIds().size()) {
	            throw new ResourceNotFoundException("One or more age groups not found");
	        }

	        if (request.getClassLevelIds() != null
	                && classLevels.size() != request.getClassLevelIds().size()) {
	            throw new ResourceNotFoundException("One or more class levels not found");
	        }

	        if (request.getSubjectIds() != null
	                && subjects.size() != request.getSubjectIds().size()) {
	            throw new ResourceNotFoundException("One or more subjects not found");
	        }

	        product.setName(request.getName());

	        String slug = request.getName().toLowerCase()
	                .trim()
	                .replaceAll("[^a-z0-9]+", "-")
	                .replaceAll("^-|-$", "");

	        product.setSlug(slug + "-" + UUID.randomUUID()
	                .toString().substring(0, 8));

	        product.setShortDescription(request.getShortDescription());
	        product.setDescription(request.getDescription());
	        product.setPrice(request.getPrice());
	        product.setCategory(category);
	        product.setAgeGroups(ageGroups);
	        product.setClassLevels(classLevels);
	        product.setSubjects(subjects);

	        Product updatedProduct = productRepository.save(product);

	        ProductResponseDto response = new ProductResponseDto();

	        response.setId(updatedProduct.getId());
	        response.setProductCode(updatedProduct.getProductCode());
	        response.setName(updatedProduct.getName());
	        response.setSlug(updatedProduct.getSlug());
	        response.setShortDescription(updatedProduct.getShortDescription());
	        response.setDescription(updatedProduct.getDescription());
	        response.setPrice(updatedProduct.getPrice());
	        response.setCategoryId(category.getId());
	        response.setCategoryName(category.getName());

	        response.setAgeGroupIds(updatedProduct.getAgeGroups().stream()
	                .map(AgeGroup::getId)
	                .collect(Collectors.toSet()));

	        response.setClassLevelIds(updatedProduct.getClassLevels().stream()
	                .map(ClassLevel::getId)
	                .collect(Collectors.toSet()));

	        response.setSubjectIds(updatedProduct.getSubjects().stream()
	                .map(Subject::getId)
	                .collect(Collectors.toSet()));

	        response.setPublished(updatedProduct.isPublished());
	        response.setCreatedAt(updatedProduct.getCreatedAt());
	        response.setUpdatedAt(updatedProduct.getUpdatedAt());

	        return response;
	    }
		
		
		

	    @Override
	    @Transactional
	    public void publishProduct(String productCode) {

	        Product product = productRepository.findByProductCode(productCode)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Product not found with code: " + productCode
	                ));

	        if (product.isPublished()) {
	            throw new IllegalArgumentException(
	                    "Product is already published: " + productCode
	            );
	        }

	        product.setPublished(true);

	        productRepository.save(product);
	    }
		
		

	    @Override
	    @Transactional
	    public void unpublishProduct(String productCode) {

	        Product product = productRepository.findByProductCode(productCode)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Product not found with code: " + productCode
	                ));

	        if (!product.isPublished()) {
	            throw new IllegalArgumentException(
	                    "Product is already unpublished: " + productCode
	            );
	        }

	        product.setPublished(false);

	        productRepository.save(product);
	    }
	    
	    
	    
	    
}
