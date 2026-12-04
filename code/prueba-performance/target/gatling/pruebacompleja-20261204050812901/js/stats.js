var stats = {
    type: "GROUP",
name: "All Requests",
path: "",
pathFormatted: "group_missing-name--1146707516",
stats: {
    "name": "All Requests",
    "numberOfRequests": {
        "total": "60",
        "ok": "0",
        "ko": "60"
    },
    "minResponseTime": {
        "total": "10001",
        "ok": "-",
        "ko": "10001"
    },
    "maxResponseTime": {
        "total": "10005",
        "ok": "-",
        "ko": "10005"
    },
    "meanResponseTime": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "standardDeviation": {
        "total": "1",
        "ok": "-",
        "ko": "1"
    },
    "percentiles1": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "percentiles2": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "percentiles3": {
        "total": "10004",
        "ok": "-",
        "ko": "10004"
    },
    "percentiles4": {
        "total": "10004",
        "ok": "-",
        "ko": "10004"
    },
    "group1": {
    "name": "t < 800 ms",
    "htmlName": "t < 800 ms",
    "count": 0,
    "percentage": 0
},
    "group2": {
    "name": "800 ms <= t < 1200 ms",
    "htmlName": "t >= 800 ms <br> t < 1200 ms",
    "count": 0,
    "percentage": 0
},
    "group3": {
    "name": "t >= 1200 ms",
    "htmlName": "t >= 1200 ms",
    "count": 0,
    "percentage": 0
},
    "group4": {
    "name": "failed",
    "htmlName": "failed",
    "count": 60,
    "percentage": 100
},
    "meanNumberOfRequestsPerSecond": {
        "total": "1.935",
        "ok": "-",
        "ko": "1.935"
    }
},
contents: {
"req_1--login-en-aut-1926864324": {
        type: "REQUEST",
        name: "1. Login en Authelia",
path: "1. Login en Authelia",
pathFormatted: "req_1--login-en-aut-1926864324",
stats: {
    "name": "1. Login en Authelia",
    "numberOfRequests": {
        "total": "30",
        "ok": "0",
        "ko": "30"
    },
    "minResponseTime": {
        "total": "10002",
        "ok": "-",
        "ko": "10002"
    },
    "maxResponseTime": {
        "total": "10005",
        "ok": "-",
        "ko": "10005"
    },
    "meanResponseTime": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "standardDeviation": {
        "total": "1",
        "ok": "-",
        "ko": "1"
    },
    "percentiles1": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "percentiles2": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "percentiles3": {
        "total": "10004",
        "ok": "-",
        "ko": "10004"
    },
    "percentiles4": {
        "total": "10005",
        "ok": "-",
        "ko": "10005"
    },
    "group1": {
    "name": "t < 800 ms",
    "htmlName": "t < 800 ms",
    "count": 0,
    "percentage": 0
},
    "group2": {
    "name": "800 ms <= t < 1200 ms",
    "htmlName": "t >= 800 ms <br> t < 1200 ms",
    "count": 0,
    "percentage": 0
},
    "group3": {
    "name": "t >= 1200 ms",
    "htmlName": "t >= 1200 ms",
    "count": 0,
    "percentage": 0
},
    "group4": {
    "name": "failed",
    "htmlName": "failed",
    "count": 30,
    "percentage": 100
},
    "meanNumberOfRequestsPerSecond": {
        "total": "0.968",
        "ok": "-",
        "ko": "0.968"
    }
}
    },"req_2--get--api-v1---1674695068": {
        type: "REQUEST",
        name: "2. GET /api/v1/products/1",
path: "2. GET /api/v1/products/1",
pathFormatted: "req_2--get--api-v1---1674695068",
stats: {
    "name": "2. GET /api/v1/products/1",
    "numberOfRequests": {
        "total": "30",
        "ok": "0",
        "ko": "30"
    },
    "minResponseTime": {
        "total": "10001",
        "ok": "-",
        "ko": "10001"
    },
    "maxResponseTime": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "meanResponseTime": {
        "total": "10002",
        "ok": "-",
        "ko": "10002"
    },
    "standardDeviation": {
        "total": "1",
        "ok": "-",
        "ko": "1"
    },
    "percentiles1": {
        "total": "10002",
        "ok": "-",
        "ko": "10002"
    },
    "percentiles2": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "percentiles3": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "percentiles4": {
        "total": "10003",
        "ok": "-",
        "ko": "10003"
    },
    "group1": {
    "name": "t < 800 ms",
    "htmlName": "t < 800 ms",
    "count": 0,
    "percentage": 0
},
    "group2": {
    "name": "800 ms <= t < 1200 ms",
    "htmlName": "t >= 800 ms <br> t < 1200 ms",
    "count": 0,
    "percentage": 0
},
    "group3": {
    "name": "t >= 1200 ms",
    "htmlName": "t >= 1200 ms",
    "count": 0,
    "percentage": 0
},
    "group4": {
    "name": "failed",
    "htmlName": "failed",
    "count": 30,
    "percentage": 100
},
    "meanNumberOfRequestsPerSecond": {
        "total": "0.968",
        "ok": "-",
        "ko": "0.968"
    }
}
    }
}

}

function fillStats(stat){
    $("#numberOfRequests").append(stat.numberOfRequests.total);
    $("#numberOfRequestsOK").append(stat.numberOfRequests.ok);
    $("#numberOfRequestsKO").append(stat.numberOfRequests.ko);

    $("#minResponseTime").append(stat.minResponseTime.total);
    $("#minResponseTimeOK").append(stat.minResponseTime.ok);
    $("#minResponseTimeKO").append(stat.minResponseTime.ko);

    $("#maxResponseTime").append(stat.maxResponseTime.total);
    $("#maxResponseTimeOK").append(stat.maxResponseTime.ok);
    $("#maxResponseTimeKO").append(stat.maxResponseTime.ko);

    $("#meanResponseTime").append(stat.meanResponseTime.total);
    $("#meanResponseTimeOK").append(stat.meanResponseTime.ok);
    $("#meanResponseTimeKO").append(stat.meanResponseTime.ko);

    $("#standardDeviation").append(stat.standardDeviation.total);
    $("#standardDeviationOK").append(stat.standardDeviation.ok);
    $("#standardDeviationKO").append(stat.standardDeviation.ko);

    $("#percentiles1").append(stat.percentiles1.total);
    $("#percentiles1OK").append(stat.percentiles1.ok);
    $("#percentiles1KO").append(stat.percentiles1.ko);

    $("#percentiles2").append(stat.percentiles2.total);
    $("#percentiles2OK").append(stat.percentiles2.ok);
    $("#percentiles2KO").append(stat.percentiles2.ko);

    $("#percentiles3").append(stat.percentiles3.total);
    $("#percentiles3OK").append(stat.percentiles3.ok);
    $("#percentiles3KO").append(stat.percentiles3.ko);

    $("#percentiles4").append(stat.percentiles4.total);
    $("#percentiles4OK").append(stat.percentiles4.ok);
    $("#percentiles4KO").append(stat.percentiles4.ko);

    $("#meanNumberOfRequestsPerSecond").append(stat.meanNumberOfRequestsPerSecond.total);
    $("#meanNumberOfRequestsPerSecondOK").append(stat.meanNumberOfRequestsPerSecond.ok);
    $("#meanNumberOfRequestsPerSecondKO").append(stat.meanNumberOfRequestsPerSecond.ko);
}
