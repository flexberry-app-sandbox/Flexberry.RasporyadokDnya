package RasporyadokDnya.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import RasporyadokDnya.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmIgnore;

/**
 * Entity implementation class for Entity: ЭтапДня
 */
@Entity(name = "IISRasporyadokDnyaЭтапДня")
@Table(schema = "public", name = "ЭтапДня")
public class EtapDnya {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "Название")
    private String название;

    @Column(name = "Начало")
    private String начало;

    @Column(name = "Конец")
    private String конец;

    @Column(name = "ДлитМин")
    private Integer длитмин;

    @Column(name = "ЛимитМин")
    private Integer лимитмин;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "UchebnyjDen")
    @Convert("UchebnyjDen")
    @Column(name = "УчебныйДень", length = 16, unique = true, nullable = false)
    private UUID _uchebnyjdenid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "UchebnyjDen", insertable = false, updatable = false)
    private UchebnyjDen uchebnyjden;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "Kategoriya")
    @Convert("Kategoriya")
    @Column(name = "Категория", length = 16, unique = true, nullable = false)
    private UUID _kategoriyaid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "Kategoriya", insertable = false, updatable = false)
    private Kategoriya kategoriya;


    public EtapDnya() {
        super();
    }

    public void setPrimarykey(UUID primarykey) {
        this.primarykey = primarykey;
    }

    public UUID getPrimarykey() {
        return primarykey;
    }

    public String getНазвание() {
      return название;
    }

    public void setНазвание(String название) {
      this.название = название;
    }

    public String getНачало() {
      return начало;
    }

    public void setНачало(String начало) {
      this.начало = начало;
    }

    public String getКонец() {
      return конец;
    }

    public void setКонец(String конец) {
      this.конец = конец;
    }

    public Integer getДлитМин() {
      return длитмин;
    }

    public void setДлитМин(Integer длитмин) {
      this.длитмин = длитмин;
    }

    public Integer getЛимитМин() {
      return лимитмин;
    }

    public void setЛимитМин(Integer лимитмин) {
      this.лимитмин = лимитмин;
    }


}