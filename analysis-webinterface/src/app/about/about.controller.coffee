class About extends Controller
  constructor: ($timeout, @toastr, @$log, @$state, @$rootScope, @$http, @$location) ->
    @$log.info("about")
