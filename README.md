# Bai 05 - Travel Booking (Create Tour)

## Kien truc va logic validation

- **Annotation chuan (Jakarta Validation):**
  - `@NotBlank` cho `tourCode`
  - `@NotNull` cho `adultPrice`, `childPrice`, `startDate`, `endDate`
  - `@DecimalMin("0.01")` cho `adultPrice`, `childPrice`
  - `@FutureOrPresent` cho `startDate`
- **Custom field-level annotation:**
  - `@TourCode` + `TourCodeValidator`: ep buoc ma tour dang `VN_12345` hoac `INT_12345`
- **Custom class-level annotation:**
  - `@ValidTourRules` + `ValidTourRulesValidator`:
    - `childPrice <= adultPrice`
    - `endDate > startDate`
  - Loi duoc attach truc tiep vao field (`childPrice`, `endDate`) de hien dung vi tri tren form.

## Data flow submit form

1. User mo `GET /tours/create` -> `TourController#showCreateForm` tra view `create-tour`.
2. User submit `POST /tours/create` voi model `tourDto`.
3. Spring MVC bind request -> `TourDto`.
4. Bean Validation chay (`@Valid`) gom annotation chuan + custom.
5. Neu loi, Spring dua loi vao `BindingResult`.
6. `TourController#createTour` thay `bindingResult.hasErrors()` -> tra lai `create-tour`.
7. Thymeleaf render lai form voi gia tri user vua nhap (`th:field`) va hien loi do (`th:errors`).
8. Neu hop le, controller mo phong luu thanh cong va render thong bao success.

## Cac file chinh

- `src/main/java/com/restaurant/session08_bai05/Bai05/dto/TourDto.java`
- `src/main/java/com/restaurant/session08_bai05/Bai05/validation/TourCode.java`
- `src/main/java/com/restaurant/session08_bai05/Bai05/validation/TourCodeValidator.java`
- `src/main/java/com/restaurant/session08_bai05/Bai05/validation/ValidTourRules.java`
- `src/main/java/com/restaurant/session08_bai05/Bai05/validation/ValidTourRulesValidator.java`
- `src/main/java/com/restaurant/session08_bai05/Bai05/controller/TourController.java`
- `src/main/webapp/WEB-INF/views/create-tour.html`
- `src/test/java/com/restaurant/session08_bai05/Bai05/validation/TourDtoValidationTest.java`
- `src/test/resources/travel-booking-malicious-cases.md`

## Chay nhanh

```powershell
.\gradlew.bat test
```

Neu can chay web app, deploy WAR len servlet container tuong thich Jakarta Servlet 6 (Tomcat 10.1+).

