package RasporyadokDnya.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import RasporyadokDnya.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;


/**
 * Entity implementation class for Entity: УчебныйДень
 */
@Entity(name = "IISRasporyadokDnyaУчебныйДень")
@Table(schema = "public", name = "УчебныйДень")
public class UchebnyjDen {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "ДатаДня")
    private String датадня;

    @Column(name = "ВремяПодъема")
    private String времяподъема;

    @Column(name = "ВремяОтбоя")
    private String времяотбоя;

    @Column(name = "СонМинут")
    private Integer сонминут;


    public UchebnyjDen() {
        super();
    }

    public void setPrimarykey(UUID primarykey) {
        this.primarykey = primarykey;
    }

    public UUID getPrimarykey() {
        return primarykey;
    }

    public String getДатаДня() {
      return датадня;
    }

    public void setДатаДня(String датадня) {
      this.датадня = датадня;
    }

    public String getВремяПодъема() {
      return времяподъема;
    }

    public void setВремяПодъема(String времяподъема) {
      this.времяподъема = времяподъема;
    }

    public String getВремяОтбоя() {
      return времяотбоя;
    }

    public void setВремяОтбоя(String времяотбоя) {
      this.времяотбоя = времяотбоя;
    }

    public Integer getСонМинут() {
      return сонминут;
    }

    public void setСонМинут(Integer сонминут) {
      this.сонминут = сонминут;
    }


}