package com.nimblu.catalog.service.impl;
import java.util.List;
import org.springframework.stereotype.Service;
import com.nimblu.catalog.dto.request.ProductRequestDto;
import com.nimblu.catalog.dto.request.ProductSearchRequestDto;
import com.nimblu.catalog.dto.response.ProductResponseDto;
import com.nimblu.catalog.dto.response.ProductSearchResponseDto;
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
import java.math.BigDecimal;
import java.util.Map;
import java.util.Locale;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.nimblu.catalog.specification.ProductSpecification;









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
	
	
	
	
	

			private Category getActiveCategory(UUID categoryId) {
			
			    Category category = categoryRepository.findById(categoryId)
			            .orElseThrow(() -> new ResourceNotFoundException(
			                    "Category not found with ID: " + categoryId
			            ));
			
			    if (!category.isActive()) {
			        throw new IllegalArgumentException(
			                "Category is inactive: " + categoryId
			        );
			    }
			
			    return category;
			}
			
			private Set<AgeGroup> getActiveAgeGroups(Set<UUID> ids) {
			
			    if (ids == null || ids.isEmpty()) {
			        return new HashSet<>();
			    }
			
			    Set<AgeGroup> result = new HashSet<>(
			            ageGroupRepository.findAllById(ids)
			    );
			
			    if (result.size() != ids.size()) {
			        throw new ResourceNotFoundException(
			                "One or more age groups not found"
			        );
			    }
			
			    if (result.stream().anyMatch(ageGroup -> !ageGroup.isActive())) {
			        throw new IllegalArgumentException(
			                "Inactive age groups cannot be assigned"
			        );
			    }
			
			    return result;
			}
			
			private Set<ClassLevel> getActiveClassLevels(Set<UUID> ids) {
			
			    if (ids == null || ids.isEmpty()) {
			        return new HashSet<>();
			    }
			
			    Set<ClassLevel> result = new HashSet<>(
			            classLevelRepository.findAllById(ids)
			    );
			
			    if (result.size() != ids.size()) {
			        throw new ResourceNotFoundException(
			                "One or more class levels not found"
			        );
			    }
			
			    if (result.stream().anyMatch(level -> !level.isActive())) {
			        throw new IllegalArgumentException(
			                "Inactive class levels cannot be assigned"
			        );
			    }
			
			    return result;
			}
			
			
			
			
			private Set<Subject> getActiveSubjects(Set<UUID> ids) {
			
			    if (ids == null || ids.isEmpty()) {
			        return new HashSet<>();
			    }
			
			    Set<Subject> result = new HashSet<>(
			            subjectRepository.findAllById(ids)
			    );
			
			    if (result.size() != ids.size()) {
			        throw new ResourceNotFoundException(
			                "One or more subjects not found"
			        );
			    }
			
			    if (result.stream().anyMatch(subject -> !subject.isActive())) {
			        throw new IllegalArgumentException(
			                "Inactive subjects cannot be assigned"
			        );
			    }
			
			    return result;
			}
			
				
	
	
	   
			

@Override
@Transactional
public ProductResponseDto createProduct(ProductRequestDto request) {

    Category category = getActiveCategory(request.getCategoryId());

    Set<AgeGroup> ageGroups =
            getActiveAgeGroups(request.getAgeGroupIds());

    Set<ClassLevel> classLevels =
            getActiveClassLevels(request.getClassLevelIds());

    Set<Subject> subjects =
            getActiveSubjects(request.getSubjectIds());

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
	
	    Category category = getActiveCategory(request.getCategoryId());
	
	    Set<AgeGroup> ageGroups =
	            getActiveAgeGroups(request.getAgeGroupIds());
	
	    Set<ClassLevel> classLevels =
	            getActiveClassLevels(request.getClassLevelIds());
	
	    Set<Subject> subjects =
	            getActiveSubjects(request.getSubjectIds());
	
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
		
		    if (!product.getCategory().isActive()) {
		        throw new IllegalArgumentException(
		                "Cannot publish product because its category is inactive"
		        );
		    }
		
		    if (product.getAgeGroups().stream()
		            .anyMatch(ageGroup -> !ageGroup.isActive())) {
		        throw new IllegalArgumentException(
		                "Cannot publish product because one or more age groups are inactive"
		        );
		    }
		
		    if (product.getClassLevels().stream()
		            .anyMatch(classLevel -> !classLevel.isActive())) {
		        throw new IllegalArgumentException(
		                "Cannot publish product because one or more class levels are inactive"
		        );
		    }
		
		    if (product.getSubjects().stream()
		            .anyMatch(subject -> !subject.isActive())) {
		        throw new IllegalArgumentException(
		                "Cannot publish product because one or more subjects are inactive"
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





@Override
@Transactional(readOnly = true)
public List<ProductResponseDto> getPublicProducts() {

    List<Product> products =
            productRepository.findAllByPublishedTrueAndCategory_ActiveTrue();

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
                        .filter(AgeGroup::isActive)
                        .map(AgeGroup::getId)
                        .collect(Collectors.toSet()));

                response.setClassLevelIds(product.getClassLevels().stream()
                        .filter(ClassLevel::isActive)
                        .map(ClassLevel::getId)
                        .collect(Collectors.toSet()));

                response.setSubjectIds(product.getSubjects().stream()
                        .filter(Subject::isActive)
                        .map(Subject::getId)
                        .collect(Collectors.toSet()));

                response.setPublished(product.isPublished());
                response.setCreatedAt(product.getCreatedAt());
                response.setUpdatedAt(product.getUpdatedAt());

                return response;
            })
            .toList();
}








