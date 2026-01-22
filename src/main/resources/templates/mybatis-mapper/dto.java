package [(${packageName})];

import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

[# th:each="pkg : ${p.pkgList}"]
import [(${pkg})];
[/]


@Data
@Schema
public class [(${p.className})]DTO implements Serializable {
[# th:each="field : ${p.fieldList}"]
    @Schema(description = "[(${field.remark})]")
    private [(${field.fieldType})] [(${field.javaName})];

[/]
}
