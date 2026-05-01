@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    https://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM Maven Wrapper startup batch script, version 3.3.2

@IF "%__MVNW_ARG0_NAME__%"=="" (SET "__MVNW_ARG0_NAME__=%~nx0")
@SET __ MVNW_CMD=%*
@SET __MVNW_LAUNCHER_CLASS_ARGS=
@SET MVNW_VERBOSE=false
@SET MVNW_REPOURL=
@SET __MVNW_WRAPPER_PROPERTIES=%~dp0.mvn\wrapper\maven-wrapper.properties

FOR /F "usebackq tokens=1,2 delims==" %%A IN ("%__MVNW_WRAPPER_PROPERTIES%") DO (
    IF "%%A"=="distributionUrl" SET MVNW_REPOURL=%%B
)

@REM If JAVA_HOME is not set, try to find it
IF NOT DEFINED JAVA_HOME (
    FOR /F "tokens=* USEBACKQ" %%F IN (`where java 2^>nul`) DO (
        SET __MVNW_JAVA_PATH=%%F
        GOTO :foundJava
    )
)
:foundJava

@SET WRAPPER_JAR="%~dp0.mvn\wrapper\maven-wrapper.jar"
@SET WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

@SET DOWNLOAD_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar"

@SET __MVNW_PROJECT_BASEDIR=%~dp0

@IF EXIST %WRAPPER_JAR% (
    GOTO :runWrapper
)

@ECHO Downloading Maven Wrapper from %DOWNLOAD_URL%
@"%JAVA_HOME%\bin\java.exe" -jar %WRAPPER_JAR% %MVNW_REPOURL%

:runWrapper
@"%JAVA_HOME%\bin\java.exe" %MAVEN_OPTS% %MAVEN_DEBUG_OPTS% ^
    -classpath %WRAPPER_JAR% ^
    "-Dmaven.multiModuleProjectDirectory=%__MVNW_PROJECT_BASEDIR%" ^
    %WRAPPER_LAUNCHER% %MAVEN_CONFIG% %*
