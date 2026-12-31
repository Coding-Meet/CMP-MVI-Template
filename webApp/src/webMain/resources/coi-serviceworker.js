/*! coi-serviceworker - Cross-Origin Isolation for static hosts like GitHub Pages */
if (typeof window === 'undefined') {
    self.addEventListener("install", () => self.skipWaiting());
    self.addEventListener("activate", (event) => event.waitUntil(self.clients.claim()));

    self.addEventListener("fetch", (event) => {
        const request = event.request;
        if (request.cache === "only-if-cached" && request.mode !== "same-origin") {
            return;
        }
        event.respondWith(
            fetch(request)
                .then((response) => {
                    if (response.status === 0) {
                        return response;
                    }
                    const headers = new Headers(response.headers);
                    headers.set("Cross-Origin-Embedder-Policy", "credentialless");
                    headers.set("Cross-Origin-Opener-Policy", "same-origin");
                    return new Response(response.body, {
                        status: response.status,
                        statusText: response.statusText,
                        headers: headers,
                    });
                })
                .catch((e) => console.error(e))
        );
    });
} else {
    (() => {
        if (window.crossOriginIsolated !== false) return;
        const n = navigator;
        if (!n.serviceWorker) return;

        n.serviceWorker.register(new URL("coi-serviceworker.js", window.location.href)).then(
            (registration) => {
                if (registration.active && !n.serviceWorker.controller) {
                    window.location.reload();
                } else {
                    registration.addEventListener("updatefound", () => {
                        const worker = registration.installing;
                        if (worker) {
                            worker.addEventListener("statechange", () => {
                                if (worker.state === "activated" && !n.serviceWorker.controller) {
                                    window.location.reload();
                                }
                            });
                        }
                    });
                }
            },
            (err) => console.error("COI Service Worker registration failed:", err)
        );
    })();
}
