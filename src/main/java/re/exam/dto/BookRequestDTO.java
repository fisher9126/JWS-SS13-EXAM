package re.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BookRequestDTO {
    private String title;
    private String author;
    private String category;
    private Double quantity;
}
