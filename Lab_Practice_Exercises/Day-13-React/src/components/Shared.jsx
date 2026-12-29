import React,{useEffect} from "react";
export function Header(){return <header><h2>WTN Student Portal</h2></header>}
export function Footer(){return <footer>Wipro TalentNext – React Lab</footer>}
export function withLogger(Component){return function Logged(props){useEffect(()=>{console.log("Rendered:",Component.name)},[]);return <Component {...props}/>}}
export function StudentCard({student}){return <article className="card"><b>{student.studentName}</b><p>{student.department} · {student.marks} marks</p><small>Roll/ID: {student.studentId}</small></article>}
export function StudentList({students}){return <section className="grid">{students.map(s=><StudentCard key={s.studentId} student={s}/>)}</section>}
export function CourseList(){return <p>Courses: Java, Spring Boot, React, SQL</p>}
export function RenderPropExample({render}){const [count,setCount]=React.useState(0);return <div>{render(count,()=>setCount(c=>c+1))}</div>}

export class LifecycleDemo extends React.Component{
 componentDidMount(){console.log("componentDidMount");}
 componentDidUpdate(){console.log("componentDidUpdate");}
 componentWillUnmount(){console.log("componentWillUnmount");}
 render(){return <p>Class lifecycle demo – inspect the browser console.</p>}
}
export const LoggedStudentList=withLogger(StudentList);
export const LoggedCourseList=withLogger(CourseList);