@Override
@Transactional(readOnly = true)
public ProductResponseDto getPublicProductBySlug(String slug) {

    Product product = productRepository
            .findBySlugAndPublishedTrueAndCategory_ActiveTrue(slug)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Published product not found with slug: " + slug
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
            .filter(AgeGroup::isActive)
            .map(AgeGroup::getId)
            .collect(Collectors.toSet()));

    response.setClassLevelIds(product.getClassLevels().stream()
            .filter(ClassLevel::isActive)
            .map(ClassLevel::getId)
            .collect(Collectors.toSet()));

    response.setSubjectIds(product.getSubjects().stream()
            .filter(Subject::isActive)
            .map(Subject::getId)
            .collect(Collectors.toSet()));

    response.setPublished(product.isPublished());
    response.setCreatedAt(product.getCreatedAt());
    response.setUpdatedAt(product.getUpdatedAt());

    return response;
}




@Override
@Transactional(readOnly = true)
public ProductSearchResponseDto searchProducts(
        ProductSearchRequestDto request,
        boolean publicOnly) {

    if (request == null) {
        throw new IllegalArgumentException(
                "Search request cannot be null"
        );
    }

    int page = request.getPage() == null ? 0 : request.getPage();

    int size = request.getSize() == null ? 10 : request.getSize();

    if (page < 0) {
        throw new IllegalArgumentException(
                "Page must be zero or greater"
        );
    }

    if (size < 1 || size > 100) {
        throw new IllegalArgumentException(
                "Page size must be between 1 and 100"
        );
    }

    BigDecimal minPrice = request.getMinPrice();
    BigDecimal maxPrice = request.getMaxPrice();

    if (minPrice != null && maxPrice != null
            && minPrice.compareTo(maxPrice) > 0) {

        throw new IllegalArgumentException(
                "Minimum price cannot be greater than maximum price"
        );
    }

    Map<String, String> allowedSortFields = Map.of(
            "name", "name",
            "price", "price",
            "createdAt", "createdAt",
            "updatedAt", "updatedAt"
    );

    String sortBy = request.getSortBy() == null
            || request.getSortBy().isBlank()
            ? "createdAt"
            : request.getSortBy().trim();

    String sortField = allowedSortFields.get(sortBy);

    if (sortField == null) {
        throw new IllegalArgumentException(
                "Invalid sort field: " + sortBy
        );
    }

    String direction = request.getSortDirection() == null
            ? "DESC"
            : request.getSortDirection().toUpperCase(Locale.ROOT);

    Sort.Direction sortDirection;

    try {
        sortDirection = Sort.Direction.valueOf(direction);
    } catch (IllegalArgumentException exception) {
        throw new IllegalArgumentException(
                "Sort direction must be ASC or DESC"
        );
    }

    Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by(sortDirection, sortField)
    );

    var specification = ProductSpecification.build(
            request.getKeyword(),
            request.getCategoryId(),
            request.getClassLevelId(),
            request.getAgeGroupId(),
            request.getSubjectId(),
            minPrice,
            maxPrice,
            publicOnly
    );

    Page<Product> productPage =
            productRepository.findAll(specification, pageable);

    List<ProductResponseDto> products = productPage.getContent()
            .stream()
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
                        .filter(ageGroup ->
                                !publicOnly || ageGroup.isActive())
                        .map(AgeGroup::getId)
                        .collect(Collectors.toSet()));

                response.setClassLevelIds(product.getClassLevels().stream()
                        .filter(classLevel ->
                                !publicOnly || classLevel.isActive())
                        .map(ClassLevel::getId)
                        .collect(Collectors.toSet()));

                response.setSubjectIds(product.getSubjects().stream()
                        .filter(subject ->
                                !publicOnly || subject.isActive())
                        .map(Subject::getId)
                        .collect(Collectors.toSet()));

                response.setPublished(product.isPublished());
                response.setCreatedAt(product.getCreatedAt());
                response.setUpdatedAt(product.getUpdatedAt());

                return response;
            })
            .toList();

    ProductSearchResponseDto searchResponse =
            new ProductSearchResponseDto();

    searchResponse.setProducts(products);
    searchResponse.setCurrentPage(productPage.getNumber());
    searchResponse.setPageSize(productPage.getSize());
    searchResponse.setTotalElements(productPage.getTotalElements());
    searchResponse.setTotalPages(productPage.getTotalPages());
    searchResponse.setLast(productPage.isLast());

    return searchResponse;
}



		
	    
	    
	    
	    
}
