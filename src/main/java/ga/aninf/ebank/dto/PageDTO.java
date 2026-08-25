package ga.aninf.ebank.dto;

import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;

import java.util.List;

public class PageDTO<T> {
    private int totalPages;
    private int size;
    private long totalElements;
    private int numberOfElements;
    private int number;
    private boolean hasContent;
    private boolean hasNext;
    private boolean hasPrevious;
    private boolean isFirst;
    private boolean isLast;
    private List<T> content;

    public PageDTO(@NonNull Page<?> page, List<T> contents) {
        this.totalPages = page.getTotalPages();
        this.size = page.getSize();
        this.totalElements = page.getTotalElements();
        this.numberOfElements = page.getNumberOfElements();
        this.number = page.getNumber();
        this.hasContent = page.hasContent();
        this.hasNext = page.hasNext();
        this.hasPrevious = page.hasPrevious();
        this.isFirst = page.isFirst();
        this.isLast = page.isLast();
        this.content = contents;
    }

    public PageDTO() {
        this.totalPages = 0;
        this.size = 0;
        this.totalElements = 0;
        this.numberOfElements = 0;
        this.number = 0;
        this.hasContent = false;
        this.hasNext = false;
        this.hasPrevious = false;
        this.isFirst = false;
        this.isLast = false;
        this.content = List.of();
    }

    public PageDTO(List<UserResponseDTO> content, int number, int size, long totalElements, int totalPages) {
    }

    public PageDTO(List<RoleResponseDTO> content, int number, int size, long totalElements) {
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public int getNumberOfElements() {
        return numberOfElements;
    }

    public void setNumberOfElements(int numberOfElements) {
        this.numberOfElements = numberOfElements;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public boolean isHasContent() {
        return hasContent;
    }

    public void setHasContent(boolean hasContent) {
        this.hasContent = hasContent;
    }

    public boolean isHasNext() {
        return hasNext;
    }

    public void setHasNext(boolean hasNext) {
        this.hasNext = hasNext;
    }

    public boolean isHasPrevious() {
        return hasPrevious;
    }

    public void setHasPrevious(boolean hasPrevious) {
        this.hasPrevious = hasPrevious;
    }

    public boolean isFirst() {
        return isFirst;
    }

    public void setFirst(boolean first) {
        isFirst = first;
    }

    public boolean isLast() {
        return isLast;
    }

    public void setLast(boolean last) {
        isLast = last;
    }

    public List<T> getContent() {
        return content;
    }

    public void setContent(List<T> content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "PageDTO{" +
                "totalPages=" + totalPages +
                ", size=" + size +
                ", totalElements=" + totalElements +
                ", numberOfElements=" + numberOfElements +
                ", number=" + number +
                ", hasContent=" + hasContent +
                ", hasNext=" + hasNext +
                ", hasPrevious=" + hasPrevious +
                ", isFirst=" + isFirst +
                ", isLast=" + isLast +
                ", content=" + content +
                '}';
    }
}
