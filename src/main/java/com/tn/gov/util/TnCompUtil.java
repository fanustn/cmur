package com.tn.gov.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.invoke.MethodHandles;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.runtime.RuntimeConstants;
import org.apache.velocity.runtime.RuntimeServices;
import org.apache.velocity.runtime.RuntimeSingleton;
import org.apache.velocity.runtime.parser.node.SimpleNode;
import org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerHelper;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.AddressItem;
import com.tn.gov.model.Attachment;
import com.tn.gov.model.DecisionDetail;
import com.tn.gov.model.NotificationTransaction;
import com.tn.gov.model.ScheduleReport;
import com.tn.gov.model.most.MostScheduleReport;

public class TnCompUtil {
	
	private static final Logger log = LogManager.getLogger(TnCompUtil.class);

	public static String nullCheck(Object param){
		if(param!=null){
			return param.toString();
		} else {
			return "";
		}			
	}

	public static Long longNullCheck(Object param){
		if(param!=null){
			return Long.parseLong(TnCompUtil.nullCheck(param));
		} else {
			return null;
		}			
	}

	public static boolean isValidEntry(Object param){
		return param != null && param != "";		
	}
	
	public static NotificationTransaction getNotification(ScheduleReport scheduleReport, String module) throws ApplicationException {
		try {
			// Set the host smtp address
		
			NotificationTransaction notificationTransaction = new NotificationTransaction();
			notificationTransaction.setClaimId(scheduleReport.getSchedule().getClaim().getClaimId());
			notificationTransaction.setCreateBy(scheduleReport.getSchedule().getLoginUserId());
			if(module.equals("Schedule")){
				notificationTransaction.setTransId(scheduleReport.getSchedule().getScheduleId());
				notificationTransaction.setTransModule("Schedule");
			
			}else if(module.equals("Decision")){
				notificationTransaction.setTransId(scheduleReport.getSchedule().getDecision().getDecisionId());
				notificationTransaction.setTransModule("Decision");
			
			}else if(module.equals("AR")){
				for(DecisionDetail decisionDetail: scheduleReport.getSchedule().getDecision().getDecisionDetails()){
					if((null != decisionDetail.getIsAppealSubmitted() && decisionDetail.getIsAppealSubmitted())  || (null != decisionDetail.getIsAppealSaved() && decisionDetail.getIsAppealSaved())){
						notificationTransaction.setTransId(decisionDetail.getDecisionDetailId());
						notificationTransaction.setTransModule("Appeal Request");
					}
				}
				
			
			}else if(module.equals("AD")){
				notificationTransaction.setTransId(scheduleReport.getSchedule().getDecision().getDecisionId());
				notificationTransaction.setTransModule("Appeal Detail");
			
			}else if(module.equals("ADD")){
				notificationTransaction.setTransId(scheduleReport.getSchedule().getDecision().getDecisionId());
				notificationTransaction.setTransModule("Appeal Decision");
			
			}else if(module.equals("SDD")){
				notificationTransaction.setTransId(scheduleReport.getSchedule().getDecision().getDecisionId());
				notificationTransaction.setTransModule("Supreme Court Decision");
			
			}else if(module.equals("Amended")){
				notificationTransaction.setTransId(scheduleReport.getSchedule().getDecision().getDecisionId());
				notificationTransaction.setTransModule("Amended Decision");
			
			}

			DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
			
			Date currentDate = new Date();
			String currentDateString = format.format(currentDate);
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
			
			hTemplateVariables.put("scheduleReport", scheduleReport);
			hTemplateVariables.put("currentDateString", currentDateString);
			hTemplateVariables.put("transModule", notificationTransaction.getTransModule());
			
			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
			Template t = velocityEngine.getTemplate( "/templates/notificationTransaction.vm" );
			StringWriter writer = new StringWriter();
			t.merge( hTemplateVariables, writer );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writer.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/notificationTransactionTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			
			File tempFile = createTempFile("NotificationTransaction", ".pdf", null);
			Document document = new Document();
			try (FileOutputStream file = new FileOutputStream(tempFile)) {
						
				PdfWriter pdfWriter = PdfWriter.getInstance(document,file);
				document.open();
				
				InputStream is = new ByteArrayInputStream(writer1.toString().getBytes());
				XMLWorkerHelper.getInstance().parseXHtml(pdfWriter, document, is);
				document.close();
				//file.close();
			} catch (Exception e) {
				if(tempFile != null && tempFile.exists()) {
					tempFile.delete();
				}
					
				throw new ApplicationException("Error while sending email to ");
			}
			byte[] bytearray = null;
			try {
				bytearray = readFile(tempFile);

			} catch (IOException e) {				
				//e.printStackTrace();
			} finally {
				if(tempFile != null && tempFile.exists()) {
					tempFile.delete();
				}
			}
			
			notificationTransaction.setNoteTransaction(bytearray);
			return notificationTransaction;
		} catch (Exception e) {

			throw new ApplicationException("Error while sending email to ");
		}
	}

