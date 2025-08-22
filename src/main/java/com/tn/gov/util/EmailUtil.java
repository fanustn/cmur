package com.tn.gov.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
//import java.io.File;
//import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
//import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
//import javax.mail.Address;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;
import org.apache.logging.log4j.LogManager;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.app.event.implement.IncludeRelativePath;
import org.apache.velocity.runtime.RuntimeConstants;
import org.apache.velocity.runtime.RuntimeServices;
import org.apache.velocity.runtime.RuntimeSingleton;
import org.apache.velocity.runtime.parser.node.SimpleNode;
import org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader;
//import org.springframework.beans.factory.annotation.Autowired;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerHelper;
//import com.tn.gov.dao.ClaimsDao;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ABMotion;
import com.tn.gov.model.ABMotionBrief;
import com.tn.gov.model.Attachment;
import com.tn.gov.model.Claim;
import com.tn.gov.model.GenerateDocketInfo;
import com.tn.gov.model.OralArgument;
import com.tn.gov.model.Schedule;
import com.tn.gov.model.ScheduleReport;
import com.tn.gov.model.most.MostScheduleReport;
//import com.tn.gov.service.ClaimsService;

public class EmailUtil {
	private static final Logger log = LogManager.getLogger(EmailUtil.class);

	private static String SMTP_HOST = "mxsb.tn.gov";
	private static String subject = "";
	private static String fromAddress = "";
	private static String message = "";
	private static String[] emailList = null;
	
//	private VelocityEngine velocityEngine;
	
	private static String SYSTEM_EMAIL;
	public static void setSystemEmail(String sysEmail) {
		SYSTEM_EMAIL = sysEmail;
	}
	
	
	public static void sendEmail(String host, String[] lEmailList,
			String lSubject, String lFromAddress, String lMessage) throws ApplicationException {
		try {
			SMTP_HOST = host;
			emailList = lEmailList;
			subject = lSubject;
			fromAddress = lFromAddress;
			message = lMessage;
			processHTMLMail(message);
		} catch (Exception e) {
			throw new ApplicationException(e.getMessage());
		}
	}

	public static boolean sendMailWithAttachments(String toEmail, String message, String subject,  String[] attachFiles) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Typef
			msg.setSubject(secureSubject);
						
			//msg.setContent(message, "text/html");
			 // creates message part
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent("subject", "text/html");
			  // creates multi-part
	        Multipart multipart = new MimeMultipart();
	        multipart.addBodyPart(messageBodyPart);
	 
