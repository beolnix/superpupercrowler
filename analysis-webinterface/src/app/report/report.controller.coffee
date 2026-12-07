class Report extends Controller
  constructor: ($timeout, @BasicReport, @LoginReport, @toastr, @$scope, @$log, @$state, @$rootScope) ->
    @$scope.basicReportLoadStatus = "pending"
    @$scope.loginReportLoadStatus = "pending"
    @requestBasicReport()
    @requestLoginFormReport()

  requestBasicReport: () =>
    @BasicReport.query({
      analysisLeadId: @$state.params.analysisLeadId,
    }, @drawBasicReport, @basicReportError)

  requestLoginFormReport: () =>
    @LoginReport.query({
      analysisLeadId: @$state.params.analysisLeadId,
    }, @drawLoginFormReport, @loginFormReportError)

  drawLoginFormReport: (response) =>
    @$scope.loginReportLoadStatus = "success"
    @loginFormReport = response
    @$log.info("success:" + JSON.stringify(@loginFormReport))
    @$scope.loginFormReport = @loginFormReport

  loginFormReportError: (data) =>
    @$log.info("error")
    setTimeout(@requestLoginFormReport, 1000)

  basicReportError: (data) =>
    @$log.info("error")
    setTimeout(@requestBasicReport, 1000)

  drawBasicReport: (response) =>
    @$scope.basicReportLoadStatus = "success"
    @basicReport = response
    @$log.info("success:" + JSON.stringify(@basicReport))
    @$scope.basicReport = @basicReport




















