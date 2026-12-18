/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.farmon.farmonclient;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.Response;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.farmon.farmondto.FarmonDTO;
import org.farmon.farmondto.UserDTO;

/**
 *
 * @author sb
 */
public class FarmonClient {
    
    private WebTarget webTarget;
    private Client client;
    private String BASE_URI;
    
    public FarmonClient() {
        BASE_URI =  "http://localhost:8080/FarmonWebService/resources/";
//        BASE_URI =  "http://103.108.220.220:8080/FarmonWebService/resources/";
    }
    public FarmonClient(String server,String serverPort) {
        BASE_URI =  "http://localhost:8080/FarmonWebService/resources/";
//        BASE_URI =  "http://103.108.220.220:8080/FarmonWebService/resources/";
    }
    private FarmonDTO callFarmonService(FarmonDTO farmonDTO) {
        WebTarget resource = webTarget;
        ObjectMapper objectMapper = new ObjectMapper();
        
        String dataDTOJSON;
        try {
            dataDTOJSON = objectMapper.writeValueAsString(farmonDTO);
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmonDTO.getUserDto().setResponseMsg("writejsonerror");
            return farmonDTO;
        }
        Invocation.Builder ib = resource.request(jakarta.ws.rs.core.MediaType.APPLICATION_JSON);
        Response response = ib.post(Entity.entity(dataDTOJSON, jakarta.ws.rs.core.MediaType.APPLICATION_JSON));
//        Response response = ib.get();
        String respMapJSON = response.readEntity(String.class);
        try {
            farmonDTO = objectMapper.readValue(respMapJSON, FarmonDTO.class);
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmonDTO.getUserDto().setResponseMsg("responsreaderror");
            
        }
            return farmonDTO;
    }
    public FarmonDTO callLoginAuthService(FarmonDTO userDTO) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/loginAuth");
        return callFarmonService(userDTO);
    }
    
    public FarmonDTO callActiveHarvestListService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/actiHarvestList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callHarvestRecService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/harvestRecord");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditHarvRecService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editHarvestRec");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callResCropListService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resCropList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callResCropPerResService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resCropPerRes");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callResCropPerResDtService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resCropPerResDt");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callResCropSumHarDtService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resCropSumHarDt");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callResCropPerHarDtService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resCropPerHarDt");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callLabCropSumHarDtService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/labCropSumHarDt");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callLabCropDtlsHarDtService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/labCropDtlsHarDt");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEmpExpPerDtService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/empExpensePerDt");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditEmpExpService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editEmpExp");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxEmpExpIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxEmpExpId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddEmpExpService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addEmpExp");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callActiveEmpExpService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/activeEmpExp");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEmpLeaveCountService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/empLeaves");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxLeaveIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxEmpLeave");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddEmpLeaveService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addEmpLeave");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callGetEmpLeavesService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/empLeaveList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEmpActiveLoanService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/empActiveLoans");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEmpPaidLoanService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/empPaidLoans");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEmpPaybkLoanService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/empPaybkPerLoan");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEmpNameforIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/empNameForId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxEmpIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxEmpId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callGetActiveEmpService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/getActiveEmp");
        return callFarmonService(farmondto);
    }
    