	        // adds attachments
	        if (attachFiles != null && attachFiles.length > 0) {
	            for (String filePath : attachFiles) {
	                MimeBodyPart attachPart = new MimeBodyPart();
	 
	                try {
	                    attachPart.attachFile(filePath);
	                } catch (IOException ex) {
	                    //ex.printStackTrace();
	                }
	 
	                multipart.addBodyPart(attachPart);
	            }
	        }
	 
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			// set the date
			msg.setSentDate(new Date());
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	public static boolean sendMail(String toEmail, String message, String subject) throws ApplicationException {
		try {
			// Set the host smtp address
			Properties props = new Properties();
			subject = subject+" [secure email]"; 
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(subject);
			
			msg.setContent(message, "text/html");
			 // creates message part
	       
			// set the date
			msg.setSentDate(new Date());
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}

	private static boolean processHTMLMail(String message) throws ApplicationException {
		try {
			// Set the host smtp address
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(fromAddress);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[emailList.length];
			for (int i = 0; i < emailList.length; i++) {
				addressTo[i] = new InternetAddress(emailList[i], false);
			}
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(subject);
			msg.setContent(message, "text/html");
			// set the date
			msg.setSentDate(new Date());
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + emailList);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + emailList, e);
			throw new ApplicationException("Error while sending email to " + emailList + "- " + e.getMessage());
		}
	}
	
	public static boolean sendDecisionVelocityMail(String toEmail, String subject, ScheduleReport scheduleReport,  String[] attachFiles, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			String secureSubject = subject+"[secure email]"; 
			// Set the host smtp address
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("scheduleReport", scheduleReport);

			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
		
			Template tEmail = velocityEngine.getTemplate( "/templates/decisionEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/decisionEmailTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
		
			msg.setContent(writer1.toString(), "text/html");
					msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 
			
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	multipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	       
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer1.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	
	
	public static boolean sendDecisionDetailVelocityMail(String toEmail, String subject, ScheduleReport scheduleReport,  String[] attachFiles, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("scheduleReport", scheduleReport);
			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
		
			Template tEmail = velocityEngine.getTemplate( "/templates/decisionDetailEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/decisionDetailEmailTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
		
		
			msg.setContent(writer1.toString(), "text/html");
				msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 
			
	       
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	multipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	       
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer1.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	
	
	public static boolean sendAmendedDecisionVelocityMail(String toEmail, String subject, ScheduleReport scheduleReport,  String[] attachFiles, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);
			
			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("scheduleReport", scheduleReport);
			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
		
			Template tEmail = velocityEngine.getTemplate( "/templates/amendedDecisionEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/amendedDecisionEmailTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
		
		
			msg.setContent(writer1.toString(), "text/html");
				msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 
			
	       
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	multipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	       
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer1.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}

	public static boolean sendAppealDetailVelocityMail(String toEmail, String subject, ScheduleReport scheduleReport,  String[] attachFiles, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);
			//add TC Court Clerk To List
			//toEmail += ",Penny.Patterson-Shrum@tn.gov";
			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("scheduleReport", scheduleReport);
			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
		
			Template tEmail = velocityEngine.getTemplate( "/templates/appealDetailEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
		
			msg.setContent(writerEmail.toString(), "text/html");
			msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 
			
	       
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	multipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	       
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writerEmail.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	public static boolean sendAppealDecisionVelocityMail(String toEmail, String subject, ScheduleReport scheduleReport,  String[] attachFiles, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("scheduleReport", scheduleReport);
			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
			
			String bwcLogo = webroot + "img/BWC_Logo.png";
			hTemplateVariables.put("bwcLogo", bwcLogo);
		
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
		
			Template tEmail = velocityEngine.getTemplate( "/templates/appealDecisionEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/appealDecisionEmailTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
		
		
			msg.setContent(writer1.toString(), "text/html");
				msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 
		
	       
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	multipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	       
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer1.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	
	
	public static ScheduleReport sendVelocityMail(List<String> toEmail, String subject, ScheduleReport scheduleReport, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			int listSize = toEmail.size();
			InternetAddress[] addressTo = new InternetAddress[listSize];
			for(int i =0; i< listSize; i++) {
				addressTo[i] = new InternetAddress(toEmail.get(i), false);
			}
			
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		if(null != scheduleReport.getSchedule().getClaim().getEmployee().getMiddleInit()){
			scheduleReport.getSchedule().getClaim().getEmployee().setMiddleInit(" ");
		}
		
		
			hTemplateVariables.put("scheduleReport", scheduleReport);

			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			//System.out.println(imageLocation);
			hTemplateVariables.put("tnSealImage", imageLocation);
			
			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
			Template t = velocityEngine.getTemplate( "/templates/schedule.vm" );
			StringWriter writer = new StringWriter();
			t.merge( hTemplateVariables, writer );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writer.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/scheduleTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			Template tEmail = velocityEngine.getTemplate( "/templates/scheduleEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices1 = RuntimeSingleton.getRuntimeServices();
			StringReader reader1 = new StringReader(writerEmail.toString());
			SimpleNode node1 = runtimeServices1.parse(reader1, "/templates/scheduleEmailTemp.vm");
			Template template1 = new Template();
			template1.setRuntimeServices(runtimeServices);
			template1.setData(node1);
			template1.initDocument();
			
			StringWriter writer2 = new StringWriter();
			template1.merge( hTemplateVariables, writer2 );
		
			msg.setContent(writer2.toString(), "text/html");
			String filename = "";
			if(null != scheduleReport.getSchedule().getClaim().getEmployee().getFirstName()){
				filename = scheduleReport.getSchedule().getClaim().getEmployee().getFirstName();
			}else{
				filename = "";
			}
			if(null != scheduleReport.getSchedule().getClaim().getEmployee().getMiddleInit()){
				filename +=   " " + scheduleReport.getSchedule().getClaim().getEmployee().getMiddleInit();
			}else{
				filename += " ";
			}
			if(null != scheduleReport.getSchedule().getClaim().getEmployee().getLastName()){
				filename +=   " " + scheduleReport.getSchedule().getClaim().getEmployee().getLastName();
			}else{
				filename += " ";
			}
			//String filename = scheduleReport.getSchedule().getClaim().getEmployee().getFirstName() + "  "+  scheduleReport.getSchedule().getClaim().getEmployee().getMiddleInit() + " " +scheduleReport.getSchedule().getClaim().getEmployee().getLastName();
			
			filename =  filename+ " "+scheduleReport.getSchedule().getHearingTypeDescription()+" Notice.pdf";
		
			  ByteArrayOutputStream baos = new ByteArrayOutputStream();
		 
			    Document document = new Document();
			      PdfWriter pdfWriter = PdfWriter.getInstance(document,  	baos);	
			      document.open();
			    
			    InputStream is = new ByteArrayInputStream(writer1.toString().getBytes());
			    
			    XMLWorkerHelper.getInstance().parseXHtml(pdfWriter, document, is);
			    document.close();
			
			   byte[] byteSchedule = baos.toByteArray();
			   
			    scheduleReport.setContents(byteSchedule);
			    
			  msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 DataSource dataSource = new ByteArrayDataSource(byteSchedule, "application/pdf");
			 MimeBodyPart attachPart = new MimeBodyPart();
			 attachPart.setDataHandler(new DataHandler(dataSource));
			 attachPart.setFileName(filename);
			 multipart.addBodyPart(attachPart);
		      
			
	       
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	multipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	       
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer2.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return scheduleReport;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	public  ScheduleReport sendOralArgumentVelocityMail(List<String> toEmail, String subject, ScheduleReport scheduleReport, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+" [secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			props.setProperty(RuntimeConstants.EVENTHANDLER_INCLUDE, IncludeRelativePath.class.getName());
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[toEmail.size()];
			for (int i = 0; i < toEmail.size(); i++) {
				addressTo[i] = new InternetAddress(toEmail.get(i), false);
			}
			
			/*InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);*/
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
			/*if(null != claim.getEmployee().getMiddleInit()){
				claim.getEmployee().setMiddleInit(" ");
			}*/
		
		
			hTemplateVariables.put("scheduleReport", scheduleReport);
			hTemplateVariables.put("generateDocketInfo", scheduleReport.getGenerateDocketInfo());
			//hTemplateVariables.put("oralArgumentsByDate", scheduleReport.getGenerateDocketInfo().getOralArgumentsByDate());
			//hTemplateVariables.put("claim", claim);
			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);

			
			String imageLocationJudge1 = webroot + "img/timothy_judge.jpg";
			hTemplateVariables.put("imageLocationJudge1", imageLocationJudge1);
			
			String imageLocationJudge2 = webroot + "img/marshall_judge.jpg";
			hTemplateVariables.put("imageLocationJudge2", imageLocationJudge2);
			
			String imageLocationJudge3 = webroot + "img/david_judge.jpg";
			hTemplateVariables.put("imageLocationJudge3", imageLocationJudge3);
			
			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
			Template t = velocityEngine.getTemplate( "/templates/oralArgumentSchedule.vm" );
			StringWriter writer = new StringWriter();
			t.merge( hTemplateVariables, writer );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writer.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/oralArgumentScheduleTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			Template tEmail = velocityEngine.getTemplate( "/templates/oralArgumentScheduleEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices1 = RuntimeSingleton.getRuntimeServices();
			StringReader reader1 = new StringReader(writerEmail.toString());
			SimpleNode node1 = runtimeServices1.parse(reader1, "/templates/oralArgumentScheduleEmailTemp.vm");
			Template template1 = new Template();
			template1.setRuntimeServices(runtimeServices);
			template1.setData(node1);
			template1.initDocument();
			
			StringWriter writer2 = new StringWriter();
			template1.merge( hTemplateVariables, writer2 );
		
			msg.setContent(writer2.toString(), "text/html");
			String filename = "";
			
			filename =  "Docket for "+ scheduleReport.getGenerateDocketInfo().getOralArgumentDate()+".pdf";
		
			  ByteArrayOutputStream baos = new ByteArrayOutputStream();
		 
			    Document document = new Document();
			      PdfWriter pdfWriter = PdfWriter.getInstance(document,  	baos);	
			      document.open();
			    
			    InputStream is = new ByteArrayInputStream(writer1.toString().getBytes());
			    GenerateDocketInfo generateDocketInfo = scheduleReport.getGenerateDocketInfo();
			    List<OralArgument> oralArguments = generateDocketInfo.getOralArgumentsByDate();
			   
			    /*for(OralArgument oralArg : oralArguments){
			    	
			    	Claim claim = oralArg.getClaim();
			    	
			    	byte[] contents = writer1.toString().getBytes();
				    Attachment attachment = new Attachment();
	    			attachment.setClaimId(claim.getClaimId());
	    			attachment.setAttachmentContent(contents);
	    			attachment.setDocketNo(claim.getDocketNo());
	    			attachment.setLoginUserId(generateDocketInfo.getLoginUserId());
	    			attachment.setFormType("APP");
	    			attachment.setFormTypeDesc("APP");
	    			try {
						claimsService.uploadCourtDocumentWithIndexFields(attachment, claim);
					} catch (ApplicationException e1) {
						// TODO Auto-generated catch block
						//e1.printStackTrace();
					}
	    			
			    }*/
			    
			    XMLWorkerHelper.getInstance().parseXHtml(pdfWriter, document, is);
			    
			    document.close();
			
			   byte[] byteSchedule = baos.toByteArray();
			    scheduleReport.setContents(byteSchedule);
			    
			    try {
					PdfReader pdfReader = new PdfReader(scheduleReport.getContents());
			        int n = pdfReader.getNumberOfPages();
			        
			        PdfStamper stamper = null;
			        ByteArrayOutputStream pdfBaos = new ByteArrayOutputStream();
					stamper = new PdfStamper(pdfReader, pdfBaos);
				
		        PdfContentByte pagecontent;
		        for (int i = 0; i < n; ) {
		            pagecontent = stamper.getOverContent(++i);
		           /* ColumnText.showTextAligned(pagecontent, Element.ALIGN_RIGHT,
		                    new Phrase(String.format(pageFotterDate)), 559, 30, 0);*/
		            
		            Rectangle rect = pdfReader.getPageSize(i);
			        rect.setBorder(Rectangle.BOX); // left, right, top, bottom border
			        rect.setBorderWidth(20); // a width of 5 user units
			        rect.setBorderColor(BaseColor.BLUE); // a red border
			        rect.setUseVariableBorders(true); 
			        pagecontent.rectangle(rect);
			        
		        rect = pdfReader.getPageSize(i);
		        rect.setBorder(Rectangle.BOX); // left, right, top, bottom border
		        rect.setBorderWidth(19); // a width of 5 user units
		        rect.setBorderColor(BaseColor.WHITE); // a red border
		        rect.setUseVariableBorders(true); 
		        pagecontent.rectangle(rect);
		        
		        rect = pdfReader.getPageSize(i);
		        rect.setBorder(Rectangle.BOX); // left, right, top, bottom border
		        rect.setBorderWidth(17); // a width of 5 user units
		        rect.setBorderColor(BaseColor.BLUE); // a red border
		        rect.setUseVariableBorders(true); 
		        pagecontent.rectangle(rect);
		        
		        rect = pdfReader.getPageSize(i);
		        rect.setBorder(Rectangle.BOX); // left, right, top, bottom border
		        rect.setBorderWidth(14); // a width of 5 user units
		        rect.setBorderColor(BaseColor.WHITE); // a red border
		        rect.setUseVariableBorders(true); 
		        pagecontent.rectangle(rect);
		      
		        }
		        stamper.close();
		        reader.close();
		        scheduleReport.setContents(pdfBaos.toByteArray());
		        
		        byteSchedule = pdfBaos.toByteArray();
				} catch (FileNotFoundException e1) {
					// TODO Auto-generated catch block
					//e1.printStackTrace();
				} catch (DocumentException e1) {
					// TODO Auto-generated catch block
					//e1.printStackTrace();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					//e1.printStackTrace();
				}
			    
			  msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 DataSource dataSource = new ByteArrayDataSource(byteSchedule, "application/pdf");
			 MimeBodyPart attachPart = new MimeBodyPart();
			 attachPart.setDataHandler(new DataHandler(dataSource));
			 
			 attachPart.setFileName(filename);
			 multipart.addBodyPart(attachPart);
			  is = getClass().getResourceAsStream("/templates/AppealsBoardPracticesandProceduresJuly1.pdf");
			
			 byteSchedule = new byte[is.available()];
	            is.read(byteSchedule);
	            is.close();
			  
			  msg.setSentDate(new Date());
			
			  dataSource = new ByteArrayDataSource(byteSchedule, "application/pdf");
			  attachPart = new MimeBodyPart();
			 attachPart.setDataHandler(new DataHandler(dataSource));
			 attachPart.setFileName("Appeals Board Practices and Procedures July 1.pdf");
			 multipart.addBodyPart(attachPart);
		      
			
	       
	       
	       
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer2.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return scheduleReport;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	

	public ScheduleReport generateOralArgumentVelocityPdf(String subject, ScheduleReport scheduleReport, String webroot) throws ApplicationException {
		try {
			
			// Set the host smtp address
			/*String secureSubject = subject+" [secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[0];
			for (int i = 0; i < toEmail.size(); i++) {
				addressTo[i] = new InternetAddress(toEmail.get(i), false);
			}
			
			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);*/
			
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
			
		
			hTemplateVariables.put("scheduleReport", scheduleReport);
			hTemplateVariables.put("generateDocketInfo", scheduleReport.getGenerateDocketInfo());

			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);

			
			String imageLocationJudge1 = webroot + "img/timothy_judge.jpg";
			hTemplateVariables.put("imageLocationJudge1", imageLocationJudge1);
			
			String imageLocationJudge2 = webroot + "img/marshall_judge.jpg";
			hTemplateVariables.put("imageLocationJudge2", imageLocationJudge2);
			
			String imageLocationJudge3 = webroot + "img/david_judge.jpg";
			hTemplateVariables.put("imageLocationJudge3", imageLocationJudge3);
			
			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
			Template t = velocityEngine.getTemplate( "/templates/oralArgumentSchedule.vm" );
			StringWriter writer = new StringWriter();
			t.merge( hTemplateVariables, writer );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writer.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/oralArgumentScheduleTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			/*Template tEmail = velocityEngine.getTemplate( "/templates/oralArgumentScheduleEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices1 = RuntimeSingleton.getRuntimeServices();
			StringReader reader1 = new StringReader(writerEmail.toString());
			SimpleNode node1 = runtimeServices1.parse(reader1, "/templates/oralArgumentScheduleEmailTemp.vm");
			Template template1 = new Template();
			template1.setRuntimeServices(runtimeServices);
			template1.setData(node1);
			template1.initDocument();*/
			
			/*StringWriter writer2 = new StringWriter();
			template1.merge( hTemplateVariables, writer2 );
		
			msg.setContent(writer2.toString(), "text/html");*/
			String filename = "";
			
			filename =  "Docket for "+ scheduleReport.getGenerateDocketInfo().getOralArgumentDate()+".pdf";
		
			  ByteArrayOutputStream baos = new ByteArrayOutputStream();
		 
			    Document document = new Document();
			      PdfWriter pdfWriter = PdfWriter.getInstance(document, baos);	
			      document.open();
			    
			    InputStream is = new ByteArrayInputStream(writer1.toString().getBytes());
			    GenerateDocketInfo generateDocketInfo = scheduleReport.getGenerateDocketInfo();
			    
			    
			    XMLWorkerHelper.getInstance().parseXHtml(pdfWriter, document, is);
			    
			    document.close();
			
			   byte[] byteSchedule = baos.toByteArray();
			    scheduleReport.setContents(byteSchedule);
			  
			 /*Multipart multipart = new MimeMultipart();*/
			 DataSource dataSource = new ByteArrayDataSource(byteSchedule, "application/pdf");
			 MimeBodyPart attachPart = new MimeBodyPart();
			 attachPart.setDataHandler(new DataHandler(dataSource));
			 
			 attachPart.setFileName(filename);
			/* multipart.addBodyPart(attachPart);
			  is = getClass().getResourceAsStream("/templates/AppealsBoardPracticesandProceduresJuly1.pdf");
			
			 byteSchedule = new byte[is.available()];
	            is.read(byteSchedule);
	            is.close();*/
			  
			 
			
			  //dataSource = new ByteArrayDataSource(byteSchedule, "application/pdf");
			 /* attachPart = new MimeBodyPart();
			 attachPart.setDataHandler(new DataHandler(dataSource));
			 attachPart.setFileName("Appeals Board Practices and Procedures July 1.pdf");
			 multipart.addBodyPart(attachPart);*/
		      
			
	       
	       
	       
	        
	       /* MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer2.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);*/
			return scheduleReport;
		} catch (Exception e) {
			/*log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());*/
		}
		return scheduleReport;
	}
	
	public static boolean sendFileUploadVelocityEmail(String toEmail, String subject, Attachment attachment, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("attachment", attachment);
			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();

			Template tEmail = velocityEngine.getTemplate( "/templates/fileUploadNotificationEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
		
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/fileUploadNotificationTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			msg.setContent(writer1.toString(), "text/html");
			
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer1.toString(), "text/html");
	   
	        // sets the multi-part as e-mail's content
	     
			Transport.send(msg);
			log.info("Email with subject " + subject + " was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	public static boolean sendFileUploadMotionEmail(String toEmail, String subject, ABMotion abMotion, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("abMotion", abMotion);

			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();

			Template tEmail = velocityEngine.getTemplate( "/templates/motionFileUploadNotificationEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
		
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/motionFileUploadNotificationTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			msg.setContent(writer1.toString(), "text/html");
			
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer1.toString(), "text/html");
	   
	        // sets the multi-part as e-mail's content
	     
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	
	public static boolean sendFileUploadMotionBriefEmail(String toEmail, String subject, ABMotionBrief abMotionBrief, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("abMotionBrief", abMotionBrief);

			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();

			Template tEmail = velocityEngine.getTemplate( "/templates/motionBriefFileUploadNotificationEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
		
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/motionBriefFileUploadNotificationTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			msg.setContent(writer1.toString(), "text/html");
			
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer1.toString(), "text/html");
	   
	        // sets the multi-part as e-mail's content
	     
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	public static boolean sendScheduleReminderNotificationEmail(ScheduleReport scheduleReport,String toEmail, String subject, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			/*String secureSubject = subject + "" + scheduleReport.getSchedule().getClaim().getEmployee().getLastName() + " " + scheduleReport.getSchedule().getClaim().getEmployee().getFirstName()
			   		+ ", "
					   +scheduleReport.getSchedule().getClaim().getDocketNo() + ", has a " + 
					   scheduleReport.getSchedule().getSchedulesubTypeDescription() +"  " +scheduleReport.getSchedule().getHearingTypeDescription() 
					   + " that will occur "+ scheduleReport.getSchedule().getHearingModeDescription() + ". Click on this link for the file :"
					   		+ " http://wc-test.tn.gov/TNComp/index.html#/court/court-detail/"+scheduleReport.getSchedule().getClaim().getClaimId()+"&"+"   [secure email]"; */
			String judgeName= "";
			if(scheduleReport.getSchedule().getClaim().getTrialCtAssignedJudge() != null) {
				String tcJudgeLastName = scheduleReport.getSchedule().getClaim().getTrialCtAssignedJudgeName().split(" ")[1];
				judgeName = "Judge " + tcJudgeLastName;
			} else {
				judgeName = "Court";
			}
			
			String secureSubject = subject + ", Docket No. " + scheduleReport.getSchedule().getClaim().getDocketNo() +" ("+ judgeName +") [secure email]"; 
			
			
			
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			Schedule schedule = scheduleReport.getSchedule();
			String docketNo = scheduleReport.getSchedule().getClaim().getDocketNo();
			String employeeName = scheduleReport.getSchedule().getClaim().getEmployee().getLastName() + " " + scheduleReport.getSchedule().getClaim().getEmployee().getFirstName();
			
			String scheduleDate = schedule.getScheduleTime();
			String scheduleLocation = schedule.getPhoneLocation();
			String locationDescription = schedule.getLocationDescription();
			String hearingMode ="";
			if(schedule.getHearingMode().equalsIgnoreCase("1")) {
				hearingMode = "via Telephone Call";
			} else if (schedule.getHearingMode().equalsIgnoreCase("2")) {
				hearingMode = "in Person";
			} else if (schedule.getHearingMode().equalsIgnoreCase("3")) {
				hearingMode = "File Review";
			} else if (schedule.getHearingMode().equalsIgnoreCase("4")) {
				hearingMode = "No Action";
			}
			String hearingType = schedule.getHearingTypeDescription();
			String hearingSubType = schedule.getSchedulesubTypeDescription();
			String scheduleTimeZone = schedule.getTimeZone();
			
			SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy");
			if(schedule.getHearingMode().equalsIgnoreCase("1") || schedule.getHearingMode().equalsIgnoreCase("2")) {
				Calendar calSchd = Calendar.getInstance();
				try {
					if(schedule.getHearingDate()!=null)
						calSchd.setTime(formatter.parse(schedule.getHearingDate()));
				} catch (ParseException e1) {
					// TODO Auto-generated catch block
					//e1.printStackTrace();
				}
				int daySchd = calSchd.get(Calendar.DATE);
				String monthSchd = calSchd.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault());
				int yearSchd = calSchd.get(Calendar.YEAR); 
				String currDateStringSchd = monthSchd +" "+daySchd  + ", " + yearSchd;
				scheduleReport.setScheduleTimeString(currDateStringSchd + " at " + schedule.getHearingTimeFrom());// + " - " + schedule.getHearingTimeTo());		
			}
			
			String scheduleTimeString =scheduleReport.getScheduleTimeString();
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
			hTemplateVariables.put("schedule", schedule);
			hTemplateVariables.put("scheduleDate", scheduleDate);
			hTemplateVariables.put("scheduleLocation", scheduleLocation);
			hTemplateVariables.put("hearingMode", hearingMode);
			hTemplateVariables.put("hearingType", hearingType);
			hTemplateVariables.put("hearingSubType", hearingSubType);
			hTemplateVariables.put("docketNo", docketNo);
			hTemplateVariables.put("employeeName", employeeName);
			hTemplateVariables.put("scheduleTimeString", scheduleTimeString);
			hTemplateVariables.put("scheduleTimeZone", scheduleTimeZone);
			hTemplateVariables.put("locationDescription", locationDescription);

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
			StringWriter writerEmail = null;
/*			if(schedule.getHearingMode().equalsIgnoreCase("1") || schedule.getHearingMode().equalsIgnoreCase("2")) {
*/				Template tEmail = velocityEngine.getTemplate( "/templates/scheduleReminderNotificationEmail.vm" );
				writerEmail = new StringWriter();
				tEmail.merge( hTemplateVariables, writerEmail );
			/*} else {
				Template tEmail = velocityEngine.getTemplate( "/templates/scheduleReminderNotificationEmailFileReview.vm" );
				writerEmail = new StringWriter();
				tEmail.merge( hTemplateVariables, writerEmail );
			}*/
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/scheduleReminderNotificationEmailTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();	
			
			msg.setContent(writerEmail.toString(), "text/html");
			
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writerEmail.toString(), "text/html");
	   
	        // sets the multi-part as e-mail's content
	     
			Transport.send(msg);
			log.info("Email with subject " + subject + " was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	public static boolean sendDCNVelocityEmail(String toEmail, String subject, Claim claim, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("claim", claim);

		
			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		
			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();

			Template tEmail = velocityEngine.getTemplate( "/templates/sendDCNNotificationEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/sendDCNNotificationEmailTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
		
			msg.setContent(writer1.toString(), "text/html");
		
			  MimeBodyPart textBodyPart = new MimeBodyPart();
			  textBodyPart.setContent(writer1.toString(), "text/html");
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer1.toString(), "text/html");
	    
	        DataSource dataSource = new ByteArrayDataSource(claim.getDcnbyteArray(), "application/pdf");
	     
	        messageBodyPart.setDataHandler(new DataHandler(dataSource));
	        messageBodyPart.setFileName("DCNReport.pdf");

	        MimeMultipart mimeMultipart = new MimeMultipart();
	       
	        mimeMultipart.addBodyPart(messageBodyPart);
	       
	        mimeMultipart.addBodyPart(textBodyPart);
	        
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	mimeMultipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	   
	        // sets the multi-part as e-mail's content
	        msg.setContent(mimeMultipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	
	 public static void sendMeetingInvite(Schedule schedule, String mediatorEmail, String tcJudgeEmail, String webroot) throws ApplicationException { 
		  try {
		 
		   //String to = "@tn.gov"; //to internet address
		   Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
		   // Define message 
			//mediatorEmail = "@tn.gov";
			//tcJudgeEmail = "@tn.gov";
		String sendTo = tcJudgeEmail + ";";//"@tn.gov;"//mediatorEmail + ";" +
			//String sendTo = "@tn.gov";
		InternetAddress[] addressTo = new InternetAddress[1];
		//addressTo[0] = new InternetAddress(mediatorEmail, false);
		addressTo[0] = new InternetAddress(tcJudgeEmail, false);
		
		  log.info("Meeting invite was being sent to " + tcJudgeEmail + " or " + addressTo[0] + " also.");

		if(StringUtils.isNotEmpty(schedule.getConferenceRoomEmail())){
			addressTo = new InternetAddress[2];
			//addressTo[0] = new InternetAddress(mediatorEmail, false);
			addressTo[0] = new InternetAddress(tcJudgeEmail, false);
			addressTo[1] = new InternetAddress(schedule.getConferenceRoomEmail(), false);
			  log.info("Meeting invite was being sent to " + tcJudgeEmail + " or " + addressTo[0] +" and " + addressTo[1] + " also.");
		}
			
		   MimeMessage message = new MimeMessage(session);
		   
		   message.addHeaderLine("method=REQUEST");
		   message.addHeaderLine("charset=UTF-8"); 
		   message.addHeaderLine("component=VEVENT"); 
		   InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
		   message.setFrom(addressFrom); 
		   message.addRecipients(Message.RecipientType.TO, addressTo); 
		   
		   String judgeName= "";
			if(schedule.getTrialCtAssignedJudge() != null) {
				String tcJudgeLastName = schedule.getTrialCtAssignedJudgeName().split(" ")[1];
				judgeName = "Judge " + tcJudgeLastName;
			} else {
				judgeName = "Court";
			}
			
		  // message.addRecipient(Message.RecipientType.TO, new InternetAddress("@tn.gov")); 
		   message.setSubject(schedule.getClaim().getEmployee().getLastName() + " " + schedule.getClaim().getEmployee().getFirstName() +
				  " - " + schedule.getSchedulesubTypeDescription() +"  " +schedule.getHearingTypeDescription() ); 
		   StringBuffer sb = new StringBuffer(); 
		   String description = "" + schedule.getClaim().getEmployee().getLastName() + " " + schedule.getClaim().getEmployee().getFirstName()
		   		+ ", "
		   +schedule.getClaim().getDocketNo() + ", has a " + 
				   schedule.getSchedulesubTypeDescription() +"  " +schedule.getHearingTypeDescription() 
		   + " that will occur "+ schedule.getHearingModeDescription() + ". Click on this link for the file: "
		   		+ webroot+"index.html#/court/court-detail/"+schedule.getClaim().getClaimId()+"& ";
		   /*" \n" + 
				   schedule.getHearingModeDescription(); + " for Hearing Type: " + 
		   schedule.getHearingTypeDescription() + " , Hearing Sub Type: " + 
				   schedule.getSchedulesubTypeDescription();*/
		   String schdTimeZone = "";
		  
		  // "UID:040000008200E00074C5B7101A82E00800000000002FF466CE3AC5010000000000000000100\n" +
		   //" 000004377FE5C37984842BF9440448399EB02\n" +
		   StringBuffer buffer = sb.append("BEGIN:VCALENDAR\n"+
		     "PRODID:-//Microsoft Corporation//Outlook 15.0 MIMEDIR//EN\n"+
		     "VERSION:2.0\n" +
		     "METHOD:REQUEST\n" + 
		     "BEGIN:VEVENT\n" +
		     "ATTENDEE;ROLE=REQ-PARTICIPANT;RSVP=TRUE:MAILTO:"+sendTo+"\n" + 
		     "ORGANIZER:MAILTO:"+ SYSTEM_EMAIL + "\n" + 
		     "DTSTART:"+schedule.getStartTimeFormatted()+"\n" + 
		     //"DTSTART;TZID="+schdTimeZone+":"+schedule.getStartTimeFormatted()+"\n" + 
		     "DTEND:"+schedule.getEndtimeFormatted()+"\n" +
		     //"DTEND;TZID="+schdTimeZone+":"+schedule.getEndtimeFormatted()+"\n" + 
		     "LOCATION:"+schedule.getLocationDescription()+" "+schedule.getConferenceDescription()+"\n" +
		     "STATUS:CONFIRMED\n"+
		     "TRANSP:OPAQUE\n" +
		     "SEQUENCE:0\n" +
		     "UID:"+(TnCompUtil.nullCheck(schedule.getUid()).equals("") ? (schedule.getClaimId()+""+schedule.getCreateDate().getTime()) : schedule.getUid())+"\n" +
		     "DTSTAMP:20180524T100000Z\n" + //"+(new Date()).getTime()+"
		     "CATEGORIES:Meeting\n" +
		     "DESCRIPTION:"+description+"\n" +
		     "SUMMARY:"+ message.getSubject() + " \n" + 
		     "PRIORITY:1\n" +
		     "CLASS:PUBLIC\n" + 
		     "BEGIN:VALARM\n" + 
		     "TRIGGER:PT1440M\n" +
		     "ACTION:DISPLAY\n" + 
		     "DESCRIPTION:Reminder\n" +
		     "END:VALARM\n" +
		     "END:VEVENT\n" +
		   "END:VCALENDAR");  // Create the message part
		   BodyPart messageBodyPart = new MimeBodyPart(); 
		   // Fill the message  
		   messageBodyPart.setHeader("Content-Class", "urn:content-classes:calendarmessage");
		   messageBodyPart.setHeader("Content-ID","calendar_message"); 
		   messageBodyPart.setDataHandler(new DataHandler( new ByteArrayDataSource(buffer.toString(), "text/calendar;method=REQUEST")));//very important
		   //messageBodyPart.setContent(buffer.toString(), "text/calendar");
		   
		   // Create a Multipart  
		   Multipart multipart = new MimeMultipart();  
		   // Add part one 
		   multipart.addBodyPart(messageBodyPart);    
		   
		   /*messageBodyPart = new MimeBodyPart();*/ 
		   
		   /*String filename = "test calendar.vcs"; 
		   messageBodyPart.setFileName(filename); 
		   messageBodyPart.setContent(buffer.toString(), "text/plain"); 

		   // Add part two 
		   multipart.addBodyPart(messageBodyPart); */
		   
		   // Put parts in message
		   message.setContent(multipart);  
		   // send message 
		  Transport.send(message);
		  log.info("Meeting invite was sent to " + tcJudgeEmail + " , or  " + addressTo[0]);
		  } catch (MessagingException me) {
		   //me.printStackTrace(); 
			log.error("Error while sending email to " + me.getMessage());
		   throw new ApplicationException("Error while sending email  - " + me.getMessage());
		  } catch (Exception ex) {
		   //ex.printStackTrace(); 
			log.error("Error while sending email to " + ex.getMessage());
			throw new ApplicationException("Error while sending email  - " + ex.getMessage());
		  } 
		 } 
	 
	 public static void sendCancelMeetingInvite(Schedule schedule, String mediatorEmail, String tcJudgeEmail, String webroot) throws ApplicationException { 
		  try {
		 
		   //String to = "@tn.gov"; //to internet address
		   Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
		   // Define message 
			//mediatorEmail = "@tn.gov";
			//tcJudgeEmail = "@tn.gov";
		String sendTo = tcJudgeEmail + ";";//"@tn.gov;"//mediatorEmail + ";" +
			//String sendTo = "@tn.gov";
		InternetAddress[] addressTo = new InternetAddress[1];
		//addressTo[0] = new InternetAddress(mediatorEmail, false);
		addressTo[0] = new InternetAddress(tcJudgeEmail, false);
		
		  log.info("Meeting cancel invite was being sent to " + tcJudgeEmail + " or " + addressTo[0] + " also.");

		if(StringUtils.isNotEmpty(schedule.getConferenceRoomEmail())){
			addressTo = new InternetAddress[2];
			//addressTo[0] = new InternetAddress(mediatorEmail, false);
			addressTo[0] = new InternetAddress(tcJudgeEmail, false);
			addressTo[1] = new InternetAddress(schedule.getConferenceRoomEmail(), false);
			  log.info("Meeting cancel invite was being sent to " + tcJudgeEmail + " or " + addressTo[0] +" and " + addressTo[1] + " also.");
		}
			
		   MimeMessage message = new MimeMessage(session);
		   
		   message.addHeaderLine("method=REQUEST");
		   message.addHeaderLine("charset=UTF-8"); 
		   message.addHeaderLine("component=VEVENT"); 
		   InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
		   message.setFrom(addressFrom); 
		   message.addRecipients(Message.RecipientType.TO, addressTo); 
		   
		   String judgeName= "";
			if(schedule.getClaim().getTrialCtAssignedJudge() != null) {
				String tcJudgeLastName = schedule.getClaim().getTrialCtAssignedJudgeName().split(" ")[1];
				judgeName = "Judge " + tcJudgeLastName;
			} else {
				judgeName = "Court";
			}
			
		  // message.addRecipient(Message.RecipientType.TO, new InternetAddress("@tn.gov")); 
		   message.setSubject(schedule.getClaim().getEmployee().getLastName() + " " + schedule.getClaim().getEmployee().getFirstName() +
				  " - " + schedule.getSchedulesubTypeDescription() +"  " +schedule.getHearingTypeDescription() +" - CANCELLED"); 
		   StringBuffer sb = new StringBuffer(); 
		   String description = "" + schedule.getClaim().getEmployee().getLastName() + " " + schedule.getClaim().getEmployee().getFirstName()
		   		+ ", "
		   +schedule.getClaim().getDocketNo() + ", has a " + 
				   schedule.getSchedulesubTypeDescription() +"  " +schedule.getHearingTypeDescription() 
		   + " that was supposed to occur "+ schedule.getHearingModeDescription() + " is CANCELLED. Click on this link for the file: "
		   		+ webroot+"index.html#/court/court-detail/"+schedule.getClaim().getClaimId()+"& ";
		   /*" \n" + 
				   schedule.getHearingModeDescription(); + " for Hearing Type: " + 
		   schedule.getHearingTypeDescription() + " , Hearing Sub Type: " + 
				   schedule.getSchedulesubTypeDescription();*/
		   String schdTimeZone = "";
		  
		  // "UID:040000008200E00074C5B7101A82E00800000000002FF466CE3AC5010000000000000000100\n" +
		   //" 000004377FE5C37984842BF9440448399EB02\n" +
		   StringBuffer buffer = sb.append("BEGIN:VCALENDAR\n"+
		     "PRODID:-//Microsoft Corporation//Outlook 15.0 MIMEDIR//EN\n"+
		     "VERSION:2.0\n" +
		     "METHOD:CANCEL\n" + 
		     "BEGIN:VEVENT\n" +
		     "ATTENDEE;ROLE=REQ-PARTICIPANT;RSVP=TRUE:MAILTO:"+sendTo+"\n" + 
		     "ORGANIZER:MAILTO:" + SYSTEM_EMAIL + "\n" + 
		     "DTSTART:"+schedule.getStartTimeFormatted()+"\n" + 
		     //"DTSTART;TZID="+schdTimeZone+":"+schedule.getStartTimeFormatted()+"\n" + 
		     "DTEND:"+schedule.getEndtimeFormatted()+"\n" +
		     //"DTEND;TZID="+schdTimeZone+":"+schedule.getEndtimeFormatted()+"\n" + 
		     "LOCATION:"+schedule.getLocationDescription()+" "+schedule.getConferenceDescription()+"\n" +
		     "STATUS:CANCELLED\n"+
		     "TRANSP:OPAQUE\n" +
		     "SEQUENCE:0\n" +
		     "UID:"+(TnCompUtil.nullCheck(schedule.getUid()).equals("") ? (schedule.getClaimId()+""+schedule.getCreateDate().getTime()) : schedule.getUid())+"\n" +
		     "DTSTAMP:20180524T100000Z\n" + //"+(new Date()).getTime()+"20180524T100000Z
		     "CATEGORIES:Meeting\n" +
		     "DESCRIPTION:"+description+"\n" +
		     "SUMMARY:"+ message.getSubject() + " \n" + 
		     "PRIORITY:1\n" +
		     "CLASS:PUBLIC\n" + 
		     "BEGIN:VALARM\n" + 
		     "TRIGGER:PT1440M\n" +
		     "ACTION:DISPLAY\n" + 
		     "DESCRIPTION:Reminder\n" +
		     "END:VALARM\n" +
		     "END:VEVENT\n" +
		   "END:VCALENDAR");  // Create the message part
		   BodyPart messageBodyPart = new MimeBodyPart(); 
		   // Fill the message  
		   messageBodyPart.setHeader("Content-Class", "urn:content-classes:calendarmessage");
		   messageBodyPart.setHeader("Content-ID","calendar_message"); 
		   messageBodyPart.setDataHandler(new DataHandler( new ByteArrayDataSource(buffer.toString(), "text/calendar;method=REQUEST")));//very important
		   //messageBodyPart.setContent(buffer.toString(), "text/calendar");
		   
		   // Create a Multipart  
		   Multipart multipart = new MimeMultipart();  
		   // Add part one 
		   multipart.addBodyPart(messageBodyPart);    
		   
		   /*messageBodyPart = new MimeBodyPart();*/ 
		   
		   /*String filename = "test calendar.vcs"; 
		   messageBodyPart.setFileName(filename); 
		   messageBodyPart.setContent(buffer.toString(), "text/plain"); 

		   // Add part two 
		   multipart.addBodyPart(messageBodyPart); */
		   
		   // Put parts in message
		   message.setContent(multipart);  
		   // send message 
		  Transport.send(message);
		  log.info("Meeting cancel invite was sent to " + tcJudgeEmail + " , or  " + addressTo[0]);
		  } catch (MessagingException me) {
		   //me.printStackTrace(); 
			log.error("Error while sending email to " + me.getMessage());
		   throw new ApplicationException("Error while sending cancel email  - " + me.getMessage());
		  } catch (Exception ex) {
		   //ex.printStackTrace(); 
			log.error("Error while sending email to " + ex.getMessage());
			throw new ApplicationException("Error while sending cancel email  - " + ex.getMessage());
		  } 
		 } 
	
	public static boolean sendDCNAIVelocityEmail(String toEmail, String subject, Claim claim, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[1];
			addressTo[0] = new InternetAddress(toEmail, false);
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			
			
		
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
		
			hTemplateVariables.put("claim", claim);

			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
		

			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
		
			Template tEmail = velocityEngine.getTemplate( "/templates/sendDCNAINotificationEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
		

			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writerEmail.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/sendDCNAINotificationEmailTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			
			msg.setContent(writer1.toString(), "text/html");
		
			  MimeBodyPart textBodyPart = new MimeBodyPart();
			  textBodyPart.setContent(writer1.toString(), "text/html");
	        
	     
	     
       	

       
	        DataSource dataSource = new ByteArrayDataSource(claim.getCombineReport(), "application/pdf");
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setDataHandler(new DataHandler(dataSource));
	        messageBodyPart.setFileName("DCNReport.pdf");

	        MimeMultipart mimeMultipart = new MimeMultipart();
	       
	        mimeMultipart.addBodyPart(messageBodyPart);
	       
	        mimeMultipart.addBodyPart(textBodyPart);
	        
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	mimeMultipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	        // sets the multi-part as e-mail's content
	        msg.setContent(mimeMultipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}
	public static ScheduleReport sendAvailablecheduleDates(List<String> toEmail, ScheduleReport scheduleReport, String webroot) throws ApplicationException {
		try {
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			int listSize = toEmail.size();
			InternetAddress[] addressTo = new InternetAddress[listSize];
			for(int i =0; i< listSize; i++) {
				addressTo[i] = new InternetAddress(toEmail.get(i), false);
			}
			
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();

			hTemplateVariables.put("scheduleReport", scheduleReport);

			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			//System.out.println(imageLocation);
			hTemplateVariables.put("tnSealImage", imageLocation);
			
			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
			log.info("setting up templates =============================== ");
			Template t = velocityEngine.getTemplate( "/templates/schedule.vm" );
			StringWriter writer = new StringWriter();
			t.merge( hTemplateVariables, writer );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writer.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/scheduleTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			Template tEmail = velocityEngine.getTemplate( "/templates/scheduleEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices1 = RuntimeSingleton.getRuntimeServices();
			StringReader reader1 = new StringReader(writerEmail.toString());
			SimpleNode node1 = runtimeServices1.parse(reader1, "/templates/scheduleEmailTemp.vm");
			Template template1 = new Template();
			template1.setRuntimeServices(runtimeServices);
			template1.setData(node1);
			template1.initDocument();
			
			StringWriter writer2 = new StringWriter();
			template1.merge( hTemplateVariables, writer2 );
		
			msg.setContent(writer2.toString(), "text/html");
			String filename = "testme Notice.pdf";
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
		 
			Document document = new Document();
			PdfWriter pdfWriter = PdfWriter.getInstance(document, baos);	
			document.open();
			    
			InputStream is = new ByteArrayInputStream(writer1.toString().getBytes());
			
			XMLWorkerHelper.getInstance().parseXHtml(pdfWriter, document, is);
			document.close();
		
			byte[] byteSchedule = baos.toByteArray();
			
			scheduleReport.setContents(byteSchedule);
			    
			msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 DataSource dataSource = new ByteArrayDataSource(byteSchedule, "application/pdf");
			 MimeBodyPart attachPart = new MimeBodyPart();
			 attachPart.setDataHandler(new DataHandler(dataSource));
			 attachPart.setFileName(filename);
			 multipart.addBodyPart(attachPart);
		      
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
			log.info(" ====================================== ");
			log.info("writer2.toString  ====== " + writer2.toString());
			log.info("-----------------------------");
			log.info("getHeader  ====== " + scheduleReport.getNotificationTemplateEmail().getHeader());
			log.info("-----------------------------");
			log.info("getContent  ====== " + scheduleReport.getNotificationTemplateEmail().getContent());
			log.info("-----------------------------");
			log.info("getFooter  ====== " + scheduleReport.getNotificationTemplateEmail().getFooter());
			log.info("-----------------------------");
			log.info(" ====================================== ");
	        messageBodyPart.setContent(writer2.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			log.info("Email with subject  ====== " + subject + "was sent to " + toEmail);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return scheduleReport;
			// return scheduling;
		} catch (Exception e) {
			log.error("Error while sending email to ", e);
			throw new ApplicationException("Error while sending email to "+ " - " + e.getMessage());
		}
	}
	
	public static MostScheduleReport sendMostVelocityMail(List<String> toEmail, String subject, MostScheduleReport mostScheduleReport, Multipart multiPartDocuments, String webroot) throws ApplicationException {
		try {
			// Set the host smtp address
			String secureSubject = subject+"[secure email]"; 
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			int listSize = toEmail.size();
			InternetAddress[] addressTo = new InternetAddress[listSize];
			for(int i =0; i< listSize; i++) {
				addressTo[i] = new InternetAddress(toEmail.get(i), false);
			}
			
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			// Setting the Subject and Content Type
			msg.setSubject(secureSubject);
			
			VelocityEngine velocityEngine = new VelocityEngine();
			VelocityContext hTemplateVariables = new VelocityContext();
			if(null != mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimantMiddleInitial()){
				mostScheduleReport.getMostNotification().getWorklistFormEntry().setClaimantMiddleInitial(" ");
			}
		
		
			hTemplateVariables.put("mostScheduleReport", mostScheduleReport);

			String imageLocation = webroot + "img/TN_seal_tn-small.gif";
			hTemplateVariables.put("tnSealImage", imageLocation);
			
			velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
			velocityEngine.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
			velocityEngine.init();
			Template t = velocityEngine.getTemplate( "/templates/mostSchedule.vm" );
			StringWriter writer = new StringWriter();
			t.merge( hTemplateVariables, writer );
			
			RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
			StringReader reader = new StringReader(writer.toString());
			SimpleNode node = runtimeServices.parse(reader, "/templates/mostScheduleTemp.vm");
			Template template = new Template();
			template.setRuntimeServices(runtimeServices);
			template.setData(node);
			template.initDocument();
			StringWriter writer1 = new StringWriter();
			template.merge( hTemplateVariables, writer1 );
			Template tEmail = velocityEngine.getTemplate( "/templates/mostScheduleEmail.vm" );
			StringWriter writerEmail = new StringWriter();
			tEmail.merge( hTemplateVariables, writerEmail );
			
			RuntimeServices runtimeServices1 = RuntimeSingleton.getRuntimeServices();
			StringReader reader1 = new StringReader(writerEmail.toString());
			SimpleNode node1 = runtimeServices1.parse(reader1, "/templates/mostScheduleEmailTemp.vm");
			Template template1 = new Template();
			template1.setRuntimeServices(runtimeServices);
			template1.setData(node1);
			template1.initDocument();
			
			StringWriter writer2 = new StringWriter();
			template1.merge( hTemplateVariables, writer2 );
		
			msg.setContent(writer2.toString(), "text/html");
			String filename = "";
			if(null != mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimantFirstName()){
				filename = mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimantFirstName();
			}else{
				filename = "";
			}
			if(null != mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimantMiddleInitial()){
				filename +=   " " + mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimantMiddleInitial();
			}else{
				filename += " ";
			}
			if(null != mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimantLastName()){
				filename +=   " " + mostScheduleReport.getMostNotification().getWorklistFormEntry().getClaimantLastName();
			}else{
				filename += " ";
			}
			//String filename = scheduleReport.getSchedule().getClaim().getEmployee().getFirstName() + "  "+  scheduleReport.getSchedule().getClaim().getEmployee().getMiddleInit() + " " +scheduleReport.getSchedule().getClaim().getEmployee().getLastName();
			
			filename =  filename+ " "+ " Notice.pdf";
		
			  ByteArrayOutputStream baos = new ByteArrayOutputStream();
		 
			    Document document = new Document();
			      PdfWriter pdfWriter = PdfWriter.getInstance(document,  	baos);	
			      document.open();
			    
			    InputStream is = new ByteArrayInputStream(writer1.toString().getBytes());
			    
			    XMLWorkerHelper.getInstance().parseXHtml(pdfWriter, document, is);
			    document.close();
			
			   byte[] byteSchedule = baos.toByteArray();
			   
			   mostScheduleReport.setContents(byteSchedule);
			    
			  msg.setSentDate(new Date());
			 Multipart multipart = new MimeMultipart();
			 DataSource dataSource = new ByteArrayDataSource(byteSchedule, "application/pdf");
			 MimeBodyPart attachPart = new MimeBodyPart();
			 attachPart.setDataHandler(new DataHandler(dataSource));
			 attachPart.setFileName(filename);
			 multipart.addBodyPart(attachPart);
		      
			
	       
	        for(int i=0;i< (multiPartDocuments.getCount());i++){
	        	multipart.addBodyPart(multiPartDocuments.getBodyPart(i));
	        }
	        
	       
	        
	        MimeBodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setContent(writer2.toString(), "text/html");
	        multipart.addBodyPart(messageBodyPart);
	        // sets the multi-part as e-mail's content
	        msg.setContent(multipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + toEmail);
			return mostScheduleReport;
		} catch (Exception e) {
			log.error("Error while sending email to " + toEmail, e);
			throw new ApplicationException("Error while sending email to " + toEmail + " - " + e.getMessage());
		}
	}

	public static boolean sendEmail(List<String> toEmails, String subject, String body) throws ApplicationException {
		try {
			// Set the host smtp address
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST);
			Session session = Session.getDefaultInstance(props, null);
			// create a message
			Message msg = new MimeMessage(session);
			// set the from and to address
			InternetAddress addressFrom = new InternetAddress(SYSTEM_EMAIL);
			msg.setFrom(addressFrom);

			InternetAddress[] addressTo = new InternetAddress[toEmails.size()];
			for (int nthEmail = 0; nthEmail < toEmails.size(); nthEmail++) {
				addressTo[nthEmail] = new InternetAddress(toEmails.get(nthEmail), false);
			}
			msg.setRecipients(Message.RecipientType.TO, addressTo);
			msg.setRecipient(Message.RecipientType.BCC, addressFrom);
			// Setting the Subject and Content Type
			msg.setSubject(subject);

			MimeBodyPart textBodyPart = new MimeBodyPart();
			textBodyPart.setContent(body, "text/html");

			MimeMultipart mimeMultipart = new MimeMultipart();
			mimeMultipart.addBodyPart(textBodyPart);

			// sets the multi-part as e-mail's content
			msg.setContent(mimeMultipart);
			Transport.send(msg);
			log.info("Email with subject " + subject + "was sent to " + String.join(", ", toEmails));
			return true;
		} catch (Exception e) {
			log.error("Error while sending email to " + String.join(", ", toEmails), e);
		}
		return false;
	}
}
