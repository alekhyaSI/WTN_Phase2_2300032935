import {createReadStream,createWriteStream} from "node:fs";
import {pipeline} from "node:stream/promises";
import {Buffer} from "node:buffer";
console.log("Buffer example:",Buffer.from("WTN").toString("hex"));
await pipeline(createReadStream("sample.txt"),createWriteStream("sample-copy.txt"));
console.log("Copied sample.txt to sample-copy.txt using streams.");
