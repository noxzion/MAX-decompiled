package ru.ok.android.externcalls.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.WorkRequest;
import defpackage.afc;
import defpackage.aoe;
import defpackage.bi;
import defpackage.bma;
import defpackage.ce1;
import defpackage.cma;
import defpackage.de1;
import defpackage.dhd;
import defpackage.ee1;
import defpackage.ez3;
import defpackage.fe6;
import defpackage.ge1;
import defpackage.hl;
import defpackage.ioe;
import defpackage.j06;
import defpackage.jic;
import defpackage.kl;
import defpackage.l83;
import defpackage.m67;
import defpackage.mj0;
import defpackage.mw9;
import defpackage.my7;
import defpackage.n83;
import defpackage.nj0;
import defpackage.nl;
import defpackage.no3;
import defpackage.onc;
import defpackage.pe0;
import defpackage.pf3;
import defpackage.pn1;
import defpackage.ql;
import defpackage.rl;
import defpackage.s16;
import defpackage.u16;
import defpackage.ufc;
import defpackage.vwb;
import defpackage.vx3;
import defpackage.w4g;
import defpackage.wwb;
import defpackage.xwb;
import defpackage.ya3;
import defpackage.ywb;
import defpackage.zla;
import defpackage.zs3;
import defpackage.zx1;
import java.io.IOException;
import java.time.Clock;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import one.me.sdk.richvector.EnhancedAnimatedVectorDrawable;
import org.webrtc.NativeLibraryLoader;
import ru.ok.android.api.json.JsonParseException;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationFactory;
import ru.ok.android.externcalls.sdk.ConversationFactoryInitParams;
import ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer;
import ru.ok.android.externcalls.sdk.analytics.ConversationAnalyticsSender;
import ru.ok.android.externcalls.sdk.analytics.internal.ConversationAnalyticsSenderImpl;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.android.externcalls.sdk.api.ConversationParams;
import ru.ok.android.externcalls.sdk.api.OkApiService;
import ru.ok.android.externcalls.sdk.api.log.LoggingApiRequestDebugger;
import ru.ok.android.externcalls.sdk.api.retry.RetryKt;
import ru.ok.android.externcalls.sdk.api.session.InMemorySessionStore;
import ru.ok.android.externcalls.sdk.chat.ChatStateListener;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionSettings;
import ru.ok.android.externcalls.sdk.factory.AnswerCallParams;
import ru.ok.android.externcalls.sdk.factory.CreateConfParams;
import ru.ok.android.externcalls.sdk.factory.JoinAnonByLinkParams;
import ru.ok.android.externcalls.sdk.factory.JoinByLinkParams;
import ru.ok.android.externcalls.sdk.factory.JoinCallParams;
import ru.ok.android.externcalls.sdk.factory.StartCallParams;
import ru.ok.android.externcalls.sdk.factory.internal.RTCLogWrapper;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.mapping.IdsMapper;
import ru.ok.android.externcalls.sdk.log.ExtLogger;
import ru.ok.android.externcalls.sdk.log.GlobalRTCLogger;
import ru.ok.android.externcalls.sdk.log.stat.ProductStatisticsManagerImpl;
import ru.ok.android.externcalls.sdk.log.stat.StatisticsManager;
import ru.ok.android.externcalls.sdk.log.stat.item.ProductStatItem;
import ru.ok.android.externcalls.sdk.rate.rtt.RttRateHintConfig;

/* loaded from: classes2.dex */
public class ConversationFactory {
    private static final String DEFAULT_APP_VERSION = "sdk-sdk-125.1.0.48.1";
    private static final String LOG_TAG = "ConversationFactory";
    public static final String SDK_VERSION = "sdk-125.1.0.48.1";
    private static final ExecutorService WEBRTC_EXECUTOR = Executors.newSingleThreadExecutor();
    private static volatile boolean initDone = false;
    private List<String> additionalWhitelistedCodecPrefixes;
    private bi animojiDataSupplier;
    private final mw9 api;
    private String appVersion;
    private String[] audioCodecs;
    private int audioLevelFrequencyMs;
    private pe0 badNetworkIndicatorConfig;
    private ce1 bitrates;
    private final CallAnalyticsSender callAnalyticsSender;
    private ChatStateListener chatStateListener;
    private final String clientType;
    private final Context context;
    private final ConversationAnalyticsSenderImpl conversationAnalyticsSender;
    private boolean dataChannelScreenshareRecvEnabled;
    private boolean dataChannelScreenshareSendEnabled;
    private final ExtLogger defaultStat;
    private final n83 disposable;
    private boolean dnsResolverEnabled;
    private String domainId;
    private boolean enableLossRttBadConnectionHandling;
    private final de1 experiments;
    private IdsMapper<ge1, ParticipantId> externalIdsMapper;
    private boolean fastRecoverEnabled;
    private boolean forceRelayPolicy;
    private my7 groupCallMediaAdaptationConfig;
    private boolean hotStart;
    private final IdMappingWrapper idMappingWrapper;
    private IdsMapper<ParticipantId, ge1> internalIdsMapper;
    private boolean isAsrOnlineEnabled;
    private boolean isAudienceModeEnabled;
    private boolean isConsumerUpdateEnabled;
    private boolean isDeviceAudioShareEnabled;
    private boolean isFastScreenCaptureEnabled;
    private boolean isMediaAdaptationFeatureEnabledForGroupCall;
    private boolean isMediaAdaptationFeatureEnabledForP2PCall;
    private boolean isSessionRoomsFeatureEnabled;
    private boolean isSignalingDefaultValuesFilteringEnabled;
    private boolean isWaitingRoomActivated;
    private boolean isWebRTCCodecFilteringEnabled;
    private Locale locale;
    private xwb log;
    private ywb logConfiguration;
    private MediaConnectionSettings mediaConnectionSettings;
    private long mediaReceivingTimeoutMs;
    private boolean multipleDevicesEnabled;
    private OkApiService okApiService;
    private boolean onDemandTracksEnabled;
    private my7 p2pCallMediaAdaptationConfig;
    private final StatisticsManager<ProductStatItem> prodStat;
    private ufc rotationProvider;
    private RttRateHintConfig rttRateHintConfig;
    private onc screenCapturePermissionProvider;
    private boolean serverTopologySuspendBelowMinBitrate;
    private boolean sessionIdEnabled;
    private boolean showLocalVideoInOriginalQuality;
    private final aoe tracerLiteFacade;
    private String[] videoCodecs;
    private int videoTracksCount;

