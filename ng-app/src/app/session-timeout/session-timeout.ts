import { Component } from '@angular/core';
import { SessionService } from '../session-service';
import { NgIf } from '@angular/common';
@Component({
  selector: 'app-session-timeout',
  standalone: true,
  imports: [NgIf],
  templateUrl: './session-timeout.html',
  styleUrl: './session-timeout.css'
})
export class SessionTimeout {
	countdown: number = 60;
	isVisible: boolean = false;
	
	constructor(private sessionService: SessionService){}
	ngOnInit(): void {
		this.sessionService.showModal$.subscribe(flag => this.isVisible = flag);
		this.sessionService.countdown$.subscribe(count => this.countdown = count);
	}
	extendSession(){
		console.log("user extend clicked");
		this.sessionService.extendSession();
	}
	endSession(){
		console.log("user end session clickec");
		this.sessionService.endSession();
	}

}
