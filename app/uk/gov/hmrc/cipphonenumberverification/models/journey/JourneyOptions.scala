/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.cipphonenumberverification.models.journey

import play.api.libs.json.{Json, OFormat}

case class JourneyOptions(
  serviceUrl: String,
  signOutUrl: String,
  accessibilityStatementUrl: String,
  completionUrl: String,
  displayHmrcBanner: Option[Boolean] = Some(true),
  displayPhaseBanner: Option[String] = None,
  displayPhaseBannerUrl: Option[String] = None,
  isWelshEnabled: Option[Boolean] = Some(true),
  isBackLinkEnabled: Option[Boolean] = Some(true)
)

object JourneyOptions {
  implicit val formats: OFormat[JourneyOptions] = Json.format
}
