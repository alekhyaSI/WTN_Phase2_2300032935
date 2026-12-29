import {Injectable,inject} from "@angular/core";import {HttpClient} from "@angular/common/http";import {Observable,of} from "rxjs";import {Student} from "./student";
@Injectable({providedIn:"root"}) export class StudentService{
 private http=inject(HttpClient);private api="http://localhost:8080/students";
 private data:Student[]=[{studentId:1,studentName:"Asha",department:"CSE",email:"asha@example.com",marks:90},{studentId:2,studentName:"Ravi",department:"ECE",email:"ravi@example.com",marks:82}];
 getStudents():Observable<Student[]>{return this.http.get<Student[]>(this.api);}
 getStudentById(id:number):Observable<Student>{return this.http.get<Student>(`${this.api}/${id}`);}
 addStudent(s:Student):Observable<Student>{return this.http.post<Student>(this.api,s);}
 updateStudent(id:number,s:Student):Observable<Student>{return this.http.put<Student>(`${this.api}/${id}`,s);}
 deleteStudent(id:number):Observable<void>{return this.http.delete<void>(`${this.api}/${id}`);}
 getDemoStudents():Student[]{return this.data;}
}
