package com.tn.gov.service.casemanagement;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.dao.casemanagement.CMURInquiryDao;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMClosureMain;
import com.tn.gov.model.casemanagement.CMClosureWorkList;
import com.tn.gov.model.casemanagement.CMURInquiryMain;

@Service("cmurInquiryService")
@Transactional
public class CMURInquiryServiceImpl implements CMURInquiryService {
	private static final Logger log = LogManager.getLogger(CMURInquiryServiceImpl.class);

	@Autowired
	private CMURInquiryDao claimsHistoryInquiryDao;

	DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	/**
	 * This method is used to retrieve a list of CMURInquiryMain objects for the
	 * given CMURInquiryMain object.
	 * 
	 * @author cg10934
	 * @param cmurInquiry of type CMURInquiryMain
	 * @return List<ClaimsHistoryInquiryMain> list of CMURInquiryMain objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<CMURInquiryMain> getCMURInquirySearchList(CMURInquiryMain cmurInquiry) throws ApplicationException {

		List<CMURInquiryMain> claimsHistoryInquiryList = new ArrayList<CMURInquiryMain>();
		try {
			claimsHistoryInquiryList = claimsHistoryInquiryDao.getCMURInquirySearchList(cmurInquiry);
		} catch (Exception ex) {
			log.error(
					"ClaimsHistoryInquiryServiceImpl::getClaimsHistoryInquiryMainSearchList => Unable to fetch ClaimsHistoryInquiryMain List: "
							+ ex);
			throw new ApplicationException(ex.getMessage());
		}

		return claimsHistoryInquiryList;
	}
	
	@Override
	public List<CMClosureWorkList> getSearchList(CMClosureMain cmClosureMain) throws ApplicationException {

		List<CMClosureWorkList> claimsHistoryInquiryList = new ArrayList<CMClosureWorkList>();
		try {
			claimsHistoryInquiryList = claimsHistoryInquiryDao.getSearchList(cmClosureMain);
		} catch (Exception ex) {
			log.error(
					"ClaimsHistoryInquiryServiceImpl::getClaimsHistoryInquiryMainSearchList => Unable to fetch CMClosureWorkList List: "
							+ ex);
			throw new ApplicationException(ex.getMessage());
		}

		return claimsHistoryInquiryList;
	}

}
