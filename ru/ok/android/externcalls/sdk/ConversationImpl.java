package ru.ok.android.externcalls.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import defpackage.ane;
import defpackage.at1;
import defpackage.axb;
import defpackage.bi;
import defpackage.c2b;
import defpackage.cc9;
import defpackage.ce6;
import defpackage.cef;
import defpackage.cnc;
import defpackage.cs9;
import defpackage.ct3;
import defpackage.cx0;
import defpackage.d59;
import defpackage.de;
import defpackage.de6;
import defpackage.dhd;
import defpackage.dt3;
import defpackage.dx0;
import defpackage.e79;
import defpackage.ee6;
import defpackage.eef;
import defpackage.eje;
import defpackage.et3;
import defpackage.ez3;
import defpackage.f5;
import defpackage.f73;
import defpackage.fe1;
import defpackage.fe6;
import defpackage.fje;
import defpackage.ft3;
import defpackage.fx0;
import defpackage.g41;
import defpackage.g79;
import defpackage.ge1;
import defpackage.gia;
import defpackage.gw2;
import defpackage.gx0;
import defpackage.h51;
import defpackage.h79;
import defpackage.i51;
import defpackage.ie1;
import defpackage.j50;
import defpackage.j67;
import defpackage.j8e;
import defpackage.je1;
import defpackage.jic;
import defpackage.jl7;
import defpackage.jue;
import defpackage.k2e;
import defpackage.ke1;
import defpackage.kl;
import defpackage.lcd;
import defpackage.lf3;
import defpackage.lfd;
import defpackage.m51;
import defpackage.mcd;
import defpackage.mfd;
import defpackage.mj0;
import defpackage.mw0;
import defpackage.mw9;
import defpackage.n54;
import defpackage.n83;
import defpackage.nj0;
import defpackage.nl1;
import defpackage.no3;
import defpackage.ob1;
import defpackage.oc9;
import defpackage.ocd;
import defpackage.oe1;
import defpackage.of3;
import defpackage.otf;
import defpackage.ox3;
import defpackage.pc1;
import defpackage.pc9;
import defpackage.pd4;
import defpackage.pe1;
import defpackage.pf3;
import defpackage.pn1;
import defpackage.q2d;
import defpackage.qf8;
import defpackage.qw0;
import defpackage.qw9;
import defpackage.r27;
import defpackage.rh;
import defpackage.s16;
import defpackage.sbc;
import defpackage.sf1;
import defpackage.stf;
import defpackage.tqd;
import defpackage.u16;
import defpackage.uy4;
import defpackage.v2d;
import defpackage.v82;
import defpackage.vka;
import defpackage.vw0;
import defpackage.w2d;
import defpackage.x66;
import defpackage.x87;
import defpackage.xi4;
import defpackage.xwb;
import defpackage.y41;
import defpackage.yhd;
import defpackage.yu1;
import defpackage.ywb;
import defpackage.zdd;
import defpackage.zk7;
import defpackage.zla;
import defpackage.zx1;
import defpackage.zx9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.android.externcalls.sdk.api.CallInfo;
import ru.ok.android.externcalls.sdk.api.ChatHistoryEntry;
import ru.ok.android.externcalls.sdk.api.ConversationParams;
import ru.ok.android.externcalls.sdk.api.ExternApiException;
import ru.ok.android.externcalls.sdk.api.InternalIdResponse;
import ru.ok.android.externcalls.sdk.api.JoinByIdResponse;
import ru.ok.android.externcalls.sdk.api.OkApiService;
import ru.ok.android.externcalls.sdk.api.UnwrappingParser;
import ru.ok.android.externcalls.sdk.api.extern.ExternErrorParser;
import ru.ok.android.externcalls.sdk.api.retry.RetryKt;
import ru.ok.android.externcalls.sdk.asr.AsrManager;
import ru.ok.android.externcalls.sdk.asr.internal.AsrManagerImpl;
import ru.ok.android.externcalls.sdk.asr.internal.commands.AsrCommandsExecutorImpl;
import ru.ok.android.externcalls.sdk.asr.internal.listeners.AsrListenerManager;
import ru.ok.android.externcalls.sdk.asr.internal.listeners.AsrListenerManagerImpl;
import ru.ok.android.externcalls.sdk.asr_online.AsrOnlineManager;
import ru.ok.android.externcalls.sdk.asr_online.internal.AsrOnlineManagerImpl;
import ru.ok.android.externcalls.sdk.asr_online.internal.commands.AsrOnlineCommandsExecutorImpl;
import ru.ok.android.externcalls.sdk.asr_online.internal.listeners.AsrOnlineListenerManagerImpl;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.audio.NoiseSuppressionManager;
import ru.ok.android.externcalls.sdk.audio.internal.MicrophoneManagerImpl;
import ru.ok.android.externcalls.sdk.audio.internal.NoiseSuppressionManagerImpl;
import ru.ok.android.externcalls.sdk.capabilities.SignalingCapabilities;
import ru.ok.android.externcalls.sdk.chat.ChatManager;
import ru.ok.android.externcalls.sdk.chat.ChatStateListener;
import ru.ok.android.externcalls.sdk.chat.internal.ChatManagerImpl;
import ru.ok.android.externcalls.sdk.chat.internal.command.ChatCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.chat.internal.listener.ChatListenerManagerImpl;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionManager;
import ru.ok.android.externcalls.sdk.connection.internal.MediaConnectionManagerImpl;
import ru.ok.android.externcalls.sdk.contacts.ContactCallManager;
import ru.ok.android.externcalls.sdk.contacts.internal.ContactCallManagerImpl;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;
import ru.ok.android.externcalls.sdk.conversation.internal.actions.Action;
import ru.ok.android.externcalls.sdk.conversation.internal.actions.ActionParams;
import ru.ok.android.externcalls.sdk.conversation.internal.actions.ActionResult;
import ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare;
import ru.ok.android.externcalls.sdk.dev.DebugManager;
import ru.ok.android.externcalls.sdk.dev.internal.DebugManagerImpl;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.events.HangupHint;
import ru.ok.android.externcalls.sdk.events.MultiEventListener;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.android.externcalls.sdk.feature.ConversationFeatureManager;
import ru.ok.android.externcalls.sdk.feature.ConversationFeatureManagerImpl;
import ru.ok.android.externcalls.sdk.feature.internal.commands.ConversationFeatureCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.feature.internal.listener.ConversationFeatureListenersImpl;
import ru.ok.android.externcalls.sdk.feedback.FeedbackManager;
import ru.ok.android.externcalls.sdk.feedback.internal.FeedbackManagerImpl;
import ru.ok.android.externcalls.sdk.feedback.internal.commands.FeedbackCommandsExecutorImpl;
import ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManager;
import ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManagerImpl;
import ru.ok.android.externcalls.sdk.id.CallExternalIdConverter;
import ru.ok.android.externcalls.sdk.id.ExternalIdsResolver;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.IdUtils;
import ru.ok.android.externcalls.sdk.id.InternalIdsResolver;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.mapping.ExternalToInternalIdsMapper;
import ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver;
import ru.ok.android.externcalls.sdk.id.mapping.IdsMapper;
import ru.ok.android.externcalls.sdk.id.mapping.InternalToExternalIdsMapper;
import ru.ok.android.externcalls.sdk.id.peer.PeerIdGenerator;
import ru.ok.android.externcalls.sdk.log.ExtLogger;
import ru.ok.android.externcalls.sdk.media.mute.MediaMuteManager;
import ru.ok.android.externcalls.sdk.media.mute.internal.MediaMuteManagerImpl;
import ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.media.mute.internal.listener.MediaMuteListenerManager;
import ru.ok.android.externcalls.sdk.media.mute.internal.listener.MediaMuteListenerManagerImpl;
import ru.ok.android.externcalls.sdk.net.NetworkConnectionManager;
import ru.ok.android.externcalls.sdk.net.internal.NetworkConnectionManagerImpl;
import ru.ok.android.externcalls.sdk.participant.AddParticipantsCommands;
import ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStateChanger;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl;
import ru.ok.android.externcalls.sdk.rate.RateCallData;
import ru.ok.android.externcalls.sdk.rate.RateManager;
import ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl;
import ru.ok.android.externcalls.sdk.record.RecordManager;
import ru.ok.android.externcalls.sdk.record.internal.RecordManagerImpl;
import ru.ok.android.externcalls.sdk.renderer.ConversationRenderers;
import ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager;
import ru.ok.android.externcalls.sdk.sessionroom.internal.SessionRoomsManagerImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantStatesHandler;
import ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantsDataProviderImpl;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.externcalls.sdk.stat.ConversationStats;
import ru.ok.android.externcalls.sdk.stat.signaling.SignalingStat;
import ru.ok.android.externcalls.sdk.stat.supportedcodecs.SupportedCodecsStatistics;
import ru.ok.android.externcalls.sdk.stereo.StereoRoomManager;
import ru.ok.android.externcalls.sdk.stereo.internal.StereoRoomManagerImpl;
import ru.ok.android.externcalls.sdk.stereo.internal.command.StereoRoomCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.stereo.internal.listener.StereoRoomListenerManagerImpl;
import ru.ok.android.externcalls.sdk.urlsharing.external.UrlSharingManager;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.UrlSharingManagerImpl;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.commands.UrlSharingCommandsExecutorImpl;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.listener.UrlSharingListenerManagerImpl;
import ru.ok.android.externcalls.sdk.util.CallsThreadUtilsKt;
import ru.ok.android.externcalls.sdk.video.CameraManager;
import ru.ok.android.externcalls.sdk.video.DisplayLayoutSender;
import ru.ok.android.externcalls.sdk.video.ScreenCaptureManager;
import ru.ok.android.externcalls.sdk.video.VideoRenderManager;
import ru.ok.android.externcalls.sdk.video.internal.CameraManagerImpl;
import ru.ok.android.externcalls.sdk.video.internal.DisplayLayoutSenderImpl;
import ru.ok.android.externcalls.sdk.video.internal.ScreenCaptureManagerImpl;
import ru.ok.android.externcalls.sdk.video.internal.VideoRenderManagerImpl;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipantsUpdate;
import ru.ok.android.externcalls.sdk.watch_together.WatchTogetherPlayer;
import ru.ok.android.externcalls.sdk.watch_together.internal.WatchTogetherPlayerImpl;
import ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.watch_together.internal.listener.WatchTogetherListenerManager;
import ru.ok.android.externcalls.sdk.watch_together.internal.listener.WatchTogetherListenerManagerImpl;
import ru.ok.android.externcalls.sdk.watch_together.internal.sessionroom.SessionRoomWatchTogetherHandler;
import ru.ok.android.webrtc.SignalingErrors$CallIsUnfeasibleError;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
class ConversationImpl implements Conversation {
    private static final float AUDIO_LEVEL_CLAMP_MAX = 10000.0f;
    private static final float AUDIO_LEVEL_MIN = 1000.0f;
    private static final String LOG_TAG = "Conversation";
    private final AddParticipantsCommands addParticipantsCommands;
    private final bi animojiDataSupplier;
    private String anonToken;
    private final mw9 api;
    private final OkApiService apiService;
    private final AsrListenerManagerImpl asrListenerManager;
    private final AsrManager asrManager;
    private final AsrOnlineManagerImpl asrOnlineManager;
    private final int audioLevelFrequencyMs;
    private final AudioSampleEnergyCalculator audioSampleEnergyCalculator;
    private boolean audioSampleEnergyCalculatorRegistered;
    private final gx0 call;
    private CallInfo callInfo;
    private final fe1 callParams;
    private final Runnable callParticipantResolutionRunnable;
    private final CameraManager cameraManager;
    private final ChatListenerManagerImpl chatListenerManager;
    private final ChatManagerImpl chatManager;
    private final ChatStateListener chatStateListener;
    private final ct3 cidProvider;
    private final ContactCallManagerImpl contactCallManager;
    private final ConversationFeatureListenersImpl conversationFeatureListeners;
    private final ConversationFeatureManagerImpl conversationFeatureManager;
    private ConversationParams conversationParams;
    private final ConversationStats conversationStats;
    private final ConversationFactory creator;
    private final DebugManager debugManager;
    private final DisplayLayoutSender displayLayoutSender;
    private final n83 disposable;
    private final MultiEventListener eventListener;
    private final ExecutorService executorService;
    private boolean expectedChat;
    private final ExternalIdsResolver externalIdsResolver;
    private final FeedbackListenerManagerImpl feedbackListenerManager;
    private final FeedbackManager feedbackManager;
    private boolean forceRelayPolicy;
    private final boolean hotStart;
    private final IdMappingWrapper idMappingWrapper;
    private volatile boolean inited;
    private final String initialJoinLink;
    private ConversationParticipant initialOpponent;
    private final IdsMapper<ParticipantId, ge1> internalIdsMapper;
    private final InternalIdsResolver internalIdsResolver;
    private final boolean isAnswer;
    private final boolean isCaller;
    private boolean isConcurrent;
    private boolean isConcurrentByApi;
    private final ListenerImpl listener;
    private final LocalIdMappings localIdMappings;
    private final Locale locale;
    private final xwb log;
    private final ywb logConfiguration;
    private final Handler mainThreadHandler;

