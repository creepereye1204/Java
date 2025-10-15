import http from 'k6/http';
import { check, sleep } from 'k6';

// Main options
export const options = {
  scenarios: {
    // A scenario for unauthenticated GET requests
    unauthenticated_reads: {
      executor: 'constant-vus',
      vus: 5,
      duration: '30s',
      exec: 'getPosts',
    },
    // A scenario for authenticated POST and GET requests
    authenticated_writes_and_reads: {
      executor: 'constant-vus',
      vus: 5,
      duration: '30s',
      exec: 'createAndGetPosts',
      startTime: '5s', // Start after 5s to ensure login token is available
    },
  },
};

// Setup function to log in and get a token
export function setup() {
  const loginPayload = JSON.stringify({
    username: 'user',
    password: 'password',
  });
  const loginParams = {
    headers: {
      'Content-Type': 'application/json',
    },
  };
  const loginRes = http.post('http://host.docker.internal:8080/api/auth/login', loginPayload, loginParams);
  
  check(loginRes, { 'login successful': (r) => r.status === 200 });

  const token = loginRes.json('token');
  return { authToken: token };
}

// Scenario 1: Unauthenticated user just reads posts
export function getPosts() {
  const res = http.get('http://host.docker.internal:8080/api/posts');
  check(res, { 'getPosts status 200': (r) => r.status === 200 });
  sleep(1);
}

// Scenario 2: Authenticated user creates and then reads posts
export function createAndGetPosts(data) {
  const postPayload = JSON.stringify({
    title: `k6 authenticated post ${__VU}-${__ITER}`,
    content: 'Authenticated performance testing content',
  });

  const authParams = {
    headers: {
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${data.authToken}`,
    },
  };

  // Create a post
  const postRes = http.post('http://host.docker.internal:8080/api/posts', postPayload, authParams);
  check(postRes, { 'createPost status 200': (r) => r.status === 200 });

  sleep(1);

  // Get all posts
  const getRes = http.get('http://host.docker.internal:8080/api/posts', authParams);
  check(getRes, { 'getPosts (auth) status 200': (r) => r.status === 200 });

  sleep(1);
}