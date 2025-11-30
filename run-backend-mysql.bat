@echo off
pushd backend
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
popd
