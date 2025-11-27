package abice.hrms.business.absracts;

import abice.hrms.entities.concretes.TechnicalDrawing;
import abice.hrms.entities.concretes.MeasurementPoint;
import abice.hrms.core.utilities.results.DataResult;
import abice.hrms.core.utilities.results.Result;

import java.util.List;

public interface TechnicalDrawingService {
    DataResult<TechnicalDrawing> getByStockCode(String stockCode);
    DataResult<List<TechnicalDrawing>> getAll();
    Result add(TechnicalDrawing technicalDrawing);
    Result update(TechnicalDrawing technicalDrawing);
    Result delete(int id);
    DataResult<List<MeasurementPoint>> getMeasurementPointsByDrawingId(int drawingId);
    Result saveMeasurementPoints(int drawingId, List<MeasurementPoint> measurementPoints);
    Result updateMeasurementValues(int drawingId, List<MeasurementPoint> measurementPoints);
}