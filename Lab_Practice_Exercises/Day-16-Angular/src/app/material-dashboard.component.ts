import {Component,inject} from "@angular/core";
import {CommonModule} from "@angular/common";
import {MatToolbarModule} from "@angular/material/toolbar";
import {MatSidenavModule} from "@angular/material/sidenav";
import {MatTableModule,MatTableDataSource} from "@angular/material/table";
import {MatPaginatorModule} from "@angular/material/paginator";
import {MatSortModule} from "@angular/material/sort";
import {MatFormFieldModule} from "@angular/material/form-field";
import {MatInputModule} from "@angular/material/input";
import {MatButtonModule} from "@angular/material/button";
import {MatDialog,MatDialogModule} from "@angular/material/dialog";
import {Student} from "./student";
import {StudentService} from "./student.service";

@Component({standalone:true,imports:[CommonModule,MatButtonModule],template:`<h2>Student information</h2><p>Student records are shown in the dashboard table.</p><button mat-button mat-dialog-close>Close</button>`})
export class StudentInfoDialogComponent{}

@Component({standalone:true,imports:[CommonModule,MatToolbarModule,MatSidenavModule,MatTableModule,MatPaginatorModule,MatSortModule,MatFormFieldModule,MatInputModule,MatButtonModule,MatDialogModule],
template:`
<mat-toolbar color="primary">Student Management Dashboard</mat-toolbar>
<mat-sidenav-container class="layout">
 <mat-sidenav mode="side" opened><h3>Navigation</h3><p>Dashboard</p><p>Students</p><p>Reports</p></mat-sidenav>
 <mat-sidenav-content>
  <h2>Students</h2>
  <mat-form-field><mat-label>Filter students</mat-label><input matInput (keyup)="applyFilter($event)" placeholder="Name or department"></mat-form-field>
  <button mat-raised-button color="primary" (click)="openInfo()">Open details dialog</button>
  <table mat-table [dataSource]="dataSource" matSort>
   <ng-container matColumnDef="studentId"><th mat-header-cell *matHeaderCellDef mat-sort-header>ID</th><td mat-cell *matCellDef="let row">{{row.studentId}}</td></ng-container>
   <ng-container matColumnDef="studentName"><th mat-header-cell *matHeaderCellDef mat-sort-header>Name</th><td mat-cell *matCellDef="let row">{{row.studentName}}</td></ng-container>
   <ng-container matColumnDef="department"><th mat-header-cell *matHeaderCellDef mat-sort-header>Department</th><td mat-cell *matCellDef="let row">{{row.department}}</td></ng-container>
   <ng-container matColumnDef="marks"><th mat-header-cell *matHeaderCellDef mat-sort-header>Marks</th><td mat-cell *matCellDef="let row">{{row.marks}}</td></ng-container>
   <tr mat-header-row *matHeaderRowDef="columns"></tr><tr mat-row *matRowDef="let row;columns:columns"></tr>
  </table>
  <mat-paginator [pageSize]="5" [pageSizeOptions]="[5,10,20]" showFirstLastButtons></mat-paginator>
 </mat-sidenav-content>
</mat-sidenav-container>`})
export class MaterialDashboardComponent {
 private dialog=inject(MatDialog);private service=inject(StudentService);
 columns=["studentId","studentName","department","marks"];
 dataSource=new MatTableDataSource<Student>(this.service.getDemoStudents());
 constructor(){this.service.getStudents().subscribe({next:data=>this.dataSource.data=data,error:()=>console.warn("Backend unavailable; demo rows retained.")});}
 applyFilter(event:Event){this.dataSource.filter=(event.target as HTMLInputElement).value.trim().toLowerCase();}
 openInfo(){this.dialog.open(StudentInfoDialogComponent);}
}
