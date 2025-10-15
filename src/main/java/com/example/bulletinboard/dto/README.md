# DTO (Data Transfer Object) 문서

이 디렉토리에는 API의 요청(Request) 및 응답(Response)에 사용되는 데이터 전송 객체들이 포함되어 있습니다.

## `PostRequestDto`

게시글 생성 및 수정 시 클라이언트에서 서버로 보내는 데이터를 담는 객체입니다.

### 스키마

| 필드명  | 타입   | 설명         |
| ------- | ------ | ------------ |
| `title` | String | 게시글 제목  |
| `content` | String | 게시글 내용  |

### 예시

```json
{
  "title": "새로운 게시글 제목",
  "content": "여기에 게시글 내용이 들어갑니다."
}
```

## `PostResponseDto`

서버에서 클라이언트로 게시글 정보를 응답할 때 사용하는 객체입니다.

### 스키마

| 필드명  | 타입   | 설명           |
| ------- | ------ | -------------- |
| `id`    | Long   | 게시글 고유 ID |
| `title` | String | 게시글 제목    |
| `content` | String | 게시글 내용    |

### 예시

```json
{
  "id": 1,
  "title": "첫 번째 게시글",
  "content": "이것은 첫 번째 게시글의 내용입니다."
}
```
