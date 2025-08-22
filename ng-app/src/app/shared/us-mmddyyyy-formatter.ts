import { Injectable } from '@angular/core';
import { NgbDateParserFormatter, NgbDateStruct } from '@ng-bootstrap/ng-bootstrap';

function pad(n: number) { return String(n).padStart(2, '0'); }

@Injectable()
export class UsMmDdYyyyFormatter extends NgbDateParserFormatter {
  parse(value: string | null): NgbDateStruct | null {
    if (!value) return null;
    const [mm, dd, yyyy] = value.split(/[\/\-]/).map(Number);
    return (yyyy && mm && dd) ? { year: yyyy, month: mm, day: dd } : null;
  }
  format(date: NgbDateStruct | null): string {
    return date ? `${pad(date.month)}-${pad(date.day)}-${date.year}` : '';
  }
}
