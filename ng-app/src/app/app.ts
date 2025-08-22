import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { SessionTimeout } from './session-timeout/session-timeout';
import { SessionService } from './session-service';
import {TncompFooter} from './tncomp-footer/tncomp-footer';
import { TncompHeader } from './tncomp-header/tncomp-header';
import { Navbar } from './common/navbar/navbar';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, SessionTimeout, Navbar, TncompFooter, TncompHeader],
  standalone: true,
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected title = 'ng-app';
  
  constructor(private sessionService: SessionService){}
  
  ngOnInit():void{
	this.sessionService.startMonitoring()
	
  }
}
