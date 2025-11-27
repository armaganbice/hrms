package abice.hrms.entities.concretes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Data
@Entity
@Table(name = "technical_drawings")
@NoArgsConstructor
@AllArgsConstructor
public class TechnicalDrawing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "stock_code", unique = true)
    private String stockCode;

    @Column(name = "drawing_name")
    private String drawingName;

    @Column(name = "drawing_path")
    private String drawingPath;

    @Column(name = "created_date")
    private String createdDate;

    @OneToMany(mappedBy = "technicalDrawing", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MeasurementPoint> measurementPoints;
    
    // Getters and Setters for all fields
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStockCode() {
        return stockCode;
    }

    public void setStockCode(String stockCode) {
        this.stockCode = stockCode;
    }

    public String getDrawingName() {
        return drawingName;
    }

    public void setDrawingName(String drawingName) {
        this.drawingName = drawingName;
    }

    public String getDrawingPath() {
        return drawingPath;
    }

    public void setDrawingPath(String drawingPath) {
        this.drawingPath = drawingPath;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public List<MeasurementPoint> getMeasurementPoints() {
        return measurementPoints;
    }

    public void setMeasurementPoints(List<MeasurementPoint> measurementPoints) {
        this.measurementPoints = measurementPoints;
    }
}