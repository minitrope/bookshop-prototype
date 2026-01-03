package dev.romaingauthier.bookshop.repository;

import dev.romaingauthier.bookshop.model.Book;
import dev.romaingauthier.bookshop.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.List;

public class BookQuery {
    private Specification<Book> spec = null;
    private Sort sort = Sort.unsorted();
    private final BookRepository repository;

    public BookQuery(BookRepository repository) {
        this.repository = repository;
    }

    public BookQuery byCategory(Category category) {
        if (category != null) {
            Specification<Book> categorySpec = (root, query, cb) -> cb.equal(root.get("category"), category);
            spec = (spec == null) ? Specification.where(categorySpec) : spec.and(categorySpec);
        }
        return this;
    }

    public BookQuery searchByText(String query) {
        if (query != null && query.isEmpty() == false) {
            String searchPattern = "%" + query.toLowerCase() + "%";
            Specification<Book> querySpec = (root, q, cb) -> cb.or(
                cb.like(cb.lower(root.get("title")), searchPattern),
                cb.like(cb.lower(root.get("summary")), searchPattern)
            );
            spec = (spec == null) ? Specification.where(querySpec) : spec.and(querySpec);
        }
        return this;
    }

    public BookQuery priceBetween(BigDecimal min, BigDecimal max) {
        if (min != null) {
            Specification<Book> minSpec = (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("price"), min);
            spec = (spec == null) ? Specification.where(minSpec) : spec.and(minSpec);
        }
        if (max != null) {
            Specification<Book> maxSpec = (root, query, cb) -> cb.lessThanOrEqualTo(root.get("price"), max);
            spec = (spec == null) ? Specification.where(maxSpec) : spec.and(maxSpec);
        }
        return this;
    }

    public BookQuery sortBy(String property, boolean ascending) {
        this.sort = ascending ? Sort.by(property).ascending() : Sort.by(property).descending();
        return this;
    }

    public List<Book> execute() {
        if (spec == null) {
            return repository.findAll(sort);
        }
        return repository.findAll(spec, sort);
    }
}
