import sbt.*

object AppDependencies {

  private val bootstrapPlayVersion = "10.10.0"
  private val playSuffix           = "-play-30"
  private val mongoVersion         = "2.15.0"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"                  %% s"bootstrap-backend$playSuffix"    % bootstrapPlayVersion,
    "uk.gov.hmrc"                  %% s"internal-auth-client$playSuffix" % "4.4.0",
    "uk.gov.hmrc.mongo"            %% s"hmrc-mongo$playSuffix"           % mongoVersion,
    "com.googlecode.libphonenumber" % "libphonenumber"                   % "9.0.42"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% s"bootstrap-test$playSuffix"   % bootstrapPlayVersion,
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-test$playSuffix"  % mongoVersion,
    "org.scalamock"     %% "scalamock"                    % "7.5.5"

  ).map(_ % Test)
}
