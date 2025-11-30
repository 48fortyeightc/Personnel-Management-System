@echo off
pushd frontend
if not exist node_modules (
  echo Installing dependencies...
  npm install
)
npm run dev -- --host
popd