//    public FarmonDTO callGetEmpNamePerIdService(FarmonDTO farmondto) {
//        client = ClientBuilder.newBuilder()
//                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
//                   .build();
//        webTarget = client.target(BASE_URI).path("allServices/empNameforId");
//        return callFarmonService(farmondto);
//    }
    
    public FarmonDTO callAddEmpService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addEmployee");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditEmpService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editEmployee");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMonthlyExpRptService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resCropExpMonthly");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callRecAcqRptService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resAcqReport");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxRescropIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxResCropId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callLabCropListService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/labCropList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callFarmresListService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/farmresourceList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callNonzeroresListService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/nonzeroresList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxFarmresIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxFarmresourceId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callShopListService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/shopList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callBuyerListService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/buyerList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxBuyerIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxBuyerId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddBuyerService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addBuyer");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditBuyerService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editBuyer");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelBuyerService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delBuyer");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callBuyerforIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/buyerForId");
        return callFarmonService(farmondto);
    }
     
    public FarmonDTO callResidForNameService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/residForName");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callResnameForIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resnameForId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callShopResListService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/shopresList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callNonZeroStockShopResService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/nonzeroStockList");
        return callFarmonService(farmondto);
    }  
    
    public FarmonDTO callDistictShopResService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/distictShopRes");
        return callFarmonService(farmondto);
    }  
    
    public FarmonDTO callAddFarmresService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addFarmresource");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditFarmresService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editFarmresource");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxShopResIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxShopresId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxResAcqIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxResAcqId");
        return callFarmonService(farmondto);
    }    
    
    public FarmonDTO callMaxExpIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxExpId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxLabcropIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxLabcropId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddLabcropService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addLabcrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelLabcropService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delLabcrop");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callAddShopresService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addShopRes");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditShopresService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editShopRes");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelShopresService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delShopResid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddResacqService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addResAcq");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelResAcqService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delResAcq");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callResacqPerResService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/resAcqResid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDisResacqPerResService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/disResAcqResid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDisShopPerResService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/disShopResId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddExpService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addExpense");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditExpService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editExpense");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callGetExpRecService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/getExpenseRefCat");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelExpService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delExpense");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelFarmresService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delFarmresource");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callShopResForResidService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/shopresPerResid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callTaskplanListService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/taskplanList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callTaskLstBtnDatesService(FarmonDTO farmondto) {
//        System.out.println("Hello World!");

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/taskLstBtnDt");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxTaskplanIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxTaskplanId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddTaskplanService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addTaskplan");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditTaskplanService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editTaskplan");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callDeleteTaskplanService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/deleteTaskplan");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callAddResCropService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addRescrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelResCropService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delRescrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callTaskplanIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/taskplanPerId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callSensorDataService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/sensorDataList");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxShopIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxShopId");
        return callFarmonService(farmondto);
    }
        
    public FarmonDTO callAddShopService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addShop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callShopforIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/shopForId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditShopService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editShop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelShopService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delShop");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callCropListService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropList");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callCropListForCropidService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropListForCropid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callNon0HarListCropidService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/nonZHarLstCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callNon0StockCropListService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/nonZStockLstCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callZeroHarListCropidService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/zeroHarLstCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callZeroStockCropListService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/zeroStockLstCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callActiveCropLstService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropListActive");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callCropRecService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropRec");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callCropHarRecFirstService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropHarRecFirst");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callNonzeroProdForCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/nonZeroCropprod");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxIdCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxIdCrop");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callMaxCropIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxCropId");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callAddCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addCrop");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callEditCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editCrop");
        return callFarmonService(farmondto);
    }
    
    
    public FarmonDTO callMaxInvIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxInvId");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callAddInvService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addInventory");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditInvService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editInventory");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelCropService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelCropCropidService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delCropCropid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callUpdCropForCropidService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/updCropForCropid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callInvHarForCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/invHarForCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callLastInvHarForCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/lastInvHarForCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callLatestInvForCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/latestInvForCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callFirstInvForCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/firstInvForCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callLastInvForSalesService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/lastInvForSales");
        return callFarmonService(farmondto);
    }
    
//    public FarmonDTO callDistinctHarInvService(FarmonDTO farmondto) {
//        client = ClientBuilder.newBuilder()
//                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
//                   .build();
//        webTarget = client.target(BASE_URI).path("allServices/distinctHarInv");
//        return callFarmonService(farmondto);
//    }
    
    public FarmonDTO callCropsForHarInvService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropsForHarInv");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callCropprodForHarCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropprodsForHarCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callSumForHarCropProdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/sumHarCropProd");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callStockInvBefSaleProdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/stockInvBefSale");
        return callFarmonService(farmondto);
    }    
    
    public FarmonDTO callSaleHarCropProdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/saleHarCropProd");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callInvForHarCropProdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/invHarCropProd");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callInvForCropHarvestService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/invCropHar");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelInventoryForCropidService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delInvCropid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelInventoryRecService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delInvRec");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxCropprodIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxCroprodId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxProdIdForCropIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxProdidForCropId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddCropProdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addCropprod");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditCropProdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editCropProd");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callDelCropprodCropidService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delCropprodCropid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelCroprdCrpidPrdidService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delCroprdCrpidPrdid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callUpdCroprdCrpidPrdidService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/updCroprdCrpidPrdid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callCropprodLstCropidService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/listCropprodCropid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callCropprodForCropProdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropprodCropProd");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDistinctHarSalesService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/distinctHarSales");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callCropForHarSalesService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/cropForHarSales");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callCrpprdForHarCrpSlsService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/crpprdForHarCrpSls");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAllSalesRecordsService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/allSalesRecs");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callNonzeroSalesForCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/nonZeroSales");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callSalesForHarDtService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/salesHarDtrange");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxSalesIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxSalesId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddSalesService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addSales");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditSalesRecService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editSales");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDelSalesRecService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delSales");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callLastSalesHarForCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/lastSalesHarForCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callLatestSalesForCropService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/latestSalesForCrop");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callSalesSumHarCropProdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/salesHarCropProd");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDisBuyerPerSalesService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/disBuyerSales");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callStagesPerCropProdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/stagesCropProd");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callStageForCropProdStgidService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/stgCropProdStgid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxProdStagesIdService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxStageId");
        return callFarmonService(farmondto);
    }
    public FarmonDTO callAddProdStageService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addProdStage");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callEditProdStageService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/editProdStage");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callDeleteProdStageService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/delProdStage");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callGrthStgsForCropPrdStgidService(FarmonDTO farmondto) {

        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/grthStgCropPrdStgid");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callMaxGrthStgIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/maxGrthStgId");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callAddGrwothStageService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/addGrowthStage");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callGetGrwothLCIdService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/getLCStgIds");
        return callFarmonService(farmondto);
    }
    
    public FarmonDTO callGetLatestGrthStgLCService(FarmonDTO farmondto) {
        client = ClientBuilder.newBuilder()
                   .register(org.glassfish.jersey.jackson.JacksonFeature.class)
                   .build();
        webTarget = client.target(BASE_URI).path("allServices/getLatestGrtStgLc");
        return callFarmonService(farmondto);
    }
}
