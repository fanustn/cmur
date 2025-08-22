import { Component,OnInit } from '@angular/core';
import {SharedService} from '../../service/shared.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css'
})
export class Navbar implements OnInit {
	Name: string = eval("window.TNAppName");
	TNAppName: string = ''; // to be deleted
	constructor(public sharedService:SharedService){}
	ngOnInit(): void{
		console.log('User:', this.sharedService.currentUser);
		this.TNAppName = 'TNCOMP'; // to be deleted
	}
	
}
