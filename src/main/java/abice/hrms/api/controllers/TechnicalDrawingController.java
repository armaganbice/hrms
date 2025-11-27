package abice.hrms.api.controllers;

import abice.hrms.business.absracts.TechnicalDrawingService;
import abice.hrms.core.utilities.results.DataResult;
import abice.hrms.core.utilities.results.Result;
import abice.hrms.entities.concretes.TechnicalDrawing;
import abice.hrms.entities.concretes.MeasurementPoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/technicaldrawings")
@CrossOrigin
public class TechnicalDrawingController {

    private TechnicalDrawingService technicalDrawingService;

    @Autowired
    public TechnicalDrawingController(TechnicalDrawingService technicalDrawingService) {
        this.technicalDrawingService = technicalDrawingService;
    }

    @GetMapping("/bystockcode/{stockCode}")
    public DataResult<TechnicalDrawing> getByStockCode(@PathVariable String stockCode) {
        return technicalDrawingService.getByStockCode(stockCode);
    }

    @GetMapping("/all")
    public DataResult<List<TechnicalDrawing>> getAll() {
        return technicalDrawingService.getAll();
    }

    @PostMapping("/add")
    public Result add(@RequestBody TechnicalDrawing technicalDrawing) {
        return technicalDrawingService.add(technicalDrawing);
    }

    @PostMapping("/upload")
    public Result uploadDrawing(@RequestParam("file") MultipartFile file, 
                                @RequestParam("stockCode") String stockCode,
                                @RequestParam("drawingName") String drawingName) {
        try {
            // Define upload directory
            String uploadDir = "uploads/";
            Path uploadPath = Paths.get(uploadDir);
            
            // Create directory if it doesn't exist
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            
            // Save file
            String fileName = stockCode + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);
            file.transferTo(filePath);  // Use transferTo instead of Files.copy
            
            // Create and save TechnicalDrawing entity
            TechnicalDrawing drawing = new TechnicalDrawing();
            drawing.setStockCode(stockCode);
            drawing.setDrawingName(drawingName);
            drawing.setDrawingPath(uploadDir + fileName);
            drawing.setCreatedDate(java.time.LocalDate.now().toString());
            
            return technicalDrawingService.add(drawing);
        } catch (IOException e) {
            return new Result(false, "File upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/drawing/{stockCode}")
    public DataResult<TechnicalDrawing> getDrawingByStockCode(@PathVariable String stockCode) {
        return technicalDrawingService.getByStockCode(stockCode);
    }

    @GetMapping("/points/{drawingId}")
    public DataResult<List<MeasurementPoint>> getMeasurementPoints(@PathVariable int drawingId) {
        return technicalDrawingService.getMeasurementPointsByDrawingId(drawingId);
    }

    @PostMapping("/points/save")
    public Result saveMeasurementPoints(@RequestParam int drawingId, 
                                        @RequestBody List<MeasurementPoint> measurementPoints) {
        return technicalDrawingService.saveMeasurementPoints(drawingId, measurementPoints);
    }

    @PutMapping("/points/update")
    public Result updateMeasurementValues(@RequestParam int drawingId,
                                          @RequestBody List<MeasurementPoint> measurementPoints) {
        return technicalDrawingService.updateMeasurementValues(drawingId, measurementPoints);
    }
}