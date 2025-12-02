// run this in console to start

mvn clean package
cp target/mywebapp.war tomcat11/webapps/
./start-tomcat.sh