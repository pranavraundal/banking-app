import { useState } from "react";
import axios from "axios";

export default function App(){

 const [from,setFrom]=useState("");
 const [to,setTo]=useState("");
 const [amount,setAmount]=useState("");

 const transfer=async()=>{

  await axios.post(
   `http://localhost:8080/api/accounts/transfer?from=${from}&to=${to}&amount=${amount}`
  );

  alert("Transfer successful");

 };

 return(

 <div className="p-10 bg-gray-100 min-h-screen">

  <h1 className="text-3xl font-bold mb-6">
   Banking Dashboard
  </h1>

  <div className="bg-white p-6 rounded shadow w-96">

   <input
   className="border p-2 w-full mb-3"
   placeholder="From Account"
   onChange={e=>setFrom(e.target.value)}
   />

   <input
   className="border p-2 w-full mb-3"
   placeholder="To Account"
   onChange={e=>setTo(e.target.value)}
   />

   <input
   className="border p-2 w-full mb-3"
   placeholder="Amount"
   onChange={e=>setAmount(e.target.value)}
   />

   <button
   className="bg-blue-500 text-white px-4 py-2 rounded"
   onClick={transfer}
   >
   Transfer
   </button>

  </div>

 </div>

 )

}