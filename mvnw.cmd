@REM Maven Wrapper startup script for Windows
@setlocal enabledelayedexpansion

@set WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

@REM Find java.exe
@set JAVA_EXE=java.exe
@if defined JAVA_HOME goto findJavaFromJavaHome
@goto execute

:findJavaFromJavaHome
@set JAVA_HOME=%JAVA_HOME:"=%
@set JAVA_EXE=%JAVA_HOME%/bin/java.exe
@if exist "%JAVA_EXE%" goto execute
@echo ERROR: JAVA_HOME is set to an invalid directory: %JAVA_HOME%
@goto error

:execute
@REM Determine wrapper jar location with proper path handling
@for /f "tokens=*" %%a in ('cd') do @set CURRENT_DIR=%%a
@set WRAPPER_JAR=%CURRENT_DIR%\.mvn\wrapper\maven-wrapper.jar
@set WRAPPER_PROPERTIES=%CURRENT_DIR%\.mvn\wrapper\maven-wrapper.properties

@REM Download wrapper jar if not present
@if exist "%WRAPPER_JAR%" goto runWrapper

@echo Downloading Maven Wrapper...
@powershell -Command "(New-Object Net.WebClient).DownloadFile('https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar', '%WRAPPER_JAR%')"
@if errorlevel 1 (
    @echo ERROR: Failed to download Maven wrapper jar
    goto error
)

:runWrapper
"%JAVA_EXE%" ^
  -Dmaven.multiModuleProjectDirectory="%CURRENT_DIR%" ^
  -classpath "%WRAPPER_JAR%" ^
  "-Dmaven.home=%CURRENT_DIR%\.mvn\wrapper\.m2" ^
  %WRAPPER_LAUNCHER% %*
@if errorlevel 1 goto error
@goto end

:error
@set ERROR_CODE=1

:end
@endlocal & set ERROR_CODE=%ERROR_CODE%
@cmd /C exit %ERROR_CODE%
