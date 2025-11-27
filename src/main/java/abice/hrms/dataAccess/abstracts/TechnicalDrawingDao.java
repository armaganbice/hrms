package abice.hrms.dataAccess.abstracts;

import abice.hrms.entities.concretes.TechnicalDrawing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TechnicalDrawingDao extends JpaRepository<TechnicalDrawing, Integer> {
    TechnicalDrawing findByStockCode(String stockCode);
}