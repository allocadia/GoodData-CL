# Release notes

## 1.5.0 (Allocadia fork)

* Slimmed down to what is still used: the REST and WebDAV wrappers, the CSV and date dimension
  connectors, and the `GdcDI` script runner. Removed the Google Analytics, JDBC, Salesforce,
  SugarCRM, MS Dynamics, Pivotal Tracker, Chargify and Facebook connectors, the `notification`,
  `web` and `sfdc` modules, and the SOAP and FTP wrappers.
* Dropped the dependencies those needed: axis, gdata-java-client, javassist, jaxen, signpost,
  json-simple, commons-net, opencsv, log4j 1.x and logback.
* No logging backend is shipped. The code still logs through the log4j 1.2 API, so consumers must
  supply a bridge (`log4j-over-slf4j` or `log4j-1.2-api`).
* Builds and runs on Java 17; the Java 1.5-1.8 check in `GdcDI` is gone.
* Bumped commons-codec, commons-cli, commons-logging, commons-jexl, joda-time and slf4j.
* `com.restfb.util.StringUtils` is kept, alone, from the Facebook connector: Allocadia core classes
  outside GoodData call it. It has no third-party dependencies.

## 1.4.3 (Allocadia fork)

* xstream 1.4.21 with an allow-list for the schema and notification config classes
* icu4j 69.1

## 1.4.1

* Fix maven build settings

## 1.4.0

* Use the improved version of the upload API
* Removed the GC settings from shell scripts (CMS will not be longer supported in Java 9)