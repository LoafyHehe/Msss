<script>
    class APTBase {
        static addEventListener(event, listener) {
            if (!this.listeners[event]) {
                this.listeners[event] = [];
            }

            this.listeners[event].push(listener);
        }

        static removeEventListener(event, listener) {
            if (!this.listeners[event]) {
                return;
            }

            const index = this.listeners[event].indexOf(listener);

            if (index !== -1) {
                this.listeners[event].splice(index, 1);
            }
        }

        static clearEventListeners(event) {
            if (this.listeners[event]) {
                this.listeners[event] = [];
            }
        }

        static getEventListeners(event) {
            return this.listeners[event] || [];
        }

        static onEvent(event, data) {
            const listeners = this.getEventListeners(event);
            for (const listener of listeners) {
                listener(data);
            }
        }
    }

    APTBase.listeners = {};

    class APTAd extends APTBase {

        static getOrientation() {
           return APTAdAndroid.getOrientation();
        }

        static setOrientation(orientation) {
            APTAdAndroid.setOrientation(orientation);
        }

        static getExactOrientation() {
           return APTAdAndroid.getExactOrientation();
        }

        static getGrantReward() {
           return APTAdAndroid.getGrantReward();
        }

        static setGrantReward(isRewardAvailable) {
           APTAdAndroid.setGrantReward(isRewardAvailable);
        }

        static closeAd() {
           APTAdAndroid.closeAd();
        }

        static openBackground(URI, isGuaranteeSend, retries) {
            APTAdAndroid.openBackground(URI, isGuaranteeSend, retries);
        }

        static getIdBid() {
            return APTAdAndroid.getIdBid();
        }

        static open(URI) {
            APTAdAndroid.open(URI);
        }

        static onClickThrough() {
            APTAdAndroid.onClickThrough();
        }

        static grantReward() {
            APTAdAndroid.grantReward();
        }

        static onAdShowSuccess() {
            APTAdAndroid.onAdShowSuccess();
        }

        static onAdStarted() {
            APTAdAndroid.onAdStarted();
        }

        static onAdEnded() {
            APTAdAndroid.onAdEnded();
        }

        static onAdShowFailed(code, msg, errorUrl) {
            APTAdAndroid.onAdShowFailed(code, msg, errorUrl);
        }

        static isViewRegistered() {
            return APTAdAndroid.isViewRegistered();
        }

        static getVisibility() {
            return APTAdAndroid.getVisibility();
        }

        static showSKOverlay(idAppExternal, dismissible, position) {}

        static hideSKOverlay() {}

        static openAppStoreKit(idAppExternal) {}
    }

    class APTVideo extends APTBase {

        static loadFile(filename) {
            APTVideoAndroid.loadFile(filename);
        }

        static loadUri(uri) {
           APTVideoAndroid.loadUri(uri);
        }

        static show() {
            APTVideoAndroid.show();
        }

        static hide() {
            APTVideoAndroid.hide();
        }

        static play() {
            APTVideoAndroid.play();
        }

        static resume() {
            APTVideoAndroid.resume();
        }

        static pause() {
            APTVideoAndroid.pause();
        }

        static mute() {
            APTVideoAndroid.mute();
        }

        static getVolume(volume) {
            return APTVideoAndroid.getVolume();
        }

        static setVolume(volume) {
            APTVideoAndroid.setVolume(volume);
        }

        static unmute() {
            APTVideoAndroid.unmute();
        }

        static setLoop(loop) {
            APTVideoAndroid.setLoop(loop);
        }

        static getDuration() {
            return APTVideoAndroid.getDuration();
        }

        static getCurrentTime() {
            return APTVideoAndroid.getCurrentTime();
        }

        static getWidth() {
            return APTVideoAndroid.getWidth();
        }

        static setWidth(width) {
            APTVideoAndroid.setWidth(width);
        }

        static setHeight(height) {
            APTVideoAndroid.setHeight(height);
        }

        static getHeight() {
            return APTVideoAndroid.getHeight();
        }

        static getBackgroundColor() {
            return APTVideoAndroid.getBackgroundColor();
        }

        static setBackgroundColor(color) {
            APTVideoAndroid.setBackgroundColor(color);
        }

        static getTop() {
            return APTVideoAndroid.getTop();
        }

        static setTop(topOffset) {
            APTVideoAndroid.setTop(topOffset);
        }

        static getLeft() {
           return APTVideoAndroid.getLeft();
        }

        static setLeft(leftOffset) {
            APTVideoAndroid.setLeft(leftOffset);
        }
    }

    class APTEvent extends APTBase {

        static triggerEvent(name, params, tsMs, idEvent) {
            let data = params ? JSON.stringify(params) : null;
            let eventId = idEvent ? idEvent : null;
            APTEventAndroid.triggerEvent(name, data, tsMs, eventId);
        }
    }

    class APTEnv extends APTBase {

        static getParameter(name) {
            return APTEnvAndroid.getParameter(name);
        }

        static getConfig(name) {
            return APTEnvAndroid.getConfig(name);
        }

        static getSystemVolume() {
           return APTEnvAndroid.getSystemVolume();
        }

        static getScreenSafeAreas() {
            let rect = JSON.parse(APTEnvAndroid.getScreenSafeAreas());
            return [rect.top, rect.right, rect.bottom, rect.left];
        }

        static debug(msg, tsMs) {
            APTEnvAndroid.debug(msg, tsMs);
        }

        static templateReady() {
            APTEnvAndroid.templateReady();
        }

        static tap(x, y) {
            APTEnvAndroid.tap(x, y);
        }
    }
</script>