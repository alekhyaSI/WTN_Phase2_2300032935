import {Component} from "@angular/core";import {RouterLink,RouterOutlet} from "@angular/router";
@Component({selector:"app-root",standalone:true,imports:[RouterLink,RouterOutlet],template:`<header><h2>WTN Student Management – Angular</h2><nav><a routerLink="/home">Home</a> | <a routerLink="/students">Students</a> | <a routerLink="/add-student">Add Student</a></nav></header><main><router-outlet/></main><footer>Angular lab</footer>`})
export class AppComponent{}
