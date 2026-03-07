FROM tomcat:9.0

COPY target/dataTable.war /usr/local/tomcat/webapps/

EXPOSE 8080