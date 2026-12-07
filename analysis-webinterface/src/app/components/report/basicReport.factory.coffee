class BasicReport extends Factory
  constructor: ($resource) ->
    return $resource('/api/v1/basic-analysis-report/:analysisLeadId',
      {analysisLeadId: '@analysisLeadId'},
      'query':
        method: 'GET',
        isArray: false
    )
