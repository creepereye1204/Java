import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  vus: 10, // 10명의 가상 유저
  duration: '30s', // 30초 동안 실행
};

export default function () {
  // 먼저 게시글을 몇 개 생성합니다.
  const payload = JSON.stringify({
    title: `k6 test post ${__VU}-${__ITER}`,
    content: 'performance testing content',
  });

  const params = {
    headers: {
      'Content-Type': 'application/json',
    },
  };

  http.post('http://localhost:8080/api/posts', payload, params);

  sleep(1);

  // 생성된 게시글 목록을 조회합니다.
  const res = http.get('http://localhost:8080/api/posts');
  
  check(res, { 'status was 200': (r) => r.status == 200 });
  sleep(1);
}
