import { Component } from '@angular/core';

@Component({
  selector: 'app-tncomp-footer',
  standalone: true,
  imports: [],
  templateUrl: './tncomp-footer.html',
  styleUrl: './tncomp-footer.css'
})
export class TncompFooter {
displayYear: number = new Date().getFullYear();

	
}
