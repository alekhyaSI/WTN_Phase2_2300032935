interface Identifiable { getSummary(): string; }
class Person { constructor(public name:string,public age:number){} introduce():string{return `${this.name}, age ${this.age}`;} }
class Student extends Person implements Identifiable {
 constructor(public rollNo:number,name:string,age:number,public department:string,public marks:number){super(name,age);}
 getSummary():string{return `${this.rollNo}: ${this.name} | ${this.department} | ${this.marks}`;}
}
const students:Student[]=[
 new Student(101,"Asha",20,"CSE",90),
 new Student(102,"Ravi",21,"ECE",82),
 new Student(103,"Meera",20,"IT",88)
];
const department="CSE";
for(const student of students){if(student.marks>=40)console.log(student.getSummary());}
console.log("CSE students:",students.filter(s=>s.department===department).length);
function average(values:number[]):number{return values.reduce((a,b)=>a+b,0)/values.length;}
console.log("Average marks:",average(students.map(s=>s.marks)));
