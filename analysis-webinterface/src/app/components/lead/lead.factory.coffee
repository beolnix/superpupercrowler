class Lead extends Factory
  constructor: ($resource) ->
    return $resource('/api/v1/analysis-lead',
      {},
      'query':
        method: 'POST',
        isArray: false
    )
