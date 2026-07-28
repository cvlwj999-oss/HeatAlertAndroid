# 현장 체감온도 알림 Android 앱

## 포함 기능
- 안동복합 2호기 건설소
- 하동복합건설본부
- 고양창릉건설본부
- 매 정시 체감온도 자동 조회 및 알림
- 38℃ 이상: 옥외작업 중지
- 35℃ 이상이며 14~17시: 옥외작업 중지
- 33℃ 이상: 매 2시간 이내 20분 이상 휴식
- 휴대전화 재부팅 후 알림 자동 재예약

## 휴대전화만으로 APK 만드는 방법

이 프로젝트에는 `.github/workflows/build-apk.yml`이 포함되어 있습니다. GitHub에 올리면 GitHub Actions가 자동으로 APK를 만듭니다.

### 준비물
- 안드로이드 휴대전화
- 인터넷
- 무료 GitHub 계정

### 전체 순서
1. 이 ZIP 파일을 휴대전화에 다운로드합니다.
2. 휴대전화 브라우저에서 GitHub에 로그인합니다.
3. 새 저장소를 만들고 Codespaces를 실행합니다.
4. Codespaces에 ZIP을 업로드한 뒤 압축을 풉니다.
5. 변경내용을 커밋하고 푸시합니다.
6. 저장소의 `Actions` 탭에서 `APK 만들기` 작업이 끝날 때까지 기다립니다.
7. 작업 화면 아래 `Artifacts`의 `현장체감온도알림-APK`를 누릅니다.
8. 받은 ZIP을 풀고 `현장체감온도알림.apk`를 설치합니다.

### Codespaces 터미널에서 사용할 명령어
ZIP 파일명이 `HeatAlertAndroid_GitHub_APK.zip`인 경우:

```bash
unzip -o HeatAlertAndroid_GitHub_APK.zip
cp -r HeatAlertAndroid/. .
rm -rf HeatAlertAndroid HeatAlertAndroid_GitHub_APK.zip
git add .
git commit -m "체감온도 알림 앱 추가"
git push
```

### APK 설치 후 필수 설정
- 알림 허용
- `설정 → 애플리케이션 → 현장 체감온도 알림 → 배터리 → 제한 없음`
- Android 12 이상: 앱 화면의 `정시 알림 권한 설정` 버튼을 눌러 허용

## 참고
- GitHub Actions에서 만드는 파일은 디버그 서명 APK입니다. 개인·현장 내부 시험 설치에는 사용할 수 있습니다.
- Google Play 공식 배포용 APK/AAB에는 별도 배포 서명키 관리가 필요합니다.
- 현장 좌표는 공개 주소 또는 사업지 중심좌표 기준입니다.