	public static NotificationTransaction getFileUploadNotification(Attachment attachment, Long claimId,
			String transModule) throws ApplicationException {
		try {
			NotificationTransaction notificationTransaction = new NotificationTransaction();
			notificationTransaction.setClaimId(claimId);

			notificationTransaction.setTransId(claimId);
			notificationTransaction.setTransModule(transModule);

			notificationTransaction.setCreateBy(attachment.getLoginUserId());
			
			DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
			
			Date currentDate = new Date();
			String currentDateString = format.format(currentDate);
			
			
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
			hTemplateVariables.put("attachment", attachment);
			hTemplateVariables.put("currentDateString", currentDateString);
			hTemplateVariables.put("transModule", transModule);

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
			Template t = velocityEngine.getTemplate("/templates/fileUploadNotificationTransaction.vm");
			StringWriter writer = new StringWriter();
			t.merge(hTemplateVariables, writer);

			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writer.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/fileUploadNotificationTransactionTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			StringWriter writer1 = new StringWriter();
			template.merge(hTemplateVariables, writer1);
			File tempFile = createTempFile("fileUploadNotificationTransaction", ".pdf", null);

			try (FileOutputStream file = new FileOutputStream(tempFile)) {
				Document document = new Document();
				PdfWriter pdfWriter = PdfWriter.getInstance(document, file);
				document.open();
	
				InputStream is = new ByteArrayInputStream(writer1.toString().getBytes());
				XMLWorkerHelper.getInstance().parseXHtml(pdfWriter, document, is);
				document.close();
				//file.close();
			} catch (Exception e) {
				if(tempFile != null && tempFile.exists()) {
					tempFile.delete();
				}
				throw new ApplicationException("Error while sending email to ");
			}
			byte[] bytearray = null;
			try {
				bytearray = readFile(tempFile);
			} catch (IOException e) {
				//e.printStackTrace();
			} finally {
				if(tempFile != null && tempFile.exists()) {
					tempFile.delete();
				}
			}
			notificationTransaction.setNoteTransaction(bytearray);
			return notificationTransaction;
		} catch (Exception e) {
			
			throw new ApplicationException("Error while sending email to " );
		}
	}
	
	
	public static byte[] readFile(File file) throws IOException {
	   
	    ByteArrayOutputStream ous = null;
	    InputStream ios = null;
	    try {
	        byte[] buffer = new byte[4096];
	        ous = new ByteArrayOutputStream();
	        ios = new FileInputStream(file);
	        int read = 0;
	        while ((read = ios.read(buffer)) != -1) {
	            ous.write(buffer, 0, read);
	        }
	    }finally {
	        try {
	            if (ous != null)
	                ous.close();
	        } catch (IOException e) {
	        }

	        try {
	            if (ios != null)
	                ios.close();
	        } catch (IOException e) {
	        }
	    }
	    return ous.toByteArray();
	}
	
	public static byte[] readFully(InputStream stream) throws IOException
	{
	    byte[] buffer = new byte[8192];
	    ByteArrayOutputStream baos = new ByteArrayOutputStream();

	    int bytesRead;
	    while ((bytesRead = stream.read(buffer)) != -1)
	    {
	        baos.write(buffer, 0, bytesRead);
	    }
	    return baos.toByteArray();
	}
	
