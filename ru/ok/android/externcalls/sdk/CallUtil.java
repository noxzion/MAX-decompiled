package ru.ok.android.externcalls.sdk;

import defpackage.ce1;
import defpackage.de1;
import defpackage.ee1;
import defpackage.fe1;
import defpackage.ge1;
import defpackage.mn;
import defpackage.xp0;
import defpackage.xwb;
import defpackage.ywb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;

/* loaded from: classes2.dex */
public class CallUtil {
    static final xwb LOG = new xwb() { // from class: ru.ok.android.externcalls.sdk.CallUtil.1
        @Override // defpackage.xwb
        public /* bridge */ /* synthetic */ void log(String str, String str2) {
        }

        @Override // defpackage.xwb
        public /* bridge */ /* synthetic */ void logException(String str, String str2, Throwable th) {
        }

        @Override // defpackage.xwb
        public /* bridge */ /* synthetic */ void reportException(String str, String str2, Throwable th) {
        }
    };
    static final ywb LOG_CONFIGURATION = new ywb() { // from class: ru.ok.android.externcalls.sdk.CallUtil.2
        @Override // defpackage.ywb
        public /* bridge */ /* synthetic */ boolean shouldHideSensitiveInformation() {
            return false;
        }
    };

    public static List<String> collectOpponentExternalIds(ParticipantStore participantStore, ParticipantId participantId) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationParticipant> it = participantStore.iterator();
        while (it.hasNext()) {
            ConversationParticipant next = it.next();
            if (next.getExternalId() != null && !next.getExternalId().equals(participantId)) {
                arrayList.add(next.getExternalId().id);
            }
        }
        return arrayList;
    }

    public static List<Long> collectOpponentInternalIds(ParticipantStore participantStore, ge1 ge1Var) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationParticipant> it = participantStore.iterator();
        while (it.hasNext()) {
            ConversationParticipant next = it.next();
            if (next.getInternalId() != null && !next.getInternalId().equals(ge1Var)) {
                arrayList.add(Long.valueOf(next.getInternalId().a));
            }
        }
        return arrayList;
    }

    public static ce1 createBitrates() {
        ce1 ce1Var = new ce1();
        ce1Var.a = 204800;
        ce1Var.b = 512000;
        ce1Var.c = 2048000;
        ce1Var.d = 2048000;
        ce1Var.e = 16384;
        ce1Var.f = 32768;
        ce1Var.g = 65536;
        ce1Var.h = 65536;
        return ce1Var;
    }

    public static fe1 createCallParams(ConversationBuilder conversationBuilder) {
        ce1 ce1VarCreateBitrates = conversationBuilder.bitrates;
        if (ce1VarCreateBitrates == null) {
            ce1VarCreateBitrates = createBitrates();
        }
        ce1 ce1Var = ce1VarCreateBitrates;
        de1 de1Var = conversationBuilder.experiments;
        ee1 ee1Var = de1Var.f;
        if (ee1Var == null) {
            ee1Var = new ee1(conversationBuilder.mediaReceivingTimeoutMs);
        }
        fe1 fe1Var = new fe1(ce1Var, ee1Var, conversationBuilder.dnsResolverEnabled, conversationBuilder.isConsumerUpdateEnabled, conversationBuilder.isOnDemandTracksEnabled, conversationBuilder.enableLossRttBadConnectionHandling, conversationBuilder.additionalWhitelistedCodecPrefixes, conversationBuilder.isDataChannelScreenshareRecvEnabled, conversationBuilder.isDataChannelScreenshareSendEnabled, conversationBuilder.videoTracksCount, conversationBuilder.fastRecoverEnabled, conversationBuilder.sessionIdEnabled, conversationBuilder.isWaitingRoomActivated, conversationBuilder.isSignalingDefaultValuesFilteringEnabled, conversationBuilder.isWebRTCCodecFilteringEnabled, conversationBuilder.audioCodecs, conversationBuilder.videoCodecs, conversationBuilder.showLocalVideoInOriginalQuality, conversationBuilder.isSessionRoomsFeatureEnabled, new mn(new xp0(conversationBuilder.isMediaAdaptationFeatureEnabledForP2PCall, conversationBuilder.ptpCallMediaAdaptationConfig), new xp0(conversationBuilder.isMediaAdaptationFeatureEnabledForGroupCall, conversationBuilder.groupCallMediaAdaptationConfig), false, 5), conversationBuilder.isAsrOnlineEnabled, de1Var, conversationBuilder.isAudienceModeEnabled, conversationBuilder.serverTopologySuspendBelowMinBitrate, conversationBuilder.isFastScreenCaptureEnabled, conversationBuilder.isDeviceAudioShareEnabled, conversationBuilder.badNetworkIndicatorConfig);
        fe1Var.c = true;
        return fe1Var;
    }
}