    public ConversationFactory(mw9 mw9Var, Context context, String str) {
        this(mw9Var, context, str, null);
    }

    public static String generateConversationId() {
        return UUID.randomUUID().toString();
    }

    private ConversationBuilder getBaseBuilder() {
        ConversationBuilder stat = new ConversationBuilder(this.idMappingWrapper).setCreator(this).setContext(this.context).setApi(this.api).setExecutorService(WEBRTC_EXECUTOR).setVersion(this.appVersion).setStat(this.defaultStat);
        xwb ioeVar = this.log;
        if (!(ioeVar instanceof ioe)) {
            ioeVar = new ioe(this.tracerLiteFacade, ioeVar);
        }
        return stat.setLog(ioeVar).setLogConfiguration(this.logConfiguration).setClientType(this.clientType).setHotStart(this.hotStart).setForceRelayPolicy(this.forceRelayPolicy).setAudioLevelFrequencyMs(this.audioLevelFrequencyMs).setDomainId(this.domainId).setConsumerUpdateEnabled(this.isConsumerUpdateEnabled).setOnDemandTracksEnabled(this.onDemandTracksEnabled).setAdditionalWhitelistedCodecPrefixes(this.additionalWhitelistedCodecPrefixes).setBitrates(this.bitrates).setEnableLossRttBadConnectionHandling(this.enableLossRttBadConnectionHandling).setDataChannelScreenshareRecvEnabled(this.dataChannelScreenshareRecvEnabled).setDataChannelScreenshareSendEnabled(this.dataChannelScreenshareSendEnabled).setVideoTracksCount(this.videoTracksCount).setFastRecoverEnabled(this.fastRecoverEnabled).setSessionIdEnabled(this.sessionIdEnabled).setMediaReceivingTimeoutMs(this.mediaReceivingTimeoutMs).setIsWaitingRoomActivated(this.isWaitingRoomActivated).setSignalingDefaultValuesFilteringEnabled(this.isSignalingDefaultValuesFilteringEnabled).setWebRTCCodecFilteringEnabled(this.isWebRTCCodecFilteringEnabled).setWebRTCAudioCodecs(this.audioCodecs).setWebRTCVideoCodecs(this.videoCodecs).setMultipleDevicesEnabled(this.multipleDevicesEnabled).setRotationProvider(this.rotationProvider).setAnimojiDataSupplier(this.animojiDataSupplier).setRotationProvider(this.rotationProvider).showLocalVideoInOriginalQuality(this.showLocalVideoInOriginalQuality).setSessionRoomsEnabled(this.isSessionRoomsFeatureEnabled).setLocale(this.locale).setInternalIdsMapper(this.internalIdsMapper).setExternalIdsMapper(this.externalIdsMapper).setMediaAdaptationFeatureEnabledForP2PCall(this.isMediaAdaptationFeatureEnabledForP2PCall).setP2PCallMediaAdaptationConfig(this.p2pCallMediaAdaptationConfig).setMediaAdaptationFeatureEnabledForGroupCall(this.isMediaAdaptationFeatureEnabledForGroupCall).setGroupCallMediaAdaptationConfig(this.groupCallMediaAdaptationConfig).setAsrOnlineEnabled(this.isAsrOnlineEnabled).setExperiments(this.experiments).setAudienceModelEnabled(this.isAudienceModeEnabled).setServerTopologySuspendBelowMinBitrate(this.serverTopologySuspendBelowMinBitrate).setFastScreenCaptureEnabled(this.isFastScreenCaptureEnabled).setDeviceAudioShareEnabled(this.isDeviceAudioShareEnabled).setChatStateListener(this.chatStateListener).setOkApiService(this.okApiService).setDnsResolverEnabled(this.dnsResolverEnabled).setBadNetworkIndicatorConfig(this.badNetworkIndicatorConfig).setAnalyticsSender(this.callAnalyticsSender).setScreenCapturePermissionProvider(this.screenCapturePermissionProvider).setMediaConnectionSettings(this.mediaConnectionSettings).setRttRateHintConfig(this.rttRateHintConfig);
    }

    public static synchronized void init(Context context) {
        init(new ConversationFactoryInitParams.Builder(context).build());
    }