    /* renamed from: me, reason: collision with root package name */
    private final ConversationParticipant f136me;
    private final MediaConnectionManagerImpl mediaConnectionManager;
    private final MediaMuteListenerManagerImpl mediaMuteListenerManager;
    private final MediaMuteManagerImpl mediaMuteManager;
    private final MicrophoneManager microphoneManager;
    private final NetworkConnectionManager networkConnectionManager;
    private final NoiseSuppressionManager noiseSuppressionManager;
    private final ParticipantStatesManagerImpl participantStatesManager;
    private final ParticipantsUpdater participantsUpdater;
    private final PeerIdGenerator peerIdGenerator;
    private final c2b preferencesHelper;
    private volatile boolean prepared;
    private final RateManagerImpl rateManager;
    private final RecordManagerImpl recordManager;
    private final ScreenCaptureManager screenCaptureManager;
    private final SessionRoomsManagerImpl sessionRoomManager;
    private final SessionRoomParticipantStatesHandler sessionRoomParticipantStatesHandler;
    private final SessionRoomWatchTogetherHandler sessionRoomWatchTogetherHandler;
    private eef signalingTransport;
    private final StartCallApiParams startCallApiParams;
    private final ExtLogger stat;
    private final AtomicReference<Conversation.State> state;
    private final Object stateTransitionLock = new Object();
    private final StereoRoomManagerImpl stereoRoomManager;
    private final ParticipantStore store;
    private final UrlSharingListenerManagerImpl urlSharingListenerManager;
    private final UrlSharingManagerImpl urlSharingManager;
    private final String version;
    private final VideoRenderManager videoRenderManager;
    private final pd4 videoRendererProvider;
    private final WaitingRoomParticipants waitingRoomParticipants;
    private volatile boolean wantsApiHangup;
    private volatile boolean wasHungUp;
    private final WatchTogetherListenerManagerImpl watchTogetherListenerManager;
    private final WatchTogetherPlayer watchTogetherPlayer;

    /* renamed from: ru.ok.android.externcalls.sdk.ConversationImpl$1, reason: invalid class name */
    public class AnonymousClass1 extends AudioSampleEnergyCalculator {
        public AnonymousClass1(Handler handler) {
            super(handler);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onSample$0() {
            if (ConversationImpl.this.listener.listener == null || ConversationImpl.this.call.x1.H(ane.c)) {
                return;
            }
            ConversationImpl.this.updateTalkingParticipants();
        }

        @Override // ru.ok.android.externcalls.sdk.AudioSampleEnergyCalculator, defpackage.u39
        public void onSample(int i, int i2, int i3, gia giaVar) {
            super.onSample(i, i2, i3, giaVar);
            ConversationImpl.this.mainThreadHandler.post(new n(5, this));
        }
    }

