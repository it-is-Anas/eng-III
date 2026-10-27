# Lab 01 — Invoice Refactoring

## الفريق: team03

| الاسم الثلاثي | الرقم الجامعي | GitHub | الدور |
| --- | --- | --- | --- |
| [الاسم الأول] | [202112345] | [@username] | [الدور] |
| [الاسم الثاني] | [202112346] | [@username] | [الدور] |
| [الاسم الثالث] | [202112347] | [@username] | [الدور] |
| [الاسم الرابع] | [202112348] | [@username] | [الدور] |
| [الاسم الخامس] | [202112349] | [@username] | [الدور] |

---

## التشغيل

- **النسخة القديمة:** Run As ثم Java Application على `s1.lab1.Main`
- **النسخة الجديدة:** Run As ثم Java Application على `s1.lab2.Main`

أو من خلال سطر الأوامر (Terminal):
```powershell
# تجميع وتشغيل النسخة القديمة
javac -d bin -sourcepath src src/s1/lab1/Main.java
java -cp bin s1.lab1.Main

# تجميع وتشغيل النسخة الجديدة
javac -d bin -sourcepath src src/s1/lab2/Main.java
java -cp bin s1.lab2.Main
```

---

## التصميم الجديد

- **مخطط UML قبل:** `docs/uml-before.png`
- **مخطط UML بعد:** `docs/uml-after.png`

### 1. جدول المسؤوليات وأسباب التغيير (Single Responsibility Principle)

| الصنف القديم / الجديد | المسؤولية (Responsibility) | سبب التغيير (Reason for Change) |
| --- | --- | --- |
| `s1.lab1.Invoice` (القديم) | يجمع بين تمثيل البيانات، الحسابات الرياضية والخصومات، التنسيق للطباعة، الحفظ في قاعدة البيانات/الملفات، وإرسال الرسائل عبر البريد والواتساب. | انتهاك صريح لمبدأ المسؤولية الواحدة (SRP). أي تغيير في سياسة الخصم، أو شكل الفاتورة، أو قناة إرسال جديدة يتطلب تعديل الصنف نفسه. |
| `s1.lab2.Invoice` | تمثيل بنية بيانات الفاتورة فقط (Data Holder) وإدارة عناصرها. | التغير يحدث فقط إذا تغيرت بنية بيانات الفاتورة نفسها. |
| `s1.lab2.InvoiceItem` | تمثيل بند مفرد في الفاتورة (Name, Price, Quantity). | التغير يحدث فقط إذا تغيرت خصائص البند. |
| `s1.lab2.InvoiceCalculator` | إجراء العمليات الحسابية لمجموع البنود، تطبيق الخصم (5% فوق 1000)، وإضافة الضريبة (15%). | التغير يحدث فقط إذا تغيرت قواعد العمل أو نسب الضرائب والخصومات. |
| `s1.lab2.InvoiceFormatter` | تحويل بيانات الفاتورة وحساباتها إلى نص منسق للطباعة والعرض. | التغير يحدث فقط إذا طُلب تغيير تنسيق ومظهر الفاتورة. |
| `s1.lab2.InvoiceRepository` (واجهة) | تجريد عملية حفظ وتخزين الفاتورة. | عزل وسيلة التخزين عن منطق الفاتورة (Dependency Inversion). |
| `s1.lab2.DatabaseInvoiceRepository` | تنفيذ حفظ الفاتورة في قائمة قاعدة البيانات `DATABASE`. | التغير يحدث فقط عند تعديل طريقة التعامل مع قاعدة البيانات. |
| `s1.lab2.FileInvoiceRepository` | تنفيذ حفظ الفاتورة في قائمة الملفات `FILES`. | التغير يحدث فقط عند تعديل آلية التخزين في الملفات. |
| `s1.lab2.MessageSender` (واجهة) | تجريد عملية إرسال الفاتورة عبر قنوات المراسلة المختلفة. | إمكانية إضافة أي قناة تواصل مستقبلية دون المساس بباقي النظام (OCP). |
| `s1.lab2.EmailMessageSender` | صياغة وإرسال رسالة الفاتورة عبر البريد الإلكتروني (Email). | التغير يحدث إذا تغير مزود أو بروتوكول البريد الإلكتروني. |
| `s1.lab2.WhatsAppMessageSender` | صياغة وإرسال رسالة الفاتورة عبر تطبيق واتساب (WhatsApp). | التغير يحدث إذا تغيرت متطلبات الربط مع واتساب. |
| `s1.lab2.InvoiceService` | تنسيق الخطوات وإدارة تدفق العمل عبر حقن الاعتماديات (Constructor Injection). | التغير يحدث فقط إذا تغير سير العمل الإجمالي (Workflow). |

