

### Run dockerfile
```bash
docker build -t emanuelarevalomartinez/roomly_booking_service:latest .
```


### Run dockerfile proxy

```bash
docker build -f Dockerfile.proxy \
  --build-arg PROXY_HOST=PROXY_HOST \
  --build-arg PROXY_PORT=PROXY_PORT \
  --build-arg PROXY_USER=PROXY_USER \
  --build-arg PROXY_PASSWORD=PROXY_PASSWORD \
  -t emanuelarevalomartinez/roomly_booking_service:latest .
```