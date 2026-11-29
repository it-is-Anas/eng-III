# Homework 2 — Design Patterns (نظام إدارة طلبات بسيط)

تطبيق عملي لخمسة أنماط تصميم (**State, Strategy, Adapter, Facade, Decorator**) على نظام إدارة طلبات بسيط يعمل من سطر الأوامر (Console).

---

## 1. طريقة التشغيل

من جذر المستودع (`eng-III`):

```powershell
# تجميع جميع الملفات داخل مجلد Homework2/out
javac -d Homework2/out Homework2/src/strategy/*.java Homework2/src/adapter/*.java Homework2/src/state/*.java Homework2/src/facade/*.java Homework2/src/decorator/*.java Homework2/src/Main.java

# تشغيل التطبيق التفاعلي (القائمة النصية)
java -cp Homework2/out Main

# أو تشغيل سيناريوهات الاختبار الكاملة مباشرة
java -cp Homework2/out Main --demo
```

---

## 2. جدول الأنماط

| النمط (Pattern) | الكلاسات والواجهات المشاركة | مكان الكود (الملفات) | المشكلة التي حلّها وسبب اختياره |
| --- | --- | --- | --- |
| **State** | `OrderState`, `Order`, `PendingState`, `PaidState`, `ShippedState`, `DeliveredState`, `CancelledState` | `Homework2/src/state/*.java` | عزل سلوك كل حالة من حالات الطلب (`Pending → Paid → Shipped → Delivered` أو `Cancelled`) ومنع الانتقالات غير المسموحة دون تكديس شروط `if/else` متداخلة داخل `Order`. |
| **Strategy** | `PaymentStrategy`, `PaymentContext`, `CardPayment`, `CashOnDelivery` | `Homework2/src/strategy/*.java` | فصل خوارزمية الدفع عن كود الطلب وإتاحة تبديل طريقة الدفع وقت التشغيل (`setPaymentStrategy`) دون استخدام `if/else` أو `switch` عند تنفيذ الدفع. |
| **Adapter** | `PayPalAdapter`, `ExternalPayPalLib` | `Homework2/src/adapter/*.java` | دمج مكتبة PayPal الخارجية (`makeTransaction(value, currency)`) ذات الواجهة المختلفة مع واجهة `PaymentStrategy` (`pay(amount)`) دون تعديل المكتبة الخارجية. |
| **Facade** | `CheckoutFacade`, `InventoryService`, `ShippingService`, `NotificationService` | `Homework2/src/facade/*.java` | تبسيط عملية الشراء المعقدة (فحص المخزون ← الدفع ← الشحن ← الإشعار وتحديث الحالة) في دالة واحدة `placeOrder(Order)` حتى لا يرتبط `Main` بتفاصيل الخدمات الفرعية. |
| **Decorator** | `OrderService`, `BasicOrderService`, `OrderServiceDecorator`, `LoggingOrderDecorator`, `CachingOrderDecorator` | `Homework2/src/decorator/*.java` | إضافة مسؤوليات جديدة (تسجيل العمليات `Logging` وتخزين الحالة مؤقتاً `Caching`) حول خدمة الطلبات ديناميكياً دون تعديل الكلاس الأصلي `CheckoutFacade` أو `BasicOrderService`. |

### الفرق بين Strategy و Adapter في المشروع

- **Strategy (`CardPayment`, `CashOnDelivery`)**: يُستخدم لتعريف **عائلة من الخوارزميات المتبادلة** لنفس الغرض (تنفيذ الدفع)، حيث يلتزم كل تنفيذ مباشرة بالواجهة الموحدة `PaymentStrategy` ويمكن تبديله وقت التشغيل عبر `PaymentContext`.
- **Adapter (`PayPalAdapter`)**: يُستخدم لحل **عدم توافق الواجهات** مع كود خارجي جاهز لا يمكن تعديله (`ExternalPayPalLib` الذي يملك الدالة `makeTransaction(double value, String currency)` بدلاً من `pay(double amount)`). يقوم `PayPalAdapter` بترجمة الاستدعاء، وبذلك يصبح PayPal متوافقاً مع `PaymentStrategy` ويعمل كاستراتيجية دفع ثالثة بسلاسة.

