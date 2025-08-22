package com.tn.gov.mapper;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.sql.Clob;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.sql.rowset.serial.SerialException;
import javax.xml.bind.DatatypeConverter;

import org.apache.commons.io.IOUtils;

import com.tn.gov.dao.UserDaoImpl;
import com.tn.gov.entity.BannerAlertEntity;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.entity.UserEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.BannerAlertModel;
import com.tn.gov.model.User;
import com.tn.gov.util.EmailUtil;
import com.tn.gov.util.SecurityUtil;

public class UserMapper {
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	public static User userMapper(UserEntity userEntity){
    	User user=new User();
    	if(userEntity==null){
    		return user;
    	}
    	user.setStaffId(userEntity.getStaffId());
    	user.setUserId(userEntity.getUserId());
    	user.setPassword(userEntity.getPassword());
    	user.setCurrPassword(userEntity.getCurrPassword());
    	user.setFirstName(userEntity.getFirstName());
    	user.setLastName(userEntity.getLastName());
    	user.setEmail(userEntity.getEmail());
    	user.setPhoneNo(userEntity.getPhoneNo());
    	user.setTitle(userEntity.getTitle());
    	user.setLocationId(userEntity.getLocationId());
    	user.setLocation(userEntity.getLocation());
    	user.setSecQuestion1Id(userEntity.getSecQuestion1());
    	user.setSecQuestion1Ans(userEntity.getSecQuestion1Ans());
    	user.setSecQuestion2Id(userEntity.getSecQuestion2());
		user.setSecQuestion2Ans(userEntity.getSecQuestion2Ans());
		user.setSecQuestion3Id(userEntity.getSecQuestion3());
		user.setSecQuestion3Ans(userEntity.getSecQuestion3Ans());
		user.setStatus(userEntity.getStatus());		
		if(userEntity.getActInactDate()!=null){
			user.setActInactDate(format.format(userEntity.getActInactDate()));
		}
		if(userEntity.getPwdResetDate()!=null){
			user.setPwdResetDate(format.format(userEntity.getPwdResetDate()));
		}
		if(userEntity.getLogoutTime()!=null){
			user.setLogoutTime(format.format(userEntity.getLogoutTime()));
		}
		user.setLoginAttempt(userEntity.getLoginAttempt());
		user.setForgotPasswordAttempt(userEntity.getForgotPasswordAttempt());
		user.setCreateBy(userEntity.getCreateBy());
		user.setLastUpdateBy(userEntity.getLastUpdateBy());
		user.setCreateDate(userEntity.getCreateDate());
		user.setLastUpdateDate(userEntity.getLastUpdateDate());
		user.setSignatureImg(userEntity.getSignatureImg());
		user.setResetPassword(userEntity.isResetPwdFlag());
		if(userEntity.getInactiveDate()!=null){
			user.setInactiveDate(format.format(userEntity.getInactiveDate()));
		}
		
		/*byte[] bFile = userEntity.getSignatureImg();
		String userSignatureImagePath = user.getUserId() +".png";
		try{
		    FileOutputStream fos = new FileOutputStream(userSignatureImagePath); 
		    fos.write(bFile);
		    fos.close();
		}catch(Exception e){
		    e.printStackTrace();
		}
		File img = new File(userSignatureImagePath);
		try {
			InputStream fis = new FileInputStream(img);
		} catch (FileNotFoundException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		*/
		//int blobLength;
		/*if(null != userEntity.getSignatureImg()){
			try {
				blobLength = (int) userEntity.getSignatureImg().length();
				byte[] blobAsBytes = userEntity.getSignatureImg().getBytes(1, blobLength);

				
				userEntity.getSignatureImg().free();
				user.setSigImgByte(blobAsBytes);
			} catch (SQLException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}  
			
		}else{
			user.setSigImgByte(null);
		}
		*/

	/*
		 String signImage = "";
		if(null != userEntity.getSignImg()){
			 InputStream inStream = null;
			 StringWriter sw = null;
			try {
				inStream = userEntity.getSignImg().getAsciiStream();
				  sw = new StringWriter();
			     IOUtils.copy(inStream, sw);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		       
			
			//signImage = clobToString(userEntity.getSignImg());
			signImage = clobToString(userEntity.getSignImg());
			InputStream in;
			String clobAsString = "";
			try {
				in = userEntity.getSignImg().getAsciiStream();
				StringWriter w = new StringWriter();
				IOUtils.copy(in, w);
				 clobAsString = w.toString();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		//System.out.println("clobAsString***"+clobAsString);
			
			//convertFromClob(userEntity.getSignImg(), new File("c:\\work\\test.png"));
			


			try {
				byte[] data = IOUtils.toByteArray(userEntity.getSignImg().getCharacterStream(), "UTF-8");
				//user.setSigImgByte(data);
			} catch (IOException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//System.out.println("signImage***"+signImage);
		       // signImage = sw.toString();
		}
		
		user.setSigImg("data:image/png;base64,"+signImage);*/
		//user.setSigImg(signImage);
    	return user;
    }
	