---

### 2. حساب مقياس LCOM1 (Lack of Cohesion in Methods)

#### قواعد الحساب:
- $\text{LCOM1} = P$ حيث $P$ هو عدد أزواج الدوال $(m_i, m_j)$ التي **لا تشترك في أي حقل كائن (Instance Field)** ($I(m_i) \cap I(m_j) = \emptyset$).
- لا يُحسب الـ constructor، ولا دوال الوصول (getters)، ولا الحقول الـ `static`.
- الصنف الذي بلا حقول كائن يُكتب له **«لا ينطبق»**.

#### أ) حساب LCOM1 للصنف القديم `s1.lab1.Invoice`:
- **حقول الكائن (Instance Fields):**
  - $F_1$: `number`
  - $F_2$: `customerEmail`
  - $F_3$: `items`
  *(الحقول `DATABASE` و `FILES` هي static ومستثناة من الحساب).*
- **الدوال الخاضعة للحساب (Methods):**
  - $m_1$: `addItem(name, price, qty)` $\rightarrow$ تستخدم $\{items\}$
  - $m_2$: `calculateTotal()` $\rightarrow$ تستخدم $\{items\}$
  - $m_3$: `printInvoice()` $\rightarrow$ تستخدم $\{number, items\}$
  - $m_4$: `saveToDatabase(type)` $\rightarrow$ تستخدم $\{number, customerEmail, items\}$ *(عبر استدعاء calculateTotal)*
  - $m_5$: `sendEmail()` $\rightarrow$ تستخدم $\{number, customerEmail, items\}$
  - $m_6$: `sendwhatsapp()` $\rightarrow$ تستخدم $\{number, items\}$ *(لا تستخدم customerEmail)*

عدد الأزواج الكلي = $\binom{6}{2} = \frac{6 \times 5}{2} = 15$ زوجاً.

**جدول الأزواج للصنف القديم `s1.lab1.Invoice`:**

