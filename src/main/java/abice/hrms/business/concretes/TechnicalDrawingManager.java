package abice.hrms.business.concretes;

import abice.hrms.business.absracts.TechnicalDrawingService;
import abice.hrms.core.utilities.results.DataResult;
import abice.hrms.core.utilities.results.Result;
import abice.hrms.dataAccess.abstracts.TechnicalDrawingDao;
import abice.hrms.dataAccess.abstracts.MeasurementPointDao;
import abice.hrms.entities.concretes.TechnicalDrawing;
import abice.hrms.entities.concretes.MeasurementPoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TechnicalDrawingManager implements TechnicalDrawingService {

    private TechnicalDrawingDao technicalDrawingDao;
    private MeasurementPointDao measurementPointDao;

    @Autowired
    public TechnicalDrawingManager(TechnicalDrawingDao technicalDrawingDao, MeasurementPointDao measurementPointDao) {
        this.technicalDrawingDao = technicalDrawingDao;
        this.measurementPointDao = measurementPointDao;
    }

    @Override
    public DataResult<TechnicalDrawing> getByStockCode(String stockCode) {
        TechnicalDrawing drawing = technicalDrawingDao.findByStockCode(stockCode);
        if (drawing != null) {
            return new DataResult<>(drawing, true);
        }
        return new DataResult<>(null, false, "Drawing not found for stock code: " + stockCode);
    }

    @Override
    public DataResult<List<TechnicalDrawing>> getAll() {
        return new DataResult<>(technicalDrawingDao.findAll(), true);
    }

    @Override
    public Result add(TechnicalDrawing technicalDrawing) {
        technicalDrawingDao.save(technicalDrawing);
        return new Result(true, "Drawing added successfully");
    }

    @Override
    public Result update(TechnicalDrawing technicalDrawing) {
        technicalDrawingDao.save(technicalDrawing);
        return new Result(true, "Drawing updated successfully");
    }

    @Override
    public Result delete(int id) {
        technicalDrawingDao.deleteById(id);
        return new Result(true, "Drawing deleted successfully");
    }

    @Override
    public DataResult<List<MeasurementPoint>> getMeasurementPointsByDrawingId(int drawingId) {
        return new DataResult<>(measurementPointDao.findByTechnicalDrawingId(drawingId), true);
    }

    @Override
    public Result saveMeasurementPoints(int drawingId, List<MeasurementPoint> measurementPoints) {
        TechnicalDrawing drawing = technicalDrawingDao.findById(drawingId).orElse(null);
        if (drawing == null) {
            return new Result(false, "Drawing not found");
        }

        for (MeasurementPoint point : measurementPoints) {
            point.setTechnicalDrawing(drawing);
            measurementPointDao.save(point);
        }

        return new Result(true, "Measurement points saved successfully");
    }

    @Override
    public Result updateMeasurementValues(int drawingId, List<MeasurementPoint> measurementPoints) {
        TechnicalDrawing drawing = technicalDrawingDao.findById(drawingId).orElse(null);
        if (drawing == null) {
            return new Result(false, "Drawing not found");
        }

        for (MeasurementPoint point : measurementPoints) {
            // Update only the measured values
            MeasurementPoint existingPoint = measurementPointDao.findById(point.getId()).orElse(null);
            if (existingPoint != null && existingPoint.getTechnicalDrawing().getId() == drawingId) {
                existingPoint.setMeasuredValue(point.getMeasuredValue());
                measurementPointDao.save(existingPoint);
            }
        }

        return new Result(true, "Measurement values updated successfully");
    }
}