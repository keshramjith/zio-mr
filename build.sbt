val scala3Version = "3.7.3"

lazy val root = project
  .in(file("."))
  .settings(
    name := "zio-mr",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies ++= Seq(
      "dev.zio" %% "zio" % "2.1.22"
    )
  )
