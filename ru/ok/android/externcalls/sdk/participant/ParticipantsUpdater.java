package ru.ok.android.externcalls.sdk.participant;

import defpackage.a77;
import defpackage.ete;
import defpackage.fe1;
import defpackage.ge1;
import defpackage.hhd;
import defpackage.jj1;
import defpackage.ke1;
import defpackage.kj1;
import defpackage.lj1;
import defpackage.lx0;
import defpackage.mj1;
import defpackage.mx0;
import defpackage.nj1;
import defpackage.nx0;
import defpackage.ox0;
import defpackage.p23;
import defpackage.px0;
import defpackage.qe1;
import defpackage.qx0;
import defpackage.re1;
import defpackage.se1;
import defpackage.te1;
import defpackage.u2d;
import defpackage.ue1;
import defpackage.w2d;
import defpackage.y41;
import defpackage.z67;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.ConversationParticipantExtensionsKt;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.id.CallExternalIdConverter;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002GHBG\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010@R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010AR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ER\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010F¨\u0006I"}, d2 = {"Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater;", "Lqx0;", "Lue1;", "Lnj1;", "Lru/ok/android/externcalls/sdk/events/ConversationEventsListener;", "listener", "Lru/ok/android/externcalls/sdk/participant/collection/ParticipantStore;", "store", "Lru/ok/android/externcalls/sdk/participant/state/internal/ParticipantStatesManagerImpl;", "statesManager", "Lru/ok/android/externcalls/sdk/id/IdMappingWrapper;", "idMappingWrapper", "Lru/ok/android/externcalls/sdk/id/local/LocalIdMappings;", "localIdMappings", "Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater$MappingUpdater;", "mappingUpdater", "Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater$MeChanger;", "meChanger", "Lfe1;", "callParams", "<init>", "(Lru/ok/android/externcalls/sdk/events/ConversationEventsListener;Lru/ok/android/externcalls/sdk/participant/collection/ParticipantStore;Lru/ok/android/externcalls/sdk/participant/state/internal/ParticipantStatesManagerImpl;Lru/ok/android/externcalls/sdk/id/IdMappingWrapper;Lru/ok/android/externcalls/sdk/id/local/LocalIdMappings;Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater$MappingUpdater;Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater$MeChanger;Lfe1;)V", "Lqe1;", "params", "Ljue;", "onCallParticipantsAdded", "(Lqe1;)V", "Llx0;", "onActiveParticipantsAdded", "(Llx0;)V", "Lre1;", "onCallParticipantsChanged", "(Lre1;)V", "Lmx0;", "onActiveParticipantsChanged", "(Lmx0;)V", "Lse1;", "onCallParticipantsDeAnonimized", "(Lse1;)V", "Lnx0;", "onActiveParticipantsDeAnonimized", "(Lnx0;)V", "Lte1;", "onCallParticipantsRemoved", "(Lte1;)V", "Lox0;", "onActiveParticipantsRemoved", "(Lox0;)V", "Lpx0;", "onActiveParticipantUpdated", "(Lpx0;)V", "Ljj1;", "onCurrentParticipantActiveRoomChanged", "(Ljj1;)V", "Lmj1;", "onRoomUpdated", "(Lmj1;)V", "Lkj1;", "onCurrentParticipantInvitedToRoom", "(Lkj1;)V", "Llj1;", "onRoomRemoved", "(Llj1;)V", "Lru/ok/android/externcalls/sdk/events/ConversationEventsListener;", "Lru/ok/android/externcalls/sdk/participant/collection/ParticipantStore;", "Lru/ok/android/externcalls/sdk/participant/state/internal/ParticipantStatesManagerImpl;", "Lru/ok/android/externcalls/sdk/id/IdMappingWrapper;", "Lru/ok/android/externcalls/sdk/id/local/LocalIdMappings;", "Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater$MappingUpdater;", "Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater$MeChanger;", "Lfe1;", "MappingUpdater", "MeChanger", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class ParticipantsUpdater implements qx0, ue1, nj1 {
    private final fe1 callParams;
    private final IdMappingWrapper idMappingWrapper;
    private final ConversationEventsListener listener;
    private final LocalIdMappings localIdMappings;
    private final MappingUpdater mappingUpdater;
    private final MeChanger meChanger;
    private final ParticipantStatesManagerImpl statesManager;
    private final ParticipantStore store;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater$MappingUpdater;", "", "Ljue;", "triggerMapUpdate", "()V", "reportIfApplicable", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
    public interface MappingUpdater {
        void reportIfApplicable();

        void triggerMapUpdate();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lru/ok/android/externcalls/sdk/participant/ParticipantsUpdater$MeChanger;", "", "Lru/ok/android/externcalls/sdk/id/ParticipantId;", "Lru/ok/android/externcalls/sdk/id/ExternalId;", "participantExternalId", "Ljue;", "updateMyExternalId", "(Lru/ok/android/externcalls/sdk/id/ParticipantId;)V", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
    public interface MeChanger {
        void updateMyExternalId(ParticipantId participantExternalId);
    }

    public ParticipantsUpdater(ConversationEventsListener conversationEventsListener, ParticipantStore participantStore, ParticipantStatesManagerImpl participantStatesManagerImpl, IdMappingWrapper idMappingWrapper, LocalIdMappings localIdMappings, MappingUpdater mappingUpdater, MeChanger meChanger, fe1 fe1Var) {
        this.listener = conversationEventsListener;
        this.store = participantStore;
        this.statesManager = participantStatesManagerImpl;
        this.idMappingWrapper = idMappingWrapper;
        this.localIdMappings = localIdMappings;
        this.mappingUpdater = mappingUpdater;
        this.meChanger = meChanger;
        this.callParams = fe1Var;
    }

    @Override // defpackage.qx0
    public void onActiveParticipantUpdated(px0 params) {
        this.store.setActiveSessionRoom(params.c, params.d);
        ConversationEventsListener conversationEventsListener = this.listener;
        Collection<ConversationParticipant> collection = params.b;
        if (!(collection instanceof z67) || (collection instanceof a77)) {
            conversationEventsListener.onParticipantsUpdated(collection);
        } else {
            ete.b0(collection, "kotlin.collections.MutableCollection");
            throw null;
        }
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsAdded(lx0 params) {
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsChanged(mx0 params) {
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsDeAnonimized(nx0 params) {
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsRemoved(ox0 params) {
    }

    @Override // defpackage.ue1
    public void onCallParticipantsAdded(qe1 params) {
        List<ke1> list = params.b;
        ArrayList arrayList = new ArrayList(list.size());
        for (ke1 ke1Var : list) {
            ParticipantStore participantStore = this.store;
            ge1 ge1Var = ke1Var.a;
            if (ge1Var != null) {
                ConversationParticipant byInternal = participantStore.getByInternal(ge1Var);
                ParticipantId participantIdConvert = CallExternalIdConverter.convert(ke1Var.p);
                if (participantIdConvert != null) {
                    this.idMappingWrapper.addMapping(participantIdConvert, ke1Var.a);
                    if (byInternal == null) {
                        byInternal = this.store.getParticipantById(participantIdConvert);
                    }
                }
                arrayList.add(byInternal);
            }
        }
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            ke1 ke1Var2 = (ke1) obj;
            ConversationParticipant conversationParticipant = (ConversationParticipant) arrayList.get(i);
            if (conversationParticipant == null) {
                ge1 ge1Var2 = ke1Var2.a;
                if (ge1Var2 != null) {
                    ConversationParticipant conversationParticipantCreateConversationParticipantFromInternal = ConversationParticipantExtensionsKt.createConversationParticipantFromInternal(ge1Var2, this.idMappingWrapper);
                    ConversationParticipantExtensionsKt.setCallParticipantExt(conversationParticipantCreateConversationParticipantFromInternal, ke1Var2, this.localIdMappings);
                    this.store.add(conversationParticipantCreateConversationParticipantFromInternal, params.a);
                    z = true;
                }
            } else {
                if (conversationParticipant.getCallParticipant() == null) {
                    ConversationParticipantExtensionsKt.setCallParticipantExt(conversationParticipant, ke1Var2, this.localIdMappings);
                }
                z2 = true;
            }
            i = i2;
        }
        if (z) {
            this.mappingUpdater.triggerMapUpdate();
        }
        if (z2) {
            this.mappingUpdater.reportIfApplicable();
        }
    }

    @Override // defpackage.ue1
    public void onCallParticipantsChanged(re1 params) {
        ParticipantId participantIdConvert;
        ConversationParticipant participantById;
        ArrayList arrayList = new ArrayList();
        for (ke1 ke1Var : params.a) {
            ParticipantStore participantStore = this.store;
            ge1 ge1Var = ke1Var.a;
            if (ge1Var != null) {
                ConversationParticipant byInternal = participantStore.getByInternal(ge1Var);
                if (byInternal != null) {
                    if (byInternal.getCallParticipant() == null) {
                        ConversationParticipantExtensionsKt.setCallParticipantExt(byInternal, ke1Var, this.localIdMappings);
                    }
                    if (ConversationParticipantExtensionsKt.isReportedExt(byInternal)) {
                        arrayList.add(byInternal);
                    }
                } else if (this.callParams.B.j && (participantIdConvert = CallExternalIdConverter.convert(ke1Var.p)) != null && (participantById = this.store.getParticipantById(participantIdConvert)) != null) {
                    ConversationParticipantExtensionsKt.setCallParticipantExt(participantById, ke1Var, this.localIdMappings);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.listener.onParticipantsChanged(arrayList);
        }
    }

    @Override // defpackage.ue1
    public void onCallParticipantsDeAnonimized(se1 params) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ke1 ke1Var : params.a) {
            ParticipantStore participantStore = this.store;
            ge1 ge1Var = ke1Var.a;
            if (ge1Var != null) {
                ConversationParticipant byInternal = participantStore.getByInternal(ge1Var);
                y41 y41Var = ke1Var.p;
                if (byInternal != null && y41Var != null) {
                    if (!hhd.f(y41Var.a, byInternal.getExternalId().id)) {
                        ParticipantId externalId = byInternal.getExternalId();
                        ParticipantId participantIdConvert = CallExternalIdConverter.convert(y41Var);
                        if (participantIdConvert != null) {
                            ConversationParticipantExtensionsKt.deAnonymizeExt(byInternal, ke1Var, externalId, participantIdConvert, this.localIdMappings);
                            ge1 ge1Var2 = ke1Var.a;
                            ConversationParticipant me2 = this.store.getMe();
                            if (hhd.f(ge1Var2, me2 != null ? me2.getInternalId() : null)) {
                                this.meChanger.updateMyExternalId(participantIdConvert);
                            }
                            if (ConversationParticipantExtensionsKt.isReportedExt(byInternal)) {
                                arrayList.add(byInternal);
                                linkedHashMap.put(participantIdConvert, externalId);
                            }
                        }
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.listener.onParticipantsDeAnonymized(arrayList, linkedHashMap);
        }
    }

    @Override // defpackage.ue1
    public void onCallParticipantsRemoved(te1 params) {
        ConversationParticipant byInternal;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (ke1 ke1Var : params.a) {
            ge1 ge1Var = ke1Var.a;
            if (ge1Var != null && (byInternal = this.store.getByInternal(ge1Var)) != null) {
                if (byInternal.getCallParticipant() == null) {
                    ConversationParticipantExtensionsKt.setCallParticipantExt(byInternal, ke1Var, this.localIdMappings);
                }
                hashSet.add(ge1Var);
                if (ConversationParticipantExtensionsKt.isReportedExt(byInternal)) {
                    arrayList.add(byInternal);
                }
            }
        }
        this.store.removeByInternal(hashSet);
        if (!arrayList.isEmpty()) {
            this.statesManager.onParticipantsRemoved(arrayList);
            this.listener.onParticipantsRemoved(arrayList);
        }
    }

    @Override // defpackage.nj1
    public void onCurrentParticipantActiveRoomChanged(jj1 params) {
        this.store.setActiveSessionRoom(params.a, params.b);
        this.mappingUpdater.reportIfApplicable();
    }

    @Override // defpackage.nj1
    public void onCurrentParticipantInvitedToRoom(kj1 params) {
        this.store.setProposedSessionRoom(params.b, params.c);
    }

    @Override // defpackage.nj1
    public void onRoomRemoved(lj1 params) {
        w2d proposedRoomId = this.store.getProposedRoomId();
        w2d w2dVar = params.a;
        boolean zF = hhd.f(proposedRoomId, w2dVar);
        u2d u2dVar = u2d.a;
        if (zF) {
            this.store.setProposedSessionRoom(u2dVar, null);
        }
        if (hhd.f(this.store.getActiveRoomId(), w2dVar)) {
            this.store.setActiveSessionRoom(u2dVar, null);
        }
    }

    @Override // defpackage.nj1
    public void onRoomUpdated(mj1 params) {
        this.store.maybeUpdateRoom(params.b);
    }
}
