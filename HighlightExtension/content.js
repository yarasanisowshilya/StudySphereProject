chrome.runtime.onMessage.addListener((request, sender, sendResponse) => {

    if (request.action === "GET_PAGE_DATA") {

        sendResponse({
            highlightedText: window.getSelection().toString(),
            pageTitle: document.title,
            pageUrl: window.location.href
        });
    }

    return true;
});