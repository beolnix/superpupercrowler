class States extends Config
  constructor: ($stateProvider, $urlRouterProvider) ->
    $urlRouterProvider.otherwise '/lead'

    $stateProvider
      .state 'about',
        url: '/about'
        templateUrl: 'app/about/about.html'
        controller: 'aboutController'
        controllerAs: 'about'
      .state 'lead',
        url: '/lead'
        templateUrl: 'app/lead/lead.html'
        controller: 'leadController'
        controllerAs: 'lead'
      .state 'parent',
        abstract: true
        templateUrl: 'app/report/report.html'
        controller: 'reportController'
        controllerAs: 'report'
      .state 'parent.report',
        url: '/report/:analysisLeadId'
        parent: 'parent'


