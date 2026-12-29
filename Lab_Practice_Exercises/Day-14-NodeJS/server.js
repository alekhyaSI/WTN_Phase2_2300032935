import http from "node:http";
import {readFile,writeFile} from "node:fs/promises";
import {Buffer} from "node:buffer";
const students=[{id:1,name:"Asha",department:"CSE"},{id:2,name:"Ravi",department:"ECE"}];
const server=http.createServer(async(req,res)=>{
 res.setHeader("Content-Type","application/json; charset=utf-8");
 if(req.url==="/students"&&req.method==="GET"){res.end(JSON.stringify(students));return;}
 if(req.url==="/health"){res.end(JSON.stringify({status:"UP"}));return;}
 if(req.url==="/buffer"){const b=Buffer.from("TalentNext");res.end(JSON.stringify({text:b.toString(),bytes:b.length}));return;}
 res.statusCode=404;res.end(JSON.stringify({error:"Not found"}));
});
server.listen(3000,()=>console.log("Node server: http://localhost:3000"));
