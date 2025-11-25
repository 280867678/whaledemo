function log(text) {
	console.log("resdetector_ " + text + " , from: " + document.URL);
}

function isFunc(func) {
    if(!func) {
        return false;
    }

	return typeof func == 'function';
}

function detectVideoByVideoTag() {
	var videoElements = document.getElementsByTagName("video");
	if(!videoElements) {
		log("detectVideoByVideoTag() | videoElements is undefined");
		return;
	}

	log("detectVideoByVideoTag() | found video elements count= " + videoElements.length);

	for(var i = 0;i < videoElements.length; i++) {
		var videoSrc = videoElements[i].src;
		if(videoSrc) {
		    log("detectVideoByVideoTag() | found video elements: " + videoSrc);

            if(resourceDetectorListener) {
        	    resourceDetectorListener.onDetected(
        	    "video",
        	    document.title,
        	    videoSrc,
        	    null,
        	    null);
            }
		    continue;
		}

		var sourceElements = videoElements[i].getElementsByTagName("source");
        for(var j = 0; j < sourceElements.length; j++) {
        	var itemSourceElements = sourceElements[j];
        	if(resourceDetectorListener) {
                resourceDetectorListener.onDetected(
                    "video",
                    document.title,
                    itemSourceElements.src,
                    itemSourceElements.media,
                    itemSourceElements.type);
            }
        }
	}
}

function detectPicByImgTag() {
	var picElements = document.getElementsByTagName("img");
	if(!picElements) {
		log("detectPicByImgTag() | picElements is undefined");
		return;
	}

	log("detectPicByImgTag() | found img elements count= " + picElements.length);

	for(var i = 0; i < picElements.length; i++) {
		var picSrc = picElements[i].src;
		if(!picSrc) {
		    continue;
		}

        if(resourceDetectorListener) {
        	resourceDetectorListener.onDetected(
        	"pic",
        	document.title,
        	picSrc,
        	null,
        	null);
        }
	}
}

function defaultResourceDetect() {
    detectPicByImgTag();
    detectVideoByVideoTag();
}

function defaultIFrameDetect() {
    return document.getElementsByTagName("iframe");
}

var mResourceDetectFuncMap = {};

var mIframeDetectFuncMap = {};

function registerResourceDetectFunction(url, resDetectFunc) {
	if(!url || !isFunc(resDetectFunc)) {
        log("registerResourceDetectFunction()| param is illegal");
        return;
    }

//    log("registerResourceDetectFunction()| url= " + url + " resDetectFunc= " + resDetectFunc);
    mResourceDetectFuncMap[url] = resDetectFunc;
}

function registerIFrameDetectFunction(url, iframeDetectFunc) {
    if(!url || !isFunc(iframeDetectFunc)) {
        log("registerIFrameDetectFunction()| param is illegal");
        return;
    }

//    log("registerIFrameDetectFunction()| url= " + url + " iframeDetectFunc= " + iframeDetectFunc);
    mIframeDetectFuncMap[url] = iframeDetectFunc;
}

function getResourceDetectFunctions() {
    var url = document.URL;

    var resDetectFunArray = new Array;
    for(var key in mResourceDetectFuncMap) {
        var keyReg = new RegExp(key);
        if(keyReg.test(url)) {
            log("getResourceDetectFunctions()| key= " + key);
            var detectFunc = mResourceDetectFuncMap[key];
            log("getResourceDetectFunctions()| detectFunc= " + detectFunc);
            if(!detectFunc) {
                continue;
            }

            resDetectFunArray.push(detectFunc);
        }
    }

    if(resDetectFunArray.length == 0) {
        resDetectFunArray.push(defaultResourceDetect);
    }

    return resDetectFunArray;
}

function getIFrameDetectFunctions() {
    var url = document.URL;

    var iframeDetectFunArray = new Array;
    for(var key in mIframeDetectFuncMap) {
        var keyReg = new RegExp(key);
        if(keyReg.test(url)) {
            log("getIFrameDetectFunctions()| key= " + key);
            var detectFunc = mIframeDetectFuncMap[key];
            log("getIFrameDetectFunctions()| detectFunc= " + detectFunc);
            if(!detectFunc) {
                continue;
            }

            iframeDetectFunArray.push(detectFunc);
        }
    }

    if(iframeDetectFunArray.length == 0) {
        iframeDetectFunArray.push(defaultIFrameDetect);
    }

    return iframeDetectFunArray;
}

function detectResourcesInPage() {
	log("detectResourcesInPage() | detect all resource begin");

	var resDetectFunctionArray = getResourceDetectFunctions();
	var maxTimeWait = 0;
	for(var i = 0; i < resDetectFunctionArray.length; i++) {
        var waitTime = resDetectFunctionArray[i]();
        if(waitTime && maxTimeWait < waitTime) {
            maxTimeWait = waitTime;
        }
	}

	return maxTimeWait;
}

function detectIframeInPage() {
	log("detectIframeInPage() | detect all iframe begin");
	var iframeTagList = new Array;

	var iframeDetectFunctionArray = getIFrameDetectFunctions();
	for(var i = 0; i < iframeDetectFunctionArray.length; i++) {
	    var itemIframeTagList = iframeDetectFunctionArray[i]();
	    if(!itemIframeTagList) {
	        continue;
	    }

	    for(var j = 0 ; j < itemIframeTagList.length; j++) {
	        iframeTagList.push(itemIframeTagList[j]);
	    }
	}

	if(iframeTagList.length <= 0) {
		log("detectIframeInPage() | no iframe is found");
		return;
	}

	log("detectIframeInPage() | found iframes count = " + iframeTagList.length);

	for(var i = 0;i < iframeTagList.length;i++) {
		if(resourceDetectorListener) {
			log("detectIframeInPage() | iframe (" + i + ") src = " + iframeTagList[i].src);
			resourceDetectorListener.openUrlForDetect(iframeTagList[i].src);
		}
	}
}

function doDetectAction() {
    log("--> " + document.getElementsByTagName('html')[0].innerHTML);

	var urlReg = /(http|https):.*/;
	if(!urlReg.test(document.URL)) {
	    log("doDetectAction() | current page url not matches");
	    setTimeOut("doDetectAction()", 1 * 1000);
	    return;
	}

    var maxTimeWait = detectResourcesInPage();

    detectIframeInPage();

    return maxTimeWait;
}

//##%s##

function notifyDetectComplete() {
    if(resourceDetectorListener) {
        resourceDetectorListener.onDetectCompleted();
    }
}

function delayRun(code,time) {
   var t = setTimeout(code,time);
   return time;
}

log("onInit() | begin detecting action");
var maxTimeWait = delayRun("doDetectAction()",2000);

if(maxTimeWait) {
    log("onInit() | wait " + maxTimeWait + " for detection");
    setTimeout("notifyDetectComplete()", maxTimeWait + 500)
} else {
    notifyDetectComplete();
}
