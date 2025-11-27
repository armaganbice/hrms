package abice.hrms.dataAccess.abstracts;

import abice.hrms.entities.concretes.MeasurementPoint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MeasurementPointDao extends JpaRepository<MeasurementPoint, Integer> {
    List<MeasurementPoint> findByTechnicalDrawingId(int technicalDrawingId);
}