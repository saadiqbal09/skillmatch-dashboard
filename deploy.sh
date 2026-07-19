#!/bin/bash
set -e

echo "=== SkillMatch Deploy Script ==="

echo ""
echo "--- Stopping existing processes ---"
pkill -9 -f 'spring-boot' 2>/dev/null || echo "No backend process running"
pkill -f http-server 2>/dev/null || echo "No frontend process running"
sleep 2

echo ""
echo "--- Starting backend ---"
cd ~/skillmatch-dashboard/backend
nohup ./mvnw spring-boot:run > backend.log 2>&1 &
echo "Backend starting (PID $!)... waiting for it to be ready"

# Wait for backend to actually be up (max 90 seconds)
for i in {1..30}; do
  if curl -s http://localhost:8081/api/listings > /dev/null 2>&1; then
    echo "✅ Backend is up on port 8081"
    break
  fi
  echo "Waiting for backend... ($i/30)"
  sleep 3
done

echo ""
echo "--- Building frontend ---"
cd ~/skillmatch-dashboard/frontend
npx ng build

echo ""
echo "--- Starting frontend ---"
nohup npx http-server dist/skillmatch-frontend/browser -p 4200 > frontend.log 2>&1 &
sleep 2

echo ""
echo "--- Verifying ---"
echo "Backend check:"
curl -s http://localhost:8081/api/listings > /dev/null && echo "✅ Backend responding" || echo "❌ Backend NOT responding"
echo "Frontend check:"
curl -s http://localhost:4200 > /dev/null && echo "✅ Frontend responding" || echo "❌ Frontend NOT responding"

echo ""
echo "=== Done ==="
echo "Visit: http://$(curl -s ifconfig.me):4200"
