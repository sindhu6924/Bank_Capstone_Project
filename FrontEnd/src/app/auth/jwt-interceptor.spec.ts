import { JwtInterceptor } from './jwt-interceptor';

describe('JwtInterceptor', () => {
  it('should create', () => {
    const interceptor = new JwtInterceptor();
    expect(interceptor).toBeTruthy();
  });
});