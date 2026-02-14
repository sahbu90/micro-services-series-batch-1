package nic.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExtendedCategoryResponseDTO extends CategoryRespDTO {

    private List<ProductRespDTO> products;

    public ExtendedCategoryResponseDTO(
            String categoryId,
            String name,
            String description,
            List<ProductRespDTO> list) {

        super(categoryId, name, description);
        this.products = list;
    }
}