	public static byte[] loadFile(String sourcePath) throws IOException
	{
	    InputStream inputStream = null;
	    try 
	    {
	        inputStream = new FileInputStream(sourcePath);
	        return readFully(inputStream);
	    } 
	    finally
	    {
	        if (inputStream != null)
	        {
	            inputStream.close();
	        }
	    }
	}
	
	public  static Properties getEnviromentProperties(){
		 Properties prop = new Properties();
		 
		 String propFileName = "";
		 String env = System.getProperty("environment");
		 if(StringUtils.isNotEmpty(env) && env.equals("development")){
			 propFileName = env+".properties";
		 }else if(StringUtils.isNotEmpty(env) && env.equals("test")){
			 propFileName = env+".properties";
		 }else if(StringUtils.isNotEmpty(env) && env.equals("production")){
			 propFileName = env+".properties";
		 }else{
			 propFileName = env+".properties";
		 }
			
		
		 try {
		     //load a properties file from class path, inside static method
				InputStream inputStream = MethodHandles.lookup().lookupClass().getClassLoader().getResourceAsStream(propFileName);
				 
				if (inputStream != null) {
					prop.load(inputStream);
				} else {
					throw new FileNotFoundException("property file '" + propFileName + "' not found in the classpath");
				}
	 

		} catch (IOException ex) {
			//ex.printStackTrace();
		}

		return prop;

	}
	
