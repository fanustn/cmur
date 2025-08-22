package com.tn.gov.mapper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.serial.SerialException;

import com.tn.gov.dao.UserDaoImpl;
import com.tn.gov.entity.NotificationTransactionEntity;
import com.tn.gov.entity.UserEntity;
import com.tn.gov.model.NotificationTransaction;
import com.tn.gov.model.User;

public class NotificationTransactionMapper {
	
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	
	public static NotificationTransaction notificationTransactionMapper(NotificationTransactionEntity notificationTransactionEntity){
		NotificationTransaction notificationTransaction=new NotificationTransaction();
    	if(null == notificationTransactionEntity){
    		return notificationTransaction;
    	}
    	notificationTransaction.setClaimId(notificationTransactionEntity.getClaimId());
    	notificationTransaction.setNoteTransId(notificationTransactionEntity.getNoteTranId());
    	notificationTransaction.setTransId(notificationTransactionEntity.getTranId());
    	notificationTransaction.setTransModule(notificationTransactionEntity.getTransModule());
    
    	notificationTransaction.setCreateBy(notificationTransactionEntity.getCreateBy());
    	notificationTransaction.setLastUpdateBy(notificationTransactionEntity.getLastUpdateBy());
    	notificationTransaction.setCreateDate(notificationTransactionEntity.getCreateDate());
    	notificationTransaction.setLastUpdateDate(notificationTransactionEntity.getLastUpdateDate());
		
		int blobLength;
		//try {
			//blobLength = (int) notificationTransactionEntity.getNoteTranSend().length();
			//notificationTransaction.setNoteTransaction(notificationTransactionEntity.getNoteTranSend().getBytes(1, blobLength));
			notificationTransaction.setNoteTransaction(notificationTransactionEntity.getNoteTranSend());
		/*} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}  */
		
    	return notificationTransaction;
    }
	

    public static NotificationTransactionEntity notificationTransactionEntityMapper(NotificationTransaction notificationTransaction) throws SerialException, SQLException{
    	NotificationTransactionEntity notificationTransactionEntity=new NotificationTransactionEntity();
    	if(null == notificationTransaction){
    		return notificationTransactionEntity;
    	}
    	notificationTransactionEntity.setClaimId(notificationTransaction.getClaimId());
    	notificationTransactionEntity.setNoteTranId(notificationTransaction.getNoteTransId());
    	notificationTransactionEntity.setTranId(notificationTransaction.getTransId());
    	notificationTransactionEntity.setTransModule(notificationTransaction.getTransModule());
    
    	notificationTransactionEntity.setCreateBy(notificationTransaction.getCreateBy());
    	notificationTransactionEntity.setLastUpdateBy(notificationTransaction.getLastUpdateBy());
    	notificationTransactionEntity.setCreateDate(notificationTransaction.getCreateDate());
    	notificationTransactionEntity.setLastUpdateDate(notificationTransaction.getLastUpdateDate());
		
	
		
		notificationTransaction.setNoteTransaction(notificationTransaction.getNoteTransaction());
    	
    
    	
    	return notificationTransactionEntity;
    }
    
    public static List<NotificationTransaction> notificationTransactionListMapper(List<NotificationTransactionEntity> notificationTransactionEntityList){
    	List<NotificationTransaction> notificationTransactions=new ArrayList<NotificationTransaction>();
    	for(NotificationTransactionEntity notificationTransationEntity : notificationTransactionEntityList){
    		notificationTransactions.add(notificationTransactionMapper(notificationTransationEntity));
    	}
    	return notificationTransactions;
    }

}
