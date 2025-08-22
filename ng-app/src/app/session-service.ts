import { Injectable } from '@angular/core';
import { BehaviorSubject, timer,Subscription } from 'rxjs';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})

export class SessionService {
  constructor (private router: Router){}
  	
  private timeoutMinutes = 15;
  private warningSeconds = 60;
  private timeoutSub?:Subscription;
  private countdownSub?: Subscription;
  
  private _showModal = new BehaviorSubject<boolean>(false);
  showModal$ = this._showModal.asObservable();
  
  private _countdown = new BehaviorSubject<number>(this.warningSeconds);
  countdown$ = this._countdown.asObservable();

  startMonitoring(){
	/*this page should be eliminated and the session logout after API is sent to main TNCOMP */
	if(this.router.url=== '/login'){
		return;
	}
	
	this.resetTimer();
	['click','mouse','scroll', 'keydown'].forEach(event =>
	window.addEventListener(event, ()=>this.resetTimer())
	);
  }
  
  resetTimer(){
	if (this.timeoutSub)this.timeoutSub.unsubscribe();
	
	/* this is optionall for safety to clear the countdown */
	this._countdown.next(this.warningSeconds);
	
	const timeoutMs = (this.timeoutMinutes -1)*60*1000;
	
	this.timeoutSub = timer(timeoutMs).subscribe(()=> {
		console.log("user inactive showing modal");
		this._showModal.next(true);
		this.startCountdown();
	});
  }
  
  extendSession(){
	this._showModal.next(false);
		
	if(this.countdownSub){
		this.countdownSub.unsubscribe();
	}
	/* this is to clear the counting time to the original */
	this._countdown.next(this.warningSeconds);
	
	this.resetTimer();
  }
  
  
  endSession(){
	this.router.navigate(['/login']);
//	window.location.href = '/login';
  }
  
    private startCountdown(){
	
	let remaining = this.warningSeconds;
	this._countdown.next(remaining);
	
	if(this.countdownSub){
		this.countdownSub.unsubscribe();
	}
	this.countdownSub = timer(0,1000).subscribe(()=> {
		remaining -= 1;
		this._countdown.next(remaining);
		
	if (remaining<= 0){
		this.countdownSub?.unsubscribe();
		this.endSession();
	}	
	});

  }
  
  
  
/*  private startCountdown(){
	
	let remaining = this.warningSeconds;
	this._countdown.next(remaining);
	
	const sub = timer(0, 1000).subscribe(()=> {
		remaining -=1;
		this._countdown.next(remaining);
		if (remaining<= 0){
			sub.unsubscribe();
			this.endSession();
		}
	});
  }*/
}
