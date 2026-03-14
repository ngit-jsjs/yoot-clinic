package com.yoot.clinic.patient.controller;

import com.yoot.clinic.common.response.PageResponse;
import com.yoot.clinic.patient.dto.CreatePatientRequest;
import com.yoot.clinic.patient.dto.PatientResponse;
import com.yoot.clinic.patient.dto.UpdatePatientRequest;
import com.yoot.clinic.patient.service.PatientService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
//nhận HTTP request từ client.
/**
 * REST controller cho resource {@code /api/patients}.
 */
@RestController //đánh dấu rest api nhận https và trả dữ liệu json
@RequestMapping("/api/patients") //nếu get mapping thực chất là get /api/patients
@RequiredArgsConstructor //tự động tạo constructor cho final
        //final là biến chỉ gán 1 lần và không thể thay đổi
@Validated //bật validate
public class PatientController //client quét có thể sử dụng api của mình
{

    private final PatientService patientService;

    // POST /api/patients — FR-01
    //định nghĩa api
    @PostMapping
    //@ResponseStatus cho phép bạn đặt mã trạng thái HTTP
    // cho response của method controller.
    //ví dụ mã trạng thái create là 201
    //phải trả về mã trạng thái cho client biết là chuyện gì đã xảy ra
    @ResponseStatus(HttpStatus.CREATED)

    public PatientResponse create(@Valid @RequestBody CreatePatientRequest request) {
        //CreatePatientRequest trong dto
        //PatientResponse trong dto
        //@RequestBody Yêu cầu Spring lấy dữ liệu JSON trong HTTP request body
        // mà client chuyển lên và chuyển thành object Java.
        return patientService.create(request);
    }

    // GET /api/patients — FR-02 search bệnh nhân theo key
    @GetMapping
    //
    public PageResponse<PatientResponse> findAll(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "page", defaultValue = "0")
            @Min(value = 0, message = "page must be >= 0") int page,
            @RequestParam(name = "size", defaultValue = "20")
            @Min(value = 1, message = "size must be >= 1") int size)
    {
        //lấy giá trị tham số từ url để gán dô biến
        return patientService.findAll(search, page, size);
    }

    @GetMapping ("/{id}")
    public PatientResponse findById(@PathVariable(name="id")Long id){
        return patientService.findById(id);
    }// pathvariaBle đánh dấu di trả về trên đường dẫn url,
    // cấu trúc @annotation+ loại +tên gọi

    // PATCH /api/patients/{id} — FR-03
    @PatchMapping("/{id}")
    public PatientResponse update(
            @PathVariable(name = "id") Long id,
            //@PathVariable lấy giá trị từ url
            @Valid @RequestBody UpdatePatientRequest request) {
        return patientService.update(id, request);
    }

    // DELETE /api/patients/{id} — FR-04
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable(name = "id") Long id) {
        patientService.delete(id);
    }
}
