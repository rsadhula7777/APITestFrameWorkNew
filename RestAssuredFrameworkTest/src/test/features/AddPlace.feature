Feature: Add Place

  @AddPlace
  Scenario Outline: Adding new place
    Given Add Place Payload "<name>" "<address>" "<language>"
    When user calls "addPlaceAPI" with "POST" http request
    Then the API call got sucessful with status code 200
    And "status" in reponse body is "OK"
    And "scope" in reponse body is "APP"
    And verify place_Id created maps to "<name>" using "getPlaceAPI"

    Examples:
    |name|address|language|
    |Raju|Hyderabad|Eng|
    #|Raghu|Warangal|Hindi|

  @DeletePlace
  Scenario: Verify if delete place functionality is working
    Given Delete Place Payload
    When user calls "deletePlaceAPI" with "POST" http request
    Then the API call got sucessful with status code 200
    And "status" in reponse body is "OK"