| الزوج $(m_i, m_j)$ | $I(m_i)$ | $I(m_j)$ | $I(m_i) \cap I(m_j)$ | هل يشتركان؟ |
| --- | --- | --- | --- | :---: |
| $(addItem, calculateTotal)$ | $\{items\}$ | $\{items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(addItem, printInvoice)$ | $\{items\}$ | $\{number, items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(addItem, saveToDatabase)$ | $\{items\}$ | $\{number, customerEmail, items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(addItem, sendEmail)$ | $\{items\}$ | $\{number, customerEmail, items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(addItem, sendwhatsapp)$ | $\{items\}$ | $\{number, items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(calculateTotal, printInvoice)$ | $\{items\}$ | $\{number, items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(calculateTotal, saveToDatabase)$ | $\{items\}$ | $\{number, customerEmail, items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(calculateTotal, sendEmail)$ | $\{items\}$ | $\{number, customerEmail, items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(calculateTotal, sendwhatsapp)$ | $\{items\}$ | $\{number, items\}$ | $\{items\} \neq \emptyset$ | نعم |
| $(printInvoice, saveToDatabase)$ | $\{number, items\}$ | $\{number, customerEmail, items\}$ | $\{number, items\} \neq \emptyset$ | نعم |
| $(printInvoice, sendEmail)$ | $\{number, items\}$ | $\{number, customerEmail, items\}$ | $\{number, items\} \neq \emptyset$ | نعم |
| $(printInvoice, sendwhatsapp)$ | $\{number, items\}$ | $\{number, items\}$ | $\{number, items\} \neq \emptyset$ | نعم |
| $(saveToDatabase, sendEmail)$ | $\{number, customerEmail, items\}$ | $\{number, customerEmail, items\}$ | $\{number, customerEmail, items\} \neq \emptyset$ | نعم |
| $(saveToDatabase, sendwhatsapp)$ | $\{number, customerEmail, items\}$ | $\{number, items\}$ | $\{number, items\} \neq \emptyset$ | نعم |
| $(sendEmail, sendwhatsapp)$ | $\{number, customerEmail, items\}$ | $\{number, items\}$ | $\{number, items\} \neq \emptyset$ | نعم |

- عدد الأزواج التي **لا تشترك** في أي حقل كائن = **0**.
- إذا استُثنيت `addItem` باعتبارها دالة مساعدة لملء البيانات (5 دوال): عدد الأزواج التي لا تشترك = **0**.
- **$\text{LCOM1}(\text{s1.lab1.Invoice}) = 0$**.

---

#### ب) جدول مقارنة LCOM1 لجميع الأصناف (قبل وبعد التعديل):

| الصنف | مسؤوليته | LCOM1 |
| --- | --- | :---: |
| **`s1.lab1.Invoice`** (قبل) | جامع لجميع المسؤوليات (بيانات، حساب، طباعة، تخزين، مراسلة) | 0 |
| **`s1.lab1.InvoiceItem`** (قبل) | تمثيل بيانات البند | لا ينطبق *(دوال وصول فقط)* |
| **`s1.lab2.Invoice`** (بعد) | صنف بيانات الفاتورة فقط | لا ينطبق *(دوال وصول وإضافة فقط)* |
| **`s1.lab2.InvoiceItem`** (بعد) | صنف بيانات البند | لا ينطبق *(دوال وصول فقط)* |
| **`s1.lab2.InvoiceCalculator`** (بعد) | حساب المجموع والخصم والضريبة | لا ينطبق *(صنف بلا حقول كائن)* |
| **`s1.lab2.InvoiceFormatter`** (بعد) | تنسيق نص الفاتورة للطباعة | 0 *(دالة واحدة format بحقل calculator)* |
| **`s1.lab2.InvoiceRepository`** (بعد) | واجهة تجريد التخزين | لا ينطبق *(واجهة)* |
| **`s1.lab2.DatabaseInvoiceRepository`** (بعد) | تنفيذ تخزين الفاتورة في قاعدة البيانات | لا ينطبق *(حقولها static فقط)* |
| **`s1.lab2.FileInvoiceRepository`** (بعد) | تنفيذ تخزين الفاتورة في الملفات | لا ينطبق *(حقولها static فقط)* |
| **`s1.lab2.MessageSender`** (بعد) | واجهة تجريد المراسلة | لا ينطبق *(واجهة)* |
| **`s1.lab2.EmailMessageSender`** (بعد) | إرسال عبر البريد الإلكتروني | لا ينطبق *(صنف بلا حقول كائن)* |
| **`s1.lab2.WhatsAppMessageSender`** (بعد) | إرسال عبر واتساب | لا ينطبق *(صنف بلا حقول كائن)* |
| **`s1.lab2.InvoiceService`** (بعد) | خدمة تنسيق الخطوات وإدارة الاعتماديات | 0 *(جميع دوالها تستخدم الحقول المحقونة)* |

---

## التحقق

أُرفق في المستودع ملف PDF باسم `docs/verification.pdf` يضم لقطتي مخرجات النسختين جنباً إلى جنب وعبارة تؤكد تطابقهما التام.

```text
[ النتيجة المطبوعة متطابقة حرفياً بنسبة 100% بين النسختين s1.lab1.Main و s1.lab2.Main ]
```
