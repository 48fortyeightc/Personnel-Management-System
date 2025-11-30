@echo off
set DB_HOST=localhost
set DB_PORT=3306
set DB_NAME=pms
set DB_USER=root
set DB_PASS=123123

echo Creating database if not exists...
mysql -h%DB_HOST% -P%DB_PORT% -u%DB_USER% -p%DB_PASS% -e "CREATE DATABASE IF NOT EXISTS %DB_NAME% DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
IF %ERRORLEVEL% NEQ 0 (
  echo Failed to create database. Check MySQL connection/user/password.
  exit /b 1
)

echo Applying schema.sql ...
mysql -h%DB_HOST% -P%DB_PORT% -u%DB_USER% -p%DB_PASS% %DB_NAME% < schema.sql
IF %ERRORLEVEL% NEQ 0 (
  echo Failed to apply schema.sql
  exit /b 1
)

echo Applying data.sql ...
mysql -h%DB_HOST% -P%DB_PORT% -u%DB_USER% -p%DB_PASS% %DB_NAME% < data.sql
IF %ERRORLEVEL% NEQ 0 (
  echo Failed to apply data.sql
  exit /b 1
)

echo Done. Database initialized.
