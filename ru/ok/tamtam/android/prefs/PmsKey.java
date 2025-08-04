package ru.ok.tamtam.android.prefs;

import androidx.annotation.Keep;
import defpackage.ju7;
import defpackage.oz4;
import defpackage.pz4;
import defpackage.q23;
import defpackage.qga;
import defpackage.r7e;
import defpackage.t97;
import defpackage.wn6;
import defpackage.xza;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.apache.http.HttpStatus;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0003\b\u0096\u0001\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001¨\u0006\u009a\u0001"}, d2 = {"Lru/ok/tamtam/android/prefs/PmsKey;", "", "<init>", "(Ljava/lang/String;I)V", "", "toString", "()Ljava/lang/String;", "fullContentString$prefs_release", "fullContentString", "Companion", "xza", "set-unread-timeout", "proxy", "video-preview", "debug-mode", "proxy-domains", "image-width", "image-height", "image-quality", "image-size", "max-msg-length", "max-participants", "max-audio-length", "max-theme-length", "max-description-length", "edit-timeout", "chats-page-size", "keep-connection", "sticker-sections", "stickers-suggestion", "invite-link", "invite-short", "invite-long", "invite-header", "max-cname-length", "v-size-grp", "t-ice-reconnect", "file-upload-max-size", "file-upload-unsupported-types", "music-files-enabled", "chats-preload-period", "max-favorite-chats", "disconnect-timeout", "max-attach-count", "push-alert-timeout", "live-location-enabled", "live-location-release-date", "live-location-send-timeout", "support-account", "support-email", "wakelock-on-push", "mentions_entity_names_limit", "max-readmarks", "max-video-duration-download", "talking-on-muted-mic-trigger-diff", "max-favorite-stickers", "max-favorite-sticker-sets", "min-sticker-size", "max-sticker-size", "default-sticker-size", "min-image-side-size", "min-duration-save-audio-start-time", "valid-interval-audio-start-time", "min-duration-playback-speed", "drafts-sync-enabled", "audio-transcription-locales", "scheduled-messages-enabled", "tracer-non-fatal-crashed-enabled", "subscription-timeout-seconds", "double-tap-reaction", "reactions-max", "react-errors", "msg-get-reactions-page-size", "wm-workers-limit", "wm-check-workers-count-interval-sec", "wm-backlog-worker-check-delay-sec", "wm-backlog-worker-backoff-delay-sec", "wm-workers-offset", "wm-analytics-enabled", "progress-diff-for-notify", "worker-progress-time-diff-for-notify-ms", "max-downloaded-size-for-notify-kb", "fb-exec-replace", "fb-exec-modifiers-names", "log-full", "log-sensitive", "anr-config", "debug-profile-info", "calls-endpoint", "fake-chats", "channels-enabled", "available-complaints", "in-app-review-triggers", "fake-in-app-review", "welcome-sticker-ids", "money-transfer-botid", "non-contact-sync-time", "non-contact-max-chunk-size", "non-contact-collection-interval", "edit-chat-type-screen-enabled", "gce", "lgce", "sse", "gsse", "grse", "gcas", "gcwr", "gcmpe", "account-nickname-enabled", "send-location-enabled", "reconnect-call-ringtone", "new-media-viewer-enabled", "media-viewer-video-collage-enabled", "new-uploader-enabled", "mytracker-enabled", "chat-video-autoplay-parallel-count", "chat-complaint-enabled", "bot-complaint-enabled", "calls-sdk-audio-dynamic-redundancy", "conn-timeouts", "safe-mode-enabled", "media-transform", "max-rate-call-threshold", "call-minimum-duration-to-rate", "call-rate", "send-queue-size", "webapp-ds-keys-count", "webapp-ss-keys-count", "webapp-biometry-enabled", "ext-sharing-video", "chat-invite-link-permissions-enabled", "chat-animoji-enabled", "edit-channel-type-screen-enabled", "chat-anim", "send-logs-interval-sec", "saved-messages-enabled", "saved-messages-aliases", "video-msg-enabled", "analytics-permissions", "stat-session-background-threshold", "bot-start-param", "js-download-delegate", "esia-enabled", "new-admin-permissions", "media-order", "bad-networ-indicator-config", "webm-stickers-enabled", "avatars-screen-enabled", "new-session-logic", "analytics-enabled", "mytracker-log-level", "show-vpn-snackbar", "search-webapps-showcase", "player-load-control", "prefs_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class PmsKey {
    private static final /* synthetic */ oz4 $ENTRIES;
    private static final /* synthetic */ PmsKey[] $VALUES;
    public static final xza Companion;
    private static final t97 keys$delegate;

    /* renamed from: set-unread-timeout, reason: not valid java name */
    public static final PmsKey f106setunreadtimeout = new PmsKey("set-unread-timeout", 0);
    public static final PmsKey proxy = new PmsKey("proxy", 1);

    /* renamed from: video-preview, reason: not valid java name */
    public static final PmsKey f120videopreview = new PmsKey("video-preview", 2);

    /* renamed from: debug-mode, reason: not valid java name */
    public static final PmsKey f24debugmode = new PmsKey("debug-mode", 3);

    /* renamed from: proxy-domains, reason: not valid java name */
    public static final PmsKey f93proxydomains = new PmsKey("proxy-domains", 4);

    /* renamed from: image-width, reason: not valid java name */
    public static final PmsKey f44imagewidth = new PmsKey("image-width", 5);

    /* renamed from: image-height, reason: not valid java name */
    public static final PmsKey f41imageheight = new PmsKey("image-height", 6);

    /* renamed from: image-quality, reason: not valid java name */
    public static final PmsKey f42imagequality = new PmsKey("image-quality", 7);

    /* renamed from: image-size, reason: not valid java name */
    public static final PmsKey f43imagesize = new PmsKey("image-size", 8);

    /* renamed from: max-msg-length, reason: not valid java name */
    public static final PmsKey f65maxmsglength = new PmsKey("max-msg-length", 9);

    /* renamed from: max-participants, reason: not valid java name */
    public static final PmsKey f66maxparticipants = new PmsKey("max-participants", 10);

    /* renamed from: max-audio-length, reason: not valid java name */
    public static final PmsKey f58maxaudiolength = new PmsKey("max-audio-length", 11);

    /* renamed from: max-theme-length, reason: not valid java name */
    public static final PmsKey f70maxthemelength = new PmsKey("max-theme-length", 12);

    /* renamed from: max-description-length, reason: not valid java name */
    public static final PmsKey f60maxdescriptionlength = new PmsKey("max-description-length", 13);

    /* renamed from: edit-timeout, reason: not valid java name */
    public static final PmsKey f32edittimeout = new PmsKey("edit-timeout", 14);

    /* renamed from: chats-page-size, reason: not valid java name */
    public static final PmsKey f21chatspagesize = new PmsKey("chats-page-size", 15);

    /* renamed from: keep-connection, reason: not valid java name */
    public static final PmsKey f51keepconnection = new PmsKey("keep-connection", 16);

    /* renamed from: sticker-sections, reason: not valid java name */
    public static final PmsKey f109stickersections = new PmsKey("sticker-sections", 17);

    /* renamed from: stickers-suggestion, reason: not valid java name */
    public static final PmsKey f110stickerssuggestion = new PmsKey("stickers-suggestion", 18);

    /* renamed from: invite-link, reason: not valid java name */
    public static final PmsKey f47invitelink = new PmsKey("invite-link", 19);

    /* renamed from: invite-short, reason: not valid java name */
    public static final PmsKey f49inviteshort = new PmsKey("invite-short", 20);

    /* renamed from: invite-long, reason: not valid java name */
    public static final PmsKey f48invitelong = new PmsKey("invite-long", 21);

    /* renamed from: invite-header, reason: not valid java name */
    public static final PmsKey f46inviteheader = new PmsKey("invite-header", 22);

    /* renamed from: max-cname-length, reason: not valid java name */
    public static final PmsKey f59maxcnamelength = new PmsKey("max-cname-length", 23);

    /* renamed from: v-size-grp, reason: not valid java name */
    public static final PmsKey f117vsizegrp = new PmsKey("v-size-grp", 24);

    /* renamed from: t-ice-reconnect, reason: not valid java name */
    public static final PmsKey f114ticereconnect = new PmsKey("t-ice-reconnect", 25);

    /* renamed from: file-upload-max-size, reason: not valid java name */
    public static final PmsKey f39fileuploadmaxsize = new PmsKey("file-upload-max-size", 26);

    /* renamed from: file-upload-unsupported-types, reason: not valid java name */
    public static final PmsKey f40fileuploadunsupportedtypes = new PmsKey("file-upload-unsupported-types", 27);

    /* renamed from: music-files-enabled, reason: not valid java name */
    public static final PmsKey f81musicfilesenabled = new PmsKey("music-files-enabled", 28);

    /* renamed from: chats-preload-period, reason: not valid java name */
    public static final PmsKey f22chatspreloadperiod = new PmsKey("chats-preload-period", 29);

    /* renamed from: max-favorite-chats, reason: not valid java name */
    public static final PmsKey f62maxfavoritechats = new PmsKey("max-favorite-chats", 30);

    /* renamed from: disconnect-timeout, reason: not valid java name */
    public static final PmsKey f27disconnecttimeout = new PmsKey("disconnect-timeout", 31);

    /* renamed from: max-attach-count, reason: not valid java name */
    public static final PmsKey f57maxattachcount = new PmsKey("max-attach-count", 32);

    /* renamed from: push-alert-timeout, reason: not valid java name */
    public static final PmsKey f94pushalerttimeout = new PmsKey("push-alert-timeout", 33);

    /* renamed from: live-location-enabled, reason: not valid java name */
    public static final PmsKey f52livelocationenabled = new PmsKey("live-location-enabled", 34);

    /* renamed from: live-location-release-date, reason: not valid java name */
    public static final PmsKey f53livelocationreleasedate = new PmsKey("live-location-release-date", 35);

    /* renamed from: live-location-send-timeout, reason: not valid java name */
    public static final PmsKey f54livelocationsendtimeout = new PmsKey("live-location-send-timeout", 36);

    /* renamed from: support-account, reason: not valid java name */
    public static final PmsKey f112supportaccount = new PmsKey("support-account", 37);

    /* renamed from: support-email, reason: not valid java name */
    public static final PmsKey f113supportemail = new PmsKey("support-email", 38);

    /* renamed from: wakelock-on-push, reason: not valid java name */
    public static final PmsKey f121wakelockonpush = new PmsKey("wakelock-on-push", 39);
    public static final PmsKey mentions_entity_names_limit = new PmsKey("mentions_entity_names_limit", 40);

    /* renamed from: max-readmarks, reason: not valid java name */
    public static final PmsKey f68maxreadmarks = new PmsKey("max-readmarks", 41);

    /* renamed from: max-video-duration-download, reason: not valid java name */
    public static final PmsKey f71maxvideodurationdownload = new PmsKey("max-video-duration-download", 42);

    /* renamed from: talking-on-muted-mic-trigger-diff, reason: not valid java name */
    public static final PmsKey f115talkingonmutedmictriggerdiff = new PmsKey("talking-on-muted-mic-trigger-diff", 43);

    /* renamed from: max-favorite-stickers, reason: not valid java name */
    public static final PmsKey f64maxfavoritestickers = new PmsKey("max-favorite-stickers", 44);

    /* renamed from: max-favorite-sticker-sets, reason: not valid java name */
    public static final PmsKey f63maxfavoritestickersets = new PmsKey("max-favorite-sticker-sets", 45);

    /* renamed from: min-sticker-size, reason: not valid java name */
    public static final PmsKey f78minstickersize = new PmsKey("min-sticker-size", 46);

    /* renamed from: max-sticker-size, reason: not valid java name */
    public static final PmsKey f69maxstickersize = new PmsKey("max-sticker-size", 47);

    /* renamed from: default-sticker-size, reason: not valid java name */
    public static final PmsKey f26defaultstickersize = new PmsKey("default-sticker-size", 48);

    /* renamed from: min-image-side-size, reason: not valid java name */
    public static final PmsKey f77minimagesidesize = new PmsKey("min-image-side-size", 49);

    /* renamed from: min-duration-save-audio-start-time, reason: not valid java name */
    public static final PmsKey f76mindurationsaveaudiostarttime = new PmsKey("min-duration-save-audio-start-time", 50);

    /* renamed from: valid-interval-audio-start-time, reason: not valid java name */
    public static final PmsKey f118validintervalaudiostarttime = new PmsKey("valid-interval-audio-start-time", 51);

    /* renamed from: min-duration-playback-speed, reason: not valid java name */
    public static final PmsKey f75mindurationplaybackspeed = new PmsKey("min-duration-playback-speed", 52);

    /* renamed from: drafts-sync-enabled, reason: not valid java name */
    public static final PmsKey f29draftssyncenabled = new PmsKey("drafts-sync-enabled", 53);

    /* renamed from: audio-transcription-locales, reason: not valid java name */
    public static final PmsKey f5audiotranscriptionlocales = new PmsKey("audio-transcription-locales", 54);

    /* renamed from: scheduled-messages-enabled, reason: not valid java name */
    public static final PmsKey f101scheduledmessagesenabled = new PmsKey("scheduled-messages-enabled", 55);

    /* renamed from: tracer-non-fatal-crashed-enabled, reason: not valid java name */
    public static final PmsKey f116tracernonfatalcrashedenabled = new PmsKey("tracer-non-fatal-crashed-enabled", 56);

    /* renamed from: subscription-timeout-seconds, reason: not valid java name */
    public static final PmsKey f111subscriptiontimeoutseconds = new PmsKey("subscription-timeout-seconds", 57);

    /* renamed from: double-tap-reaction, reason: not valid java name */
    public static final PmsKey f28doubletapreaction = new PmsKey("double-tap-reaction", 58);

    /* renamed from: reactions-max, reason: not valid java name */
    public static final PmsKey f96reactionsmax = new PmsKey("reactions-max", 59);

    /* renamed from: react-errors, reason: not valid java name */
    public static final PmsKey f95reacterrors = new PmsKey("react-errors", 60);

    /* renamed from: msg-get-reactions-page-size, reason: not valid java name */
    public static final PmsKey f80msggetreactionspagesize = new PmsKey("msg-get-reactions-page-size", 61);

    /* renamed from: wm-workers-limit, reason: not valid java name */
    public static final PmsKey f131wmworkerslimit = new PmsKey("wm-workers-limit", 62);

    /* renamed from: wm-check-workers-count-interval-sec, reason: not valid java name */
    public static final PmsKey f130wmcheckworkerscountintervalsec = new PmsKey("wm-check-workers-count-interval-sec", 63);

    /* renamed from: wm-backlog-worker-check-delay-sec, reason: not valid java name */
    public static final PmsKey f129wmbacklogworkercheckdelaysec = new PmsKey("wm-backlog-worker-check-delay-sec", 64);

    /* renamed from: wm-backlog-worker-backoff-delay-sec, reason: not valid java name */
    public static final PmsKey f128wmbacklogworkerbackoffdelaysec = new PmsKey("wm-backlog-worker-backoff-delay-sec", 65);

    /* renamed from: wm-workers-offset, reason: not valid java name */
    public static final PmsKey f132wmworkersoffset = new PmsKey("wm-workers-offset", 66);

    /* renamed from: wm-analytics-enabled, reason: not valid java name */
    public static final PmsKey f127wmanalyticsenabled = new PmsKey("wm-analytics-enabled", 67);

    /* renamed from: progress-diff-for-notify, reason: not valid java name */
    public static final PmsKey f92progressdifffornotify = new PmsKey("progress-diff-for-notify", 68);

    /* renamed from: worker-progress-time-diff-for-notify-ms, reason: not valid java name */
    public static final PmsKey f133workerprogresstimedifffornotifyms = new PmsKey("worker-progress-time-diff-for-notify-ms", 69);

    /* renamed from: max-downloaded-size-for-notify-kb, reason: not valid java name */
    public static final PmsKey f61maxdownloadedsizefornotifykb = new PmsKey("max-downloaded-size-for-notify-kb", 70);

    /* renamed from: fb-exec-replace, reason: not valid java name */
    public static final PmsKey f38fbexecreplace = new PmsKey("fb-exec-replace", 71);

    /* renamed from: fb-exec-modifiers-names, reason: not valid java name */
    public static final PmsKey f37fbexecmodifiersnames = new PmsKey("fb-exec-modifiers-names", 72);

    /* renamed from: log-full, reason: not valid java name */
    public static final PmsKey f55logfull = new PmsKey("log-full", 73);

    /* renamed from: log-sensitive, reason: not valid java name */
    public static final PmsKey f56logsensitive = new PmsKey("log-sensitive", 74);

    /* renamed from: anr-config, reason: not valid java name */
    public static final PmsKey f4anrconfig = new PmsKey("anr-config", 75);

    /* renamed from: debug-profile-info, reason: not valid java name */
    public static final PmsKey f25debugprofileinfo = new PmsKey("debug-profile-info", 76);

    /* renamed from: calls-endpoint, reason: not valid java name */
    public static final PmsKey f13callsendpoint = new PmsKey("calls-endpoint", 77);

    /* renamed from: fake-chats, reason: not valid java name */
    public static final PmsKey f35fakechats = new PmsKey("fake-chats", 78);

    /* renamed from: channels-enabled, reason: not valid java name */
    public static final PmsKey f15channelsenabled = new PmsKey("channels-enabled", 79);

    /* renamed from: available-complaints, reason: not valid java name */
    public static final PmsKey f6availablecomplaints = new PmsKey("available-complaints", 80);

    /* renamed from: in-app-review-triggers, reason: not valid java name */
    public static final PmsKey f45inappreviewtriggers = new PmsKey("in-app-review-triggers", 81);

    /* renamed from: fake-in-app-review, reason: not valid java name */
    public static final PmsKey f36fakeinappreview = new PmsKey("fake-in-app-review", 82);

    /* renamed from: welcome-sticker-ids, reason: not valid java name */
    public static final PmsKey f126welcomestickerids = new PmsKey("welcome-sticker-ids", 83);

    /* renamed from: money-transfer-botid, reason: not valid java name */
    public static final PmsKey f79moneytransferbotid = new PmsKey("money-transfer-botid", 84);

    /* renamed from: non-contact-sync-time, reason: not valid java name */
    public static final PmsKey f90noncontactsynctime = new PmsKey("non-contact-sync-time", 85);

    /* renamed from: non-contact-max-chunk-size, reason: not valid java name */
    public static final PmsKey f89noncontactmaxchunksize = new PmsKey("non-contact-max-chunk-size", 86);

    /* renamed from: non-contact-collection-interval, reason: not valid java name */
    public static final PmsKey f88noncontactcollectioninterval = new PmsKey("non-contact-collection-interval", 87);

    /* renamed from: edit-chat-type-screen-enabled, reason: not valid java name */
    public static final PmsKey f31editchattypescreenenabled = new PmsKey("edit-chat-type-screen-enabled", 88);
    public static final PmsKey gce = new PmsKey("gce", 89);
    public static final PmsKey lgce = new PmsKey("lgce", 90);
    public static final PmsKey sse = new PmsKey("sse", 91);
    public static final PmsKey gsse = new PmsKey("gsse", 92);
    public static final PmsKey grse = new PmsKey("grse", 93);
    public static final PmsKey gcas = new PmsKey("gcas", 94);
    public static final PmsKey gcwr = new PmsKey("gcwr", 95);
    public static final PmsKey gcmpe = new PmsKey("gcmpe", 96);

    /* renamed from: account-nickname-enabled, reason: not valid java name */
    public static final PmsKey f1accountnicknameenabled = new PmsKey("account-nickname-enabled", 97);

    /* renamed from: send-location-enabled, reason: not valid java name */
    public static final PmsKey f103sendlocationenabled = new PmsKey("send-location-enabled", 98);

    /* renamed from: reconnect-call-ringtone, reason: not valid java name */
    public static final PmsKey f97reconnectcallringtone = new PmsKey("reconnect-call-ringtone", 99);

    /* renamed from: new-media-viewer-enabled, reason: not valid java name */
    public static final PmsKey f85newmediaviewerenabled = new PmsKey("new-media-viewer-enabled", 100);

    /* renamed from: media-viewer-video-collage-enabled, reason: not valid java name */
    public static final PmsKey f74mediaviewervideocollageenabled = new PmsKey("media-viewer-video-collage-enabled", HttpStatus.SC_SWITCHING_PROTOCOLS);

    /* renamed from: new-uploader-enabled, reason: not valid java name */
    public static final PmsKey f87newuploaderenabled = new PmsKey("new-uploader-enabled", HttpStatus.SC_PROCESSING);

    /* renamed from: mytracker-enabled, reason: not valid java name */
    public static final PmsKey f82mytrackerenabled = new PmsKey("mytracker-enabled", 103);

    /* renamed from: chat-video-autoplay-parallel-count, reason: not valid java name */
    public static final PmsKey f20chatvideoautoplayparallelcount = new PmsKey("chat-video-autoplay-parallel-count", 104);

    /* renamed from: chat-complaint-enabled, reason: not valid java name */
    public static final PmsKey f18chatcomplaintenabled = new PmsKey("chat-complaint-enabled", 105);

    /* renamed from: bot-complaint-enabled, reason: not valid java name */
    public static final PmsKey f9botcomplaintenabled = new PmsKey("bot-complaint-enabled", 106);

    /* renamed from: calls-sdk-audio-dynamic-redundancy, reason: not valid java name */
    public static final PmsKey f14callssdkaudiodynamicredundancy = new PmsKey("calls-sdk-audio-dynamic-redundancy", 107);

    /* renamed from: conn-timeouts, reason: not valid java name */
    public static final PmsKey f23conntimeouts = new PmsKey("conn-timeouts", 108);

    /* renamed from: safe-mode-enabled, reason: not valid java name */
    public static final PmsKey f98safemodeenabled = new PmsKey("safe-mode-enabled", 109);

    /* renamed from: media-transform, reason: not valid java name */
    public static final PmsKey f73mediatransform = new PmsKey("media-transform", 110);

    /* renamed from: max-rate-call-threshold, reason: not valid java name */
    public static final PmsKey f67maxratecallthreshold = new PmsKey("max-rate-call-threshold", 111);

    /* renamed from: call-minimum-duration-to-rate, reason: not valid java name */
    public static final PmsKey f11callminimumdurationtorate = new PmsKey("call-minimum-duration-to-rate", 112);

    /* renamed from: call-rate, reason: not valid java name */
    public static final PmsKey f12callrate = new PmsKey("call-rate", 113);

    /* renamed from: send-queue-size, reason: not valid java name */
    public static final PmsKey f105sendqueuesize = new PmsKey("send-queue-size", 114);

    /* renamed from: webapp-ds-keys-count, reason: not valid java name */
    public static final PmsKey f123webappdskeyscount = new PmsKey("webapp-ds-keys-count", 115);

    /* renamed from: webapp-ss-keys-count, reason: not valid java name */
    public static final PmsKey f124webappsskeyscount = new PmsKey("webapp-ss-keys-count", 116);

    /* renamed from: webapp-biometry-enabled, reason: not valid java name */
    public static final PmsKey f122webappbiometryenabled = new PmsKey("webapp-biometry-enabled", 117);

    /* renamed from: ext-sharing-video, reason: not valid java name */
    public static final PmsKey f34extsharingvideo = new PmsKey("ext-sharing-video", 118);

    /* renamed from: chat-invite-link-permissions-enabled, reason: not valid java name */
    public static final PmsKey f19chatinvitelinkpermissionsenabled = new PmsKey("chat-invite-link-permissions-enabled", 119);

    /* renamed from: chat-animoji-enabled, reason: not valid java name */
    public static final PmsKey f17chatanimojienabled = new PmsKey("chat-animoji-enabled", 120);

    /* renamed from: edit-channel-type-screen-enabled, reason: not valid java name */
    public static final PmsKey f30editchanneltypescreenenabled = new PmsKey("edit-channel-type-screen-enabled", 121);

    /* renamed from: chat-anim, reason: not valid java name */
    public static final PmsKey f16chatanim = new PmsKey("chat-anim", 122);

    /* renamed from: send-logs-interval-sec, reason: not valid java name */
    public static final PmsKey f104sendlogsintervalsec = new PmsKey("send-logs-interval-sec", 123);

    /* renamed from: saved-messages-enabled, reason: not valid java name */
    public static final PmsKey f100savedmessagesenabled = new PmsKey("saved-messages-enabled", 124);

    /* renamed from: saved-messages-aliases, reason: not valid java name */
    public static final PmsKey f99savedmessagesaliases = new PmsKey("saved-messages-aliases", 125);

    /* renamed from: video-msg-enabled, reason: not valid java name */
    public static final PmsKey f119videomsgenabled = new PmsKey("video-msg-enabled", 126);

    /* renamed from: analytics-permissions, reason: not valid java name */
    public static final PmsKey f3analyticspermissions = new PmsKey("analytics-permissions", 127);

    /* renamed from: stat-session-background-threshold, reason: not valid java name */
    public static final PmsKey f108statsessionbackgroundthreshold = new PmsKey("stat-session-background-threshold", 128);

    /* renamed from: bot-start-param, reason: not valid java name */
    public static final PmsKey f10botstartparam = new PmsKey("bot-start-param", 129);

    /* renamed from: js-download-delegate, reason: not valid java name */
    public static final PmsKey f50jsdownloaddelegate = new PmsKey("js-download-delegate", 130);

    /* renamed from: esia-enabled, reason: not valid java name */
    public static final PmsKey f33esiaenabled = new PmsKey("esia-enabled", 131);

    /* renamed from: new-admin-permissions, reason: not valid java name */
    public static final PmsKey f84newadminpermissions = new PmsKey("new-admin-permissions", 132);

    /* renamed from: media-order, reason: not valid java name */
    public static final PmsKey f72mediaorder = new PmsKey("media-order", 133);

    /* renamed from: bad-networ-indicator-config, reason: not valid java name */
    public static final PmsKey f8badnetworindicatorconfig = new PmsKey("bad-networ-indicator-config", 134);

    /* renamed from: webm-stickers-enabled, reason: not valid java name */
    public static final PmsKey f125webmstickersenabled = new PmsKey("webm-stickers-enabled", 135);

    /* renamed from: avatars-screen-enabled, reason: not valid java name */
    public static final PmsKey f7avatarsscreenenabled = new PmsKey("avatars-screen-enabled", 136);

    /* renamed from: new-session-logic, reason: not valid java name */
    public static final PmsKey f86newsessionlogic = new PmsKey("new-session-logic", 137);

    /* renamed from: analytics-enabled, reason: not valid java name */
    public static final PmsKey f2analyticsenabled = new PmsKey("analytics-enabled", 138);

    /* renamed from: mytracker-log-level, reason: not valid java name */
    public static final PmsKey f83mytrackerloglevel = new PmsKey("mytracker-log-level", 139);

    /* renamed from: show-vpn-snackbar, reason: not valid java name */
    public static final PmsKey f107showvpnsnackbar = new PmsKey("show-vpn-snackbar", 140);

    /* renamed from: search-webapps-showcase, reason: not valid java name */
    public static final PmsKey f102searchwebappsshowcase = new PmsKey("search-webapps-showcase", 141);

    /* renamed from: player-load-control, reason: not valid java name */
    public static final PmsKey f91playerloadcontrol = new PmsKey("player-load-control", 142);

    private static final /* synthetic */ PmsKey[] $values() {
        return new PmsKey[]{f106setunreadtimeout, proxy, f120videopreview, f24debugmode, f93proxydomains, f44imagewidth, f41imageheight, f42imagequality, f43imagesize, f65maxmsglength, f66maxparticipants, f58maxaudiolength, f70maxthemelength, f60maxdescriptionlength, f32edittimeout, f21chatspagesize, f51keepconnection, f109stickersections, f110stickerssuggestion, f47invitelink, f49inviteshort, f48invitelong, f46inviteheader, f59maxcnamelength, f117vsizegrp, f114ticereconnect, f39fileuploadmaxsize, f40fileuploadunsupportedtypes, f81musicfilesenabled, f22chatspreloadperiod, f62maxfavoritechats, f27disconnecttimeout, f57maxattachcount, f94pushalerttimeout, f52livelocationenabled, f53livelocationreleasedate, f54livelocationsendtimeout, f112supportaccount, f113supportemail, f121wakelockonpush, mentions_entity_names_limit, f68maxreadmarks, f71maxvideodurationdownload, f115talkingonmutedmictriggerdiff, f64maxfavoritestickers, f63maxfavoritestickersets, f78minstickersize, f69maxstickersize, f26defaultstickersize, f77minimagesidesize, f76mindurationsaveaudiostarttime, f118validintervalaudiostarttime, f75mindurationplaybackspeed, f29draftssyncenabled, f5audiotranscriptionlocales, f101scheduledmessagesenabled, f116tracernonfatalcrashedenabled, f111subscriptiontimeoutseconds, f28doubletapreaction, f96reactionsmax, f95reacterrors, f80msggetreactionspagesize, f131wmworkerslimit, f130wmcheckworkerscountintervalsec, f129wmbacklogworkercheckdelaysec, f128wmbacklogworkerbackoffdelaysec, f132wmworkersoffset, f127wmanalyticsenabled, f92progressdifffornotify, f133workerprogresstimedifffornotifyms, f61maxdownloadedsizefornotifykb, f38fbexecreplace, f37fbexecmodifiersnames, f55logfull, f56logsensitive, f4anrconfig, f25debugprofileinfo, f13callsendpoint, f35fakechats, f15channelsenabled, f6availablecomplaints, f45inappreviewtriggers, f36fakeinappreview, f126welcomestickerids, f79moneytransferbotid, f90noncontactsynctime, f89noncontactmaxchunksize, f88noncontactcollectioninterval, f31editchattypescreenenabled, gce, lgce, sse, gsse, grse, gcas, gcwr, gcmpe, f1accountnicknameenabled, f103sendlocationenabled, f97reconnectcallringtone, f85newmediaviewerenabled, f74mediaviewervideocollageenabled, f87newuploaderenabled, f82mytrackerenabled, f20chatvideoautoplayparallelcount, f18chatcomplaintenabled, f9botcomplaintenabled, f14callssdkaudiodynamicredundancy, f23conntimeouts, f98safemodeenabled, f73mediatransform, f67maxratecallthreshold, f11callminimumdurationtorate, f12callrate, f105sendqueuesize, f123webappdskeyscount, f124webappsskeyscount, f122webappbiometryenabled, f34extsharingvideo, f19chatinvitelinkpermissionsenabled, f17chatanimojienabled, f30editchanneltypescreenenabled, f16chatanim, f104sendlogsintervalsec, f100savedmessagesenabled, f99savedmessagesaliases, f119videomsgenabled, f3analyticspermissions, f108statsessionbackgroundthreshold, f10botstartparam, f50jsdownloaddelegate, f33esiaenabled, f84newadminpermissions, f72mediaorder, f8badnetworindicatorconfig, f125webmstickersenabled, f7avatarsscreenenabled, f86newsessionlogic, f2analyticsenabled, f83mytrackerloglevel, f107showvpnsnackbar, f102searchwebappsshowcase, f91playerloadcontrol};
    }

    static {
        PmsKey[] pmsKeyArr$values = $values();
        $VALUES = pmsKeyArr$values;
        $ENTRIES = new pz4(pmsKeyArr$values);
        Companion = new xza();
        keys$delegate = new r7e(new qga(19));
    }

    private PmsKey(String str, int i) {
    }

    public static oz4 getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map keys_delegate$lambda$1() {
        oz4 entries = getEntries();
        int iS = ju7.S(q23.H(entries, 10));
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        for (Object obj : entries) {
            linkedHashMap.put(((PmsKey) obj).name(), obj);
        }
        return linkedHashMap;
    }

    public static PmsKey valueOf(String str) {
        return (PmsKey) Enum.valueOf(PmsKey.class, str);
    }

    public static PmsKey[] values() {
        return (PmsKey[]) $VALUES.clone();
    }

    public final String fullContentString$prefs_release() {
        return wn6.i("\"", name(), "\"");
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }
}
