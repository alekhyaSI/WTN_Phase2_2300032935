import {Component,Input,Output,EventEmitter,OnInit,OnChanges,OnDestroy,SimpleChanges,inject} from "@angular/core";
import {CommonModule,DatePipe,DecimalPipe,CurrencyPipe,UpperCasePipe,LowerCasePipe} from "@angular/common";
import {FormsModule,ReactiveFormsModule,FormBuilder,Validators} from "@angular/forms";
import {ActivatedRoute,RouterLink} from "@angular/router";import {StudentService} from "./student.service";import {Student} from "./student";
@Component({standalone:true,imports:[CommonModule,RouterLink],template:`<h1>Welcome</h1><p>Angular Student Management System</p><p>{{today | date:'fullDate'}}</p>`})
export class HomeComponent{today=new Date();}
@Component({selector:"student-card",standalone:true,imports:[CommonModule],template:`<article><b>{{student.studentName | uppercase}}</b><p>{{student.department | lowercase}} · {{student.marks | number:'1.0-2'}}</p><button (click)="selected.emit(student)">Select</button></article>`})
export class StudentCardComponent{@Input({required:true}) student!:Student;@Output() selected=new EventEmitter<Student>();}
@Component({standalone:true,imports:[CommonModule,FormsModule,StudentCardComponent],template:`<h1>Students</h1><input [(ngModel)]="department" placeholder="Filter department"><p *ngIf="loading">Loading…</p><p *ngIf="error">{{error}}</p><student-card *ngFor="let s of filtered" [student]="s" (selected)="choose($event)"/><p *ngIf="selectedStudent">Selected: {{selectedStudent.studentName}}</p>`})
export class StudentComponent implements OnInit,OnDestroy{
 private service=inject(StudentService);students:Student[]=this.service.getDemoStudents();department="";loading=false;error="";selectedStudent?:Student;
 get filtered(){return this.students.filter(s=>!this.department||s.department.toLowerCase().includes(this.department.toLowerCase()));}
 ngOnInit(){this.loading=true;this.service.getStudents().subscribe({next:d=>this.students=d,error:()=>this.error="API unavailable; showing sample students.",complete:()=>this.loading=false});console.log("ngOnInit");}
 choose(s:Student){this.selectedStudent=s;} ngOnDestroy(){console.log("ngOnDestroy");}
}
@Component({standalone:true,imports:[CommonModule],template:`<h1>Student detail</h1><p>Student ID: {{id}}</p>`})
export class StudentDetailComponent{private route=inject(ActivatedRoute);id=this.route.snapshot.paramMap.get("id");}
@Component({standalone:true,imports:[CommonModule,FormsModule,ReactiveFormsModule],template:`<h1>Add Student</h1><form [formGroup]="form" (ngSubmit)="submit()"><input formControlName="studentName" placeholder="Student name"><input formControlName="department" placeholder="Department"><input formControlName="email" placeholder="Email"><input type="number" formControlName="marks" placeholder="Marks"><button [disabled]="form.invalid">Save</button></form><p>{{message}}</p>`})
export class AddStudentComponent{
 private fb=inject(FormBuilder);private service=inject(StudentService);message="";
 form=this.fb.group({studentName:["",[Validators.required,Validators.minLength(2)]],department:["",Validators.required],email:["",[Validators.required,Validators.email]],marks:[0,[Validators.min(0),Validators.max(100)]]});
 submit(){if(this.form.invalid)return;this.service.addStudent({...this.form.value,studentId:0} as Student).subscribe({next:()=>this.message="Student saved.",error:()=>this.message="Save failed. Check backend."});}
}
