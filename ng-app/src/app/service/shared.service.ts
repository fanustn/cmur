import { Injectable } from "@angular/core";
import {HttpClient, HttpErrorResponse } from "@angular/common/http";
import { catchError,throwError } from "rxjs";

@Injectable({
  providedIn: 'root'
})

export class SharedService {
//	to de deleted sample code
	private _currentUser= {name:'fanus'};
	constructor(private http: HttpClient){}
	
	get currentUser(){
		return this._currentUser
	}
	set currentUser(user: {name:string}){
		this._currentUser = user;
	}
	login(name: string){
		this._currentUser ={name}
	}
	logout (){
		this._currentUser = {name:''};
	}
//	to de deleted sample code
 
 stateMasterList() {
    return this.http.get('../empr/stateMasterList').pipe(catchError(this.handleError));
  };
 
 handleError(error: HttpErrorResponse) {
    return throwError(error.message);
  }

}