	public static User externalUserMapper(ExternalUserEntity userEntity){
    	User user=new User();
    	if(userEntity==null){
    		return user;
    	}
    	user.setStaffId(userEntity.getStaffId());
    	user.setUserId(userEntity.getUserId());
    	user.setPassword(userEntity.getPassword());
    	user.setCurrPassword(userEntity.getCurrPassword());
    	user.setFirstName(userEntity.getFirstName());
    	user.setLastName(userEntity.getLastName());
    	user.setEmail(userEntity.getEmail());
    	user.setPhoneNo(userEntity.getPhoneNo());
    	user.setTitle(userEntity.getRoleName());
    	//user.setLocationId(userEntity.getLocationId());
    	//user.setLocation(userEntity.getLocation());
    	user.setSecQuestion1Id(userEntity.getSecQuestion1());
    	user.setSecQuestion1Ans(userEntity.getSecQuestion1Ans());
    	user.setSecQuestion2Id(userEntity.getSecQuestion2());
		user.setSecQuestion2Ans(userEntity.getSecQuestion2Ans());
		user.setSecQuestion3Id(userEntity.getSecQuestion3());
		user.setSecQuestion3Ans(userEntity.getSecQuestion3Ans());
		user.setStatus(userEntity.getStatus());		
		if(userEntity.getActInactDate()!=null){
			user.setActInactDate(format.format(userEntity.getActInactDate()));
		}
		if(userEntity.getPwdResetDate()!=null){
			user.setPwdResetDate(format.format(userEntity.getPwdResetDate()));
		}
		if(userEntity.getLogoutTime()!=null){
			user.setLogoutTime(format.format(userEntity.getLogoutTime()));
		}
		user.setLoginAttempt(userEntity.getLoginAttempt());
		user.setForgotPasswordAttempt(userEntity.getForgotPasswordAttempt());
		user.setCreateBy(userEntity.getCreateBy());
		user.setLastUpdateBy(userEntity.getLastUpdateBy());
		user.setCreateDate(userEntity.getCreateDate());
		user.setLastUpdateDate(userEntity.getLastUpdateDate());
		
		
		

    	return user;
    }
	
	public static void convertFromClob(Clob c, File f2) {
	    try {
	        InputStream inStream = c.getAsciiStream();
	        StringWriter sw = new StringWriter();
	        IOUtils.copy(inStream, sw);

	        // Transfer the data
	        String decoded = new String(DatatypeConverter.parseBase64Binary(sw.toString()));
	        byte[] data = decoded.getBytes();
	        //byte[] data = Base64.decode(sw.toString());
	        BufferedImage image = ImageIO.read(new ByteArrayInputStream(data));
	        ImageIO.write(image, "png", f2);

	    } catch (Exception e) {
	        //e.printStackTrace();
	    }
	}
	

	private static String clobToString(java.sql.Clob data)
	{
		if (data == null){ 
			return ""; 
			} 
	
		StringBuffer s = new StringBuffer();
		if (data != null) {
			try {
				BufferedReader bufferRead = new BufferedReader(data.getCharacterStream());
				try {
					String str;
					while ((str = bufferRead.readLine()) != null) {
						s.append(str);
					}
				} catch (IOException e) {
					//e.printStackTrace();
				}
			} catch (SQLException e) {
				//e.printStackTrace();
			}
		}
		return s.toString();
	}
    