---

## 3. مخطط UML

يوضح المخطط التالي الكلاسات والواجهات والعلاقات للأنماط الخمسة مع تسمية كل نمط:

![UML Class Diagram](docs/uml-diagram.svg)

---

## 4. مثال تشغيل (Output)

مخرجات تشغيل `java -cp Homework2/out Main --demo` (تبديل الاستراتيجية، الدفع بالبطاقة، الدفع عند الاستلام، PayPal عبر Adapter مع Facade و Decorator، ومحاولات الانتقال غير المسموحة):

```text
====================================================
1. STRATEGY SWITCHING ON SAME ORDER
====================================================
Selected: Card Payment
Paid $75.50 using Credit/Debit Card (****9876).
Switched to: Cash on Delivery
Scheduled Cash on Delivery payment of $75.50 (to be collected upon delivery).
Switched to: PayPal (USD)
[ExternalPayPalLib] Processing transaction of 75.50 USD via PayPal gateway.

====================================================
2. FULL VALID LIFECYCLE - CARD PAYMENT
====================================================
Paid $120.00 using Credit/Debit Card (****3333).
Order ORD-101 paid. Transitioning: Pending -> Paid.
Order ORD-101 shipped. Transitioning: Paid -> Shipped.
Order ORD-101 delivered. Transitioning: Shipped -> Delivered.

====================================================
3. FULL VALID LIFECYCLE - CASH ON DELIVERY
====================================================
Scheduled Cash on Delivery payment of $45.00 (to be collected upon delivery).
Order ORD-102 paid. Transitioning: Pending -> Paid.
Order ORD-102 shipped. Transitioning: Paid -> Shipped.
Order ORD-102 delivered. Transitioning: Shipped -> Delivered.

====================================================
4. FULL VALID LIFECYCLE - PAYPAL (ADAPTER + FACADE + DECORATOR)
====================================================
[LOG] Attempting placeOrder for order ORD-103...
--- Starting Checkout for Order ORD-103 ---
[InventoryService] Checking stock availability for order ORD-103... In stock.
[ExternalPayPalLib] Processing transaction of 250.00 USD via PayPal gateway.
Order ORD-103 paid. Transitioning: Pending -> Paid.
[ShippingService] Shipping label generated and courier scheduled for order ORD-103.
Order ORD-103 shipped. Transitioning: Paid -> Shipped.
[NotificationService] Notification sent to customer: Order ORD-103 is now Shipped.
--- Checkout Completed for Order ORD-103 ---
[CACHE] Updated cached status for order ORD-103 -> Shipped
[LOG] placeOrder finished for order ORD-103 | success=true | state=Shipped
[LOG] Fetching status for order ORD-103...
[CACHE HIT] Returning cached status for order ORD-103: Shipped
[LOG] Status for order ORD-103 is Shipped
Order ORD-103 delivered. Transitioning: Shipped -> Delivered.
[CACHE] Invalidated cache for order ORD-103
[LOG] Fetching status for order ORD-103...
[CACHE MISS] Stored status for order ORD-103: Delivered
[LOG] Status for order ORD-103 is Delivered
[LOG] Fetching status for order ORD-103...
[CACHE HIT] Returning cached status for order ORD-103: Delivered
[LOG] Status for order ORD-103 is Delivered

====================================================
5. INVALID STATE TRANSITIONS
====================================================
Error: Cannot ship order ORD-104 while it is Pending. Please pay first.
Error: Cannot deliver order ORD-104 while it is Pending.
Error: Cannot ship order ORD-103 because it is already Delivered.
Error: Cannot cancel order ORD-103 because it is already Delivered.
Order ORD-104 cancelled. Transitioning: Pending -> Cancelled.
Error: Cannot pay for order ORD-104 because it is Cancelled.
```

---

## 5. اسم الطالب والمجموعة

- **رقم المجموعة:** `team03`

| الاسم الثلاثي | الرقم الجامعي | GitHub |
| --- | --- | --- |
| أنس محمد الحوراني | 1721122892 | `@it-is-Anas` |
