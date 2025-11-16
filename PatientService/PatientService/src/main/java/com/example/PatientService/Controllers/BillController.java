package com.example.PatientService.Controllers;

import com.example.PatientService.DTO.BillReqDTO;
import com.example.PatientService.DTO.BillResDTO;
import com.example.PatientService.DTO.PatientResDTO;
import com.example.PatientService.Service.BillServices;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/bill")
public class BillController {

    private final BillServices billServices;

    public BillController(BillServices billServices) {
        this.billServices = billServices;
    }


    @PostMapping("/createbill")
    public ResponseEntity<BillResDTO> createbill(@Param("id") int id){
        try{
            var res= billServices.createBill(id);
            return ResponseEntity.ok(res);
        } catch (Exception e) {
            System.out.println("treatment cant be null");
        }
        return ResponseEntity.badRequest().build();

    }


    @GetMapping("/getbill")
    public BillResDTO getbill(@Param("id") int id){
        return billServices.getBill(id);
    }

    @DeleteMapping("/deletebill")
    public BillResDTO deleteBill(@Param("id") int id){
        return billServices.deleteBill(id);
    }

    @PutMapping("/updatebill")
    public BillResDTO updateBill(@Param("id") int id,@RequestBody BillReqDTO reqDTO){
        return billServices.updateBill(id,reqDTO);

    }

}
