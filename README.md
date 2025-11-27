## This is a sample project that produces a Multi-Release JAR.

Expected result:

When JAR is built, you should see the following key points in it:
1. `META-INF/MANIFEST.MF` contains `Multi-Release: true`
2. The following file / directory structure:

* `META-INF/MANIFEST.MF`
* `mrjsrv/Main.class`
* `mrjsrv/VersionDetector.class`
* `META-INF/versions/11/mrjsrv/VersionDetector.class`
* `META-INF/versions/17/mrjsrv/VersionDetector.class`
* `META-INF/versions/21/mrjsrv/VersionDetector.class`

3. When running the JAR, it should produce the output corresponding to the Java version used to run it.