	/**
	 * This method is used to standardize address according to the usps format, it accepts an AddressItem object and returns the standardized version of the same.
	 * 
	 * @author cg10934
	 * @param address of type AddressItem
	 * @return AddressItem object
	 * @exception none
	 * 
	 */	
	public static AddressItem standardizeAddressItem(AddressItem address) {
		
		CredentialsProvider provider = new BasicCredentialsProvider();
		String userName = "070STATE3842";
	    String userCredential = "433QJ56UZ224";
	     
		UsernamePasswordCredentials credentials = new UsernamePasswordCredentials(userName, userCredential);
		provider.setCredentials(AuthScope.ANY, credentials);
		
		RequestConfig requestConfig = RequestConfig.custom().setConnectTimeout(30 * 1000).build();

		HttpClient clientGet = HttpClientBuilder.create().setDefaultRequestConfig(requestConfig).setDefaultCredentialsProvider(provider).build();
	      
		String url ="http://56.0.70.50/ShippingAPITest.dll?API=Verify&XML=" ;//"http://production.shippingapis.com/ShippingAPITest.dll?API=Verify&XML=" ;
		//56.0.34.43 //56.0.70.50 
		log.info("initiating connection to usps url:  " + url );

		String urlenc =  "<AddressValidateRequest USERID=\"070STATE3842\">" +
		  "<Address ID=\"0\">" +
		  "<Address1>" + (address.getAddress2()==null ? "" : address.getAddress2()) +"</Address1>" +
		  "<Address2>" + (address.getAddress1()==null?"":address.getAddress1()) +"</Address2>" +
		  "<City>" + (address.getCity()==null?"":address.getCity()) +"</City>" +
		  "<State>" + (address.getStateCode()==null?"":address.getStateCode()) +"</State>" +
		  "<Zip5>" + (address.getZip1()==null?"":address.getZip1()) +"</Zip5>" +
		  "<Zip4>" + (address.getZip2()==null?"": address.getZip2()) +"</Zip4>" +
		  //"<Zip4>" + "0000" +"</Zip4>" +
		  "</Address>" +
		  "</AddressValidateRequest>";
		try {
			url = url + URLEncoder.encode(urlenc, "UTF-8");
			log.info("connecting to usps url:  " + url );

		} catch (UnsupportedEncodingException e1) {
			//e1.printStackTrace();
	    	address.setSuccess(false);
	        address.setError("Error while standardizing address");
			log.error("error connecting to usps url:  " + e1.getMessage() );
			return address;

		}
		HttpGet getter = new HttpGet(url);
		HttpResponse licResponse = null;
		String response = "";
		try {
			licResponse = clientGet.execute(getter);
			//System.out.println(licResponse);
			//System.out.println( EntityUtils.toString(licResponse.getEntity()));
			response = EntityUtils.toString(licResponse.getEntity());
			//System.out.println(response);
			log.info("executing address validation through to usps:  " + response );

			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
	    	address.setSuccess(false);
	        address.setError("Error while standardizing address");
			log.error("error executing address validation through usps:  " + e.getMessage() );

			return address;
		} 
		
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	    DocumentBuilder builder = null;
		
		try {
			builder = factory.newDocumentBuilder();
		    InputSource is = new InputSource();
		    is.setCharacterStream(new StringReader(response));
		    try {

		    	org.w3c.dom.Document doc = builder.parse(is);
		        //String message = doc.getDocumentElement().getTextContent();
		        //System.out.println(message);
		        
		        NodeList addrNodes = doc.getElementsByTagName("AddressValidateResponse");
		        if (addrNodes.getLength() > 0) {
		            Element addr = (Element)addrNodes.item(0);
		            if(addr.getFirstChild().getFirstChild().getNodeName() != "Error"){
		            
		            	if(addr.getElementsByTagName("Address2") != null && addr.getElementsByTagName("Address2").item(0) != null)
				           address.setAddress1(addr.getElementsByTagName("Address2")
			                     .item(0)
			                     .getTextContent());
			            /*System.out.println(addr.getElementsByTagName("Address2")
			                     .item(0)
			                     .getTextContent());*/
			           //<AddressValidateResponse><Address ID="0"><Error><Number>-2147219401</Number><Source>clsAMS</Source><Description>Address Not Found.  </Description><HelpFile/><HelpContext/></Error></Address></AddressValidateResponse>
		            	if(addr.getElementsByTagName("Address1") != null && addr.getElementsByTagName("Address1").item(0) != null)
				            address.setAddress2(addr.getElementsByTagName("Address1")
		                         .item(0)
		                         .getTextContent());
		            	if(addr.getElementsByTagName("City") != null && addr.getElementsByTagName("City").item(0) != null)
				            address.setCity(addr.getElementsByTagName("City")
	                         .item(0)
	                         .getTextContent());
		            	if(addr.getElementsByTagName("State") != null && addr.getElementsByTagName("State").item(0) != null)
				            address.setStateCode(addr.getElementsByTagName("State")
	                         .item(0)
	                         .getTextContent());
		            	if(addr.getElementsByTagName("Zip5") != null && addr.getElementsByTagName("Zip5").item(0) != null && addr.getElementsByTagName("Zip5").item(0).getTextContent() != null && addr.getElementsByTagName("Zip5").item(0).getTextContent() != "")
				            address.setZip1(Integer.parseInt(addr.getElementsByTagName("Zip5")
	                         .item(0)
	                         .getTextContent()));
		            	if(addr.getElementsByTagName("Zip4") != null && addr.getElementsByTagName("Zip4").item(0) != null && addr.getElementsByTagName("Zip4").item(0).getTextContent() != null && addr.getElementsByTagName("Zip4").item(0).getTextContent() != "")
				            address.setZip2(Integer.parseInt(addr.getElementsByTagName("Zip4")
	                         .item(0)
	                         .getTextContent()));
			            address.setSuccess(true);
			            address.setError("");
						log.info("validated address through usps ");

		            } else {
		            	address.setSuccess(false);
		            	address.setError(addr.getElementsByTagName("Description")
			                     .item(0)
			                     .getTextContent());
		    			log.error("error validating address through usps " + address.getError() );

		            }
		        } 
		        
		    } catch (SAXException e) {
		    	 address.setSuccess(false);
		         address.setError("Error while standardizing address");
	    		log.error("error validating address through usps " + e.getMessage() );

	    		return address;
		    } catch (IOException e) {
		    	 address.setSuccess(false);
		         address.setError("Error while standardizing address");
		    	log.error("error validating address through usps " + e.getMessage() );
	    		return address;
		    }
		} catch (ParserConfigurationException e) {
			//e.printStackTrace();
	    	address.setSuccess(false);
	        address.setError("Error while standardizing address");
	    	log.error("error validating address through usps " + e.getMessage() );
    		return address;
		} 
		return address;
		
	}
	
