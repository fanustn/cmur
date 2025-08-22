import {Injectable} from '@angular/core';
import {catchError} from 'rxjs/internal/operators/catchError';
import {HttpClient} from '@angular/common/http';
import {SharedService} from '../../service/shared.service';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CaseManagementService {
  private cmNotificationSearchFormData: any;
  private formEntry: any;
  private cmNotificationEntry: any;
  private urClosureEntry: any;
  private urClosure: any;

  constructor(private http: HttpClient, private sharedService: SharedService) { }

//  private baseCMUrl: string = '../casemanagement';
  private baseCMUrl: string = 'http://localhost:8080/demo-0.0.1-SNAPSHOT/casemanagement';
  private baseURUrl: string = '../cmurNotification';
  private baseURClosureUrl: string = '../urClosure';
  private baseCMClosureUrl: string = '../cmClosure';

  private _store: any = {};
  private stateMasterList: any[]=[];
  private countyMasterList: any[]=[];
  private splCodeList: any[]=[];

  setStore(type: string, data: string): void {
    this._store[type] = data;
  }

  getStore(type: string): string {
    return this._store[type];
  }
  getFormEntry() {
    return this.formEntry;
  }

  getUrClosure() {
    return this.urClosure;
  }
  setUrClosure(urClosureForm:any) {
    this.urClosure = urClosureForm;
  }

  setFormEntry(data:any) {
    this.formEntry = data;
  }
  getCMNotificationSearch() {
    return this.cmNotificationEntry;
  }

  getURClosureSearchEntry() {
    return this.urClosureEntry;
  }
  setURClosureSearchEntry(data:any) {
    this.urClosureEntry = data;
  }
  setCMNotificationSearch(data:any) {
    this.cmNotificationEntry = data;
  }

  setCMNotificationSearchFormData(data:any) {
    this.cmNotificationSearchFormData = data;
  }

  getCMNotificationSearchFormData() {
    let tempSearch = this.cmNotificationSearchFormData;
    return tempSearch;  //getCMProviderNameAndIds
  }
  getDBADropDown(fein: any) {
    return this.http.get(this.baseCMUrl + '/dba/' + fein).pipe(catchError(this.sharedService.handleError));


  }
  getCMProviderNameAndIds(cmNotificationId: any) {
    return this.http.get(this.baseCMUrl + '/cmprovidernameandids/' + cmNotificationId).pipe(catchError(this.sharedService.handleError));


  }
  getinsurerClaimList(insurerClaimId: any) {
    return this.http.get(this.baseCMUrl + '/insurerCarrierDetails/' + insurerClaimId).pipe(catchError(this.sharedService.handleError));


  }
  getclaimHandlerList(insurerClaimId: any) {
    return this.http.get(this.baseCMUrl + '/claimHandlerDetails/' + insurerClaimId).pipe(catchError(this.sharedService.handleError));


  }
  getCMInstitutedReasonsList() {
    return this.http.get(this.baseCMUrl + '/cmInstitutedReasonsDropdown').pipe(catchError(this.sharedService.handleError));
  }

  getCMInstitutedReasons(cmNotificationId: any) {
    return this.http.get(this.baseCMUrl + '/cmInstitutedReasonsId/' + cmNotificationId).pipe(catchError(this.sharedService.handleError));
  }

  getCarrierNameDropDown(param: any) {
    return this.http.get(this.baseCMUrl + '/carrier/' + param).pipe(catchError(this.sharedService.handleError));
  }
  getCaseManagerNameDropDown(param: any) {
    return this.http.get(this.baseCMUrl + '/cmName/' + param).pipe(catchError(this.sharedService.handleError));
  }
  getCMNotificationSearchResults(cmNotiForm: any) {
    return this.http.post(this.baseCMUrl + '/CMNotificationWorkList', cmNotiForm).pipe(catchError(this.sharedService.handleError));
  }
  getMtc() {
    return this.http.get(this.baseCMUrl + '/getMtc').pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateClaimantInformation(param: any) {
    return this.http.post(this.baseCMUrl + '/saveOrUpdateCMNotification', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateCMProviderInformation(param: any) {
    return this.http.post(this.baseCMUrl + '/saveOrUpdateCMProviderInformation', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateCMInstituedReasons(param: any) {
    return this.http.post(this.baseCMUrl + '/saveOrUpdateCMInstituedReasonsn', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateURNotification(param: any) {
    return this.http.post(this.baseURUrl + '/saveOrUpdateURNotification', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateCMClousureMain(param: any) {
    return this.http.post(this.baseCMClosureUrl + '/saveOrUpdateCMClosureMain', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateURClosureMain(param: any) {
    return this.http.post(this.baseURClosureUrl + '/saveOrUpdateURClosureMain', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateCMClosureDetails(param: any) {
    return this.http.post(this.baseCMClosureUrl + '/saveOrUpdateCMClosureDetails', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateCMPhysician(param: any) {
    return this.http.post(this.baseCMClosureUrl + '/saveOrUpdateCMPhysician', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateCMDiagnosis(param: any) {
    return this.http.post(this.baseCMClosureUrl + '/saveOrUpdateCMDiagnosis', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateCaseManagement(param: any) {
    return this.http.post(this.baseCMClosureUrl + '/saveOrUpdateCaseManagement', param).pipe(catchError(this.sharedService.handleError));
  }
  saveOrUpdateCMClousureSaving(param: any) {
    return this.http.post(this.baseCMClosureUrl + '/saveOrUpdateCMClousureSaving', param).pipe(catchError(this.sharedService.handleError));
  }
  getNotificationsEntity(param: any) {
    return this.http.post(this.baseCMUrl + '/getNotificationsEntity', param).pipe(catchError(this.sharedService.handleError));
  }

  parseMapAsIs(statusList: any) {
    return Object.keys(statusList).map(key => ({ id: key, name: statusList[key] }));
  }

  getCMRegistrationSearchEntity(param: any) {
    return this.http.post(this.baseCMUrl + '/getCMRegistrationSearchEntity', param).pipe(catchError(this.sharedService.handleError));
  }
  getCMURSearchForm(param: any) {
    return this.http.post(this.baseURUrl + '/search', param).pipe(catchError(this.sharedService.handleError));
  }

  getURClosureSearchForm(param: any) {
    return this.http.post(this.baseURClosureUrl + '/search', param).pipe(catchError(this.sharedService.handleError));
  }

  getCMRegistrationDetails(param: any) {
    return this.http.get(this.baseCMUrl + '/getCMRegistrationDetails/' + param).pipe(catchError(this.sharedService.handleError));
  }

  getCMRegStatus() {
    var cmRegSts: any = {};
    cmRegSts.rgstId = null;
    cmRegSts.rgstSta = null;
    cmRegSts.rgstNbr = null;
    cmRegSts.comments = null;
    return cmRegSts;
  }
  getCMURNotificationSearch() {
    var CMURNotificationSearch: any = {};
    CMURNotificationSearch.claimantSsn = null;
    CMURNotificationSearch.dateOfInjury = null;
    CMURNotificationSearch.dba = null;
    CMURNotificationSearch.stateFileNumber = null;
    CMURNotificationSearch.stateFileYear = null;
    CMURNotificationSearch.claimantLastName = null;
    CMURNotificationSearch.claimTrnNumber = null;
    CMURNotificationSearch.fein = null;
    CMURNotificationSearch.carrierName = null;
    CMURNotificationSearch.recievedDate = null;
    CMURNotificationSearch.providerName = null;
    return CMURNotificationSearch;
  }
  getURClosureSearch() {
    var URClosureSearch: any = {};
    URClosureSearch.claimantSsn = null;
    URClosureSearch.dateOfInjury = null;
    URClosureSearch.dba = null;
    URClosureSearch.stateFileNumber = null;
    URClosureSearch.stateFileYear = null;
    URClosureSearch.claimantLastName = null;
    URClosureSearch.claimTrnNumber = null;
    URClosureSearch.fein = null;
    URClosureSearch.carrierName = null;
    URClosureSearch.providerName = null;
    return URClosureSearch;
  }

  copyCMRegStatus(sourceRegSts: any) {
    var cmRegSts: any = {};
    cmRegSts.rgstId = sourceRegSts.rgstId;
    cmRegSts.rgstSta = sourceRegSts.rgstSta;
    cmRegSts.rgstNbr = sourceRegSts.rgstNbr;
    cmRegSts.comments = sourceRegSts.comments;
    return cmRegSts;
  }
  getNewCMNotificationForm() {
    let cmNotificatoinForm: any = {};
    cmNotificatoinForm.injuryEntity = this.newInjuryEntity();
    cmNotificatoinForm.claimantMasterEntity = this.newClaimantMasterEntity();
    cmNotificatoinForm.employerAddressEntity = this.newEmployerAddressEntity();
    cmNotificatoinForm.employerMasterEntity = this.newEmployerMasterEntity();
    cmNotificatoinForm.stateMasterEntity = this.newStateMasterEntity();
    cmNotificatoinForm.carrierAddressEntity = this.newCarrierAddressEntity();
    cmNotificatoinForm.tpaMasterAddressEntity = this.newTpaMasterAddressEntity();
    cmNotificatoinForm.cmNotificationEntity = this.newCmNotificationEntity();
    cmNotificatoinForm.cmIndividualRegisterEntity = this.newCmIndividualRegisterEntity();
    cmNotificatoinForm.cmProviderRegisterEntity = this.newCmProviderRegisterEntity();
    cmNotificatoinForm.cmAdditionalDetailsEntity = this.newCmAdditionalDetailsEntity();
    cmNotificatoinForm.carrierMasterEntity = this.newCarrierMasterEntity();
    cmNotificatoinForm.employerLocationEntity = this.newEmployerLocationEntity();
    cmNotificatoinForm.cmThresholdEntity = this.newCMThresholdEntity();
    cmNotificatoinForm.error = null;
    cmNotificatoinForm.success = null;
    cmNotificatoinForm.action = "NEW";
    return cmNotificatoinForm;
  }
  getNewCMURNotificationForm() {
    let cmURNotificatoinForm: any = {};
    cmURNotificatoinForm.injuryEntity = this.newInjuryEntity();
    cmURNotificatoinForm.claimantMasterEntity = this.newClaimantMasterEntity();
    cmURNotificatoinForm.employerAddressEntity = this.newEmployerAddressEntity();
    cmURNotificatoinForm.employerMasterEntity = this.newEmployerMasterEntity();
    cmURNotificatoinForm.stateMasterEntity = this.newStateMasterEntity();
    cmURNotificatoinForm.carrierAddressEntity = this.newCarrierAddressEntity();
    cmURNotificatoinForm.tpaMasterAddressEntity = this.newTpaMasterAddressEntity();
    cmURNotificatoinForm.urNotificationEntity = this.newUrNotificationEntity();
    cmURNotificatoinForm.urProviderRegisterEntity = this.newUrProviderRegisterEntity();
    cmURNotificatoinForm.urPortalFormLogEntity = this.newUrPortalFormLogEntity();
    cmURNotificatoinForm.urNotificationDetailsEntity = this.newUrNotificationDetailsEntity();
    cmURNotificatoinForm.error = null;
    cmURNotificatoinForm.success = null;
    cmURNotificatoinForm.action = "NEW";
    return cmURNotificatoinForm;
  }
  getNewCMClosureMainForm(){
    let cmClosureForm: any = {};
    cmClosureForm.injuryEntity = this.newInjuryEntity();
    cmClosureForm.claimantMasterEntity = this.newClaimantMasterEntity();
    cmClosureForm.employerAddressEntity = this.newEmployerAddressEntity();
    cmClosureForm.employerMasterEntity = this.newEmployerMasterEntity();
    cmClosureForm.stateMasterEntity = this.newStateMasterEntity();
    cmClosureForm.carrierAddressEntity = this.newCarrierAddressEntity();
    cmClosureForm.tpaMasterAddressEntity = this.newTpaMasterAddressEntity();
    cmClosureForm.error = null;
    cmClosureForm.success = null;
    cmClosureForm.action = "NEW";
    return cmClosureForm;
  }

  getNewCMClosureDetailsForm(){
    let cmClosureDetailsForm: any = {};
    cmClosureDetailsForm.cmCloseHeaderEntity=this.newCMCloseHeaderEntity();
    cmClosureDetailsForm.cmProviderRegisterEntity=this.newCmProviderRegisterEntity();
    cmClosureDetailsForm.error = null;
    cmClosureDetailsForm.success = null;
    cmClosureDetailsForm.action = "NEW";
    return cmClosureDetailsForm;
  }
  getNewCMInformationForm() {
    let cmClosureForm: any = {};
    cmClosureForm.cmIndividualRegisterEntity = this.newCmIndividualRegisterEntity();
    cmClosureForm.cmProviderRegisterEntity=this.newCmProviderRegisterEntity();
    cmClosureForm.cmCloseHeaderEntity = this.newCMCloseHeaderEntity();
    cmClosureForm.cmClosureD6Entity = this.newCMClosureD6Entity();
    cmClosureForm.cmCaseManagers=this.newcmCaseManagers();
    cmClosureForm.error = null;
    cmClosureForm.success = null;
    cmClosureForm.action = "NEW";
    return cmClosureForm;
  }
  newcmCaseManagers() {
    let cmCaseManagers: any = {};
		cmCaseManagers.individualSecFisrtName=null;
		cmCaseManagers.individualSecMidIntial=null;
		cmCaseManagers.individualSecLastName=null;
		cmCaseManagers.individualSecRegisterID=null;
		cmCaseManagers.individualTerFisrtName=null;
		cmCaseManagers.individualTerMidIntial=null;
		cmCaseManagers.individualTerLastName=null;
    cmCaseManagers.individualTerRegisterID=null;
    return cmCaseManagers;
  }
  getNewCMClosureForm() {
    let cmClosureForm: any = {};
    cmClosureForm.injuryEntity = this.newInjuryEntity();
    cmClosureForm.claimantMasterEntity = this.newClaimantMasterEntity();
    cmClosureForm.employerAddressEntity = this.newEmployerAddressEntity();
    cmClosureForm.employerMasterEntity = this.newEmployerMasterEntity();
    cmClosureForm.stateMasterEntity = this.newStateMasterEntity();
    cmClosureForm.carrierAddressEntity = this.newCarrierAddressEntity();
    cmClosureForm.tpaMasterAddressEntity = this.newTpaMasterAddressEntity();
    cmClosureForm.cmNotificationEntity = this.newCmNotificationEntity();
    cmClosureForm.cmIndividualRegisterEntity = this.newCmIndividualRegisterEntity();
    cmClosureForm.cmProviderRegisterEntity=this.newCmProviderRegisterEntity();
    cmClosureForm.cmCloseHeaderEntity = this.newCMCloseHeaderEntity();
    cmClosureForm.cmClosureD1Entity = this.newCMClosureD1Entity()
    cmClosureForm.cmClosureD2Entity = this.newCMClosureD2Entity();
    cmClosureForm.cmClosureD3Entity = this.newCMClosureD3Entity();
    cmClosureForm.cmClosureD4Entity = this.newCMClosureD4Entity();
    cmClosureForm.cmClosureD6Entity = this.newCMClosureD6Entity();
    cmClosureForm.error = null;
    cmClosureForm.success = null;
    cmClosureForm.action = "NEW";
    return cmClosureForm;
  }
  newCMCloseHeaderEntity() {
    let cmCloseHeaderEntity: any = {};
    cmCloseHeaderEntity.cmClosureId = null;
    cmCloseHeaderEntity.claimTranNumber = null;
    cmCloseHeaderEntity.cmNoteId = null;
    cmCloseHeaderEntity.closureId = null;
    cmCloseHeaderEntity.cmPrvrRgstId = null;
    cmCloseHeaderEntity.nbrOfWksOpn = null;
    cmCloseHeaderEntity.dateCseClosure = null;
    cmCloseHeaderEntity.medSvgsAmount = null;
    cmCloseHeaderEntity.idmtySvgsAmount = null;
    cmCloseHeaderEntity.assnCost = null;
    cmCloseHeaderEntity.rtwDate = null;
    cmCloseHeaderEntity.comment = null;
    cmCloseHeaderEntity.dateStReceived = null;
    cmCloseHeaderEntity.medSvgsComment = null;
    cmCloseHeaderEntity.idmtySvgsComment = null;
    cmCloseHeaderEntity.userId = null;
    cmCloseHeaderEntity.createdDate = null;
    cmCloseHeaderEntity.lastUpdatedBy = null;
    cmCloseHeaderEntity.lastUpdatedDate = null;
    cmCloseHeaderEntity.closureCode = null;
    cmCloseHeaderEntity.physicalTherpInd = null;
    cmCloseHeaderEntity.conformationNbr = null;
    cmCloseHeaderEntity.action = null;
    cmCloseHeaderEntity.success = null;
    return cmCloseHeaderEntity;
  }

  newCMClosureD2Entity() {
    let cmClosureD2Entity: any = {};
    cmClosureD2Entity.cmClosureId = null;
    cmClosureD2Entity.cmAssgtId = null;
    cmClosureD2Entity.procedureCode = null;
    cmClosureD2Entity.cmUserId = null;
    cmClosureD2Entity.dateCreated = null;
    cmClosureD2Entity.lastUpdatedBy = null;
    cmClosureD2Entity.lastUpdatedDate = null;
    return cmClosureD2Entity;
  }

  newCMClosureD3Entity() {
    let cmClosureD3Entity: any = {};
    cmClosureD3Entity.cmClosureId = null;
    cmClosureD3Entity.cmRsnId = null;
    cmClosureD3Entity.cmUserId = null;
    cmClosureD3Entity.dateCreated = null;
    cmClosureD3Entity.lastUpdatedBy = null;
    cmClosureD3Entity.lastUpdatedDate = null;
    cmClosureD3Entity.saveAcpl = null;
    return cmClosureD3Entity;

  }
  newCMClosureD1Entity() {
    let cmClosureD1Entity: any = {};
    cmClosureD1Entity.cmClosureId = null;
    cmClosureD1Entity.cmAssgtId = null;
    cmClosureD1Entity.cmDiagnosisCode = null;
    cmClosureD1Entity.cmSecRegId = null;
    cmClosureD1Entity.cmUserId = null;
    cmClosureD1Entity.dateCreated = null;
    cmClosureD1Entity.lastUpdatedBy = null;
    cmClosureD1Entity.lastUpdatedDate = null;
    cmClosureD1Entity.cmDiagnosisCodeCh = null;
    cmClosureD1Entity.cmDiagnosisCodeCh10 = null;
    cmClosureD1Entity.description = null;
    cmClosureD1Entity.action = null;
    cmClosureD1Entity.success = null;
    return cmClosureD1Entity;
  }
  newCMClosureD4Entity() {
    let cmClosureD4Entity: any = {};
    cmClosureD4Entity.cmClosureId = null;
    cmClosureD4Entity.cmMedCareId = null;
    cmClosureD4Entity.cmSpecialCode = null;
    cmClosureD4Entity.cmSecRegId = null;
    cmClosureD4Entity.cmUserId = null;
    cmClosureD4Entity.dateCreated = null;
    cmClosureD4Entity.lastUpdatedBy = null;
    cmClosureD4Entity.lastUpdatedDate = null;
    cmClosureD4Entity.cmMedCarweFirstName = null;
    cmClosureD4Entity.cmMedCarweMidInit = null;
    cmClosureD4Entity.cmMedCarweLastName = null;
    cmClosureD4Entity.cmLicNumber = null;
    cmClosureD4Entity.action = null;
    cmClosureD4Entity.success = null;
    return cmClosureD4Entity;
  }
  newCMClosureD6Entity() {
    let ClosureD6Entity: any = {};
    ClosureD6Entity.cmClosureId = null;
    ClosureD6Entity.cmPriRegId = null;
    ClosureD6Entity.cmPriRegNum = null;
    ClosureD6Entity.cmSecRegId = null;
    ClosureD6Entity.cmSecRegNbr = null;
    ClosureD6Entity.cmTerRegId = null;
    ClosureD6Entity.cmTerRegNbr = null;
    ClosureD6Entity.eeNoteClmClosureInd = null;
    ClosureD6Entity.eeNoteClaimClosure = null;
    ClosureD6Entity.empAbleReturnInd = null;
    ClosureD6Entity.empAbleRtw = null;
    ClosureD6Entity.empPrscrOpiodsInd = null;
    ClosureD6Entity.action = null;
    ClosureD6Entity.success = null;
    ClosureD6Entity.accessToCareInd = null;
    ClosureD6Entity.accessToCare = null;
    ClosureD6Entity.userId = null;
    ClosureD6Entity.dateCreated = null;
    ClosureD6Entity.lastUpdatedBy = null;
    ClosureD6Entity.lastUpdatedDate = null;
    ClosureD6Entity.emprPrscrOpiods = null;
    return ClosureD6Entity;
  }

  newUrNotificationEntity() {
    let urNotificationEntity: any = {};
    urNotificationEntity.urNotificationId = null;
    urNotificationEntity.claimTranNumber = null;
    urNotificationEntity.urPrvrRgstId = null;
    urNotificationEntity.prvrCntctPerson = null;
    urNotificationEntity.initDate = null;
    urNotificationEntity.comment = null;
    urNotificationEntity.dateStReceived = null;
    urNotificationEntity.thresholdComments = null;
    urNotificationEntity.userId = null;
    urNotificationEntity.createdDate = null;
    urNotificationEntity.lastUpdatedBy = null;
    urNotificationEntity.lastUpdatedDate = null;
    urNotificationEntity.action = null;
    return urNotificationEntity;
  }

  newUrNotificationDetailsEntity() {
    let urNotificationDetailsEntity: any = {};
    urNotificationDetailsEntity.urNotificationId = null;
    urNotificationDetailsEntity.thresholdId = null;
    return urNotificationDetailsEntity;
  }

  newUrProviderRegisterEntity() {
    let urProviderRegisterEntity: any = {};
    urProviderRegisterEntity.urRegistrationID = null;
    urProviderRegisterEntity.registerSTA = 0;
    urProviderRegisterEntity.dateFormRecieved = null;
    urProviderRegisterEntity.urProviderCompanyName = null;
    urProviderRegisterEntity.urStreet1 = null;
    urProviderRegisterEntity.urStreet2 = null;
    urProviderRegisterEntity.urCity = null;
    urProviderRegisterEntity.urState = null;
    urProviderRegisterEntity.urZip1 = null;
    urProviderRegisterEntity.urZip2 = null;
    urProviderRegisterEntity.urOfficePhoneNbr = null;
    urProviderRegisterEntity.urFaxNbr = null;
    urProviderRegisterEntity.urEmail = null;
    urProviderRegisterEntity.urRegistrationNbr = null;
    urProviderRegisterEntity.urRgstStaCmnt = null;
    urProviderRegisterEntity.urCmnt = null;
    urProviderRegisterEntity.urDateRgstLetterSent = null;
    urProviderRegisterEntity.urCmrceInsLicNbr = null;
    urProviderRegisterEntity.urPrvrSubContract = null;
    urProviderRegisterEntity.urSubmitBy = null;
    urProviderRegisterEntity.urTitle = null;
    urProviderRegisterEntity.closeDate = null;
    urProviderRegisterEntity.userId = null;
    urProviderRegisterEntity.dateCreated = null;
    urProviderRegisterEntity.lastUpdatedBy = null;
    urProviderRegisterEntity.lastUpdatedDate = null;
    urProviderRegisterEntity.password = null;
    urProviderRegisterEntity.action = null;
    return urProviderRegisterEntity;
  }

  newUrPortalFormLogEntity() {
    let urPortalFormLogEntity: any = {};
    urPortalFormLogEntity.formLogId = null;
    urPortalFormLogEntity.claimTranNumber = null;
    urPortalFormLogEntity.formType = null;
    urPortalFormLogEntity.formTranNum = null;
    urPortalFormLogEntity.conformNum = null;
    urPortalFormLogEntity.conformationDate = null;
    urPortalFormLogEntity.conformationTime = null;
    urPortalFormLogEntity.invConformNum = null;
    return urPortalFormLogEntity;
  }
  newCMThresholdEntity() {
    let cmThresholdEntity: any = {};
    cmThresholdEntity.thresholdId = null;
    cmThresholdEntity.thresholdType = null;
    cmThresholdEntity.thresholdDescription = null;
    return cmThresholdEntity;
  }
  newEmployerLocationEntity() {
    let employerLocationEntity: any = {};
    employerLocationEntity.locationId = null;
    return employerLocationEntity;
  }
  newInjuryEntity() {
    let injuryEntity: any = {};
    injuryEntity.claimTranNumber = null;
    injuryEntity.claimSource = null;
    injuryEntity.moduleId = null;
    injuryEntity.stateFileNumber = null;
    injuryEntity.stateFileYear = null;
    injuryEntity.stateFileSource = null;
    injuryEntity.c20FormStatus = null;
    injuryEntity.employerId = null;
    injuryEntity.employerAddressId = null;
    injuryEntity.carrierId = null;
    injuryEntity.carrierAddressId = null;
    injuryEntity.tpaId = null;
    injuryEntity.tpaAddressId = null;
    injuryEntity.claimantId = null;
    injuryEntity.claimEmployerName = null;
    injuryEntity.employeeFirstName = null;
    injuryEntity.employeeMiddleInit = null;
    injuryEntity.employeeLastName = null;
    injuryEntity.employeeSSN = null;
    injuryEntity.employeemaritalStatus = null;
    injuryEntity.employeeAge = null;
    injuryEntity.employeeJobTitle = null;
    injuryEntity.employeeDepartment = null;
    injuryEntity.hourWorkPerDay = null;
    injuryEntity.hourWorkPerWeek = null;
    injuryEntity.daysPerWeek = null;
    injuryEntity.wagePerHour = null;
    injuryEntity.wagePerWeek = null;
    injuryEntity.wagePerDay = null;
    injuryEntity.extraWage = null;
    injuryEntity.dateofInjury = null;
    injuryEntity.timeofInjury = null;
    injuryEntity.dateEmployerInfo = null;
    injuryEntity.injuryEmployerPromise = null;
    injuryEntity.tnCountyOfInjury = null;
    injuryEntity.claimantActiveInjury = null;
    injuryEntity.injuryOccurRSN = null;
    injuryEntity.injuryExpsrDescription = null;
    injuryEntity.employeePDNoActive = null;
    injuryEntity.employeePDDateInjury = null;
    injuryEntity.lostMore7Day = null;
    injuryEntity.firstDateOutWork = null;
    injuryEntity.returnWorkInd = null;
    injuryEntity.returnWorkDate = null;
    injuryEntity.returnWagePerHr = null;
    injuryEntity.returnWagePerDay = null;
    injuryEntity.returnWagePerWeek = null;
    injuryEntity.fatalInd = null;
    injuryEntity.dateofDeath = null;
    injuryEntity.totalMedicalExpensePD = null;
    injuryEntity.numberOfDayLost = null;
    injuryEntity.dateC20Prep = null;
    injuryEntity.prepareByName = null;
    injuryEntity.titlePSTN = null;
    injuryEntity.employeeSignInd = null;
    injuryEntity.refuseToSignRSN = null;
    injuryEntity.cottonGinnerInd = null;
    injuryEntity.coalMineInd = null;
    injuryEntity.occpDsesInd = null;
    injuryEntity.deathWorkRelativeInd = null;
    injuryEntity.secInjuryInd = null;
    injuryEntity.claimCloseRsnCode = null;
    injuryEntity.insurerClaimNumber = null;
    injuryEntity.userId = null;
    injuryEntity.createdDate = null;
    injuryEntity.lastUpdatedBy = null;
    injuryEntity.lastUpdatedDate = null;
    injuryEntity.comment = null;
    injuryEntity.selfInsuredInd = null;
    injuryEntity.selfInsuredEmployerId = null;
    injuryEntity.selfInsuredEmployerAddressId = null;
    injuryEntity.insuredName = null;
    injuryEntity.wageBiWeekly = null;
    injuryEntity.wageMonthly = null;
    injuryEntity.ediFlag = null;
    injuryEntity.lastDateWorked = null;
    injuryEntity.dateDsblBegin = null;
    injuryEntity.action = null;
    injuryEntity.success = null;
    injuryEntity.injuryOccursTN = null;
    injuryEntity.claimStatus = null;
    return injuryEntity;
  }
  newClaimantMasterEntity() {
    let claimantMasterEntity: any = {};
    claimantMasterEntity.claimantId = null;
    claimantMasterEntity.claimantFirstName = null;
    claimantMasterEntity.claimantMiddleInitial = null;
    claimantMasterEntity.claimantLastName = null;
    claimantMasterEntity.claimantSsn = null;
    claimantMasterEntity.claimantDob = null;
    claimantMasterEntity.claimantPhone = null;
    claimantMasterEntity.claimantGender = null;
    claimantMasterEntity.claimantAddress1 = null;
    claimantMasterEntity.claimantAddress2 = null;
    claimantMasterEntity.claimantCity = null;
    claimantMasterEntity.claimantStateCode = null;
    claimantMasterEntity.claimantZip1 = null;
    claimantMasterEntity.claimantZip2 = null;
    claimantMasterEntity.claimantOutOfCountry = null;
    claimantMasterEntity.claimantCounty = null;
    claimantMasterEntity.closeDate = null;
    claimantMasterEntity.userId = null;
    claimantMasterEntity.createdDate = null;
    claimantMasterEntity.lastUpdatedBy = null;
    claimantMasterEntity.lastUpdatedDate = null;
    claimantMasterEntity.validated = null;
    claimantMasterEntity.action = null;
    return claimantMasterEntity;
  }
  newEmployerAddressEntity() {
    let employerAddressEntity: any = {};
    employerAddressEntity.addressId = null;
    employerAddressEntity.employerId = null;
    employerAddressEntity.relatedEmployerId = null;
    employerAddressEntity.address1 = null;
    employerAddressEntity.address2 = null;
    employerAddressEntity.stateCode = null;
    employerAddressEntity.countyCode = null;
    employerAddressEntity.city = null;
    employerAddressEntity.zip1 = null;
    employerAddressEntity.zip2 = null;
    employerAddressEntity.telephone = null;
    employerAddressEntity.fax = null;
    employerAddressEntity.email = null;
    employerAddressEntity.outOfCountryAddress = null;
    employerAddressEntity.closeDate = null;
    employerAddressEntity.userId = null;
    employerAddressEntity.createdDate = null;
    employerAddressEntity.lastUpdatedBy = null;
    employerAddressEntity.lastUpdatedDate = null;
    employerAddressEntity.historyFlag = null;
    employerAddressEntity.validated = null;
    employerAddressEntity.ediFlag = null;
    employerAddressEntity.action = null;
    return employerAddressEntity;
  }
  newEmployerMasterEntity() {
    let employerMasterEntity: any = {};
    employerMasterEntity.employerId = null;
    employerMasterEntity.employerName = null;
    employerMasterEntity.relatedEmployerId = null;
    employerMasterEntity.ssnFlag = null;
    employerMasterEntity.businessType = null;
    employerMasterEntity.businessDescription = null;
    employerMasterEntity.ownershipType = null;
    employerMasterEntity.fein = null;
    employerMasterEntity.relatedFein = null;
    employerMasterEntity.moduleId = null;
    employerMasterEntity.formId = null;
    employerMasterEntity.remarks = null;
    employerMasterEntity.userId = null;
    employerMasterEntity.createdDate = null;
    employerMasterEntity.lastUpdatedBy = null;
    employerMasterEntity.lastUpdatedDate = null;
    employerMasterEntity.closeDate = null;
    employerMasterEntity.ediFlag = null;
    employerMasterEntity.ciIndicator = null;
    employerMasterEntity.action = null;
    return employerMasterEntity;
  }
  newStateMasterEntity() {
    let stateMasterEntity: any = {};
    stateMasterEntity.stateCode = null;
    stateMasterEntity.stateName = null;
    stateMasterEntity.userId = null;
    stateMasterEntity.createdDate = null;
    stateMasterEntity.lastUpdatedBy = null;
    stateMasterEntity.lastUpdatedDate = null;
    stateMasterEntity.closeDate = null;
    stateMasterEntity.action = null;
    return stateMasterEntity;
  }
  newCarrierAddressEntity() {
    let carrierAddressEntity: any = {}
    carrierAddressEntity.carrierAddrId = null;
    carrierAddressEntity.addrType = 1;
    carrierAddressEntity.stateCode = null;
    carrierAddressEntity.cityName = null;
    carrierAddressEntity.carrierId = null;
    carrierAddressEntity.relatedCarrierId = null;
    carrierAddressEntity.street1 = null;
    carrierAddressEntity.street2 = null;
    carrierAddressEntity.countyCode = null;
    carrierAddressEntity.zip1 = null;
    carrierAddressEntity.zip2 = null;
    carrierAddressEntity.telephone = null;
    carrierAddressEntity.fax = null;
    carrierAddressEntity.email = null;
    carrierAddressEntity.outOfCountryAddress = null;
    carrierAddressEntity.closeDate = null;
    carrierAddressEntity.userId = null;
    carrierAddressEntity.createdDate = null;
    carrierAddressEntity.lastUpdatedBy = null;
    carrierAddressEntity.lastUpdatedDate = null;
    carrierAddressEntity.historyFlag = null;
    carrierAddressEntity.validated = null;
    carrierAddressEntity.ediFlag = null;
    carrierAddressEntity.action = null;
    return carrierAddressEntity;
  }
  newTpaMasterAddressEntity() {
    let tpaMasterAddressEntity: any = {};
    tpaMasterAddressEntity.addressId = null;
    tpaMasterAddressEntity.addrType = 1;
    tpaMasterAddressEntity.tpaId = null;
    tpaMasterAddressEntity.relatedTPAId = null;
    tpaMasterAddressEntity.street1 = null;
    tpaMasterAddressEntity.street2 = null;
    tpaMasterAddressEntity.stateCode = null;
    tpaMasterAddressEntity.countyCode = null;
    tpaMasterAddressEntity.cityName = null;
    tpaMasterAddressEntity.zip1 = null;
    tpaMasterAddressEntity.zip2 = null;
    tpaMasterAddressEntity.telephone = null;
    tpaMasterAddressEntity.fax = null;
    tpaMasterAddressEntity.email = null;
    tpaMasterAddressEntity.outOfCountryAddress = null;
    tpaMasterAddressEntity.closeDate = null;
    tpaMasterAddressEntity.userId = null;
    tpaMasterAddressEntity.createdDate = null;
    tpaMasterAddressEntity.lastUpdatedBy = null;
    tpaMasterAddressEntity.lastUpdatedDate = null;
    tpaMasterAddressEntity.historyFlag = null;
    tpaMasterAddressEntity.validated = null;
    tpaMasterAddressEntity.ediFlag = null;
    tpaMasterAddressEntity.action = null;
    return tpaMasterAddressEntity;
  }
  newCmNotificationEntity() {
    let cmNotificationEntity: any = {};
    cmNotificationEntity.cmNotificationId = null;
    cmNotificationEntity.claimTranNumber = null;
    cmNotificationEntity.cmPrvrRgstId = null;
    cmNotificationEntity.cmIndvRgstId = null;
    cmNotificationEntity.refDate = null;
    cmNotificationEntity.dateFceMtg = null;
    cmNotificationEntity.comment = null;
    cmNotificationEntity.dateStReceived = null;
    cmNotificationEntity.userId = null;
    cmNotificationEntity.createdDate = null;
    cmNotificationEntity.lastUpdatedBy = null;
    cmNotificationEntity.lastUpdatedDate = null;
    cmNotificationEntity.action = null;
    cmNotificationEntity.success = null;
    return cmNotificationEntity;
  }
  newCmIndividualRegisterEntity() {
    let cmIndividualRegisterEntity: any = {};
    cmIndividualRegisterEntity.individualRegisterID = null;
    cmIndividualRegisterEntity.registerSTA = 0;
    cmIndividualRegisterEntity.dateFormRecieved = null;
    cmIndividualRegisterEntity.previousRegisteredID = null;
    cmIndividualRegisterEntity.individualFisrtName = null;
    cmIndividualRegisterEntity.individualMidIntial = null;
    cmIndividualRegisterEntity.individualLastName = null;
    cmIndividualRegisterEntity.ssn = null;
    cmIndividualRegisterEntity.phoneNumber = null;
    cmIndividualRegisterEntity.title = null;
    cmIndividualRegisterEntity.jobTitle = null;
    cmIndividualRegisterEntity.pro = null;
    cmIndividualRegisterEntity.licNumber = null;
    cmIndividualRegisterEntity.licType = null;
    cmIndividualRegisterEntity.expiryDate = null;
    cmIndividualRegisterEntity.prvrSelfCotrtr = null;
    cmIndividualRegisterEntity.signatureInd = null;
    cmIndividualRegisterEntity.registeredNumber = null;
    cmIndividualRegisterEntity.registeredStaCmnt = null;
    cmIndividualRegisterEntity.cmnt = null;
    cmIndividualRegisterEntity.dateRegisteredLtrSend = null;
    cmIndividualRegisterEntity.closingDate = null;
    cmIndividualRegisterEntity.userId = null;
    cmIndividualRegisterEntity.dateCreated = null;
    cmIndividualRegisterEntity.lastUpdatedBy = null;
    cmIndividualRegisterEntity.lastUpdatedDate = null;
    cmIndividualRegisterEntity.reins = null;
    cmIndividualRegisterEntity.prnUpd = null;
    cmIndividualRegisterEntity.reinsPrnUpd = null;
    cmIndividualRegisterEntity.password = null;
    cmIndividualRegisterEntity.cmptSt = null;
    cmIndividualRegisterEntity.action = null;
    cmIndividualRegisterEntity.ndividualMidIntial = null;
    return cmIndividualRegisterEntity;
  }
  newCmProviderRegisterEntity() {
    let cmProviderRegisterEntity: any = {};
    cmProviderRegisterEntity.registrationID = null;
    cmProviderRegisterEntity.registerSTA = 0;
    cmProviderRegisterEntity.dateFormRecieved = null;
    cmProviderRegisterEntity.providerCompanyName = null;
    cmProviderRegisterEntity.street1 = null;
    cmProviderRegisterEntity.street2 = null;
    cmProviderRegisterEntity.city = null;
    cmProviderRegisterEntity.state = null;
    cmProviderRegisterEntity.zip1 = null;
    cmProviderRegisterEntity.zip2 = null;
    cmProviderRegisterEntity.officePhoneNbr = null;
    cmProviderRegisterEntity.faxNbr = null;
    cmProviderRegisterEntity.email = null;
    cmProviderRegisterEntity.registrationNbr = null;
    cmProviderRegisterEntity.cmnt = null;
    cmProviderRegisterEntity.sigInd = null;
    cmProviderRegisterEntity.dateRgstLetterSend = null;
    cmProviderRegisterEntity.vldt = null;
    cmProviderRegisterEntity.cmptSt = null;
    cmProviderRegisterEntity.closeDate = null;
    cmProviderRegisterEntity.userId = null;
    cmProviderRegisterEntity.dateCreated = null;
    cmProviderRegisterEntity.lastUpdatedBy = null;
    cmProviderRegisterEntity.lastUpdatedDate = null;
    cmProviderRegisterEntity.action = null;
    return cmProviderRegisterEntity;
  }
  newCmAdditionalDetailsEntity() {
    let cmAdditionalDetailsEntity: any = {};
    cmAdditionalDetailsEntity.cmNoteID = null;
    cmAdditionalDetailsEntity.whereMeetingHeld = null;
    cmAdditionalDetailsEntity.eeNotifiedErCm = null;
    cmAdditionalDetailsEntity.whyClaimReferredToCaseManager = null;
    cmAdditionalDetailsEntity.eeNoteErCmInd = null;
    cmAdditionalDetailsEntity.whyClainReftoCmInd = null;
    cmAdditionalDetailsEntity.occupationDemands = null;
    cmAdditionalDetailsEntity.dateOfInjuryJob = null;
    cmAdditionalDetailsEntity.currentWorkStatus = null;
    cmAdditionalDetailsEntity.highGradeComp = null;
    cmAdditionalDetailsEntity.vocationalGoal = null;
    cmAdditionalDetailsEntity.interpreter = null;
    cmAdditionalDetailsEntity.userId = null;
    cmAdditionalDetailsEntity.dateCreated = null;
    cmAdditionalDetailsEntity.lastUpdatedBy = null;
    cmAdditionalDetailsEntity.lastUpdatedDate = null;
    cmAdditionalDetailsEntity.action = null;
    return cmAdditionalDetailsEntity;
  }
  newCarrierMasterEntity() {
    let carrierMasterEntity: any = {};
    carrierMasterEntity.carrierId = null;
    carrierMasterEntity.carrierType = null;
    carrierMasterEntity.carrierName = null;
    carrierMasterEntity.relatedCarrierId = null;
    carrierMasterEntity.commerceInsId = null;
    carrierMasterEntity.status = null;
    carrierMasterEntity.originalDate = null;
    carrierMasterEntity.carrierFein = null;
    carrierMasterEntity.carrierSfx = null;
    carrierMasterEntity.ediFlag = null;
    carrierMasterEntity.carrierItem = null;
    carrierMasterEntity.pocVendorId = null;
    carrierMasterEntity.userId = null;
    carrierMasterEntity.createdDate = null;
    carrierMasterEntity.lastUpdatedBy = null;
    carrierMasterEntity.lastUpdatedDate = null;
    carrierMasterEntity.action = null;
    return carrierMasterEntity;
  }

  getCMCloseHeaderId() {
    return this.http.get(this.baseCMClosureUrl + '/getCMCloseHeaderId').pipe(catchError(this.sharedService.handleError));
  }

  fetchCMPRegDetails() {
    return this.http.get(this.baseCMUrl + '/fetchCMPRegDetails').pipe(catchError(this.sharedService.handleError));
  }

  updCMPRegStatus(param: any) {
    return this.http.post(this.baseCMUrl + '/updCMPRegStatus', param).pipe(catchError(this.sharedService.handleError));
  }

  fetchCMARegDetails() {
    return this.http.get(this.baseCMUrl + '/fetchCMARegDetails').pipe(catchError(this.sharedService.handleError));
  }

  updCMARegStatus(param: any) {
    return this.http.post(this.baseCMUrl + '/updCMARegStatus', param).pipe(catchError(this.sharedService.handleError));
  }

  fetchURPRegDetails() {
    return this.http.get(this.baseCMUrl + '/fetchURPRegDetails').pipe(catchError(this.sharedService.handleError));
  }

  updURPRegStatus(param: any) {
    return this.http.post(this.baseCMUrl + '/updURPRegStatus', param).pipe(catchError(this.sharedService.handleError));
  }

  parseMap(statusList: any) {
    return Object.keys(statusList).map(key => ({ id: parseInt(key), name: statusList[key] }));
  }

  getCMProviderRegistrationDetails(param: any) {
    return this.http.get(this.baseCMUrl + '/getCMProvideregistrationDetails/' + param).pipe(catchError(this.sharedService.handleError));
  }

  getCMRegistrationSaveorUpdate(param: any) {
    return this.http.post(this.baseCMUrl + '/getCMRegistrationSaveorUpdate', param).pipe(catchError(this.sharedService.handleError));
  }



  fetchPrvrReg(param: any) {
    return this.http.post(this.baseCMUrl + '/fetchPrvrReg', param).pipe(catchError(this.sharedService.handleError));
  }

  savePrvrReg(param: any) {
    return this.http.post(this.baseCMUrl + '/savePrvrReg', param).pipe(catchError(this.sharedService.handleError));
  }

  fetchTreatFaci(param: any) {
    return this.http.post(this.baseCMUrl + '/fetchTreatFaci', param).pipe(catchError(this.sharedService.handleError));
  }

  saveTreatFaci(param: any) {
    return this.http.post(this.baseCMUrl + '/saveTreatFaci', param).pipe(catchError(this.sharedService.handleError));
  }

  fetchMediCarePrvr(param: any) {
    return this.http.post(this.baseCMUrl + '/fetchMediCarePrvr', param).pipe(catchError(this.sharedService.handleError));
  }

  saveMediCarePrvr(param: any) {
    return this.http.post(this.baseCMUrl + '/saveMediCarePrvr', param).pipe(catchError(this.sharedService.handleError));
  }

  fetchSplCodeList() {
    return this.http.get(this.baseCMUrl + '/fetchSplCode').pipe(catchError(this.sharedService.handleError));
  }

  fetchCMRegIndv(param: any) {
    return this.http.post(this.baseCMUrl + '/fetchCMRegIndv', param).pipe(catchError(this.sharedService.handleError));
  }

  saveCMRegIndv(param: any) {
    return this.http.post(this.baseCMUrl + '/saveCMRegIndv', param).pipe(catchError(this.sharedService.handleError));
  }

  fetchStateMasterList():Observable<any[]>{
	return this.http.get<any[]>(this.baseCMUrl + '/stateMasterList').pipe(catchError(this.sharedService.handleError));
  }
  
  loadStateMasterList():Observable<any[]> {
	return this.fetchStateMasterList();
  }
  
  setStateMasterList(data: any) {
    this.stateMasterList = data;
    for (var st = 0; st < this.stateMasterList.length; st++) {
      if (this.stateMasterList[st].closeDate != null) {
        this.stateMasterList.splice(st, 1);
        st = st - 1;
      }
    }
  }

  getStateMasterList() {
    return this.stateMasterList;
  }
	
//  clearStateMasterList() {
//    this.stateMasterList = undefined;
//  }
  clearStateMasterList() {
    this.stateMasterList = [];
  }


  setCountyMasterList(data: any) {
    this.countyMasterList = data;
    for (var st = 0; st < this.countyMasterList.length; st++) {
      if (this.countyMasterList[st].closeDate != null) {
        this.countyMasterList.splice(st, 1);
        st = st - 1;
      }
    }
  }

  getCountyMasterList() {
    return this.countyMasterList;
  }

  clearCountyMasterList() {
    this.countyMasterList = [];
  }

  setSplCodeList(data: any) {
    this.splCodeList = data;
  }

  getSplCodeList() {
    return this.splCodeList;
  }

  clearSplCodeList() {
    this.splCodeList = [];
  }

  searchPrvrReg: any;
  prvrReg: any;
  setSearchPrvrReg(data: any) {
    this.searchPrvrReg = data;
  }

  newPrvrReg() {
    var srcIns: any = {};
    srcIns.registrationID = null;
    srcIns.registerSTA = null;
    srcIns.dateFormRecieved = null;
    srcIns.providerCompanyName = null;
    srcIns.street1 = null;
    srcIns.street2 = null;
    srcIns.city = null;
    srcIns.state = null;
    srcIns.zip1 = null;
    srcIns.zip2 = null;
    srcIns.officePhoneNbr = null;
    srcIns.faxNbr = null;
    srcIns.email = null;
    srcIns.registrationNbr = null;
    srcIns.cmnt = null;
    srcIns.sigInd = null;
    srcIns.dateRgstLetterSend = null;
    srcIns.vldt = null;
    srcIns.cmptSt = null;
    srcIns.closeDate = null;
    srcIns.userId = null;
    srcIns.dateCreated = null;
    srcIns.lastUpdatedBy = null;
    srcIns.lastUpdatedDate = null;
    srcIns.action = null;
    this.searchPrvrReg = srcIns;
    return srcIns;

  }

  getSearchPrvrReg() {
    return this.searchPrvrReg;
  }

  clearSearchPrvrReg() {
    this.newPrvrReg();
  }

  getPrvrReg() {
    return this.prvrReg;
  }

  setPrvrReg(data:any) {
    this.prvrReg = data;
  }


  searchTreatFaci: any;
  treatFaci: any;
  setSearchTreatFaci(data:any) {
    this.searchTreatFaci = data;
  }

  newTreatFaci() {
    var srcIns: any = {};
    srcIns.facilityId = null;
    srcIns.facilityName = null;
    srcIns.street1 = null;
    srcIns.street2 = null;
    srcIns.city = null;
    srcIns.state = null;
    srcIns.zip1 = null;
    srcIns.zip2 = null;
    srcIns.closeDate = null;
    srcIns.userId = null;
    srcIns.dateCreated = null;
    srcIns.lastUpdatedBy = null;
    srcIns.lastUpdatedDate = null;
    srcIns.vldt = null;
    srcIns.facilityCode = null;
    srcIns.cntyCode = null;
    srcIns.externalInd = null;
    srcIns.licenseNbr = null;
    srcIns.profCode = null;
    srcIns.action = null;
    this.treatFaci = srcIns;
    return srcIns;

  }

  getSearchTreatFaci() {
    return this.searchTreatFaci;
  }

  clearSearchTreatFaci() {
    this.newTreatFaci();
  }

  getTreatFaci() {
    return this.treatFaci;
  }

  setTreatFaci(data:any) {
    this.treatFaci = data;
  }


  searchMediCarePrvr: any;
  mediCarePrvr: any;
  setSearchMediCarePrvr(data: any) {
    this.searchMediCarePrvr = data;
  }

  newMediCarePrvr() {
    var srcIns: any = {};
    srcIns.medCareId;
    srcIns.firstName;
    srcIns.middleName;
    srcIns.lastName;
    srcIns.licenseNbr;
    srcIns.cntyOfInjr;
    srcIns.closeDate;
    srcIns.userId;
    srcIns.dateCreated;
    srcIns.lastUpdatedBy;
    srcIns.lastUpdatedDate;
    srcIns.spclCode;
    srcIns.cntyCode;
    srcIns.street1;
    srcIns.street2;
    srcIns.city;
    srcIns.state;
    srcIns.zip1;
    srcIns.zip2;
    srcIns.expDate;
    srcIns.licenseDate;
    srcIns.vldt;
    srcIns.fileNbr;
    srcIns.outCtryAddress;
    srcIns.externalInd;
    srcIns.action;
    this.mediCarePrvr = srcIns;
    return srcIns;

  }

  getSearchMediCarePrvr() {
    return this.searchMediCarePrvr;
  }

  clearSearchMediCarePrvr() {
    this.newMediCarePrvr();
  }

  getMediCarePrvr() {
    return this.mediCarePrvr;
  }

  setMediCarePrvr(data:any) {
    this.mediCarePrvr = data;
  }
  
   
  newCMRegIndv(){
    var cmRefIndv: any = {};
    cmRefIndv.cmindvrgstid = null;
    cmRefIndv.licnbr = null;
    cmRefIndv.ssn = null;
    cmRefIndv.lictyp = null;
    cmRefIndv.rgstnbr = null;
    cmRefIndv.pro = null;
    cmRefIndv.rgststa = null;
    cmRefIndv.cmprvrconme = null;
    cmRefIndv.indvfirstname = null;
    cmRefIndv.ttl = null;
    cmRefIndv.jobttl = null;
    cmRefIndv.action = null;
    cmRefIndv.expDate = null;
    cmRefIndv.indvmidinit = null;
    cmRefIndv.indvlastnme = null;
    cmRefIndv.cmptst = null;
    cmRefIndv.dteformrcv = null;
    cmRefIndv.cmnt = null;
    cmRefIndv.sigind = null;
    cmRefIndv.str1 = null;
    cmRefIndv.str2 = null;
    cmRefIndv.cty = null;
    cmRefIndv.st = null;
    cmRefIndv.zip1 = null;
    cmRefIndv.zip2 = null;
    cmRefIndv.phnenbr = null;
    cmRefIndv.faxnbr = null;
    cmRefIndv.email = null;
    cmRefIndv.prvrslfctrct = null;
    cmRefIndv.rgtyp = null;
    cmRefIndv.feePaid = null;
    cmRefIndv.feeAmtPaid = null;
    cmRefIndv. feeDtRcvd = null;
    cmRefIndv.feeCheckNme = null;
    cmRefIndv.feeCheckNbr = null;
    cmRefIndv.feeDtCheckSent = null;
    return cmRefIndv;
  }
  
  cmRegIndv: any;
  searchCMRegIndv: any;
  getSearchCMRegIndv() {
    return this.searchCMRegIndv;
  }

  setSearchCMRegIndv(data: any) {
    this.searchCMRegIndv = data;
  }
  
  getCMRegIndv() {
    return this.cmRegIndv;
  }

  setCMRegIndv(data:any) {
    this.cmRegIndv = data;
  }
}

