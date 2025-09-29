package com.github.checketts.testing;

/**
 * Meta data
 * TYPE Structural|Operational|Process
 * DESCRIPTION text
 * REQUIRES text
 * CAPABILITY text
 * PROMPT text
 *
 * Artifacts
 * SYSTEM logical_name AS physical_name
 * DOMAIN logical_name AS physical_name
 * SUBDOMAIN logical_name AS physical_name
 * COMPONENT logical_name AS physical_name
 * LAYER logical_name AS physical_name
 * LIBRARY logical_name AS library_name
 * SERVICE logical_name AS physical_name
 * CONST variable_name AS value
 *
 * Action
 * ASSERT (measurement description text)
 * ASSERT (some structural condition is met)
 * CONTAINED WITHIN
 * CONTAINS
 * DEPEND ON / DEPENDS ON / DEPENDENCY ON
 *
 */


/**
 *
 * DESCRIPTION Define Domains
 * DEFINE SYSTEM Testing System as testing
 *   DEFINE DOMAIN Student Signin as signin
 *   DEFINE DOMAIN Test Loader as loader
 *   DEFINE DOMAIN Question Sender as question_sender
 *   DEFINE DOMAIN Answer Capture as answer_capture
 *   ASSERT (Question Sender DEPENDS ONLY ON Test Loader)
 *   ASSERT (CLASSES are only CONTAINED within SUBDOMAIN withing DOMAINS)
 *
 */

public class ADL {
}