	/**
	 * This method is used to get the latitude and longitude for a particular address, it accepts an AddressItem object and returns the standardized version of the same.
	 * 
	 * @author cg10934
	 * @param address of type AddressItem
	 * @return AddressItem object
	 * @exception none
	 * 
	 */	
	public static AddressItem getLocationInfo(AddressItem address) 
	  {

	      StringBuilder stringBuilder = new StringBuilder();
	      try {

	    	  String addressString = address.getAddress1() + " , " + address.getAddress2()+ " , " + address.getCity()+ " , " + address.getStateCode() + " , " + address.getZip1();
	    	  addressString = addressString.replaceAll(" ","%20");    
			  log.info("initiating connection to google maps api url https://maps.google.com");
			  //maps.google.com//74.125.21.138//172.217.0.121//

			  
		      HttpPost httppost = new HttpPost("https://maps.google.com/maps/api/geocode/json?address=" + addressString + "&sensor=false&key=AIzaSyCjl_T0jBY0Khk_tETWyrVd6CuKfkvLzDI");
		      RequestConfig requestConfig = RequestConfig.custom().setConnectTimeout(30 * 1000).build();

		      HttpClient client = HttpClientBuilder.create().setDefaultRequestConfig(requestConfig).build(); //new DefaultHttpClient();
		      HttpResponse response;
		      stringBuilder = new StringBuilder();


	          response = client.execute(httppost);
			  log.info("connected to google maps api url https://maps.google.com");
			  if (response.getStatusLine().getStatusCode() != 200) {
				  log.error("error fetching latitude and logitude for the address response code " + response.getStatusLine() );
	              throw new RuntimeException("Failed : HTTP error code : " + response.getStatusLine().getStatusCode());
	          }
	          HttpEntity entity = response.getEntity();
	          InputStream stream = entity.getContent();
	          int b;
	          while ((b = stream.read()) != -1) {
	              stringBuilder.append((char) b);
	          }
	      } catch (ClientProtocolException e) {
	          //System.out.println("getLocationInfo ClientProtocolException "+ e.toString());
	          address.setSuccess(false);
		      address.setError("Error while fetching latitude and longitude for the address");
		      //e.printStackTrace();
			  log.error("error fetching latitude and logitude for the address client protocol " + e.getMessage() );
			  return address;
	      } catch (IOException e) {
	    	  address.setSuccess(false);
		      address.setError("Error while fetching latitude and longitude for the address");
	    	  //System.out.println("getLocationInfo IOException "+ e.toString());
		      //e.printStackTrace();
			  log.error("error fetching latitude and logitude for the address ioexception " + e.getMessage() );
			  return address;
	      }


	      JSONObject jsonObject = new JSONObject();
	      double longitude;
		  double latitude;
	      try {
	          	jsonObject = new JSONObject(stringBuilder.toString());
	          	
	          	longitude = ((JSONArray)jsonObject.get("results")).getJSONObject(0)
	          			.getJSONObject("geometry").getJSONObject("location")
	          			.getDouble("lng");
		        latitude = ((JSONArray)jsonObject.get("results")).getJSONObject(0)
		              .getJSONObject("geometry").getJSONObject("location")
		              .getDouble("lat");
		        
		         address.setLatitude(latitude);
		         address.setLongitude(longitude);
		         
		         address.setSuccess(true);
		         address.setError("");
	      } catch (JSONException e) {
	    	  //System.out.println("getLocationInfo JSONException "+ e.toString());
	    	  address.setSuccess(false);
		      address.setError("Error while fetching latitude and longitude for the address");
		      //e.printStackTrace();
		    log.error("error fetching latitude and logitude for the address json " + e.getMessage() );
	      }



	      return address;
	  }
	
	
	/**
	 * This method is used to calculate the distance in miles for the given 2 latitude and longitude coordinates, and returns the distance in miles
	 * 
	 * @author cg10934
	 * @param latitude1, latitude2, longitude1, longitude2 of type double
	 * @return distance in miles of type double
	 * @exception none
	 * 
	 */	
	 public static double distanceInMiles(double latitude1, double latitude2, double longitude1, double longitude2){	  
		 /* Haversine formula:	
		  * φ1,φ2 : latitudes of 2 locations
		  * λ1,λ2 : longitudes of 2 locations
		  * a = sin²(Δφ/2) + cos φ1 ⋅ cos φ2 ⋅ sin²(Δλ/2)
		  * c = 2 ⋅ atan2( √a, √(1−a) )
		  * d = R ⋅ c
		  */
		 log.info("calculating distance in miles");
		 double earthRadius = 3958.82; // miles (or 6371.1 kilometers)
		 double dLat = Math.toRadians(latitude2-latitude1);
		 double dLng = Math.toRadians(longitude2-longitude1);
		 double sindLat = Math.sin(dLat / 2);
		 double sindLng = Math.sin(dLng / 2);
		 double a = Math.pow(sindLat, 2) + Math.pow(sindLng, 2)
		            * Math.cos(Math.toRadians(latitude1)) * Math.cos(Math.toRadians(latitude2));
		 double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
		 double distance = earthRadius * c;
		 log.info("calculated distance in miles: " + distance);
		 
		 return distance;
	  }  
	 
	 
	 public static NotificationTransaction getMostNotification(MostScheduleReport mostScheduleReport, String module) throws ApplicationException {
			try {
				// Set the host smtp address
			
				NotificationTransaction notificationTransaction = new NotificationTransaction();
				if (mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimId() != null) {
					notificationTransaction.setClaimId(mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimId());
				}else {
					notificationTransaction.setClaimId(000000L);
				}
				notificationTransaction.setCreateBy(mostScheduleReport.getMostNotification().getLoginUserId());
				//notificationTransaction.setCreateBy("user1");
				if(module.equals("Schedule")){
					notificationTransaction.setTransId(00000001L);
					//notificationTransaction.setTransId(mostScheduleReport.getMostNotification().getScheduleId());
					notificationTransaction.setTransModule("Schedule");				
				}
				
				DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
				
				Date currentDate = new Date();
				String currentDateString = format.format(currentDate);
				VelocityEngine velocityEngine = new VelocityEngine();
				VelocityContext hTemplateVariables = new VelocityContext();
				
				hTemplateVariables.put("scheduleReport", mostScheduleReport);
				hTemplateVariables.put("currentDateString", currentDateString);
				hTemplateVariables.put("transModule", notificationTransaction.getTransModule());
				
				velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
				velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
				velocityEngine.init();
				Template t = velocityEngine.getTemplate( "/templates/notificationTransaction.vm" );
				StringWriter writer = new StringWriter();
				t.merge( hTemplateVariables, writer );
				
				RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
				StringReader reader = new StringReader(writer.toString());
				SimpleNode node = runtimeServices.parse(reader, "/templates/notificationTransactionTemp.vm");
				Template template = new Template();
				template.setRuntimeServices(runtimeServices);
				template.setData(node);
				template.initDocument();
				StringWriter writer1 = new StringWriter();
				template.merge( hTemplateVariables, writer1 );
				
				File tempFile = createTempFile("NotificationTransaction", ".pdf", null);
				Document document = new Document();
				try (FileOutputStream file = new FileOutputStream(tempFile)) {
							
					PdfWriter pdfWriter = PdfWriter.getInstance(document,file);
					document.open();
					
					InputStream is = new ByteArrayInputStream(writer1.toString().getBytes());
					XMLWorkerHelper.getInstance().parseXHtml(pdfWriter, document, is);
					document.close();
					//file.close();
				} catch (Exception e) {
					if(tempFile != null && tempFile.exists()) {
						tempFile.delete();
					}
						
					throw new ApplicationException("Error while sending email to ");
				}
				byte[] bytearray = null;
				try {
					bytearray = readFile(tempFile);

				} catch (IOException e) {				
					//e.printStackTrace();
				} finally {
					if(tempFile != null && tempFile.exists()) {
						tempFile.delete();
					}
				}
				
				notificationTransaction.setNoteTransaction(bytearray);
				return notificationTransaction;
			} catch (Exception e) {

				throw new ApplicationException("Error while sending email to ");
			}
		}
	 

	 public static File createTempFile(String prefix, String suffix) 
	{
	    return createTempFile(prefix, suffix, null);
	}

	 public static File createTempFile(String prefix, String suffix, File dir)  {
		 try {
			return File.createTempFile(prefix, suffix, dir);
		} catch (Exception e) {
			return null;
		}
	 }
}
