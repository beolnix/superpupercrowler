class Lead extends Controller
  constructor: ($timeout, @toastr, @$log, @$state, @$rootScope, @$http, @$location) ->
    @$log.info("lead")
    @state = @$state
    @$lead = @
    @url = ""

  analyse: () =>
    @$log.info(@url)
    data = {
      uuid: @guid()
      url: @url
    }

    @$http.post('/api/v1/analysis-lead', data, {})
    .then(@successPublish,
      @failurePublish)

  successPublish: (response) =>
    @$log.info("success: " + response.data)
    @$state.go('parent.report', {analysisLeadId: response.data.uuid})

  failurePublish: (response) =>
    @$log.info("failure: " + response.data)

  guid: () =>
    return @s4() + @s4() + '-' + @s4() + '-' + @s4() + '-' +
      @s4() + '-' + @s4() + @s4() + @s4()

  s4: () ->
    return Math.floor((1 + Math.random()) * 0x10000)
      .toString(16)
      .substring(1)