    /* renamed from: ru.ok.android.externcalls.sdk.ConversationImpl$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$ru$ok$android$webrtc$CallEvents;

        static {
            int[] iArr = new int[g41.values().length];
            $SwitchMap$ru$ok$android$webrtc$CallEvents = iArr;
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[13] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[3] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[18] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[6] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[9] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[0] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[10] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[12] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[7] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[8] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[19] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[20] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[22] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[23] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[24] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[27] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[25] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[26] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[11] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[16] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[17] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[28] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[32] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[29] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[30] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[31] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[35] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[36] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[37] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[38] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[39] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[40] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[14] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[15] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[21] = 39;
            } catch (NoSuchFieldError unused39) {
            }
        }
    }

    public class ListenerImpl implements dx0, cx0, m51, pc1, oe1, WaitingRoomParticipants.Listener, zdd {
        private boolean callAcceptedFired;
        private boolean callAcceptedForwarded;
        private ConversationEventsListener listener;

        public ListenerImpl(ConversationEventsListener conversationEventsListener) {
            this.listener = conversationEventsListener;
        }

        private void handleMuteParticipant(pc9 pc9Var) {
            boolean z = pc9Var.b;
            oc9 oc9Var = pc9Var.a;
            if (!z || !ConversationImpl.this.isMeCreatorOrAdmin()) {
                this.listener.onMuteChanged(oc9Var);
            }
            ConversationImpl.this.mediaMuteListenerManager.onMuteChanged(oc9Var);
        }

        private void handleRolesChanged(ke1 ke1Var) {
            y41 y41Var;
            ParticipantId participantIdConvert;
            ge1 ge1Var = ke1Var.a;
            ConversationParticipant byInternal = ge1Var != null ? ConversationImpl.this.store.getByInternal(ge1Var) : null;
            if (byInternal == null && ConversationImpl.this.callParams.B.j && (y41Var = ke1Var.p) != null && (participantIdConvert = CallExternalIdConverter.convert(y41Var)) != null) {
                byInternal = ConversationImpl.this.store.getParticipantById(participantIdConvert);
            }
            if (byInternal != null) {
                if (byInternal.getCallParticipant() == null) {
                    byInternal.setCallParticipant(ke1Var, ConversationImpl.this.localIdMappings);
                }
                ConversationEventsListener conversationEventsListener = this.listener;
                if (conversationEventsListener != null) {
                    conversationEventsListener.onRolesChanged(byInternal);
                }
                if ((ConversationImpl.this.f136me.getInternalId() == null || !ConversationImpl.this.f136me.getInternalId().equals(ke1Var.a)) && !(ConversationImpl.this.callParams.B.j && byInternal == ConversationImpl.this.f136me)) {
                    return;
                }
                ConversationImpl.this.waitingRoomParticipants.onIsMeAdminMayHaveChanged(ConversationImpl.this.isMeCreatorOrAdmin());
            }
        }

        @Override // defpackage.m51
        public void onCallParticipantFingerprint(ke1 ke1Var, long j) {
            ke1 ke1Var2;
            ConversationEventsListener conversationEventsListener;
            if (ConversationImpl.this.call.t1.i().size() == 1) {
                pe1 pe1Var = ConversationImpl.this.call.t1;
                int iR = pe1Var.r();
                if (iR == 0) {
                    ke1Var2 = null;
                } else {
                    if (iR != 1) {
                        throw new RuntimeException("group call");
                    }
                    ke1Var2 = (ke1) pe1Var.i().iterator().next();
                }
                if (ke1Var2 != ke1Var || (conversationEventsListener = this.listener) == null) {
                    return;
                }
                conversationEventsListener.onOpponentFingerprintChanged(j);
            }
        }

        @Override // defpackage.pc1
        public void onCallParticipantNetworkStatusChanged(List<ke1> list) {
            ConversationParticipant byInternal;
            ArrayList arrayList = new ArrayList();
            for (ke1 ke1Var : list) {
                ge1 ge1Var = ke1Var.a;
                if (ge1Var != null && (byInternal = ConversationImpl.this.store.getByInternal(ge1Var)) != null) {
                    if (byInternal.getCallParticipant() == null) {
                        byInternal.setCallParticipant(ke1Var, ConversationImpl.this.localIdMappings);
                    }
                    if (ConversationImpl.this.store.getParticipantRoomId(byInternal) == ConversationImpl.this.store.getActiveRoomId()) {
                        arrayList.add(byInternal);
                    }
                }
            }
            if (this.listener == null || arrayList.isEmpty()) {
                return;
            }
            this.listener.onCallParticipantsNetworkStatusChanged(arrayList);
        }

        @Override // defpackage.cx0
        public void onCustomData(ge1 ge1Var, JSONObject jSONObject) {
            ConversationEventsListener conversationEventsListener = this.listener;
            if (conversationEventsListener != null) {
                conversationEventsListener.onCustomData(jSONObject);
            }
        }

        @Override // defpackage.dx0
        public void onEvent(gx0 gx0Var, g41 g41Var, Object obj) {
            ConversationImpl.this.log.log(ConversationImpl.LOG_TAG, "EVENT: " + g41Var);
            if (this.listener != null) {
                switch (g41Var.ordinal()) {
                    case 0:
                        ConversationImpl.this.mediaConnectionManager.onIceConnected();
                        ConversationImpl.this.conversationStats.reconnectStat.onConnected();
                        this.listener.onConnected();
                        if (!ConversationImpl.this.audioSampleEnergyCalculatorRegistered) {
                            ConversationImpl.this.audioSampleEnergyCalculatorRegistered = true;
                            AudioSampleEnergyCalculator audioSampleEnergyCalculator = ConversationImpl.this.audioSampleEnergyCalculator;
                            long j = ConversationImpl.this.audioLevelFrequencyMs;
                            ocd ocdVar = gx0Var.o1;
                            ocdVar.getClass();
                            ocdVar.a.execute(new v82(ocdVar, audioSampleEnergyCalculator, j, 6));
                            break;
                        }
                        break;
                    case 1:
                        ConversationImpl.this.mediaConnectionManager.onIceDisconnected();
                        ConversationImpl.this.conversationStats.reconnectStat.onDisconnected();
                        this.listener.onDisconnected();
                        break;
                    case 2:
                    case 13:
                        this.listener.onCallEnded(ConversationImpl.this.getCallEndInfo(gx0Var.U0, obj));
                        ConversationEventsListener conversationEventsListener = this.listener;
                        ConversationEndReason conversationEndReason = (ConversationEndReason) gx0Var.o2.c;
                        if (conversationEndReason == null) {
                            conversationEndReason = ConversationEndReason.Unknown.INSTANCE;
                        }
                        conversationEventsListener.onCallEnded(new ConversationEndInfo(conversationEndReason));
                        break;
                    case 3:
                        this.listener.onCallEnded(new ConversationEventsListener.CallEndInfo(fe6.X, Collections.emptySet(), null));
                        gx0Var.o2.J(ConversationEndReason.AcceptedOnAnotherDevice.INSTANCE);
                        ConversationEventsListener conversationEventsListener2 = this.listener;
                        ConversationEndReason conversationEndReason2 = (ConversationEndReason) gx0Var.o2.c;
                        if (conversationEndReason2 == null) {
                            conversationEndReason2 = ConversationEndReason.Unknown.INSTANCE;
                        }
                        conversationEventsListener2.onCallEnded(new ConversationEndInfo(conversationEndReason2));
                        break;
                    case 4:
                        this.listener.onLocalMediaChanged();
                        break;
                    case 5:
                        this.listener.onOpponentMediaChanged();
                        break;
                    case 6:
                        this.listener.onCameraChanged();
                        break;
                    case 7:
                        this.listener.onDestroyed(ConversationImpl.this.getDestroyReason());
                        ConversationEventsListener conversationEventsListener3 = this.listener;
                        ConversationEndReason conversationEndReason3 = (ConversationEndReason) gx0Var.o2.c;
                        if (conversationEndReason3 == null) {
                            conversationEndReason3 = ConversationEndReason.Unknown.INSTANCE;
                        }
                        conversationEventsListener3.onDestroyed(new ConversationDestroyedInfo(conversationEndReason3));
                        ConversationImpl.this.idMappingWrapper.scheduleWriteCacheToDisk();
                        break;
                    case 8:
                        ConversationImpl.this.resetSignaling();
                        break;
                    case 9:
                        if (!this.callAcceptedForwarded && (!ConversationImpl.this.isCaller || this.callAcceptedFired)) {
                            this.listener.onCallAccepted();
                            this.callAcceptedForwarded = true;
                        }
                        this.callAcceptedFired = true;
                        this.listener.onCallAcceptedForAll();
                        break;
                    case 10:
                        this.listener.onOpponentRegistered();
                        break;
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        this.listener.onCameraBusy();
                        break;
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        if (obj instanceof h51) {
                            ConversationImpl.this.conversationFeatureListeners.onFeatureSetChanged((h51) obj);
                            break;
                        }
                        break;
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        if (obj instanceof i51) {
                            ConversationImpl.this.conversationFeatureListeners.onFeaturesPerRoleChanged((i51) obj);
                            break;
                        }
                        break;
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        if ((obj instanceof Long) && ConversationImpl.this.chatStateListener != null) {
                            ConversationImpl.this.chatStateListener.onChatCreated(((Long) obj).longValue());
                            break;
                        }
                        break;
                    case LangUtils.HASH_SEED /* 17 */:
                        if ((obj instanceof Long) && ConversationImpl.this.chatStateListener != null) {
                            ConversationImpl.this.chatStateListener.onChatUpdated(((Long) obj).longValue());
                            break;
                        }
                        break;
                    case 18:
                        this.listener.onMicrophoneForciblyMuted();
                        break;
                    case 19:
                        gx0Var.E(true);
                        this.listener.onMicChanged(true);
                        break;
                    case 20:
                        gx0Var.E(false);
                        this.listener.onMicChanged(false);
                        break;
                    case 21:
                        if (obj instanceof SignalingErrors$CallIsUnfeasibleError) {
                            this.listener.onCallIsUnfeasibleError((SignalingErrors$CallIsUnfeasibleError) obj);
                            break;
                        }
                        break;
                    case 22:
                        this.listener.onCallSignalingConnected();
                        break;
                    case 23:
                        if (obj instanceof ke1) {
                            handleRolesChanged((ke1) obj);
                            break;
                        }
                        break;
                    case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                        if (obj instanceof Set) {
                            Iterator it = ((Set) obj).iterator();
                            while (it.hasNext()) {
                                handleRolesChanged((ke1) it.next());
                            }
                            break;
                        }
                        break;
                    case 25:
                    case 26:
                        ge1 ge1Var = obj instanceof ge1 ? (ge1) obj : null;
                        this.listener.onPinChanged(ge1Var != null ? ConversationImpl.this.store.getByInternal(ge1Var) : null, g41Var == g41.N0);
                        break;
                    case 27:
                        if (obj instanceof pc9) {
                            handleMuteParticipant((pc9) obj);
                            break;
                        }
                        break;
                    case 28:
                        this.listener.onAnonJoinForbiddenChanged(ConversationImpl.this.isAnonJoinForbidden());
                        break;
                    case 29:
                        this.listener.onRecurringChanged(ConversationImpl.this.isRecurring());
                        break;
                    case 30:
                        ConversationImpl.this.feedbackListenerManager.onFeedbackEnabledChanged(ConversationImpl.this.isFeedbackEnabled());
                        break;
                    case 31:
                        ConversationImpl.this.asrOnlineManager.onAsrAvailableChanged(gx0Var.D0.contains(fx0.Y));
                        break;
                    case 32:
                        ConversationImpl.this.waitingRoomParticipants.onWaitingRoomEnabled(ConversationImpl.this.isWaitingRoomEnabled());
                        this.listener.onWaitingRoomEnabledChanged(ConversationImpl.this.isWaitingRoomEnabled());
                        break;
                    case 35:
                        if (obj instanceof oc9) {
                            oc9 oc9Var = (oc9) obj;
                            this.listener.onMuteStateInitialized(oc9Var);
                            ConversationImpl.this.mediaMuteListenerManager.onMuteStateInitialized(oc9Var);
                            break;
                        }
                        break;
                    case 36:
                        this.listener.onMigratedToServerTopology();
                        ConversationImpl.this.asrOnlineManager.onMigratedToServerCallTopology();
                        break;
                    case LangUtils.HASH_OFFSET /* 37 */:
                        if (obj instanceof String) {
                            this.listener.onJoinLinkUpdated((String) obj);
                            break;
                        }
                        break;
                    case 38:
                        if (obj instanceof e79) {
                            ConversationImpl.this.watchTogetherListenerManager.onVideoStarted((e79) obj);
                            break;
                        }
                        break;
                    case 39:
                        if (obj instanceof g79) {
                            ConversationImpl.this.watchTogetherListenerManager.onVideoStatesUpdatedChanged((g79) obj);
                            break;
                        }
                        break;
                    case SavedMessagesIconDrawable.SMALL_SIZE /* 40 */:
                        if (obj instanceof h79) {
                            ConversationImpl.this.watchTogetherListenerManager.onVideoStopped((h79) obj);
                            break;
                        }
                        break;
                }
            }
        }

        @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
        public void onMeInWaitingRoomChanged(boolean z) {
            ConversationEventsListener conversationEventsListener = this.listener;
            if (conversationEventsListener != null) {
                conversationEventsListener.onMeInWaitingRoomChanged(z);
            }
        }

        @Override // defpackage.zdd
        public void onRateCall(JSONObject jSONObject) {
            RateCallData rateCallData;
            ConversationParams conversationParams = ConversationImpl.this.conversationParams;
            if (conversationParams == null || (rateCallData = conversationParams.rateCallData) == null) {
                return;
            }
            this.listener.onRateCall(rateCallData);
        }

        @Override // defpackage.oe1
        public void onStateChanged(ge1 ge1Var, ie1 ie1Var) {
            if (this.listener != null) {
                ConversationParticipant byInternal = ConversationImpl.this.store.getByInternal(ge1Var);
                if (byInternal == null) {
                    byInternal = ConversationParticipant.fromInternal(ge1Var, ConversationImpl.this.idMappingWrapper);
                }
                this.listener.onStateChanged(byInternal, ie1Var);
                ConversationImpl.this.participantStatesManager.onStateChanged(ge1Var, ie1Var);
            }
        }

        @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
        public void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
            ConversationEventsListener conversationEventsListener = this.listener;
            if (conversationEventsListener != null) {
                conversationEventsListener.onWaitingRoomParticipantsChanged(waitingRoomParticipantsUpdate);
            }
        }

        public void release() {
            this.listener = null;
        }
    }

    public ConversationImpl(ConversationBuilder conversationBuilder) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.mainThreadHandler = handler;
        LocalIdMappings localIdMappings = new LocalIdMappings();
        this.localIdMappings = localIdMappings;
        this.peerIdGenerator = new PeerIdGenerator();
        this.callParticipantResolutionRunnable = new n(4, this);
        this.audioSampleEnergyCalculatorRegistered = false;
        AtomicReference<Conversation.State> atomicReference = new AtomicReference<>(Conversation.State.None);
        this.state = atomicReference;
        this.creator = conversationBuilder.creator;
        mw9 mw9Var = conversationBuilder.api;
        this.api = mw9Var;
        this.executorService = conversationBuilder.executorService;
        this.version = conversationBuilder.version;
        boolean z = conversationBuilder.isCaller;
        this.isCaller = z;
        this.isAnswer = conversationBuilder.isAnswer;
        String str = conversationBuilder.cid;
        str = str == null ? "" : str;
        dt3 dt3Var = new dt3();
        dt3Var.a = str;
        this.cidProvider = dt3Var;
        this.hotStart = conversationBuilder.hotStart;
        this.forceRelayPolicy = conversationBuilder.forceRelayPolicy;
        this.disposable = new n83();
        ExtLogger extLogger = conversationBuilder.stat;
        this.stat = extLogger;
        c2b c2bVar = new c2b(conversationBuilder.context);
        this.preferencesHelper = c2bVar;
        xwb xwbVar = conversationBuilder.log;
        this.log = xwbVar;
        ywb ywbVar = conversationBuilder.logConfiguration;
        this.logConfiguration = ywbVar;
        IdMappingWrapper idMappingWrapper = conversationBuilder.idMappingWrapper;
        this.idMappingWrapper = idMappingWrapper;
        this.initialJoinLink = conversationBuilder.joinLink;
        ConversationParticipant conversationParticipant = conversationBuilder.f135me;
        this.f136me = conversationParticipant;
        conversationParticipant.setReported(true);
        ParticipantStore participantStore = new ParticipantStore(conversationParticipant, localIdMappings);
        this.store = participantStore;
        this.audioLevelFrequencyMs = conversationBuilder.audioLevelFrequencyMs;
        fe1 fe1VarCreateCallParams = CallUtil.createCallParams(conversationBuilder);
        this.callParams = fe1VarCreateCallParams;
        StartCallApiParams startCallApiParamsCreateStartCallApiParams = createStartCallApiParams(conversationBuilder);
        this.startCallApiParams = startCallApiParamsCreateStartCallApiParams;
        bi biVar = conversationBuilder.animojiRenderProvider;
        this.animojiDataSupplier = biVar;
        ConversationParticipant conversationParticipant2 = null;
        ke1 ke1Var = new ke1(conversationParticipant.getInternalId(), null, null, null);
        conversationParticipant.setCallParticipant(ke1Var, localIdMappings);
        ConversationParticipant conversationParticipant3 = conversationBuilder.initialOpponent;
        if (conversationParticipant3 != null && !Objects.equals(conversationParticipant3.getExternalId(), conversationParticipant.getExternalId())) {
            conversationParticipant2 = conversationBuilder.initialOpponent;
        }
        this.initialOpponent = conversationParticipant2;
        if (conversationParticipant2 != null) {
            participantStore.addToActiveSessionRoom(conversationParticipant2);
            this.initialOpponent.setReported(true);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        ConversationEventsListener conversationEventsListener = conversationBuilder.eventListener;
        if (conversationEventsListener != null) {
            copyOnWriteArraySet.add(conversationEventsListener);
        }
        MultiEventListener multiEventListener = new MultiEventListener(copyOnWriteArraySet);
        this.eventListener = multiEventListener;
        ListenerImpl listenerImpl = new ListenerImpl(multiEventListener);
        this.listener = listenerImpl;
        fje fjeVar = new fje();
        Context context = conversationBuilder.context;
        boolean z2 = conversationBuilder.isJoined;
        boolean z3 = this.initialOpponent != null;
        boolean zIsVideo = startCallApiParamsCreateStartCallApiParams.getIsVideo();
        cs9 cs9Var = conversationBuilder.cameraCapturerFactory;
        gx0 gx0Var = new gx0(context, fe1VarCreateCallParams, z, z2, ke1Var, dt3Var, z3, zIsVideo, extLogger, xwbVar, ywbVar, cs9Var == null ? new n54(xwbVar) : cs9Var, this.forceRelayPolicy, conversationBuilder.rotationProvider, biVar, fjeVar, conversationBuilder.analyticsSender, c2bVar, conversationBuilder.screenCapturePermissionProvider);
        this.call = gx0Var;
        this.screenCaptureManager = new ScreenCaptureManagerImpl(gx0Var);
        this.cameraManager = new CameraManagerImpl(gx0Var, new a(this, 4), new a(this, 5));
        VideoRenderManagerImpl videoRenderManagerImpl = new VideoRenderManagerImpl(new ft3(atomicReference, 0), gx0Var, new ConversationRenderers(), participantStore);
        this.videoRendererProvider = videoRenderManagerImpl;
        this.videoRenderManager = videoRenderManagerImpl;
        this.microphoneManager = new MicrophoneManagerImpl(gx0Var, new a(this, 6));
        this.noiseSuppressionManager = new NoiseSuppressionManagerImpl(gx0Var);
        NetworkConnectionManagerImpl networkConnectionManagerImpl = new NetworkConnectionManagerImpl(gx0Var);
        this.networkConnectionManager = networkConnectionManagerImpl;
        SignalingProvider signalingProviderCreateSignalingProvider = createSignalingProvider();
        this.debugManager = new DebugManagerImpl(gx0Var, extLogger, dt3Var, xwbVar, signalingProviderCreateSignalingProvider);
        ParticipantStatesManagerImpl participantStatesManagerImplCreateParticipantStatesManager = createParticipantStatesManager(participantStore, new ParticipantStateChanger(signalingProviderCreateSignalingProvider), multiEventListener);
        this.participantStatesManager = participantStatesManagerImplCreateParticipantStatesManager;
        IdMappingResolver idMappingResolverCreateIdMappingResolver = createIdMappingResolver();
        this.waitingRoomParticipants = createWaitingRoomParticipants(idMappingWrapper, idMappingResolverCreateIdMappingResolver, listenerImpl);
        this.stereoRoomManager = createStereoRoomManager(signalingProviderCreateSignalingProvider, idMappingResolverCreateIdMappingResolver, fjeVar);
        IdsMapper<ParticipantId, ge1> externalToInternalIdsMapper = conversationBuilder.internalIdsMapper;
        externalToInternalIdsMapper = externalToInternalIdsMapper == null ? new ExternalToInternalIdsMapper(mw9Var, fe1VarCreateCallParams, conversationBuilder.log) : externalToInternalIdsMapper;
        this.internalIdsMapper = externalToInternalIdsMapper;
        this.internalIdsResolver = createInternalIdsResolver(participantStore, idMappingWrapper, externalToInternalIdsMapper);
        this.externalIdsResolver = createExternalIdsResolver(participantStore, idMappingWrapper, conversationBuilder.externalIdsMapper);
        this.addParticipantsCommands = new AddParticipantsCommands(signalingProviderCreateSignalingProvider, gx0Var, idMappingWrapper, new ft3(atomicReference, 0));
        WatchTogetherListenerManagerImpl watchTogetherListenerManagerImpl = new WatchTogetherListenerManagerImpl(participantStore);
        this.watchTogetherListenerManager = watchTogetherListenerManagerImpl;
        SessionRoomListenerManagerImpl sessionRoomListenerManagerImpl = new SessionRoomListenerManagerImpl(participantStore);
        WatchTogetherPlayer watchTogetherPlayerCreateWatchTogetherPlayer = createWatchTogetherPlayer(watchTogetherListenerManagerImpl, signalingProviderCreateSignalingProvider);
        this.watchTogetherPlayer = watchTogetherPlayerCreateWatchTogetherPlayer;
        FeedbackListenerManagerImpl feedbackListenerManagerImpl = new FeedbackListenerManagerImpl(this, participantStore, idMappingResolverCreateIdMappingResolver, idMappingWrapper);
        this.feedbackListenerManager = feedbackListenerManagerImpl;
        this.feedbackManager = createFeedbackManager(feedbackListenerManagerImpl, signalingProviderCreateSignalingProvider);
        AsrListenerManagerImpl asrListenerManagerImpl = new AsrListenerManagerImpl(participantStore);
        this.asrListenerManager = asrListenerManagerImpl;
        this.asrManager = createAsrManager(asrListenerManagerImpl, participantStore, signalingProviderCreateSignalingProvider);
        this.contactCallManager = new ContactCallManagerImpl(participantStore, conversationBuilder.answerAsContact);
        this.asrOnlineManager = createAsrOnlineManager(participantStore);
        this.chatStateListener = conversationBuilder.chatStateListener;
        this.conversationFeatureListeners = createConversationFeatureListeners();
        this.conversationFeatureManager = createFeatureManager(signalingProviderCreateSignalingProvider);
        this.sessionRoomManager = createSessionRoomManager(sessionRoomListenerManagerImpl, participantStatesManagerImplCreateParticipantStatesManager, idMappingResolverCreateIdMappingResolver, signalingProviderCreateSignalingProvider);
        this.participantsUpdater = createParticipantsUpdater(participantStatesManagerImplCreateParticipantStatesManager);
        this.recordManager = createRecordManager(idMappingResolverCreateIdMappingResolver, idMappingWrapper, signalingProviderCreateSignalingProvider);
        this.locale = conversationBuilder.locale;
        this.sessionRoomWatchTogetherHandler = new SessionRoomWatchTogetherHandler(participantStore, watchTogetherPlayerCreateWatchTogetherPlayer);
        this.sessionRoomParticipantStatesHandler = createParticipantStatesHandler(participantStatesManagerImplCreateParticipantStatesManager);
        this.conversationStats = createConversationStats(fjeVar);
        this.urlSharingListenerManager = createUrlSharingListenerManager();
        this.urlSharingManager = createUrlSharingManager();
        ChatListenerManagerImpl chatListenerManagerImplCreateChatListenerManager = createChatListenerManager(participantStore);
        this.chatListenerManager = chatListenerManagerImplCreateChatListenerManager;
        this.chatManager = createChatManager(participantStore, chatListenerManagerImplCreateChatListenerManager);
        MediaMuteListenerManagerImpl mediaMuteListenerManagerImplCreateMediaMuteListenerManager = createMediaMuteListenerManager();
        this.mediaMuteListenerManager = mediaMuteListenerManagerImplCreateMediaMuteListenerManager;
        this.mediaMuteManager = createMediaMuteManager(signalingProviderCreateSignalingProvider, mediaMuteListenerManagerImplCreateMediaMuteListenerManager);
        this.apiService = conversationBuilder.okApiService;
        this.displayLayoutSender = new DisplayLayoutSenderImpl(new gw2(5, participantStore), new q(this, 1));
        this.audioSampleEnergyCalculator = new AnonymousClass1(handler);
        MediaConnectionManagerImpl mediaConnectionManagerImpl = new MediaConnectionManagerImpl(conversationBuilder.log, new a(this, 7), conversationBuilder.mediaConnectionSettings);
        this.mediaConnectionManager = mediaConnectionManagerImpl;
        networkConnectionManagerImpl.plusAssign(mediaConnectionManagerImpl);
        this.rateManager = new RateManagerImpl(xwbVar, conversationBuilder.rttRateHintConfig);
    }

    private void assertInited() {
        if (!this.inited) {
            throw new IllegalStateException("Conversation not initialized");
        }
        if (isDestroyed()) {
            throw new IllegalStateException("Conversation already destroyed");
        }
    }

    private void assertPrepared() {
        if (!this.prepared) {
            throw new IllegalStateException("Conversation not ready");
        }
        if (isDestroyed()) {
            throw new IllegalStateException("Conversation already destroyed");
        }
    }

    private String configureSignalingCapabilities() {
        SignalingCapabilities signalingCapabilities = new SignalingCapabilities();
        signalingCapabilities.setScreenTrackProducerEnabled(true);
        signalingCapabilities.setScreenTrackConsumerEnabled(true);
        signalingCapabilities.setVideoTracksEnabled(this.callParams.g > 0);
        signalingCapabilities.setWaitingHallEnabled(this.callParams.n);
        signalingCapabilities.setFilterDefaultValues(this.callParams.o);
        signalingCapabilities.setMuteNotificationForAdmin(true);
        signalingCapabilities.setWatchTogetherEnabled(true);
        signalingCapabilities.setSessionRoomsEnabled(this.callParams.t);
        this.animojiDataSupplier.getClass();
        signalingCapabilities.setAnimojiEnabled(false);
        signalingCapabilities.setContactCallsEnabled(true);
        signalingCapabilities.setAudienceModeEnabled(this.callParams.y);
        return signalingCapabilities.getSignalingCapabilitiesValue();
    }

    private AsrManager createAsrManager(AsrListenerManager asrListenerManager, ParticipantStore participantStore, SignalingProvider signalingProvider) {
        return new AsrManagerImpl(new AsrCommandsExecutorImpl(signalingProvider, participantStore), asrListenerManager);
    }

    private AsrOnlineManagerImpl createAsrOnlineManager(ParticipantStore participantStore) {
        return new AsrOnlineManagerImpl(new AsrOnlineCommandsExecutorImpl(new a(this, 2), createSignalingProvider()), new AsrOnlineListenerManagerImpl(participantStore), new a(this, 3));
    }

    private ChatListenerManagerImpl createChatListenerManager(ParticipantStore participantStore) {
        return new ChatListenerManagerImpl(participantStore);
    }

    private ChatManagerImpl createChatManager(ParticipantStore participantStore, ChatListenerManagerImpl chatListenerManagerImpl) {
        return new ChatManagerImpl(new ChatCommandExecutorImpl(createSignalingProvider(), participantStore), chatListenerManagerImpl);
    }

    private ConversationFeatureListenersImpl createConversationFeatureListeners() {
        return new ConversationFeatureListenersImpl();
    }

    private Prepare createConversationPrepare(ConversationParams conversationParams) {
        return new Prepare(this.apiService, this.cidProvider, conversationParams, this.internalIdsResolver, this.externalIdsResolver, this.startCallApiParams, this.peerIdGenerator, this.conversationStats.preparedStat, this.isAnswer, this.isCaller, this.log, this.callParams);
    }

    private ConversationStats createConversationStats(eje ejeVar) {
        gx0 gx0Var = this.call;
        Objects.requireNonNull(gx0Var);
        return new ConversationStats(new mw0(gx0Var, 5), this.stat, this.cidProvider, getCallType(), ejeVar);
    }

    private ExternalIdsResolver createExternalIdsResolver(ParticipantStore participantStore, IdMappingWrapper idMappingWrapper, IdsMapper<ge1, ParticipantId> idsMapper) {
        MultiEventListener multiEventListener = this.eventListener;
        Objects.requireNonNull(multiEventListener);
        zx1 zx1Var = new zx1(28, multiEventListener);
        no3 no3Var = new no3(6);
        LocalIdMappings localIdMappings = this.localIdMappings;
        if (idsMapper == null) {
            idsMapper = new InternalToExternalIdsMapper(this.api, this.callParams, this.log);
        }
        return new ExternalIdsResolver(participantStore, idMappingWrapper, zx1Var, no3Var, localIdMappings, idsMapper);
    }

    private ConversationFeatureManagerImpl createFeatureManager(SignalingProvider signalingProvider) {
        return new ConversationFeatureManagerImpl(new ConversationFeatureCommandExecutorImpl(signalingProvider), this.conversationFeatureListeners);
    }

    private FeedbackManager createFeedbackManager(FeedbackListenerManager feedbackListenerManager, SignalingProvider signalingProvider) {
        return new FeedbackManagerImpl(new FeedbackCommandsExecutorImpl(signalingProvider), feedbackListenerManager);
    }

    private IdMappingResolver createIdMappingResolver() {
        return new IdMappingResolver() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl.4
            @Override // ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver
            public void resolveExternalsByInternalsIds(List<ge1> list, Runnable runnable, Runnable runnable2) {
                ConversationImpl.this.resolveExternalsByInternalsIds(list, runnable, runnable2);
            }

            @Override // ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver
            public void withInternalId(ParticipantId participantId, pf3 pf3Var, Runnable runnable) {
                ConversationImpl.this.withInternalId(participantId, pf3Var, runnable);
            }
        };
    }

    private InternalIdsResolver createInternalIdsResolver(ParticipantStore participantStore, IdMappingWrapper idMappingWrapper, IdsMapper<ParticipantId, ge1> idsMapper) {
        return new InternalIdsResolver(participantStore, idMappingWrapper, new no3(5), this.localIdMappings, idsMapper);
    }

    private MediaMuteListenerManagerImpl createMediaMuteListenerManager() {
        return new MediaMuteListenerManagerImpl();
    }

    private MediaMuteManagerImpl createMediaMuteManager(SignalingProvider signalingProvider, MediaMuteListenerManager mediaMuteListenerManager) {
        a aVar = new a(this, 1);
        q qVar = new q(this, 0);
        ParticipantStore participantStore = this.store;
        Objects.requireNonNull(participantStore);
        return new MediaMuteManagerImpl(new MediaMuteCommandExecutorImpl(signalingProvider, aVar, qVar, new nl1(28, participantStore)), mediaMuteListenerManager);
    }

    private SessionRoomParticipantStatesHandler createParticipantStatesHandler(ParticipantStatesManagerImpl participantStatesManagerImpl) {
        return new SessionRoomParticipantStatesHandler(participantStatesManagerImpl, new a(this, 0));
    }

    private ParticipantStatesManagerImpl createParticipantStatesManager(ParticipantStore participantStore, ParticipantStateChanger participantStateChanger, ConversationEventsListener conversationEventsListener) {
        return new ParticipantStatesManagerImpl(participantStore, participantStateChanger, conversationEventsListener, this.mainThreadHandler);
    }

    private ParticipantsUpdater createParticipantsUpdater(ParticipantStatesManagerImpl participantStatesManagerImpl) {
        MultiEventListener multiEventListener = this.eventListener;
        ParticipantStore participantStore = this.store;
        IdMappingWrapper idMappingWrapper = this.idMappingWrapper;
        LocalIdMappings localIdMappings = this.localIdMappings;
        ParticipantsUpdater.MappingUpdater mappingUpdater = new ParticipantsUpdater.MappingUpdater() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl.2
            @Override // ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater.MappingUpdater
            public void reportIfApplicable() {
                ConversationImpl.this.reportIfApplicable();
            }

            @Override // ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater.MappingUpdater
            public void triggerMapUpdate() {
                ConversationImpl.this.mainThreadHandler.removeCallbacks(ConversationImpl.this.callParticipantResolutionRunnable);
                ConversationImpl.this.mainThreadHandler.post(ConversationImpl.this.callParticipantResolutionRunnable);
            }
        };
        ConversationParticipant conversationParticipant = this.f136me;
        Objects.requireNonNull(conversationParticipant);
        return new ParticipantsUpdater(multiEventListener, participantStore, participantStatesManagerImpl, idMappingWrapper, localIdMappings, mappingUpdater, new zx1(27, conversationParticipant), this.callParams);
    }

    private RecordManagerImpl createRecordManager(IdMappingResolver idMappingResolver, IdMappingWrapper idMappingWrapper, SignalingProvider signalingProvider) {
        return new RecordManagerImpl(this.log, this.store, idMappingResolver, idMappingWrapper, signalingProvider, this.eventListener);
    }

    private SessionRoomsManagerImpl createSessionRoomManager(SessionRoomListenerManagerImpl sessionRoomListenerManagerImpl, ParticipantStatesManagerImpl participantStatesManagerImpl, IdMappingResolver idMappingResolver, SignalingProvider signalingProvider) {
        SessionRoomCommandExecutorImpl sessionRoomCommandExecutorImpl = new SessionRoomCommandExecutorImpl(participantStatesManagerImpl, signalingProvider);
        SessionRoomParticipantsDataProviderImpl sessionRoomParticipantsDataProviderImpl = new SessionRoomParticipantsDataProviderImpl(this.store, sessionRoomListenerManagerImpl, idMappingResolver, this.idMappingWrapper);
        return new SessionRoomsManagerImpl(sessionRoomListenerManagerImpl, sessionRoomCommandExecutorImpl, new SessionRoomAdminCommandExecutorImpl(signalingProvider, sessionRoomParticipantsDataProviderImpl), sessionRoomParticipantsDataProviderImpl);
    }

    private SignalingProvider createSignalingProvider() {
        gx0 gx0Var = this.call;
        Objects.requireNonNull(gx0Var);
        return new qw0(gx0Var);
    }

    private StartCallApiParams createStartCallApiParams(ConversationBuilder conversationBuilder) {
        return new StartCallApiParams(conversationBuilder.domainId, conversationBuilder.payload, conversationBuilder.isWatchTogetherEnabledForAll, conversationBuilder.hasVideo, conversationBuilder.clientType, conversationBuilder.multipleDevicesEnabled, conversationBuilder.chatId);
    }

    private StereoRoomManagerImpl createStereoRoomManager(SignalingProvider signalingProvider, IdMappingResolver idMappingResolver, eje ejeVar) {
        return new StereoRoomManagerImpl(this.log, this.store, idMappingResolver, new p(this), new StereoRoomCommandExecutorImpl(signalingProvider, this.log), this.idMappingWrapper, new StereoRoomListenerManagerImpl(), ejeVar);
    }

    private UrlSharingListenerManagerImpl createUrlSharingListenerManager() {
        return new UrlSharingListenerManagerImpl(createIdMappingResolver(), this.idMappingWrapper, this.log);
    }

    private UrlSharingManagerImpl createUrlSharingManager() {
        return new UrlSharingManagerImpl(new UrlSharingCommandsExecutorImpl(createSignalingProvider()), this.urlSharingListenerManager);
    }

    private WaitingRoomParticipants createWaitingRoomParticipants(IdMappingWrapper idMappingWrapper, IdMappingResolver idMappingResolver, final ListenerImpl listenerImpl) {
        return new WaitingRoomParticipants(new WaitingRoomParticipants.Listener() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl.3
            @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
            public void onMeInWaitingRoomChanged(boolean z) {
                listenerImpl.onMeInWaitingRoomChanged(z);
            }

            @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
            public void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
                listenerImpl.onWaitingRoomParticipantsChanged(waitingRoomParticipantsUpdate);
            }
        }, idMappingWrapper, idMappingResolver, this.log);
    }

    private WatchTogetherPlayer createWatchTogetherPlayer(WatchTogetherListenerManager watchTogetherListenerManager, SignalingProvider signalingProvider) {
        gx0 gx0Var = this.call;
        Objects.requireNonNull(gx0Var);
        return new WatchTogetherPlayerImpl(new WatchTogetherCommandExecutorImpl(signalingProvider, new mw0(gx0Var, 6)), watchTogetherListenerManager);
    }

    private void doStartCall() {
        synchronized (this.stateTransitionLock) {
            try {
                if (isDestroyed()) {
                    this.log.log(LOG_TAG, "attempted to continue init after release, ignoring");
                    return;
                }
                assertPrepared();
                ConversationParticipant conversationParticipant = this.initialOpponent;
                if (conversationParticipant != null) {
                    gx0 gx0Var = this.call;
                    conversationParticipant.setCallParticipant(gx0Var.t1.j(conversationParticipant.getInternalId()), this.localIdMappings);
                }
                gx0 gx0Var2 = this.call;
                pd4 pd4Var = this.videoRendererProvider;
                if (gx0Var2.i()) {
                    gx0Var2.z1 = pd4Var;
                    if (pd4Var == null) {
                        gx0Var2.x1.s();
                    }
                }
                if (!this.isCaller) {
                    this.call.B(this.startCallApiParams.getIsVideo());
                }
                this.inited = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private <T> void executeOnBg(s16 s16Var, pf3 pf3Var, Runnable runnable) {
        this.disposable.a(CallsThreadUtilsKt.executeOnIoThread(s16Var, pf3Var, runnable));
    }

    private <P extends ActionParams, R extends ActionResult> dhd executeWithState(Conversation.State state, Conversation.State state2, Action<P, R> action, P p) {
        AtomicReference<Conversation.State> atomicReference = this.state;
        while (!atomicReference.compareAndSet(state, state2)) {
            if (atomicReference.get() != state) {
                return dhd.f(new IllegalStateException("State " + this.state.get() + " doesn't match wanted state " + state));
            }
        }
        return action.execute(p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConversationEventsListener.CallEndInfo getCallEndInfo(fe6 fe6Var, Object obj) {
        HashSet hashSet;
        String str;
        if (obj instanceof de6) {
            de6 de6Var = (de6) obj;
            hashSet = new HashSet();
            if (de6Var.a.contains(ce6.a)) {
                hashSet.add(HangupHint.SHOULD_RECONNECT);
            }
            str = de6Var.b;
        } else {
            hashSet = null;
            str = null;
        }
        return new ConversationEventsListener.CallEndInfo(fe6Var, hashSet, str);
    }

    private ke1 getCallParticipantByExternalId(ParticipantId participantId) {
        ConversationParticipant byExternalWithAnyDevice = this.store.getByExternalWithAnyDevice(participantId);
        if (byExternalWithAnyDevice != null) {
            return byExternalWithAnyDevice.getCallParticipant();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ge1 getCallParticipantId(ParticipantId participantId) {
        ConversationParticipant byExternal;
        ke1 callParticipant;
        if (participantId == null || (byExternal = this.store.getByExternal(participantId)) == null || (callParticipant = byExternal.getCallParticipant()) == null) {
            return null;
        }
        return callParticipant.a;
    }

    @Deprecated
    private ConversationParticipant getParticipantByExternalId(String str) {
        return this.store.getByExternalWithAnyDevice(ParticipantId.authorized(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addParticipant$25(pf3 pf3Var, JSONObject jSONObject) throws JSONException {
        if (pf3Var != null) {
            pf3Var.accept(jSONObject.optString("error", ""));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParticipant$26(Boolean bool, boolean z, pf3 pf3Var, Collection collection) {
        this.call.j((ge1) collection.iterator().next(), bool, Boolean.valueOf(z), new k(pf3Var, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addParticipant$27(pf3 pf3Var, JSONObject jSONObject) throws JSONException {
        if (pf3Var != null) {
            pf3Var.accept(jSONObject.optString("error", ""));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParticipant$28(boolean z, pf3 pf3Var, InternalIdResponse internalIdResponse) throws Throwable {
        this.call.j(new ge1(1, 0, internalIdResponse.okId), Boolean.valueOf(z), Boolean.FALSE, new k(pf3Var, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParticipant$29(Throwable th) throws Throwable {
        this.log.reportException(LOG_TAG, "failed to add participant", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParticipants$30(Boolean bool, boolean z, u16 u16Var, u16 u16Var2, Collection collection) {
        this.addParticipantsCommands.addParticipants(collection, bool, z, u16Var, u16Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ gx0 lambda$createAsrOnlineManager$5() {
        return this.call;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ gx0 lambda$createAsrOnlineManager$6() {
        return this.call;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ gx0 lambda$createMediaMuteManager$4() {
        return this.call;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$new$0() {
        return Boolean.valueOf(this.inited);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$new$1() {
        return Boolean.valueOf(this.prepared);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$new$2() {
        return Boolean.valueOf(this.prepared);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public jue lambda$new$3(List list) {
        gx0 gx0Var = this.call;
        gx0Var.getClass();
        gx0Var.Z0.log("OKRTCCall", "updateDisplayLayout " + list);
        if (gx0Var.i()) {
            gx0Var.x1.T(list);
            gx0Var.I1.getClass();
            stf stfVar = gx0Var.f2;
            ((fje) ((eje) stfVar.b)).getClass();
            cnc.a().b(new v82(stfVar, list, SystemClock.elapsedRealtime(), 4));
        }
        return jue.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performConfroomJoin$11(ConversationParams conversationParams, pf3 pf3Var, pf3 pf3Var2, JoinByIdResponse joinByIdResponse) throws Throwable {
        this.forceRelayPolicy |= joinByIdResponse.getP2pForbidden();
        performConnect(joinByIdResponse.getEndpoint(), conversationParams, pf3Var, pf3Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performConnect$19(String str) {
        this.recordManager.onRecordError(new sf1(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$performConnect$20() {
        if (this.listener.listener != null) {
            hangup(new ee6(fe6.a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performConnect$21() {
        this.mainThreadHandler.post(new n(0, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$performConnect$22(pf3 pf3Var, gx0 gx0Var) {
        this.conversationStats.connectedToSignalingStat.onConnectedToSignaling();
        this.isConcurrent = gx0Var.V0;
        this.state.getAndSet(Conversation.State.Connected);
        ExtLogger extLogger = this.stat;
        zx9 zx9VarSimpleBuilderAny = ExtLogger.simpleBuilderAny("callForceRelay");
        zx9VarSimpleBuilderAny.c("vcid", ((dt3) this.cidProvider).a);
        zx9VarSimpleBuilderAny.c("param", this.forceRelayPolicy ? "1" : "0");
        extLogger.log(zx9VarSimpleBuilderAny.a());
        if (pf3Var != null) {
            pf3Var.accept(this);
        }
        d59.e();
        gx0Var.f1 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepare$7(boolean z, pf3 pf3Var, boolean z2, pf3 pf3Var2, Prepare.PrepareResult prepareResult) throws Throwable {
        ArrayList arrayList = new ArrayList(prepareResult.getUnresolvedParticipantIds());
        if (!arrayList.isEmpty()) {
            this.eventListener.onCallStartResolutionFailed(arrayList);
        }
        if (!z) {
            boolean z3 = !arrayList.isEmpty();
            Iterator<ConversationParticipant> it = this.store.iterator();
            int i = 0;
            while (it.hasNext()) {
                ConversationParticipant next = it.next();
                boolean zEquals = Objects.equals(next.getExternalId(), this.f136me.getExternalId());
                boolean z4 = next.getInternalId() != null;
                z3 &= !z4 || zEquals;
                i += (!z4 || zEquals) ? 0 : 1;
            }
            if (z3) {
                pf3Var.accept(new CallFailedException("no call targets left"));
                return;
            }
            if (i == 1) {
                Iterator<ConversationParticipant> it2 = this.store.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ConversationParticipant next2 = it2.next();
                    if (next2.getInternalId() != null && !Objects.equals(next2.getExternalId(), this.f136me.getExternalId())) {
                        this.initialOpponent = next2;
                        break;
                    }
                }
            }
        }
        ConversationParams conversationParams = prepareResult.getConversationParams();
        if (conversationParams == null && !this.isCaller) {
            pf3Var.accept(new NullPointerException("Conversation parameters object MUST not be null for a not calling participant"));
            return;
        }
        if (this.isCaller) {
            runStartConversation(conversationParams, z, z2, pf3Var2, pf3Var);
        } else if (this.expectedChat) {
            performConfroomJoin(conversationParams, pf3Var2, pf3Var);
        } else {
            performConnect(conversationParams.endpoint, conversationParams, pf3Var2, pf3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareJoinByLink$9(pf3 pf3Var, pf3 pf3Var2, Prepare.PrepareResult prepareResult) throws Throwable {
        ConversationParams conversationParams = prepareResult.getConversationParams();
        if (conversationParams == null) {
            pf3Var.accept(new NullPointerException("Conversation parameters object MUST not be null"));
            return;
        }
        this.forceRelayPolicy |= conversationParams.isP2PForbidden;
        performConnect(conversationParams.endpoint, conversationParams, pf3Var2, pf3Var);
        this.call.J0 = this.initialJoinLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$promoteParticipant$32(boolean z, ge1 ge1Var) {
        gx0 gx0Var = this.call;
        gx0Var.Z.d(x87.u(ge1Var, z), false, new vw0(gx0Var, ge1Var, 1), gx0Var.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$queryChatHistory$38(Conversation.ChatHistoryCallback chatHistoryCallback, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("messages");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        ChatHistoryEntry[] chatHistoryEntryArr = new ChatHistoryEntry[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                ge1 ge1VarJ = x87.J(jSONObjectOptJSONObject);
                ConversationParticipant byInternal = this.store.getByInternal(ge1VarJ);
                if (byInternal == null) {
                    byInternal = ConversationParticipant.fromInternal(ge1VarJ, this.idMappingWrapper);
                }
                chatHistoryEntryArr[i] = new ChatHistoryEntry(jSONObjectOptJSONObject.optString("message", ""), jSONObjectOptJSONObject.optBoolean("direct", false), byInternal);
            }
        }
        chatHistoryCallback.onResponse(chatHistoryEntryArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshParams$13(Runnable runnable, ConversationParams conversationParams) throws Throwable {
        this.conversationParams = conversationParams;
        this.prepared = true;
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$removeJoinLink$37(Runnable runnable, pf3 pf3Var, Boolean bool) throws Throwable {
        if (bool.booleanValue()) {
            runnable.run();
        } else {
            pf3Var.accept(new AssertionError("unreachable"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$removeParticipant$31(boolean z, ge1 ge1Var) {
        gx0 gx0Var = this.call;
        gx0Var.getClass();
        gx0Var.Z0.log("OKRTCCall", "removeParticipant, participant=" + ge1Var);
        if (gx0Var.i()) {
            ke1 ke1VarJ = gx0Var.t1.j(ge1Var);
            j8e j8eVar = gx0Var.W1.g;
            Long lG = ((k2e) j8eVar.o).g();
            if (lG != null) {
                long jLongValue = lG.longValue();
                HashMap map = new HashMap();
                otf otfVar = (otf) j8eVar.a;
                map.put("vcid", ((axb) otfVar.a).conversationId);
                map.put("stat_time_delta", String.valueOf(jLongValue));
                map.put("network_type", d59.b((ConnectivityManager) j8eVar.b, (TelephonyManager) j8eVar.c));
                j8e.k(ge1Var, ke1VarJ, map);
                ((axb) otfVar.a).log(axb.COLLECTOR_WEBRTC, "callRemoveParticipant", map);
            }
            try {
                if (ge1Var.equals(gx0Var.M1)) {
                    gx0Var.M1 = null;
                    gx0Var.k(g41.M0, null);
                }
                mfd mfdVar = gx0Var.Z;
                JSONObject jSONObject = new JSONObject();
                x87.e(ge1Var, jSONObject, false);
                jSONObject.put("ban", z);
                mfdVar.h(x87.d(jSONObject, "remove-participant"), new vw0(gx0Var, ge1Var, 0));
            } catch (JSONException e) {
                throw new RuntimeException("Remove participant command failed", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolveExternalsByInternalsIds$39(Runnable runnable, Throwable th) throws Throwable {
        if (runnable != null) {
            runnable.run();
        }
        this.log.reportException(LOG_TAG, "failed to get mapping", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$runStartConversation$15(PeerConnection.IceServer iceServer) {
        String str;
        return (iceServer == null || (str = iceServer.hostname) == null || !str.startsWith("turn")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$runStartConversation$17(pf3 pf3Var, ConversationParams conversationParams, pf3 pf3Var2, CallInfo callInfo) throws Throwable {
        String str;
        this.callInfo = callInfo;
        boolean z = true;
        this.wantsApiHangup = true;
        if (!callInfo.isConcurrent && ((str = callInfo.id) == null || str.equals(((dt3) this.cidProvider).a))) {
            z = false;
        }
        this.isConcurrentByApi = z;
        this.forceRelayPolicy |= callInfo.isP2PForbidden;
        String str2 = callInfo.id;
        if (str2 != null) {
            ct3 ct3Var = this.cidProvider;
            if (ct3Var instanceof dt3) {
                ((dt3) ct3Var).a = str2;
            }
        }
        String str3 = callInfo.endpoint;
        if (str3 == null) {
            pf3Var.accept(new IllegalStateException("couldn't create call endpoint is null"));
            return;
        }
        if (conversationParams == null) {
            conversationParams = callInfo.toParams();
        }
        performConnect(str3, conversationParams, pf3Var2, pf3Var);
        this.call.J0 = callInfo.joinLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$runStartConversation$18(pf3 pf3Var, Throwable th) throws Throwable {
        StringBuilder sb = new StringBuilder("ok.api.error.");
        sb.append(th.getClass().getSimpleName());
        if (th instanceof ApiInvocationException) {
            ApiInvocationException apiInvocationException = (ApiInvocationException) th;
            if (apiInvocationException.a == 1104) {
                ExternErrorParser.ErrorDescription errorDescription = new ExternErrorParser(this.log).parse(apiInvocationException);
                if (errorDescription.getErrorCode() != 0) {
                    sb.append('.');
                    sb.append(errorDescription.getErrorCode());
                }
                pf3Var.accept(new ExternApiException("external service failed", apiInvocationException, errorDescription.getErrorCode(), errorDescription.getExtendedError()));
            } else {
                pf3Var.accept(th);
            }
        } else {
            pf3Var.accept(th);
        }
        this.stat.logSimple(tqd.callError, ((dt3) this.cidProvider).a, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setCallOptionEnabled$23(boolean z, fx0 fx0Var, pf3 pf3Var, JSONObject jSONObject) throws JSONException {
        if (z) {
            gx0 gx0Var = this.call;
            gx0Var.D0.add(fx0Var);
            gx0Var.a(fx0Var);
        } else {
            gx0 gx0Var2 = this.call;
            gx0Var2.D0.remove(fx0Var);
            gx0Var2.a(fx0Var);
        }
        if (pf3Var != null) {
            pf3Var.accept(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCallOptionEnabled$24(pf3 pf3Var, JSONObject jSONObject) throws JSONException {
        if (pf3Var != null) {
            pf3Var.accept(jSONObject.optString("error"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setMuteState$40(mfd mfdVar, boolean z, ge1 ge1Var) {
        try {
            mfdVar.i(x87.d(new JSONObject().put("eId", ge1Var.c()).put("muteTarget", z), "switch-micro"));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map lambda$withInternalId$33(ParticipantId participantId) {
        return this.internalIdsMapper.map(Collections.singleton(participantId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$withInternalId$34(ParticipantId participantId, pf3 pf3Var, Map map) {
        ge1 ge1Var = (ge1) map.get(participantId);
        if (ge1Var != null) {
            pf3Var.accept(ge1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map lambda$withInternalIds$35(ArrayList arrayList) {
        return this.internalIdsMapper.map(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$withInternalIds$36(pf3 pf3Var, ArrayList arrayList, Map map) {
        if (pf3Var != null) {
            arrayList.addAll(map.values());
            pf3Var.accept(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSignalingRefresh() {
        eef eefVar;
        ConversationParams conversationParams;
        if (this.call.E0 || (eefVar = this.signalingTransport) == null || (conversationParams = this.conversationParams) == null) {
            return;
        }
        String str = conversationParams.token;
        eefVar.n.onRestart();
        eefVar.g.execute(new cef(eefVar, str, 1));
    }

    private void performConfroomJoin(ConversationParams conversationParams, pf3 pf3Var, pf3 pf3Var2) {
        n83 n83Var = this.disposable;
        dhd dhdVarRetryApiCallForJoining = RetryKt.retryApiCallForJoining(this.apiService.joinToConversation(((dt3) this.cidProvider).a, this.peerIdGenerator.generatePeerId(), this.startCallApiParams), this.callParams.B.h, this.log);
        t tVar = new t(this, conversationParams, pf3Var, pf3Var2);
        i iVar = new i(pf3Var2, 3);
        dhdVarRetryApiCallForJoining.getClass();
        pn1 pn1Var = new pn1(tVar, 2, iVar);
        dhdVarRetryApiCallForJoining.k(pn1Var);
        n83Var.a(pn1Var);
    }

    private void performConnect(String str, ConversationParams conversationParams, pf3 pf3Var, pf3 pf3Var2) {
        Locale locale;
        String str2;
        int i;
        synchronized (this.stateTransitionLock) {
            try {
                if (isDestroyed()) {
                    return;
                }
                if (conversationParams == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("No conversation parameters in performConnect()");
                    this.log.reportException(LOG_TAG, "An attempt to connect without conversation parameters", illegalStateException);
                    pf3Var2.accept(illegalStateException);
                    return;
                }
                if (this.startCallApiParams.getIsMultipleDevicesEnabled()) {
                    this.f136me.setDeviceIndex(conversationParams.deviceIndex, this.localIdMappings);
                    this.store.updateMe(this.f136me);
                }
                this.conversationParams = conversationParams;
                AtomicReference<Conversation.State> atomicReference = this.state;
                Conversation.State state = Conversation.State.Preparing;
                Conversation.State state2 = Conversation.State.Starting;
                while (!atomicReference.compareAndSet(state, state2)) {
                    if (atomicReference.get() != state) {
                        IllegalStateException illegalStateException2 = new IllegalStateException("Wrong state within performConnect(): " + this.state.get() + " expected state is " + Conversation.State.Preparing);
                        this.log.reportException(LOG_TAG, "An attempt to connect while conversation not in preparing state", illegalStateException2);
                        pf3Var2.accept(illegalStateException2);
                        return;
                    }
                }
                this.conversationStats.startedStat.onConversationStarted();
                ke1 callParticipant = this.f136me.getCallParticipant();
                callParticipant.a = this.f136me.getInternalId();
                if (this.isCaller || this.expectedChat) {
                    callParticipant.e(ke1.r);
                }
                ConversationParticipant conversationParticipant = this.initialOpponent;
                if (conversationParticipant != null && conversationParticipant.getInternalId() != null) {
                    this.call.H(this.initialOpponent.getInternalId());
                }
                if (this.isConcurrentByApi) {
                    this.call.V0 = true;
                }
                this.call.Q0.add(this.listener);
                this.call.A1 = this.listener;
                subscribeCallListeners();
                setupSessionRoomWatchTogetherHandler(this.call);
                setupSessionRoomHandHandler(this.call);
                this.call.h1 = new pf3() { // from class: ru.ok.android.externcalls.sdk.r
                    @Override // defpackage.pf3
                    public final void accept(Object obj) {
                        this.a.lambda$performConnect$19((String) obj);
                    }
                };
                String strValueOf = this.f136me.getInternalId() != null ? String.valueOf(this.f136me.getInternalId().a) : null;
                String str3 = ((dt3) this.cidProvider).a;
                String str4 = conversationParams.token;
                int i2 = conversationParams.deviceIndex;
                String str5 = this.version;
                String clientType = this.startCallApiParams.getClientType();
                String strConfigureSignalingCapabilities = configureSignalingCapabilities();
                Integer num = conversationParams.ispAsNo;
                String str6 = conversationParams.ispAsOrg;
                String str7 = conversationParams.locCc;
                String str8 = conversationParams.locReg;
                Locale locale2 = this.locale;
                if (this.startCallApiParams.getIsMultipleDevicesEnabled()) {
                    locale = locale2;
                    str2 = str8;
                    this.log.log(LOG_TAG, "FEATURE_VOIP_MULTIPLE_DEVICES: Using protocolVersion = 6");
                    i = 6;
                } else {
                    locale = locale2;
                    str2 = str8;
                    i = 5;
                }
                Objects.requireNonNull(str3, "conversation id must not be null");
                Objects.requireNonNull(str4, "token must not be null");
                Objects.requireNonNull(str, "endpointBaseUrl must not be null");
                Objects.requireNonNull(str5, "appVersion must not be null");
                Objects.requireNonNull(clientType, "clientType must not be null");
                Objects.requireNonNull(strConfigureSignalingCapabilities, "capabilities must not be null");
                uy4 uy4Var = new uy4(str3, str4, strValueOf, i2, str, str5, clientType, i, strConfigureSignalingCapabilities, num, str6, str7, str2, locale);
                qw9 qw9Var = new qw9();
                this.callParams.b.getClass();
                n nVar = new n(2, this);
                SignalingStat signalingStat = this.conversationStats.wsSignalingStat;
                ExecutorService executorService = this.executorService;
                xwb xwbVar = this.log;
                ywb ywbVar = this.logConfiguration;
                this.callParams.b.getClass();
                boolean z = this.callParams.l;
                Objects.requireNonNull(signalingStat, "Signaling statistics is required");
                Objects.requireNonNull(executorService, "executor is required");
                Objects.requireNonNull(xwbVar, "log is required");
                Objects.requireNonNull(ywbVar, "log configuration is required");
                eef eefVar = new eef(30000, nVar, signalingStat, executorService, xwbVar, ywbVar, qw9Var, z, uy4Var);
                this.signalingTransport = eefVar;
                b bVar = new b(this, pf3Var, 1);
                this.call.r(eefVar, conversationParams.stunTurnServers, this.hotStart);
                this.waitingRoomParticipants.setCall(this.call);
                this.wantsApiHangup = true;
                this.prepared = true;
                this.state.set(Conversation.State.Connecting);
                gx0 gx0Var = this.call;
                gx0Var.getClass();
                d59.e();
                if (gx0Var.A0) {
                    bVar.a(gx0Var);
                } else {
                    gx0Var.f1 = bVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private xi4 refreshParams(Runnable runnable, pf3 pf3Var) {
        dhd dhdVarRetryApiCallForBackgroundWork = RetryKt.retryApiCallForBackgroundWork(this.apiService.getConversationParams(this.anonToken, null), this.callParams.B.h, this.log);
        o oVar = new o(this, runnable, 0);
        i iVar = new i(pf3Var, 2);
        dhdVarRetryApiCallForBackgroundWork.getClass();
        pn1 pn1Var = new pn1(oVar, 2, iVar);
        dhdVarRetryApiCallForBackgroundWork.k(pn1Var);
        return pn1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportIfApplicable() {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationParticipant> it = this.store.iterator();
        while (it.hasNext()) {
            ConversationParticipant next = it.next();
            if (!next.isReported() && next.getExternalId() != null && this.listener.listener != null) {
                next.setReported(true);
                arrayList.add(next);
                this.store.addToActiveSessionRoom(next);
            }
        }
        if (this.listener.listener == null || arrayList.isEmpty()) {
            return;
        }
        this.listener.listener.onParticipantsAdded(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetSignaling() {
        this.disposable.a(refreshParams(new n(3, this), new lf3(1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolveExternalsByInternalsIds(List<ge1> list, Runnable runnable, Runnable runnable2) {
        if (list.isEmpty()) {
            runnable.run();
            return;
        }
        f73 f73VarH = this.externalIdsResolver.resolveIds(list).h(de.a());
        Objects.requireNonNull(runnable);
        pn1 pn1Var = new pn1(new o(this, runnable2, 1), 0, new f5(6, runnable));
        f73VarH.i(pn1Var);
        this.disposable.a(pn1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolveUnknownExternals() {
        resolveExternalsByInternalsIds(this.externalIdsResolver.collectExternalIdResolutionCandidates(), new n(1, this), null);
    }

    private void runStartConversation(ConversationParams conversationParams, boolean z, boolean z2, pf3 pf3Var, pf3 pf3Var2) {
        String strJoin = conversationParams == null ? "" : TextUtils.join(",", new r27(new r27(conversationParams.stunTurnServers, new u(), 1), new u(), 0));
        dhd dhdVarRetryApiCallForOutgoing = RetryKt.retryApiCallForOutgoing(this.callParams.B.j ? this.apiService.startConversationWithExternalIds(strJoin, ((dt3) this.cidProvider).a, z, this.initialOpponent, CallUtil.collectOpponentExternalIds(this.store, this.f136me.getExternalId()), this.startCallApiParams) : this.apiService.startConversation(strJoin, ((dt3) this.cidProvider).a, z, this.initialOpponent, CallUtil.collectOpponentInternalIds(this.store, this.f136me.getInternalId()), this.startCallApiParams), this.callParams.B.h, this.log);
        t tVar = new t(this, pf3Var2, conversationParams, pf3Var);
        b bVar = new b(this, pf3Var2, 0);
        dhdVarRetryApiCallForOutgoing.getClass();
        pn1 pn1Var = new pn1(tVar, 2, bVar);
        dhdVarRetryApiCallForOutgoing.k(pn1Var);
        this.disposable.a(pn1Var);
    }

    private void setupSessionRoomHandHandler(gx0 gx0Var) {
        gx0Var.a2.a(this.sessionRoomParticipantStatesHandler);
        gx0Var.a2.a.a.add(this.sessionRoomParticipantStatesHandler);
    }

    private void setupSessionRoomWatchTogetherHandler(gx0 gx0Var) {
        gx0Var.a2.a(this.sessionRoomWatchTogetherHandler);
    }

    private void subscribeCallListeners() {
        ob1 ob1Var = this.call.a2;
        ob1Var.b.a.add(this.listener);
        ob1 ob1Var2 = this.call.a2;
        ob1Var2.e.a.add(this.listener);
        ob1 ob1Var3 = this.call.a2;
        ((CopyOnWriteArraySet) ob1Var3.c.b).add(this.participantsUpdater);
        ob1 ob1Var4 = this.call.a2;
        ob1Var4.a.a.add(this.participantsUpdater);
        this.call.a2.a(this.participantsUpdater);
        this.call.a2.a(this.sessionRoomManager);
        this.call.a2.a(this.recordManager);
        this.call.a2.a(this.asrListenerManager);
        ob1 ob1Var5 = this.call.a2;
        ob1Var5.i.a.add(this.recordManager);
        ob1 ob1Var6 = this.call.a2;
        ob1Var6.j.a.add(this.feedbackListenerManager);
        ob1 ob1Var7 = this.call.a2;
        ob1Var7.m.a.add(this.asrListenerManager);
        ob1 ob1Var8 = this.call.a2;
        ob1Var8.n.a.add(this.listener);
        ob1 ob1Var9 = this.call.a2;
        ob1Var9.o.a.add(this.asrOnlineManager);
        ob1 ob1Var10 = this.call.a2;
        ob1Var10.k.a.add(this.contactCallManager);
        ob1 ob1Var11 = this.call.a2;
        ob1Var11.p.a.add(this.listener);
        ob1 ob1Var12 = this.call.a2;
        ob1Var12.d.a.add(this.waitingRoomParticipants);
        ob1 ob1Var13 = this.call.a2;
        ob1Var13.d.a.add(this.stereoRoomManager);
        ob1 ob1Var14 = this.call.a2;
        ob1Var14.q.a.add(this.urlSharingListenerManager);
        this.call.a2.a(this.urlSharingListenerManager);
        ob1 ob1Var15 = this.call.a2;
        ob1Var15.r.a.add(this.chatListenerManager);
        ob1 ob1Var16 = this.call.a2;
        ((CopyOnWriteArraySet) ob1Var16.s.b).add(this.mediaMuteListenerManager);
        ob1 ob1Var17 = this.call.a2;
        ob1Var17.t.a.add(this.mediaConnectionManager);
        ob1 ob1Var18 = this.call.a2;
        ob1Var18.u.a.add(this.rateManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTalkingParticipants() {
        gx0 gx0Var = this.call;
        ArrayList arrayList = new ArrayList();
        for (ConversationParticipant conversationParticipant : this.store.getParticipants()) {
            ke1 callParticipant = conversationParticipant.getCallParticipant();
            boolean z = getAdjustedAudioLevel(conversationParticipant) > 0.0f;
            if (callParticipant != null && z) {
                arrayList.add(callParticipant.a);
            }
        }
        gx0Var.t1.q(arrayList);
    }

    private void withInternalId(ParticipantId participantId, pf3 pf3Var) {
        withInternalId(participantId, pf3Var, null);
    }

    private void withInternalIds(Collection<ParticipantId> collection, pf3 pf3Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        for (ParticipantId participantId : collection) {
            ge1 byExternal = this.idMappingWrapper.getByExternal(participantId);
            if (byExternal == null) {
                arrayList.add(participantId);
            } else {
                arrayList2.add(byExternal);
            }
        }
        if (!arrayList.isEmpty()) {
            executeOnBg(new e(this, arrayList, 0), new f(pf3Var, arrayList2), null);
        } else if (pf3Var != null) {
            try {
                pf3Var.accept(arrayList2);
            } catch (Exception e) {
                this.log.reportException(LOG_TAG, "unable to use internal id", e);
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void addEventsListener(ConversationEventsListener conversationEventsListener) {
        this.eventListener.add(conversationEventsListener);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void addParticipant(ParticipantId participantId, final Boolean bool, final boolean z, final pf3 pf3Var) {
        withInternalIds(Collections.singletonList(participantId), new pf3() { // from class: ru.ok.android.externcalls.sdk.c
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                this.a.lambda$addParticipant$26(bool, z, pf3Var, (Collection) obj);
            }
        });
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void addParticipantByLink(String str, Runnable runnable, pf3 pf3Var) {
        this.addParticipantsCommands.addParticipantByLink(str, runnable, pf3Var);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void addParticipants(Collection<ParticipantId> collection, final Boolean bool, final boolean z, final u16 u16Var, final u16 u16Var2) {
        withInternalIds(collection, new pf3() { // from class: ru.ok.android.externcalls.sdk.s
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                this.a.lambda$addParticipants$30(bool, z, u16Var, u16Var2, (Collection) obj);
            }
        });
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void changeMyState(Map<String, String> map) {
        changeMyState(map, null);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void connect() {
        assertInited();
        gx0 gx0Var = this.call;
        if (gx0Var.i() && !gx0Var.m2) {
            gx0Var.m2 = true;
            boolean z = false;
            if (!gx0Var.r1.c) {
                cc9 cc9Var = gx0Var.C1;
                if (cc9Var.e) {
                    cc9Var.e = false;
                    cc9Var.a();
                }
            }
            if (!gx0Var.r1.d) {
                cc9 cc9Var2 = gx0Var.C1;
                if (cc9Var2.f) {
                    cc9Var2.f = false;
                    cc9Var2.a();
                }
            }
            if (zla.A().g && gx0Var.C1.e) {
                if (!gx0Var.r1.c && gx0Var.r1.a() && gx0Var.r1.c) {
                    ocd ocdVar = gx0Var.o1;
                    ocdVar.getClass();
                    ocdVar.a.execute(new mcd(ocdVar, 0));
                } else if (zla.A().g) {
                    ocd ocdVar2 = gx0Var.o1;
                    ocdVar2.getClass();
                    ocdVar2.a.execute(new mcd(ocdVar2, 0));
                }
                ocd ocdVar3 = gx0Var.o1;
                ocdVar3.getClass();
                ocdVar3.a.execute(new lcd(ocdVar3, z, 0));
            }
            gx0Var.Z0.log("OKRTCCall", "createPeerConnectionIfReady");
            d59.e();
            if (gx0Var.T0) {
                gx0Var.Z0.log("OKRTCCall", "   peerConnectionCreated");
            } else {
                if (gx0Var.P0 == null) {
                    throw new IllegalStateException("No ice servers");
                }
                gx0Var.Z0.log("OKRTCCall", "createPeerConnectionIfReady impl");
                gx0Var.T0 = true;
                gx0Var.g1 = true;
                gx0Var.c(gx0Var.x1);
                if (gx0Var.r1.d) {
                    gx0Var.k(g41.Z, null);
                }
            }
            gx0Var.Z0.log("OKRTCCall", "apply local media settings once connection requested");
            defpackage.d dVar = gx0Var.p1;
            dVar.X.a.add(dVar);
            dVar.j(dVar.X);
            gx0Var.x();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void createJoinLink(pf3 pf3Var, pf3 pf3Var2) {
        n83 n83Var = this.disposable;
        dhd dhdVarRetryApiCallForFastWorkRequired = RetryKt.retryApiCallForFastWorkRequired(this.apiService.createJoinLink(((dt3) this.cidProvider).a), this.callParams.B.h, this.log);
        Objects.requireNonNull(pf3Var);
        et3 et3Var = new et3(pf3Var, 0);
        Objects.requireNonNull(pf3Var2);
        et3 et3Var2 = new et3(pf3Var2, 1);
        dhdVarRetryApiCallForFastWorkRequired.getClass();
        pn1 pn1Var = new pn1(et3Var, 2, et3Var2);
        dhdVarRetryApiCallForFastWorkRequired.k(pn1Var);
        n83Var.a(pn1Var);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public float getAdjustedAudioLevel(ConversationParticipant conversationParticipant) {
        j50 audioLevel = getAudioLevel(conversationParticipant);
        if (audioLevel == null) {
            return 0.0f;
        }
        float f = audioLevel.b;
        if (conversationParticipant == this.f136me) {
            f *= 5.0f;
        }
        if (f < AUDIO_LEVEL_MIN) {
            return 0.0f;
        }
        if (f > AUDIO_LEVEL_CLAMP_MAX) {
            return 1.0f;
        }
        return f / 9000.0f;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public rh getAnimojiControl() {
        return this.call.r2;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public AsrManager getAsrManager() {
        return this.asrManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public AsrOnlineManager getAsrOnlineManager() {
        return this.asrOnlineManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public j50 getAudioLevel(ConversationParticipant conversationParticipant) {
        qf8 qf8Var;
        if (this.f136me == conversationParticipant) {
            return this.audioSampleEnergyCalculator.getProcessor();
        }
        gx0 gx0Var = this.call;
        ke1 callParticipant = conversationParticipant.getCallParticipant();
        if (gx0Var.E0) {
            qf8Var = null;
        } else {
            ox3 ox3Var = gx0Var.n1;
            if (callParticipant != null) {
                qf8Var = (qf8) ((Hashtable) ox3Var.d).get(callParticipant);
            } else {
                ox3Var.getClass();
                qf8Var = null;
            }
        }
        if (qf8Var == null) {
            return null;
        }
        return qf8Var.a;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public int getAudioLevelFrequencyMs() {
        return this.audioLevelFrequencyMs;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public CallInfo getCallInfo() {
        return this.callInfo;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public Conversation.CallType getCallType() {
        return this.isAnswer ? Conversation.CallType.Incoming : this.isCaller ? Conversation.CallType.Outgoing : Conversation.CallType.Join;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public CameraManager getCameraManager() {
        return this.cameraManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public yu1 getCameraStatProvider() {
        at1 at1Var;
        jl7 jl7Var = this.call.p1.D0;
        if (jl7Var == null || (at1Var = jl7Var.r) == null) {
            return null;
        }
        CameraVideoCapturer cameraVideoCapturer = (CameraVideoCapturer) at1Var.c.b;
        if (cameraVideoCapturer instanceof vka) {
            return ((vka) cameraVideoCapturer).b;
        }
        return null;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ChatManager getChatManager() {
        return this.chatManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ContactCallManager getContactCallManager() {
        return this.contactCallManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public String getConversationId() {
        return ((dt3) this.cidProvider).a;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public DebugManager getDebugManager() {
        return this.debugManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public String getDestroyReason() {
        return this.call.z0;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public DisplayLayoutSender getDisplayLayoutSender() {
        return this.displayLayoutSender;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ConversationFeatureManager getFeatureManager() {
        return this.conversationFeatureManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public FeedbackManager getFeedbackManager() {
        return this.feedbackManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public String getJoinLink() {
        String str = this.call.J0;
        if (str != null) {
            return str;
        }
        CallInfo callInfo = this.callInfo;
        return callInfo != null ? callInfo.joinLink : this.initialJoinLink;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ConversationParticipant getMe() {
        return this.f136me;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public MediaConnectionManager getMediaConnectionManager() {
        return this.mediaConnectionManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public MediaMuteManager getMediaMuteManager() {
        return this.mediaMuteManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public MicrophoneManager getMicrophoneManager() {
        return this.microphoneManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public NetworkConnectionManager getNetworkConnectionManager() {
        return this.networkConnectionManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public NoiseSuppressionManager getNoiseSuppressionManager() {
        return this.noiseSuppressionManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ConversationParticipant getOpponent() {
        Iterator<ConversationParticipant> it = this.store.iterator();
        while (it.hasNext()) {
            ConversationParticipant next = it.next();
            if (next != this.f136me) {
                return next;
            }
        }
        return null;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public qf8 getParticipantMediaStat(ConversationParticipant conversationParticipant) {
        gx0 gx0Var = this.call;
        ke1 callParticipant = conversationParticipant.getCallParticipant();
        if (gx0Var.E0) {
            return null;
        }
        ox3 ox3Var = gx0Var.n1;
        if (callParticipant != null) {
            return (qf8) ((Hashtable) ox3Var.d).get(callParticipant);
        }
        ox3Var.getClass();
        return null;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ParticipantStatesManager getParticipantStatesManager() {
        return this.participantStatesManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ParticipantCollection getParticipants() {
        return this.store;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ConversationParticipant getPinnedParticipant() {
        ge1 ge1Var;
        gx0 gx0Var = this.call;
        w2d w2dVar = gx0Var.t1.k;
        if (w2dVar instanceof v2d) {
            q2d q2dVarY = gx0Var.b2.y((v2d) w2dVar);
            ge1Var = q2dVarY == null ? null : q2dVarY.f;
        } else {
            ge1Var = gx0Var.M1;
        }
        if (ge1Var != null) {
            return this.store.getByInternal(ge1Var);
        }
        return null;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public RateManager getRateManager() {
        return this.rateManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public RecordManager getRecordManager() {
        return this.recordManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public fe6 getRejectReason() {
        return this.call.U0;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ScreenCaptureManager getScreenCaptureManager() {
        return this.screenCaptureManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public SessionRoomsManager getSessionRoomManager() {
        return this.sessionRoomManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public Conversation.State getState() {
        return this.state.get();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public StereoRoomManager getStereoRoomManager() {
        return this.stereoRoomManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public gx0 getUnderlyingCall() {
        return this.debugManager.getUnderlyingCall();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public UrlSharingManager getUrlSharingManager() {
        return this.urlSharingManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public VideoRenderManager getVideoRenderManager() {
        return this.videoRenderManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public WatchTogetherPlayer getWatchTogetherPlayer() {
        return this.watchTogetherPlayer;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void grantRoles(ParticipantId participantId, boolean z, je1... je1VarArr) {
        ge1 ge1Var;
        ke1 callParticipantByExternalId = getCallParticipantByExternalId(participantId);
        if (callParticipantByExternalId == null || (ge1Var = callParticipantByExternalId.a) == null) {
            return;
        }
        grantRoles(ge1Var, z, je1VarArr, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    @Override // ru.ok.android.externcalls.sdk.Conversation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void hangup(defpackage.ee6 r3) {
        /*
            r2 = this;
            gx0 r0 = r2.call
            r0.getClass()
            fe6 r3 = r3.a
            if (r3 != 0) goto L28
            boolean r3 = r0.F0
            fe6 r1 = defpackage.fe6.o
            if (r3 == 0) goto L1f
            boolean r3 = r0.s()
            if (r3 != 0) goto L1d
            boolean r3 = r0.G1
            if (r3 != 0) goto L1a
            goto L1d
        L1a:
            fe6 r3 = defpackage.fe6.X
            goto L28
        L1d:
            r3 = r1
            goto L28
        L1f:
            boolean r3 = r0.s()
            if (r3 == 0) goto L26
            goto L1d
        L26:
            fe6 r3 = defpackage.fe6.c
        L28:
            r0.d(r3)
            r3 = 1
            r2.wasHungUp = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.externcalls.sdk.ConversationImpl.hangup(ee6):void");
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean hasRegisteredParticipnats() {
        for (ke1 ke1Var : this.call.t1.i()) {
            if (ke1Var.j != null || !ke1Var.f.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    @Override // ru.ok.android.externcalls.sdk.Conversation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void init() {
        /*
            r4 = this;
            xwb r0 = r4.log
            java.lang.String r1 = "Conversation"
            java.lang.String r2 = "init called"
            r0.log(r1, r2)
            r4.doStartCall()
            ru.ok.android.externcalls.sdk.conversation.StartCallApiParams r0 = r4.startCallApiParams
            boolean r0 = r0.getIsVideo()
            if (r0 == 0) goto L2e
            gx0 r0 = r4.call
            qb1 r1 = r0.P1
            ac9 r2 = r1.i
            k88 r2 = r2.b
            k88 r3 = defpackage.k88.a
            if (r2 != r3) goto L2e
            pe1 r0 = r0.t1
            w2d r0 = r0.k
            ac9 r0 = r1.h(r0)
            k88 r0 = r0.b
            if (r0 != r3) goto L2e
            r0 = 1
            goto L2f
        L2e:
            r0 = 0
        L2f:
            gx0 r1 = r4.call
            r1.B(r0)
            gx0 r4 = r4.call
            r4.G(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.externcalls.sdk.ConversationImpl.init():void");
    }

    public void initAsConfJoin() {
        this.expectedChat = true;
    }

    public void initStore(Collection<ParticipantId> collection) {
        boolean z = collection.size() > 1;
        if (z && this.isCaller) {
            ExtLogger extLogger = this.stat;
            zx9 zx9VarSimpleBuilder = ExtLogger.simpleBuilder(tqd.callStartMultiparty);
            zx9VarSimpleBuilder.c("vcid", ((dt3) this.cidProvider).a);
            extLogger.log(zx9VarSimpleBuilder.a());
        }
        Iterator<ParticipantId> it = collection.iterator();
        while (it.hasNext()) {
            ConversationParticipant conversationParticipantFromExternal = ConversationParticipant.fromExternal(it.next(), this.idMappingWrapper);
            this.store.addToActiveSessionRoom(conversationParticipantFromExternal);
            if (!z) {
                this.initialOpponent = conversationParticipantFromExternal;
                conversationParticipantFromExternal.setReported(true);
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isAnonJoinForbidden() {
        gx0 gx0Var = this.call;
        return gx0Var.D0.contains(fx0.a);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isAnswered() {
        return this.call.s();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isAudioMixEnabled() {
        return this.call.x1.H(ane.c);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isCaller() {
        return this.isCaller;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isConcurrent() {
        return this.isConcurrent;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    @Deprecated
    public boolean isConditionAccepted() {
        return this.call.X0.b;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isConnected() {
        return this.call.O0;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isDestroyed() {
        return this.state.get() == Conversation.State.Finished;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isFeatureAddParticipantEnabled() {
        return this.call.B1;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isFeedbackEnabled() {
        gx0 gx0Var = this.call;
        return gx0Var.D0.contains(fx0.o);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isGroupCall() {
        return this.call.t1.r() > 1;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isInited() {
        return this.inited;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isInitialVideoEnabled() {
        return this.call.I0;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isMeCreatorOrAdmin() {
        return gx0.t(this.call.t1.a);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isMeInWaitingRoom() {
        return this.call.O1;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isMuteParticipantsPermitted() {
        return this.call.a;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    @Deprecated
    public boolean isParticipantAdmin(String str) {
        ke1 callParticipant;
        ConversationParticipant participantByExternalId = getParticipantByExternalId(str);
        if (participantByExternalId == null || (callParticipant = participantByExternalId.getCallParticipant()) == null) {
            return false;
        }
        this.call.getClass();
        Iterator it = callParticipant.e.iterator();
        while (it.hasNext()) {
            if (((je1) it.next()) == je1.b) {
                return true;
            }
        }
        return false;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    @Deprecated
    public boolean isParticipantCreator(String str) {
        ke1 callParticipant;
        ConversationParticipant participantByExternalId = getParticipantByExternalId(str);
        if (participantByExternalId == null || (callParticipant = participantByExternalId.getCallParticipant()) == null) {
            return false;
        }
        this.call.getClass();
        Iterator it = callParticipant.e.iterator();
        while (it.hasNext()) {
            if (((je1) it.next()) == je1.a) {
                return true;
            }
        }
        return false;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isParticipantCreatorOrAdmin(String str) {
        ke1 callParticipant;
        ConversationParticipant participantByExternalId = getParticipantByExternalId(str);
        if (participantByExternalId == null || (callParticipant = participantByExternalId.getCallParticipant()) == null) {
            return false;
        }
        this.call.getClass();
        return gx0.t(callParticipant);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isPermissionsGranted() {
        zk7 zk7Var = this.call.r1;
        return zk7Var.d || zk7Var.c || (zk7Var.a() && (zk7Var.d || zk7Var.c));
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isPrepared() {
        return this.prepared;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isRecurring() {
        gx0 gx0Var = this.call;
        return gx0Var.D0.contains(fx0.c);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isVideoPermissionGranted() {
        gx0 gx0Var = this.call;
        return gx0Var.r1.d || (gx0Var.r1.a() && gx0Var.r1.d);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isWaitingRoomEnabled() {
        gx0 gx0Var = this.call;
        return gx0Var.D0.contains(fx0.b);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void muteAll() {
        mfd mfdVar = this.call.Z;
        if (mfdVar != null) {
            try {
                mfdVar.i(x87.d(new JSONObject().put("all", true).put("muteTarget", true), "switch-micro"));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [sw0] */
    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void pinParticipant(ParticipantId participantId, final boolean z) {
        final ge1 ge1Var;
        ke1 callParticipantByExternalId = getCallParticipantByExternalId(participantId);
        if (callParticipantByExternalId == null || (ge1Var = callParticipantByExternalId.a) == null) {
            return;
        }
        final gx0 gx0Var = this.call;
        final w2d w2dVar = gx0Var.t1.k;
        gx0Var.x1.K(ge1Var, w2dVar, z, new lfd() { // from class: sw0
            @Override // defpackage.lfd
            public final void k(JSONObject jSONObject) {
                gx0 gx0Var2 = gx0Var;
                gx0Var2.getClass();
                if (jSONObject.optString("error").isEmpty()) {
                    boolean z2 = z;
                    ge1 ge1Var2 = ge1Var;
                    ge1 ge1Var3 = z2 ? ge1Var2 : null;
                    w2d w2dVar2 = w2dVar;
                    if (w2dVar2 instanceof v2d) {
                        gx0Var2.c2.b(!z2, ge1Var2, (v2d) w2dVar2);
                    } else {
                        gx0Var2.M1 = ge1Var3;
                    }
                    gx0Var2.k(g41.N0, ge1Var3);
                }
            }
        });
    }

    public void prepare(ConversationParams conversationParams, pf3 pf3Var, pf3 pf3Var2) {
        prepare(conversationParams, false, false, pf3Var, pf3Var2);
    }

    public void prepareJoinByLink(final pf3 pf3Var, final pf3 pf3Var2, String str) {
        this.anonToken = str;
        n83 n83Var = this.disposable;
        dhd dhdVarExecuteWithState = executeWithState(Conversation.State.None, Conversation.State.Preparing, createConversationPrepare(null), new Prepare.PrepareParams.PrepareJoin(this.initialJoinLink, str));
        of3 of3Var = new of3() { // from class: ru.ok.android.externcalls.sdk.h
            @Override // defpackage.of3
            public final void accept(Object obj) throws Throwable {
                this.a.lambda$prepareJoinByLink$9(pf3Var2, pf3Var, (Prepare.PrepareResult) obj);
            }
        };
        i iVar = new i(pf3Var2, 0);
        dhdVarExecuteWithState.getClass();
        pn1 pn1Var = new pn1(of3Var, 2, iVar);
        dhdVarExecuteWithState.k(pn1Var);
        n83Var.a(pn1Var);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void promoteParticipant(ParticipantId participantId, boolean z) {
        withInternalId(participantId, new d(this, z, 1));
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void queryChatHistory(Integer num, Integer num2, final Conversation.ChatHistoryCallback chatHistoryCallback) {
        mfd mfdVar = this.call.Z;
        if (mfdVar != null) {
            try {
                x66 x66VarD = x87.d(null, "chat-history");
                JSONObject jSONObject = x66VarD.a;
                jSONObject.put("offset", num.intValue());
                jSONObject.put(NewHtcHomeBadger.COUNT, num2.intValue());
                mfdVar.h(x66VarD, new lfd() { // from class: ru.ok.android.externcalls.sdk.g
                    @Override // defpackage.lfd
                    public final void k(JSONObject jSONObject2) throws JSONException {
                        this.a.lambda$queryChatHistory$38(chatHistoryCallback, jSONObject2);
                    }
                });
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void release() {
        SupportedCodecsStatistics.tryToReport(this.api, this.preferencesHelper, this.log, this.callParams);
        this.rateManager.logHints();
        this.disposable.d();
        this.waitingRoomParticipants.release();
        this.participantStatesManager.release();
        this.mediaConnectionManager.release();
        synchronized (this.stateTransitionLock) {
            try {
                if (this.wantsApiHangup && this.wasHungUp) {
                    fe6 fe6Var = this.call.U0;
                    if (fe6Var == null) {
                        fe6Var = fe6.X;
                    }
                    this.creator.hangup(fe6Var, ((dt3) this.cidProvider).a, this.anonToken);
                }
                this.call.A1 = null;
                gx0 gx0Var = this.call;
                gx0Var.h1 = null;
                gx0Var.Q0.remove(this.listener);
                gx0 gx0Var2 = this.call;
                AudioSampleEnergyCalculator audioSampleEnergyCalculator = this.audioSampleEnergyCalculator;
                ocd ocdVar = gx0Var2.o1;
                ocdVar.getClass();
                ocdVar.a.execute(new sbc(ocdVar, 18, audioSampleEnergyCalculator));
                this.call.p(null, "release");
                this.state.set(Conversation.State.Finished);
                this.listener.release();
                this.eventListener.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void removeEventsListener(ConversationEventsListener conversationEventsListener) {
        this.eventListener.remove(conversationEventsListener);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void removeJoinLink(Runnable runnable, pf3 pf3Var) {
        n83 n83Var = this.disposable;
        jic jicVarC = this.api.c();
        mj0 mj0VarR = ez3.R("vchat.removeJoinLink");
        mj0VarR.b = kl.c;
        mj0VarR.b(ApiProtocol.PARAM_CONVERSATION_ID, ((dt3) this.cidProvider).a);
        yhd yhdVarI = RetryKt.retryApiCallForFastWorkRequired(jicVarC.a(mj0VarR.a(new UnwrappingParser("success", new j67(0)))), this.callParams.B.h, this.log).i(de.a());
        b bVar = new b(runnable, pf3Var, 2);
        Objects.requireNonNull(pf3Var);
        pn1 pn1Var = new pn1(bVar, 2, new et3(pf3Var, 1));
        yhdVarI.k(pn1Var);
        n83Var.a(pn1Var);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void removeParticipant(ParticipantId participantId) {
        removeParticipant(participantId, false);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void sendData(ConversationParticipant conversationParticipant, JSONObject jSONObject) {
        ge1 ge1Var;
        if (this.call.E0 || conversationParticipant == null || (ge1Var = conversationParticipant.getCallParticipant().a) == null) {
            return;
        }
        this.call.Z.i(x87.l(ge1Var, jSONObject));
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setAnonJoinForbidden(boolean z) {
        setAnonJoinForbidden(z, null);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setAudioCaptureEnabled(boolean z) {
        this.screenCaptureManager.setAudioCaptureEnabled(z);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setCallOptionEnabled(final fx0 fx0Var, final boolean z, final pf3 pf3Var) {
        mfd mfdVar = this.call.Z;
        if (!isMeCreatorOrAdmin()) {
            if (pf3Var != null) {
                pf3Var.accept("user is not creator or admin");
            }
            this.log.log(LOG_TAG, "user is not creator or admin");
        } else if (mfdVar != null) {
            Set setSingleton = Collections.singleton(fx0Var);
            mfdVar.d(z ? x87.j(setSingleton, null) : x87.j(null, setSingleton), false, new lfd() { // from class: ru.ok.android.externcalls.sdk.m
                @Override // defpackage.lfd
                public final void k(JSONObject jSONObject) throws JSONException {
                    this.a.lambda$setCallOptionEnabled$23(z, fx0Var, pf3Var, jSONObject);
                }
            }, new k(pf3Var, 1));
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setFeedbackEnabled(boolean z) {
        setFeedbackEnabled(z, null);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setMuteState(ParticipantId participantId, boolean z) {
        mfd mfdVar = this.call.Z;
        if (mfdVar != null) {
            withInternalId(participantId, new d(mfdVar, z, 2));
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setWaitingRoomEnabled(boolean z) {
        setWaitingRoomEnabled(z, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void withInternalId(ParticipantId participantId, pf3 pf3Var, Runnable runnable) {
        ge1 byExternal = this.idMappingWrapper.getByExternal(participantId);
        if (byExternal == null) {
            executeOnBg(new e(this, participantId, 1), new f(participantId, pf3Var), runnable);
            return;
        }
        try {
            pf3Var.accept(byExternal);
        } catch (Exception e) {
            if (runnable != null) {
                runnable.run();
            }
            this.log.reportException(LOG_TAG, "unable to use internal id", e);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    @Deprecated
    public void addParticipant(String str, final boolean z, final pf3 pf3Var) {
        nj0 nj0VarResolveInternalRequest = IdUtils.resolveInternalRequest(str, false);
        n83 n83Var = this.disposable;
        yhd yhdVarI = RetryKt.retryApiCallForFastWorkRequired(this.api.c().a(nj0VarResolveInternalRequest), this.callParams.B.h, this.log).i(de.a());
        pn1 pn1Var = new pn1(new of3() { // from class: ru.ok.android.externcalls.sdk.j
            @Override // defpackage.of3
            public final void accept(Object obj) throws Throwable {
                this.a.lambda$addParticipant$28(z, pf3Var, (InternalIdResponse) obj);
            }
        }, 2, new p(this));
        yhdVarI.k(pn1Var);
        n83Var.a(pn1Var);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void changeMyState(Map<String, String> map, lfd lfdVar) {
        this.participantStatesManager.updateOwnState(map, lfdVar);
    }

    public void prepare(ConversationParams conversationParams, final boolean z, final boolean z2, final pf3 pf3Var, final pf3 pf3Var2) {
        dhd dhdVarExecuteWithState = executeWithState(Conversation.State.None, Conversation.State.Preparing, createConversationPrepare(conversationParams), Prepare.PrepareParams.C0003Prepare.INSTANCE);
        of3 of3Var = new of3() { // from class: ru.ok.android.externcalls.sdk.l
            @Override // defpackage.of3
            public final void accept(Object obj) throws Throwable {
                this.a.lambda$prepare$7(z, pf3Var2, z2, pf3Var, (Prepare.PrepareResult) obj);
            }
        };
        i iVar = new i(pf3Var2, 1);
        dhdVarExecuteWithState.getClass();
        pn1 pn1Var = new pn1(of3Var, 2, iVar);
        dhdVarExecuteWithState.k(pn1Var);
        this.disposable.a(pn1Var);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void removeParticipant(ParticipantId participantId, boolean z) {
        withInternalId(participantId, new d(this, z, 0));
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setAnonJoinForbidden(boolean z, pf3 pf3Var) {
        setCallOptionEnabled(fx0.a, z, pf3Var);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setFeedbackEnabled(boolean z, pf3 pf3Var) {
        setCallOptionEnabled(fx0.o, z, pf3Var);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setWaitingRoomEnabled(boolean z, pf3 pf3Var) {
        setCallOptionEnabled(fx0.b, z, pf3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [rw0] */
    public void grantRoles(final ge1 ge1Var, final boolean z, je1[] je1VarArr, final Runnable runnable, final Runnable runnable2) {
        final gx0 gx0Var = this.call;
        final List listAsList = Arrays.asList(je1VarArr);
        gx0Var.x1.E(ge1Var, listAsList, z, new lfd() { // from class: rw0
            @Override // defpackage.lfd
            public final void k(JSONObject jSONObject) {
                ke1 ke1Var;
                gx0 gx0Var2 = gx0Var;
                gx0Var2.getClass();
                if (!jSONObject.optString("error").isEmpty()) {
                    Runnable runnable3 = runnable2;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
                pe1 pe1Var = gx0Var2.t1;
                pe1Var.getClass();
                LinkedHashSet<ke1> linkedHashSet = new LinkedHashSet();
                ke1 ke1Var2 = pe1Var.a;
                ge1 ge1Var2 = ke1Var2.a;
                ge1 ge1Var3 = ge1Var;
                if (ge1Var2 == null || !ge1Var2.equals(ge1Var3)) {
                    Set<ge1> set = (Set) pe1Var.h.get(ge1Var3.a);
                    if (set != null) {
                        for (ge1 ge1Var4 : set) {
                            w2d w2dVar = (w2d) pe1Var.g.get(ge1Var4);
                            if (w2dVar != null && (ke1Var = (ke1) pe1Var.d(w2dVar).get(ge1Var4)) != null) {
                                linkedHashSet.add(ke1Var);
                            }
                        }
                    }
                } else {
                    linkedHashSet.add(ke1Var2);
                }
                if (!linkedHashSet.isEmpty()) {
                    for (ke1 ke1Var3 : linkedHashSet) {
                        boolean z2 = z;
                        List list = listAsList;
                        if (z2) {
                            ke1Var3.d.removeAll(list);
                        } else {
                            ke1Var3.d.addAll(list);
                        }
                    }
                    gx0Var2.k(g41.L0, linkedHashSet);
                }
                Runnable runnable4 = runnable;
                if (runnable4 != null) {
                    runnable4.run();
                }
            }
        });
    }
}
