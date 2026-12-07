class LoginReport extends Factory
  constructor: ($resource) ->
    return $resource('/api/v1/login-form-analysis-report/:analysisLeadId',
      {analysisLeadId: '@analysisLeadId'},
      'query':
        method: 'GET',
        isArray: false
    )