    public static UserEntity userEntityMapper(User user) throws SerialException, SQLException{
    	UserEntity userEntity=new UserEntity();
    	if(user==null){
    		return userEntity;
    	}
    	userEntity.setStaffId(user.getStaffId());
    	userEntity.setUserId(user.getUserId());
    	try {
			userEntity.setPassword(user.isResetPassword() ? SecurityUtil.encrypt(UserDaoImpl.DEFAULT_PDWD) : user.getPassword());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
    	userEntity.setCurrPassword(user.getCurrPassword());
    	userEntity.setFirstName(user.getFirstName());
    	userEntity.setLastName(user.getLastName());
    	userEntity.setEmail(user.getEmail());
    	userEntity.setPhoneNo(user.getPhoneNo());
    	userEntity.setTitle(user.getTitle());
    	userEntity.setLocationId(user.getLocationId());
    	userEntity.setSecQuestion1(user.getSecQuestion1Id());
    	userEntity.setSecQuestion1Ans(user.getSecQuestion1Ans());
    	userEntity.setSecQuestion2(user.getSecQuestion2Id());
    	userEntity.setSecQuestion2Ans(user.getSecQuestion2Ans());
    	userEntity.setSecQuestion3(user.getSecQuestion3Id());
    	userEntity.setSecQuestion3Ans(user.getSecQuestion3Ans());
    	userEntity.setStatus(user.getStatus());
    	if(user.getActInactDate()!=null){
    		try{
    			userEntity.setActInactDate(format.parse(user.getActInactDate()));
    		}catch(Exception ex){}
		}
    	if(user.getPwdResetDate()!=null){
    		try{
    			userEntity.setPwdResetDate(format.parse(user.getPwdResetDate()));
    		}catch(Exception ex){}
		}
    	if(user.getLogoutTime()!=null){
    		try{
    			userEntity.setLogoutTime(format.parse(user.getLogoutTime()));
    		}catch(Exception ex){}
		}
    	if(user.getInactiveDate()!=null){
    		try{
    			userEntity.setInactiveDate(format.parse(user.getInactiveDate()));
    		}catch(Exception ex){}
		}
    	userEntity.setCreateBy(user.getCreateBy());
    	userEntity.setLastUpdateBy(user.getLastUpdateBy());
    	userEntity.setModules(user.getSelectedModules());
    	userEntity.setAction(user.getAction());
    	userEntity.setNewRole(user.isNewRole());
    	userEntity.setCreateDate(user.getCreateDate());
    	userEntity.setLastUpdateDate(user.getLastUpdateDate());
    	userEntity.setForgotPasswordAttempt(user.getForgotPasswordAttempt());
    	userEntity.setLoginAttempt(user.getLoginAttempt());
    
    	/* String encoded = DatatypeConverter.printBase64Binary((user.getSigImg()).getBytes(StandardCharsets.UTF_8));
    	
    	 String decoded = new String(DatatypeConverter.parseBase64Binary(encoded));*/
    	//byte[] decoded = org.apache.commons.codec.binary.Base64.decodeBase64(user.getSigImg().getBytes());
    	/* byte[] fileContent = null;
    	 File fi = new File("c://TNComp//TN_seal_tn-small.gif");
 		try {
 			 fileContent = Files.readAllBytes(fi.toPath());
 		} catch (IOException e) {
 			// TODO Auto-generated catch block
 			e.printStackTrace();
 		}
 		*/
    	 
    	//user.setSigImgByte((user.getSigImg()).getBytes(StandardCharsets.UTF_8));
 		//user.setSigImgByte((user.getSigImg()).getBytes(StandardCharsets.UTF_8));
    	
 		userEntity.setConvertSigString(user.getSigImg());
 		//userEntity.setSignatureImg(user.getSignatureImg());
 		//userEntity.setSignatureImg(decoded);
    	//userEntity.setSigImgByte(Hibernate.getLobCreator(newSession).createBlob(userEntity.getSigImgByte()));
 		if (user.isResetPassword()){
 			String subject = "TNComp - Here is your password";
 			String body="Hello "+ user.getUserId() + ", <BR>Here is your password for TnComp : " + UserDaoImpl.DEFAULT_PDWD + " <BR>Please reset your password asap. <BR>Thanks!";	
 			try {
 				EmailUtil.sendMail(userEntity.getEmail(), body, subject);
 			} catch (ApplicationException e) {
 				// TODO Auto-generated catch block
 				//e.printStackTrace();
 			}
 		}
 		
		
    	return userEntity;
    }
    
    public static ExternalUserEntity externalUserEntityMapper(User user) throws SerialException, SQLException{
    	ExternalUserEntity externalUserEntity=new ExternalUserEntity();
    	if(user==null){
    		return externalUserEntity;
    	}
    	externalUserEntity.setStaffId(user.getStaffId());
    	externalUserEntity.setUserId(user.getUserId());
    	try {
			externalUserEntity.setPassword(user.isResetPassword() ? SecurityUtil.encrypt(UserDaoImpl.DEFAULT_PDWD) : user.getPassword());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
    	externalUserEntity.setCurrPassword(user.getCurrPassword());
    	externalUserEntity.setFirstName(user.getFirstName());
    	externalUserEntity.setLastName(user.getLastName());
    	externalUserEntity.setEmail(user.getEmail());
    	externalUserEntity.setPhoneNo(user.getPhoneNo());
    	externalUserEntity.setSecQuestion1(user.getSecQuestion1Id());
    	externalUserEntity.setSecQuestion1Ans(user.getSecQuestion1Ans());
    	externalUserEntity.setSecQuestion2(user.getSecQuestion2Id());
    	externalUserEntity.setSecQuestion2Ans(user.getSecQuestion2Ans());
    	externalUserEntity.setSecQuestion3(user.getSecQuestion3Id());
    	externalUserEntity.setSecQuestion3Ans(user.getSecQuestion3Ans());
    	externalUserEntity.setStatus(user.getStatus()); 
    	externalUserEntity.setRoleName(user.getTitle());
    	if(user.getActInactDate()!=null){
    		try{
    			externalUserEntity.setActInactDate(format.parse(user.getActInactDate()));
    		}catch(Exception ex){}
		}
    	
    	if(user.getPwdResetDate()!=null){
    		try{
    			externalUserEntity.setPwdResetDate(format.parse(user.getPwdResetDate()));
    		}catch(Exception ex){}
		}
    	if(user.getLogoutTime()!=null){
    		try{
    			externalUserEntity.setLogoutTime(format.parse(user.getLogoutTime()));
    		}catch(Exception ex){}
		}
    	
    	externalUserEntity.setCreateBy(user.getCreateBy());
    	externalUserEntity.setLastUpdateBy(user.getLastUpdateBy());
    	externalUserEntity.setAction(user.getAction());
    	externalUserEntity.setCreateDate(user.getCreateDate());
    	externalUserEntity.setLastUpdateDate(user.getLastUpdateDate());
    	externalUserEntity.setForgotPasswordAttempt(user.getForgotPasswordAttempt());
    	externalUserEntity.setLoginAttempt(user.getLoginAttempt());
    	
    	if (user.isResetPassword()){
 			String subject = "TNComp - Here is your password";
 			String body="Hello "+ user.getUserId() + ", <BR>Here is your password for TnComp : " + UserDaoImpl.DEFAULT_PDWD + " <BR>Please reset your password asap. <BR>Thanks!";	
 			try {
 				EmailUtil.sendMail(externalUserEntity.getEmail(), body, subject);
 			} catch (ApplicationException e) {
 				// TODO Auto-generated catch block
 				//e.printStackTrace();
 			}
 		}
		
    	return externalUserEntity;
    }
    
    public static List<User> userListMapper(List<UserEntity> userEntityList){
    	List<User> users=new ArrayList<User>();
    	for(UserEntity userEntity : userEntityList){
    		users.add(userMapper(userEntity));
    	}
    	return users;
    }
    
    public static List<BannerAlertModel> bannerListMapper(List<BannerAlertEntity> bannerEntityList){
    	List<BannerAlertModel> bannersList=new ArrayList<BannerAlertModel>();
    	for(BannerAlertEntity bannerEntity : bannerEntityList){
    		bannersList.add(bannerMapper(bannerEntity));
    	}
    	return bannersList;
    }
    
    public static BannerAlertModel bannerMapper(BannerAlertEntity bannerEntity){
    	BannerAlertModel banner = new BannerAlertModel();
    	if(bannerEntity==null){
    		return banner;
    	}
    	String a = "" + bannerEntity.getAlertFlag();
    	banner.setAlertFlag(a);
    	banner.setAlertId(bannerEntity.getAlertId());
    	banner.setAlertMessage(bannerEntity.getAlertMessage());
    	if (bannerEntity.getStartDte() != null) {
    		banner.setStartDte(format.format(bannerEntity.getStartDte()));
    	}
    	if (bannerEntity.getEndDte() != null) {
    		banner.setEndDte(format.format(bannerEntity.getEndDte()));
    	}
    	if (bannerEntity.getCrteDte() != null) {
    		banner.setCrteDte(format.format(bannerEntity.getCrteDte()));
    	}
    	banner.setCrteBy(bannerEntity.getCrteBy());
    	banner.setLastUpdatedBy(bannerEntity.getLastUpdatedBy());
    	banner.setStartTime(bannerEntity.getStartTime());
    	banner.setEndTime(bannerEntity.getEndTime());
    	
    	return banner;
    }
}
