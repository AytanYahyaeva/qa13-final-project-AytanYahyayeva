# QA13 Final Project

QA final projectində UI testləri üçün https://ecommerce-playground.lambdatest.io/?route=account/login&language=en-gb demo saytından və APİ testləri üçün https://automationexercise.com saytı istifadə olunub.

## Texnologiyalar
- Java 21
- Maven
- Selenium WebDriver 4.25.0
- TestNG 7.10.2
- RestAssured 5.5.0

## Test edilən sistemlər
- UI: https://ecommerce-playground.lambdatest.io
- API: https://automationexercise.com/api

## Layihəni necə işə salmalı
1. Layihəni IntelliJ IDEA-da Maven layihəsi kimi aç.
2. `testng.xml` faylına sağ klik et və **Run** seç.

## UI testləri
- **SignUpTest**: unikal email ilə yeni hesab yaradır və "Your Account Has Been Created!" mesajını yoxlayır.
- **LoginTest**: düzgün məlumatla giriş (My Account səhifəsi), yanlış məlumatla giriş (3 kombinasiya, DataProvider ilə) və çıxış (logout) yoxlayır .
- **SearchTest**: məhsul axtarışını yoxlayır.
- **CartTest**: məhsulu axtarıb səbətə əlavə edir, səbətdə ad, qiymət və sayın düzgün olduğunu yoxlayır.
- **CheckoutTest**: sifarişin təsdiqlənməsini yoxlayır.
- **NewsletterTest**: newsletter-ə abunəliyi yoxlayır.
- **WishListTest**: məhsulun istək siyahısına əlavə olunmasını yoxlayır.

## API testləri
- ProductApiTest: productsList GET, productsList POST 405, searchProduct, searchProduct parametrsiz 400.
- AccountApiTest: createAccount, verifyLogin, updateAccount, deleteAccount, yanlış login 404.

## Page Object Model
Tətbiq olunub

## Test nəticəsi

**SignUp**

![SignUp results](images/result1-signup.png)

**Login**

![Login results](images/result2-login.png)

**Search**

![Search results](images/result3-search.png)

**Cart**

![Cart results](images/result3-cart.png)

**Checkout**

![Checkout results](images/result5-checkout.png)

**WishList**

![WishList results](images/result6-wishlist.png)

**Newsletter**

![Newsletter results](images/result7-newsletter.png)

### API testləri

**ProductApiTest**

![ProductApiTest results](images/result-ProductApiTest.png)

**AccountApiTest**

![AccountApiTest results](images/result-AccountApiTest.png)