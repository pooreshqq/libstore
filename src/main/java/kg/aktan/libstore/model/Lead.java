package kg.aktan.libstore.model;

import kg.aktan.libstore.model.lead_state.LeadState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Lead {
    //айди заявки
    private Integer id;

    private Integer customerId;

    private String leadText;

    private LocalDateTime createdAt;

    private LeadState leadState;
}
