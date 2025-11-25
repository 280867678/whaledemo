var WEB_URL_REG = "$$$@@@/.*";

function detectIframeByContent(iframeArray) {
    var itemIframes = document.getElementsByTagName("iframe");
    log("detect in " + WEB_URL_REG + ", found itemIframes count = " + itemIframes.length);

    if(itemIframes) {
        for(var j = 0; j < itemIframes.length; j++) {
            var iframePart = itemIframes[j];

            if(iframePart.width == 0 && iframePart.height == 0){
                log("detect in " + WEB_URL_REG + ", itemIframes [ " + j + " ] width & height = 0 ---> src = " + iframePart.src);
                iframeArray.push(iframePart);
            }else{
                log("detect in " + WEB_URL_REG + ", itemIframes [ " + j + " ] push to iframeArray ---> src = " + iframePart.src);
                iframeArray.push(iframePart);
            }
        }
    }
}

registerIFrameDetectFunction(WEB_URL_REG, function () {
    var iframeArray = new Array;

    detectIframeByContent(iframeArray);

    return iframeArray;
});


registerResourceDetectFunction(WEB_URL_REG, function () {

	detectVideoByVideoTag();
});