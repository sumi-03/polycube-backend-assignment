## 과제 문제
> https://github.com/polycube-master/backend-assignment
  
## 고민한 부분
> #### 0. 고민의 흔적들
> <img height="290" alt="Image" src="https://github.com/user-attachments/assets/5bc24650-1c3d-48e8-babf-9a2221c3c081" />
> <img height="290" alt="Image" src="https://github.com/user-attachments/assets/b056898e-8476-4f38-acdb-26347f2e7af2" />
> <img height="290" alt="Image" src="https://github.com/user-attachments/assets/409f086d-2782-48b1-a01c-2c7dd7c30df5" />

> #### 1. 결제 금액 계산 로직 분리 여부
> 초기에는 pay 도메인과 결제 금액 계산 로직을 분리하기 위해 <br>
> 엔티티가 없는 calculate 도메인을 별도로 두는 방향을 고민했습니다. <br>
> 
> 할인 정책(회원 등급, 결제 수단 등)을 enum으로 매핑하여 <br>
> 계산 전용 서비스에서 최종 결제 금액을 산출하고, <br>
> Payment 도메인에서는 해당 값을 반영하는 구조를 생각했습니다. <br>
> 
> 다만 엔티티가 없는 도메인을 독립적인 도메인으로 두는 것이 <br>
> 오히려 책임 경계를 모호하게 만들 수 있다고 판단하여, <br>
> 결과적으로 결제 금액 계산은 도메인 서비스(PaymentAmountCalculator)로 분리하되, <br>
> 결제 흐름 자체는 Payment 도메인에서 책임지도록 구성하였습니다. <br>

> #### 2. 주문과 결제의 관계 설계
> 주문과 결제의 관계를 설계하면서 <br>
> - 하나의 주문에 결제를 여러 개 둘 것인지 <br>
> - 결제 생성과 결제 실행을 어떻게 분리할 것인지 <br>
> - 결제가 한 번만 이루어지도록 어떻게 보장할 것인지 <br>
> 
> 에 대해 고민하였습니다.
> 
> 최종적으로는 하나의 주문에 대해 결제 레코드는 하나만 생성하고, <br>
> 해당 결제에 대해 결제 수단 변경 및 결제 시도는 여러 번 가능하도록 하되, <br>
> 결제가 한 번 완료(PAID)되면 이후의 모든 결제 시도를 차단하는 구조를 선택했습니다. <br>

> #### 3. 결제 상태 모델링
> 결제 시도를 여러 번 허용하기 위해 결제 상태를 다음과 같이 정의했습니다. <br>
> - READY : 결제 수단 변경 및 결제 시도 가능 <br>
> - FAILED : 결제 실패 상태, 결제 재시도만 가능 <br>
> - PAID : 결제 완료 상태, 모든 추가 작업 불가 <br>
> 
> 이를 통해 결제 재시도는 허용하면서도, 중복 결제는 방지할 수 있도록 설계했습니다. <br>

> #### 4. 주문 취소 / 결제 취소 기능 범위
> 주문 취소 및 결제 취소 기능을 함께 구현할지에 대해서도 고민하였으나, <br>
> 결제 취소까지 포함할 경우 과제 범위를 넘어간다고 판단하여 <br>
> 주문 취소까지만 구현하고 결제 취소는 제외하였습니다. <br>

> #### 5. 공통 응답 포맷 적용 여부
> 모든 API 응답을 공통 포맷으로 감싸는 구조도 고려하였으나, <br>
> 과제의 핵심이 도메인 설계와 흐름에 있다고 판단하여 <br>
> 공통 응답 포맷은 적용하지 않았습니다. <br>

> #### 6. 최종 결제 금액 계산 시점에 대한 고민
> 결제 생성 시점에 최종 결제 금액을 계산하여 제공하고, <br>
> 결제 진행 시 해당 금액으로 결제하는 구조가 더 자연스럽지 않을지 고민했습니다. <br>
> 
> 하지만 사용자 관점이 아닌 결제 시스템 관점에서 보면 <br>
> 최종 결제 금액은 실제 결제가 실행되는 시점에 확정되는 것이 더 적절하다고 판단하여, <br>
> 결제 진행(pay) 단계에서 최종 결제 금액을 계산 및 확정하도록 구현했습니다. <br>
> 
> 추후 확장 시에는 최종 결제 금액 미리보기를 위한 API를 별도로 제공하는 방식도 <br>
> 충분히 고려할 수 있을 것이라 생각합니다. <br>

> #### 7. HTTP 상태 코드 설계에 대한 고민
> 현재 구현에서는 Controller에서 DTO를 직접 반환하여 <br>
> Spring의 기본 동작에 따라 성공 응답은 200 OK를 사용하고 있습니다. <br>
> 
> REST 관점에서는 <br>
> - 생성 API → 201 Created <br>
> - 중복 생성 또는 상태 충돌 → 409 Conflict <br>
> 
> 로 구분하는 것이 더 명확하다고 판단하였으나, <br>
> 과제 범위를 고려하여 이번 구현에서는 적용하지 않았습니다. <br>
> 
> 다만 추후에는 ResponseEntity와 예외 타입 분리를 통해 <br>
> 상태 코드를 보다 세분화하는 방향으로 개선할 수 있을 것이라 생각합니다. <br>

## 추가 요구사항 관련
> 할인 정책은 운영 환경에서 자주 변경될 수 있으므로, <br>
> 결제 완료 시점에 적용된 할인 정보를 별도의 이력 테이블(PaymentDiscountHistory)에 스냅샷으로 저장하였습니다. <br>
> 이를 통해 정책 수정/삭제 이후에도 과거 결제의 할인 내역과 정합성을 유지할 수 있도록 설계하였습니다. <br>
>
> <img width="700" alt="Image" src="https://github.com/user-attachments/assets/e4242fda-9a04-4211-a30c-beac0c2b333e" />

## API 명세 (Swagger 기반)
> <img width="700" alt="Image" src="https://github.com/user-attachments/assets/54402e10-d8f0-40ce-a799-a0e5811f1e1a" />

## 시퀀스 다이어그램
> <img width="700" alt="Image" src="https://github.com/user-attachments/assets/b683e60e-d0af-49a4-9b6a-f1d749a805cc" />
> <img width="700" alt="Image" src="https://github.com/user-attachments/assets/56a6840e-b40d-4c29-aa3e-ff3b88c7476a" />

## 상태 다이어그램
> <img width="700" alt="Image" src="https://github.com/user-attachments/assets/c1902135-fb8c-44e4-9ca9-3e1769a81f04" />
