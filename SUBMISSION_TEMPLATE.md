# SUBMISSION - Exit Exam MVC 1/2569 (อาทิตย์เช้า)

## 1. วิธีเปิดโปรแกรม
- ภาษา/เฟรมเวิร์ก: Java
- Entry point / คำสั่งเปิดโปรแกรม: javac Main.java | java Main
- หมายเหตุที่จำเป็น (ถ้ามี): 

## 2. ตารางเชื่อมโยง Requirements

| Requirement | Model / Domain | Controller / Action | View / Screen |
|---|---|---|---|
| R1 | Ballot, Candidate, Election, Officer, Voter | Controller | ConsoleView |
| R2 | Election, Voter, Ballot, Candidate | Controller | ConsoleView |
| R3 | Election, Officer | Controller | ConsoleView |
| R4 | Election, Officer | Controller | ConsoleView |
| R5 | Election, Officer, Voter | Controller | ConsoleView |

## 3. ผลการทดสอบ

| กรณี | ผ่าน/ไม่ผ่าน | หมายเหตุ (เฉพาะที่จำเป็น) |
|---|---|---|
| T1 | ผ่าน | |
| T2 | ไม่ผ่าน | |
| T3 | ผ่าน | |
| T4 | ผ่าน | |
| T5 | ไม่ผ่าน | เขียน Algorithm ในการเช็คบัตรแพทเทิร์นซ้ำผิด |
| T6 | ไม่ผ่าน | เขียน Algorithm ในการเช็คบัตรแพทเทิร์นซ้ำผิด |

## 4. ความแตกต่างระหว่างแบบที่ออกกับโปรแกรมจริง (ถ้ามี)
ระบุไม่เกิน 3 ข้อ
1. ออกแบบให้เช็คบัตรที่มี Pattern เหมือนกันซ้ำได้ แต่เมื่อไม่มีแพทเทิร์นซ้ำทำให้ส่วนที่ต้องเก็บค่าที่ Pattern ไม่ซ้ำกลายเป็น Null
2. ออกแบบให้ Voter ไม่สามารถโหวตหลายรอบได้ แต่เมื่อทดสอบแล้วสามารถทำได้ (ไม่ผ่าน T2)
3. 

## 5. บันทึกการใช้ Generative AI
หากไม่ได้ใช้ ให้ระบุ **ไม่ได้ใช้ Generative AI**

มีการใช้ Gemini ในการตรวจสอบ Error เส้นใต้แดงใน VS Code เป็นระยะ ๆ ตลอดทั้งการเขียน