    private static /* synthetic */ nl lambda$answer$5(nl nlVar) {
        return new InMemorySessionStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$answer$6(AnswerCallParams answerCallParams, Conversation conversation) {
        answerCallParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$answer$7(AnswerCallParams answerCallParams, Throwable th) {
        answerCallParams.getOnError().invoke(th);
    }

    private static /* synthetic */ nl lambda$call$2(nl nlVar) {
        return new InMemorySessionStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$call$3(StartCallParams startCallParams, Conversation conversation) {
        startCallParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$call$4(StartCallParams startCallParams, Throwable th) {
        startCallParams.getOnError().invoke(th);
    }

    private static /* synthetic */ nl lambda$createConfRoom$18(nl nlVar) {
        return new InMemorySessionStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createConfRoom$19(CreateConfParams createConfParams, Conversation conversation) {
        createConfParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createConfRoom$20(CreateConfParams createConfParams, Throwable th) {
        createConfParams.getOnError().invoke(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$hangup$21(m67 m67Var) throws JsonParseException, IOException {
        m67Var.z();
        return new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hangup$22(Object obj) throws Throwable {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hangup$23(Throwable th) throws Throwable {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$join$8(JoinCallParams joinCallParams, Conversation conversation) {
        joinCallParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$join$9(JoinCallParams joinCallParams, Throwable th) {
        joinCallParams.getOnError().invoke(th);
    }

    private static /* synthetic */ nl lambda$joinAnonByLink$13(nl nlVar) {
        return new InMemorySessionStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ql lambda$joinAnonByLink$14(JoinAnonByLinkParams joinAnonByLinkParams) throws IOException {
        return new ql(null, joinAnonByLinkParams.getApiEndpoint());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$joinAnonByLink$15() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$joinAnonByLink$16(JoinAnonByLinkParams joinAnonByLinkParams, Conversation conversation) {
        joinAnonByLinkParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$joinAnonByLink$17(JoinAnonByLinkParams joinAnonByLinkParams, Throwable th) {
        joinAnonByLinkParams.getOnError().invoke(th);
    }

    private static /* synthetic */ nl lambda$joinByLink$10(nl nlVar) {
        return new InMemorySessionStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$joinByLink$11(JoinByLinkParams joinByLinkParams, Conversation conversation) {
        joinByLinkParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$joinByLink$12(JoinByLinkParams joinByLinkParams, Throwable th) {
        joinByLinkParams.getOnError().invoke(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ xwb lambda$new$0() {
        return this.log;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ xwb lambda$new$1() {
        return this.log;
    }

    public Conversation answer(u16 u16Var) {
        final AnswerCallParams answerCallParams = (AnswerCallParams) u16Var.invoke(new AnswerCallParams.Builder());
        ConversationParams conversationParamsDecode = null;
        ConversationBuilder cameraCapturerFactory = getBaseBuilder().setHasVideo(answerCallParams.getShouldStartWithVideo()).setAnswerAsContact(answerCallParams.getAnswerAsContact()).setIsCaller(false).setIsAnswer(true).setPayload(null).setCid(answerCallParams.getConversationId()).setEventListener(answerCallParams.getEventListener()).setCameraCapturerFactory(answerCallParams.getCameraCapturerFactory());
        answerCallParams.getFrameInterceptor();
        ConversationBuilder opponentId = cameraCapturerFactory.setFrameInterceptor(null).setMyId(answerCallParams.getMyId()).setOpponentId(answerCallParams.getOpponentId());
        if (answerCallParams.getTokenProvider() != null) {
            l83 l83VarD = this.api.d();
            l83VarD.a = new SimpleConfigurationStore((ya3) l83VarD.a);
            l83VarD.b = answerCallParams.getTokenProvider();
            opponentId.setApi(l83VarD.h());
        }
        if (answerCallParams.getTokenInfoProvider() != null) {
            l83 l83VarD2 = this.api.d();
            l83VarD2.g = lambda$answer$5((nl) l83VarD2.g);
            l83VarD2.f = answerCallParams.getTokenInfoProvider();
            opponentId.setApi(l83VarD2.h());
        }
        ConversationImpl conversationImplCreateConversation = opponentId.createConversation();
        try {
            this.log.log(LOG_TAG, "Try to decode provided conversation params");
            conversationParamsDecode = ConversationParams.decode(answerCallParams.getConversationParams());
        } catch (Throwable unused) {
            this.log.log(LOG_TAG, "Error while trying to decode provided conversation params");
        }
        final int i = 0;
        final int i2 = 1;
        conversationImplCreateConversation.prepare(conversationParamsDecode, new pf3() { // from class: xs3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i;
                AnswerCallParams answerCallParams2 = answerCallParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$answer$6(answerCallParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$answer$7(answerCallParams2, (Throwable) obj);
                        break;
                }
            }
        }, new pf3() { // from class: xs3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i2;
                AnswerCallParams answerCallParams2 = answerCallParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$answer$6(answerCallParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$answer$7(answerCallParams2, (Throwable) obj);
                        break;
                }
            }
        });
        return conversationImplCreateConversation;
    }

    public Conversation call(u16 u16Var) {
        final StartCallParams startCallParams = (StartCallParams) u16Var.invoke(new StartCallParams.Builder());
        ConversationBuilder eventListener = getBaseBuilder().setHasVideo(startCallParams.getShouldStartWithVideo()).setIsCaller(true).setPayload(startCallParams.getPayload()).setCid(generateConversationId()).setEventListener(startCallParams.getEventListener());
        startCallParams.getFrameInterceptor();
        ConversationBuilder chatId = eventListener.setFrameInterceptor(null).setWatchTogetherEnabledForAll(startCallParams.getIsWatchTogetherEnabledForAll()).setCameraCapturerFactory(startCallParams.getCameraCapturerFactory()).setMyId(startCallParams.getMyId()).setOpponentId(startCallParams.getOpponentId()).setChatId(startCallParams.getChatId());
        if (startCallParams.getTokenProvider() != null) {
            l83 l83VarD = this.api.d();
            l83VarD.a = new SimpleConfigurationStore((ya3) l83VarD.a);
            l83VarD.b = startCallParams.getTokenProvider();
            chatId.setApi(l83VarD.h());
        }
        if (startCallParams.getTokenInfoProvider() != null) {
            l83 l83VarD2 = this.api.d();
            l83VarD2.g = lambda$call$2((nl) l83VarD2.g);
            l83VarD2.f = startCallParams.getTokenInfoProvider();
            chatId.setApi(l83VarD2.h());
        }
        ConversationImpl conversationImplCreateConversation = chatId.createConversation();
        final int i = 0;
        final int i2 = 1;
        conversationImplCreateConversation.prepare(null, new pf3() { // from class: ts3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i;
                StartCallParams startCallParams2 = startCallParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$call$3(startCallParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$call$4(startCallParams2, (Throwable) obj);
                        break;
                }
            }
        }, new pf3() { // from class: ts3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i2;
                StartCallParams startCallParams2 = startCallParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$call$3(startCallParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$call$4(startCallParams2, (Throwable) obj);
                        break;
                }
            }
        });
        return conversationImplCreateConversation;
    }

    public void clearApiAuthSession() {
        this.api.b().e();
    }

    public Conversation createConfRoom(u16 u16Var) {
        final CreateConfParams createConfParams = (CreateConfParams) u16Var.invoke(new CreateConfParams.Builder());
        ConversationBuilder eventListener = getBaseBuilder().setHasVideo(createConfParams.getShouldStartWithVideo()).setIsCaller(true).setPayload(createConfParams.getPayload()).setCid(generateConversationId()).setEventListener(createConfParams.getEventListener());
        createConfParams.getFrameInterceptor();
        ConversationBuilder myId = eventListener.setFrameInterceptor(null).setCameraCapturerFactory(createConfParams.getCameraCapturerFactory()).setWatchTogetherEnabledForAll(createConfParams.getIsWatchTogetherEnabledForAll()).setMyId(createConfParams.getMyId());
        if (createConfParams.getTokenProvider() != null) {
            l83 l83VarD = this.api.d();
            l83VarD.b = createConfParams.getTokenProvider();
            l83VarD.a = new SimpleConfigurationStore((ya3) l83VarD.a);
            myId.setApi(l83VarD.h());
        }
        if (createConfParams.getTokenInfoProvider() != null) {
            l83 l83VarD2 = this.api.d();
            l83VarD2.g = lambda$createConfRoom$18((nl) l83VarD2.g);
            l83VarD2.f = createConfParams.getTokenInfoProvider();
            myId.setApi(l83VarD2.h());
        }
        ConversationImpl conversationImplCreateConversation = myId.createConversation();
        conversationImplCreateConversation.initStore(createConfParams.getInitialIds());
        boolean zIsAnonForbidden = createConfParams.getIsAnonForbidden();
        final int i = 0;
        pf3 pf3Var = new pf3() { // from class: at3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i2 = i;
                CreateConfParams createConfParams2 = createConfParams;
                switch (i2) {
                    case 0:
                        ConversationFactory.lambda$createConfRoom$19(createConfParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$createConfRoom$20(createConfParams2, (Throwable) obj);
                        break;
                }
            }
        };
        final int i2 = 1;
        conversationImplCreateConversation.prepare(null, true, zIsAnonForbidden, pf3Var, new pf3() { // from class: at3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i22 = i2;
                CreateConfParams createConfParams2 = createConfParams;
                switch (i22) {
                    case 0:
                        ConversationFactory.lambda$createConfRoom$19(createConfParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$createConfRoom$20(createConfParams2, (Throwable) obj);
                        break;
                }
            }
        });
        return conversationImplCreateConversation;
    }

    public ConversationAnalyticsSender getAnalyticsSender() {
        return this.conversationAnalyticsSender;
    }

    public bi getAnimojiDataSupplier() {
        return this.animojiDataSupplier;
    }

    public int getAudioLevelFrequencyMs() {
        return this.audioLevelFrequencyMs;
    }

    public StatisticsManager<ProductStatItem> getProductStatisticsManager() {
        return this.prodStat;
    }

    public void hangup(fe6 fe6Var, String str, String str2) {
        mj0 mj0VarR = ez3.R("vchat.hangupConversation");
        mj0VarR.b = kl.c;
        mj0VarR.b(ApiProtocol.PARAM_CONVERSATION_ID, str);
        mj0VarR.b("reason", fe6Var.toString());
        mj0VarR.b(ApiProtocol.PARAM_ANONYM_TOKEN, str2);
        nj0 nj0VarA = mj0VarR.a(vx3.b);
        jic jicVarC = this.api.c();
        no3 no3Var = new no3(1);
        jicVarC.getClass();
        dhd dhdVarRetryApiCallForBackgroundWork = RetryKt.retryApiCallForBackgroundWork(jicVarC.a(new w4g(nj0VarA, no3Var)), this.experiments.h, this.log);
        no3 no3Var2 = new no3(2);
        no3 no3Var3 = new no3(3);
        dhdVarRetryApiCallForBackgroundWork.getClass();
        pn1 pn1Var = new pn1(no3Var2, 2, no3Var3);
        dhdVarRetryApiCallForBackgroundWork.k(pn1Var);
        this.disposable.a(pn1Var);
    }

    public boolean isDnsResolverEnabled() {
        return this.dnsResolverEnabled;
    }

    public Conversation join(u16 u16Var) {
        final JoinCallParams joinCallParams = (JoinCallParams) u16Var.invoke(new JoinCallParams.Builder());
        ConversationBuilder eventListener = getBaseBuilder().setHasVideo(joinCallParams.getShouldStartWithVideo()).setIsCaller(false).setIsJoined(true).setPayload(null).setCid(joinCallParams.getConversationId()).setEventListener(joinCallParams.getEventListener());
        joinCallParams.getFrameInterceptor();
        ConversationImpl conversationImplCreateConversation = eventListener.setFrameInterceptor(null).setChatId(joinCallParams.getChatId()).setCameraCapturerFactory(joinCallParams.getCameraCapturerFactory()).setMyId(joinCallParams.getMyId()).createConversation();
        conversationImplCreateConversation.initAsConfJoin();
        final int i = 0;
        final int i2 = 1;
        conversationImplCreateConversation.prepare(null, new pf3() { // from class: ws3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i;
                JoinCallParams joinCallParams2 = joinCallParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$join$8(joinCallParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$join$9(joinCallParams2, (Throwable) obj);
                        break;
                }
            }
        }, new pf3() { // from class: ws3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i2;
                JoinCallParams joinCallParams2 = joinCallParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$join$8(joinCallParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$join$9(joinCallParams2, (Throwable) obj);
                        break;
                }
            }
        });
        return conversationImplCreateConversation;
    }

    public Conversation joinAnonByLink(u16 u16Var) {
        final JoinAnonByLinkParams joinAnonByLinkParams = (JoinAnonByLinkParams) u16Var.invoke(new JoinAnonByLinkParams.Builder());
        l83 l83VarD = this.api.d();
        if (((rl) l83VarD.f) == null || joinAnonByLinkParams.getApiEndpoint() == null) {
            l83VarD.a = new SimpleConfigurationStore((ya3) l83VarD.a);
            l83VarD.b = new no3(4);
        } else {
            l83VarD.g = lambda$joinAnonByLink$13((nl) l83VarD.g);
            l83VarD.f = new zx1(26, joinAnonByLinkParams);
        }
        ConversationBuilder eventListener = getBaseBuilder().setHasVideo(joinAnonByLinkParams.getShouldStartWithVideo()).setIsCaller(false).setIsJoined(true).setPayload(null).setEventListener(joinAnonByLinkParams.getEventListener());
        joinAnonByLinkParams.getFrameInterceptor();
        ConversationImpl conversationImplCreateConversation = eventListener.setFrameInterceptor(null).setJoinLink(joinAnonByLinkParams.getLink()).setApi(l83VarD.h()).setCameraCapturerFactory(joinAnonByLinkParams.getCameraCapturerFactory()).setMyId(joinAnonByLinkParams.getMyId()).createConversation();
        conversationImplCreateConversation.initAsConfJoin();
        final int i = 0;
        final int i2 = 1;
        conversationImplCreateConversation.prepareJoinByLink(new pf3() { // from class: us3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i;
                JoinAnonByLinkParams joinAnonByLinkParams2 = joinAnonByLinkParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$joinAnonByLink$16(joinAnonByLinkParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$joinAnonByLink$17(joinAnonByLinkParams2, (Throwable) obj);
                        break;
                }
            }
        }, new pf3() { // from class: us3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i2;
                JoinAnonByLinkParams joinAnonByLinkParams2 = joinAnonByLinkParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$joinAnonByLink$16(joinAnonByLinkParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$joinAnonByLink$17(joinAnonByLinkParams2, (Throwable) obj);
                        break;
                }
            }
        }, joinAnonByLinkParams.getToken());
        return conversationImplCreateConversation;
    }

    public Conversation joinByLink(u16 u16Var) {
        final JoinByLinkParams joinByLinkParams = (JoinByLinkParams) u16Var.invoke(new JoinByLinkParams.Builder());
        ConversationBuilder eventListener = getBaseBuilder().setHasVideo(joinByLinkParams.getShouldStartWithVideo()).setIsCaller(false).setIsJoined(true).setPayload(null).setEventListener(joinByLinkParams.getEventListener());
        joinByLinkParams.getFrameInterceptor();
        ConversationBuilder myId = eventListener.setFrameInterceptor(null).setJoinLink(joinByLinkParams.getLink()).setCameraCapturerFactory(joinByLinkParams.getCameraCapturerFactory()).setPayload(joinByLinkParams.getPayload()).setMyId(joinByLinkParams.getMyId());
        if (joinByLinkParams.getTokenProvider() != null) {
            l83 l83VarD = this.api.d();
            l83VarD.b = joinByLinkParams.getTokenProvider();
            l83VarD.a = new SimpleConfigurationStore((ya3) l83VarD.a);
            myId.setApi(l83VarD.h());
        }
        if (joinByLinkParams.getTokenInfoProvider() != null) {
            l83 l83VarD2 = this.api.d();
            l83VarD2.g = lambda$joinByLink$10((nl) l83VarD2.g);
            l83VarD2.f = joinByLinkParams.getTokenInfoProvider();
            myId.setApi(l83VarD2.h());
        }
        ConversationImpl conversationImplCreateConversation = myId.createConversation();
        conversationImplCreateConversation.initAsConfJoin();
        final int i = 0;
        final int i2 = 1;
        conversationImplCreateConversation.prepareJoinByLink(new pf3() { // from class: vs3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i;
                JoinByLinkParams joinByLinkParams2 = joinByLinkParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$joinByLink$11(joinByLinkParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$joinByLink$12(joinByLinkParams2, (Throwable) obj);
                        break;
                }
            }
        }, new pf3() { // from class: vs3
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                int i3 = i2;
                JoinByLinkParams joinByLinkParams2 = joinByLinkParams;
                switch (i3) {
                    case 0:
                        ConversationFactory.lambda$joinByLink$11(joinByLinkParams2, (Conversation) obj);
                        break;
                    default:
                        ConversationFactory.lambda$joinByLink$12(joinByLinkParams2, (Throwable) obj);
                        break;
                }
            }
        }, null);
        return conversationImplCreateConversation;
    }

    public void reset() {
        this.disposable.d();
        this.api.b().e();
        this.idMappingWrapper.clear();
    }

    public void setAdditionalWhitelistedCodecPrefixes(List<String> list) {
        this.additionalWhitelistedCodecPrefixes = list;
    }

    public void setAnimojiDataSupplier(bi biVar) {
        this.animojiDataSupplier = biVar;
    }

    public void setApiRetriesEnabled(boolean z) {
        this.experiments.h = z;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setAsrOnlineEnabled(boolean z) {
        this.isAsrOnlineEnabled = z;
    }

    public void setAudienceModeEnabled(boolean z) {
        this.isAudienceModeEnabled = z;
    }

    public void setAudioCodecs(String[] strArr) {
        this.audioCodecs = strArr;
    }

    public void setAudioLevelFrequencyMs(int i) {
        this.audioLevelFrequencyMs = i;
    }

    public void setBadNetworkIndicatorConfig(pe0 pe0Var) {
        this.badNetworkIndicatorConfig = pe0Var;
    }

    @Deprecated(forRemoval = EnhancedAnimatedVectorDrawable.SHOULD_IGNORE_INVALID_ANIMATION, since = "125.1.0.24")
    public void setBitrateByTableCalculationEnabled(boolean z) {
    }

    public void setBitrates(ce1 ce1Var) {
        this.bitrates = ce1Var;
    }

    public void setCamera2ApiEnabled(boolean z) {
        this.experiments.a = z;
    }

    @Deprecated(since = "112.1.6.15")
    public void setCameraFrameMaxDimension(int i) {
        this.experiments.e = Integer.valueOf(i);
    }

    public void setChatStateListener(ChatStateListener chatStateListener) {
        this.chatStateListener = chatStateListener;
    }

    public void setConsumerUpdateEnabled(boolean z) {
        this.isConsumerUpdateEnabled = z;
    }

    public void setDataChannelScreenshareRecvEnabled(boolean z) {
        this.dataChannelScreenshareRecvEnabled = z;
    }

    public void setDataChannelScreenshareSendEnabled(boolean z) {
        this.dataChannelScreenshareSendEnabled = z;
    }

    public void setDeviceAudioShareEnabled(boolean z) {
        this.isDeviceAudioShareEnabled = z;
    }

    public void setDomainId(String str) {
        this.domainId = str;
    }

    public void setDtxDisabled(boolean z) {
        this.experiments.g = z;
    }

    public void setDynamicScreenShareSizeUpdateEnabled(boolean z) {
        this.experiments.k = z;
    }

    public void setEnableLossRttBadConnectionHandling(boolean z) {
        this.enableLossRttBadConnectionHandling = z;
    }

    public void setEnabledDnsResolver(boolean z) {
        this.dnsResolverEnabled = z;
    }

    public void setEnqueuedCommandMergeEnabled(boolean z) {
        this.experiments.i = z;
    }

    @Deprecated
    public void setExceptionConsumer(vwb vwbVar) {
    }

    public void setExternalIdsMapper(IdsMapper<ge1, ParticipantId> idsMapper) {
        this.externalIdsMapper = idsMapper;
    }

    public void setFastRecoverEnabled(boolean z) {
        this.fastRecoverEnabled = z;
    }

    public void setFastScreenCaptureEnabled(boolean z) {
        this.isFastScreenCaptureEnabled = z;
    }

    public void setForceRelayPolicy(boolean z) {
        this.forceRelayPolicy = z;
    }

    public void setGroupCallMediaAdaptationConfig(my7 my7Var) {
        this.groupCallMediaAdaptationConfig = my7Var;
    }

    public void setHotStart(boolean z) {
        this.hotStart = z;
    }

    public void setInternalIdsMapper(IdsMapper<ParticipantId, ge1> idsMapper) {
        this.internalIdsMapper = idsMapper;
    }

    public void setIsMediaAdaptationFeatureEnabledForGroupCall(boolean z) {
        this.isMediaAdaptationFeatureEnabledForGroupCall = z;
    }

    public void setIsMediaAdaptationFeatureEnabledForP2PCall(boolean z) {
        this.isMediaAdaptationFeatureEnabledForP2PCall = z;
    }

    public void setIsWaitingRoomActivated(boolean z) {
        this.isWaitingRoomActivated = z;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    public void setLogConfiguration(ywb ywbVar) {
        this.logConfiguration = ywbVar;
    }

    public void setLogger(xwb xwbVar) {
        if (xwbVar == null) {
            xwbVar = wwb.a;
            this.api.b().m(hl.a);
        } else {
            this.api.b().m(new LoggingApiRequestDebugger(xwbVar));
        }
        ioe ioeVar = new ioe(this.tracerLiteFacade, xwbVar);
        this.log = ioeVar;
        GlobalRTCLogger.setLog(ioeVar);
    }

    public void setMediaConnectionSettings(MediaConnectionSettings mediaConnectionSettings) {
        this.mediaConnectionSettings = mediaConnectionSettings;
    }

    public void setMediaReceivingTimeoutMs(long j) {
        this.mediaReceivingTimeoutMs = j;
    }

    public void setMultipleDevicesEnabled(boolean z) {
        this.multipleDevicesEnabled = z;
    }

    public void setOkApiService(OkApiService okApiService) {
        this.okApiService = okApiService;
    }

    public void setOnDemandTracksEnabled(boolean z) {
        this.onDemandTracksEnabled = z;
    }

    public void setP2PCallMediaAdaptationConfig(my7 my7Var) {
        this.p2pCallMediaAdaptationConfig = my7Var;
    }

    public void setRotationProvider(ufc ufcVar) {
        this.rotationProvider = ufcVar;
    }

    public void setRttRateHintConfig(RttRateHintConfig rttRateHintConfig) {
        this.rttRateHintConfig = rttRateHintConfig;
    }

    public void setScreenCapturePermissionProvider(onc oncVar) {
        this.screenCapturePermissionProvider = oncVar;
    }

    public void setServerTopologySuspendBelowMinBitrate(boolean z) {
        this.serverTopologySuspendBelowMinBitrate = z;
    }

    public void setSessionIdEnabled(boolean z) {
        this.sessionIdEnabled = z;
    }

    public void setSessionRoomsEnabled(boolean z) {
        this.isSessionRoomsFeatureEnabled = z;
    }

    public void setShowLocalVideoInOriginalQuality(boolean z) {
        this.showLocalVideoInOriginalQuality = z;
    }

    public void setSignalingDefaultValuesFilteringEnabled(boolean z) {
        this.isSignalingDefaultValuesFilteringEnabled = z;
    }

    public void setStartCallByExternalIdEnabled(boolean z) {
        this.experiments.j = z;
    }

    public void setTimeouts(ee1 ee1Var) {
        this.experiments.f = ee1Var;
    }

    public void setVideoCodecs(String[] strArr) {
        this.videoCodecs = strArr;
    }

    public void setVideoDegradationForSoftwareCodec(boolean z, Float f, Float f2) {
        de1 de1Var = this.experiments;
        de1Var.b = z;
        if (z && f2 != null) {
            de1Var.c = f.floatValue();
        }
        if (!z || f2 == null) {
            return;
        }
        this.experiments.d = f2.floatValue();
    }

    @Deprecated(forRemoval = EnhancedAnimatedVectorDrawable.SHOULD_IGNORE_INVALID_ANIMATION, since = "125.1.0.24")
    public void setVideoQualityUpdateNotificationEnabled(boolean z) {
    }

    public void setVideoTracksCount(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Video tracks count must be positive");
        }
        this.videoTracksCount = i;
    }

    public void setWebRTCCodecFilteringEnabled(boolean z) {
        this.isWebRTCCodecFilteringEnabled = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @SuppressLint({"NewApi"})
    public ConversationFactory(mw9 mw9Var, Context context, String str, String str2) {
        Clock clockSystemUTC = Clock.systemUTC();
        Objects.requireNonNull(clockSystemUTC);
        this(mw9Var, context, str, str2, new zs3(clockSystemUTC, 1));
    }

    public static synchronized void init(Context context, NativeLibraryLoader nativeLibraryLoader) {
        init(new ConversationFactoryInitParams.Builder(context).setPeerConnection(new ConversationFactoryInitParams.PeerConnection.Builder().setNativeLibraryLoader(nativeLibraryLoader).build()).build());
    }

    public ConversationFactory(mw9 mw9Var, Context context, String str, String str2, ExtLogger.TimeProvider timeProvider) {
        this.isWaitingRoomActivated = true;
        this.enableLossRttBadConnectionHandling = false;
        this.hotStart = false;
        this.log = wwb.a;
        this.logConfiguration = CallUtil.LOG_CONFIGURATION;
        this.forceRelayPolicy = false;
        this.audioLevelFrequencyMs = 250;
        this.additionalWhitelistedCodecPrefixes = Arrays.asList("OMX.MTK", "OMX.hisi");
        this.isConsumerUpdateEnabled = true;
        this.onDemandTracksEnabled = true;
        this.dataChannelScreenshareRecvEnabled = true;
        this.dataChannelScreenshareSendEnabled = true;
        this.videoTracksCount = 10;
        this.fastRecoverEnabled = true;
        this.sessionIdEnabled = true;
        this.mediaReceivingTimeoutMs = WorkRequest.MIN_BACKOFF_MILLIS;
        this.isSignalingDefaultValuesFilteringEnabled = true;
        this.rotationProvider = ufc.T;
        this.appVersion = DEFAULT_APP_VERSION;
        this.isWebRTCCodecFilteringEnabled = false;
        this.audioCodecs = null;
        this.videoCodecs = null;
        this.multipleDevicesEnabled = false;
        this.showLocalVideoInOriginalQuality = false;
        this.isSessionRoomsFeatureEnabled = true;
        this.isFastScreenCaptureEnabled = false;
        this.isDeviceAudioShareEnabled = false;
        this.isAsrOnlineEnabled = false;
        this.experiments = new de1();
        this.locale = null;
        this.animojiDataSupplier = j06.b;
        this.isMediaAdaptationFeatureEnabledForP2PCall = true;
        this.isMediaAdaptationFeatureEnabledForGroupCall = true;
        this.chatStateListener = ChatStateListener.EMPTY;
        this.serverTopologySuspendBelowMinBitrate = false;
        this.isAudienceModeEnabled = false;
        this.badNetworkIndicatorConfig = pe0.e;
        CallAnalyticsSender callAnalyticsSender = CallAnalyticsSender.INSTANCE;
        this.callAnalyticsSender = callAnalyticsSender;
        ConversationAnalyticsSenderImpl conversationAnalyticsSenderImpl = new ConversationAnalyticsSenderImpl();
        this.conversationAnalyticsSender = conversationAnalyticsSenderImpl;
        this.mediaConnectionSettings = new MediaConnectionSettings();
        this.rttRateHintConfig = new RttRateHintConfig();
        this.clientType = str;
        this.domainId = str2;
        this.api = mw9Var;
        this.context = context;
        this.disposable = new n83();
        final int i = 0;
        IdMappingWrapper idMappingWrapper = IdMappingWrapper.get(context, new RTCLogWrapper(new s16(this) { // from class: ys3
            public final /* synthetic */ ConversationFactory b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i2 = i;
                ConversationFactory conversationFactory = this.b;
                switch (i2) {
                    case 0:
                        return conversationFactory.lambda$new$0();
                    default:
                        return conversationFactory.lambda$new$1();
                }
            }
        }));
        this.idMappingWrapper = idMappingWrapper;
        Clock clockSystemUTC = Clock.systemUTC();
        Objects.requireNonNull(clockSystemUTC);
        this.prodStat = new ProductStatisticsManagerImpl(new zs3(clockSystemUTC, 0));
        this.defaultStat = new ExtLogger(context.getApplicationInfo().packageName, timeProvider);
        idMappingWrapper.scheduleReadCacheFromDisk();
        this.additionalWhitelistedCodecPrefixes = Collections.emptyList();
        this.bitrates = CallUtil.createBitrates();
        this.okApiService = new OkApiService(mw9Var.c());
        this.tracerLiteFacade = new aoe(context);
        final int i2 = 1;
        new CallAnalyticsInitializer().init(callAnalyticsSender, conversationAnalyticsSenderImpl.getConfiguration(), mw9Var, new s16(this) { // from class: ys3
            public final /* synthetic */ ConversationFactory b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = i2;
                ConversationFactory conversationFactory = this.b;
                switch (i22) {
                    case 0:
                        return conversationFactory.lambda$new$0();
                    default:
                        return conversationFactory.lambda$new$1();
                }
            }
        });
    }

    public static synchronized void init(ConversationFactoryInitParams conversationFactoryInitParams) {
        bma bmaVar;
        bma bmaVar2;
        if (initDone) {
            return;
        }
        initDone = true;
        ConversationFactoryInitParams.PeerConnection peerConnection = conversationFactoryInitParams.getPeerConnection();
        ConversationFactoryInitParams.PeerConnection.DynamicRedundancyParameters dynamicRedundancyParams = peerConnection.getDynamicRedundancyParams();
        Context context = conversationFactoryInitParams.getContext();
        xwb logger = peerConnection.getLogger();
        Integer rttMultCapMs = peerConnection.getRttMultCapMs();
        boolean zIsREDEnabledP2P = peerConnection.getIsREDEnabledP2P();
        boolean zIsREDEnabledServer = peerConnection.getIsREDEnabledServer();
        boolean zIsOpusDREDEnabled = peerConnection.getIsOpusDREDEnabled();
        if (dynamicRedundancyParams == null) {
            bmaVar = null;
        } else {
            bmaVar = new bma(dynamicRedundancyParams.isEnabled(), dynamicRedundancyParams.getMinAudioBitrateBps(), dynamicRedundancyParams.getDREDSwitchBitrateBps(), dynamicRedundancyParams.isNoLACEEnabled(), dynamicRedundancyParams.isDREDWithFecEnabled(), dynamicRedundancyParams.isDREDLowBitrateEnabled(), dynamicRedundancyParams.getPTimeMinMs(), dynamicRedundancyParams.getPTimeMaxMs());
        }
        boolean zIsOpusDREDLowBitrateEnabled = peerConnection.getIsOpusDREDLowBitrateEnabled();
        String bonusFieldTrials = peerConnection.getBonusFieldTrials();
        String udpMarker = peerConnection.getUdpMarker();
        String tcpMarker = peerConnection.getTcpMarker();
        boolean zIsEarlyAudioPlayoutEnabled = peerConnection.getIsEarlyAudioPlayoutEnabled();
        boolean zIsEarlyAudioRecordingEnabled = peerConnection.getIsEarlyAudioRecordingEnabled();
        boolean zIsSkipRelayToNotRelayConnectionEnabled = peerConnection.getIsSkipRelayToNotRelayConnectionEnabled();
        if (bmaVar == null) {
            Boolean bool = Boolean.FALSE;
            bmaVar2 = new bma(false, null, null, bool, bool, null, null, null);
        } else {
            bmaVar2 = bmaVar;
        }
        zla.D(context, new afc(new cma(zIsREDEnabledP2P, zIsREDEnabledServer, udpMarker, tcpMarker, rttMultCapMs, zIsEarlyAudioPlayoutEnabled, zIsEarlyAudioRecordingEnabled, zIsSkipRelayToNotRelayConnectionEnabled, zIsOpusDREDEnabled, bmaVar2, zIsOpusDREDLowBitrateEnabled, bonusFieldTrials), logger), conversationFactoryInitParams.getPeerConnection().getLibraryLoader());
    }

    public void hangup(fe6 fe6Var, String str) {
        hangup(fe6Var, str, null);
    }
}
