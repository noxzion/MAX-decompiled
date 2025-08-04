package ru.ok.android.externcalls.sdk;

import defpackage.ge1;
import defpackage.je1;
import defpackage.k88;
import defpackage.ke1;
import defpackage.me4;
import defpackage.t69;
import defpackage.xh9;
import defpackage.y41;
import java.util.Collections;
import java.util.List;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.local.LocalParticipantId;
import ru.ok.android.externcalls.sdk.log.GlobalRTCLogger;

/* loaded from: classes2.dex */
public class ConversationParticipant {
    private static final String LOG_TAG = "ConversationParticipant";
    private ke1 callParticipant;
    private ParticipantId externalId;
    private ge1 internalId;
    private final LocalParticipantId localParticipantId = LocalParticipantId.nextId();
    private boolean reported;

    private ConversationParticipant() {
    }

    public static ConversationParticipant fromExternal(ParticipantId participantId, IdMappingWrapper idMappingWrapper) {
        ConversationParticipant conversationParticipant = new ConversationParticipant();
        conversationParticipant.setExternalId(participantId);
        ge1 byExternal = idMappingWrapper.getByExternal(participantId);
        if (byExternal != null) {
            conversationParticipant.setInternalId(byExternal);
        }
        return conversationParticipant;
    }

    public static ConversationParticipant fromInternal(ge1 ge1Var, IdMappingWrapper idMappingWrapper) {
        ConversationParticipant conversationParticipant = new ConversationParticipant();
        conversationParticipant.setInternalId(ge1Var);
        ParticipantId byInternal = idMappingWrapper.getByInternal(ge1Var);
        if (byInternal != null) {
            conversationParticipant.setExternalId(byInternal);
        }
        return conversationParticipant;
    }

    public void deAnonymize(ke1 ke1Var, ParticipantId participantId, ParticipantId participantId2, LocalIdMappings localIdMappings) {
        this.externalId = participantId2;
        this.callParticipant = ke1Var;
        localIdMappings.deAnonymizeMapping(participantId, this);
    }

    public long getAcceptCallEpochMs() {
        ke1 ke1Var = this.callParticipant;
        if (ke1Var != null) {
            return ke1Var.m;
        }
        return 0L;
    }

    public String getAcceptedCallClientType() {
        ke1 ke1Var = this.callParticipant;
        if (ke1Var == null) {
            return null;
        }
        return ke1Var.k;
    }

    public String getAcceptedCallPlatform() {
        ke1 ke1Var = this.callParticipant;
        if (ke1Var == null) {
            return null;
        }
        return ke1Var.l;
    }

    public k88 getAudioOptionState() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null ? ke1Var.b.a : k88.a;
    }

    public ke1 getCallParticipant() {
        return this.callParticipant;
    }

    public ParticipantId getExternalId() {
        return this.externalId;
    }

    public ge1 getInternalId() {
        return this.internalId;
    }

    public LocalParticipantId getLocalParticipantId() {
        return this.localParticipantId;
    }

    public List<t69> getMovies() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var == null ? Collections.emptyList() : ke1Var.q;
    }

    public xh9 getNetworkStatus() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var == null ? xh9.a : ke1Var.i;
    }

    public k88 getScreenshareOptionState() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null ? ke1Var.b.c : k88.a;
    }

    public k88 getVideoOptionState() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null ? ke1Var.b.b : k88.a;
    }

    public k88 getWatchTogetherOptionState() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null ? ke1Var.b.d : k88.a;
    }

    public boolean hasRegisteredPeers() {
        ke1 ke1Var = this.callParticipant;
        return (ke1Var == null || (ke1Var.j == null && ke1Var.f.isEmpty())) ? false : true;
    }

    public boolean isAdmin() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.e.contains(je1.b);
    }

    public boolean isAnimojiEnabled() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.c.g;
    }

    public boolean isAudioEnabled() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.c.e;
    }

    public boolean isCallAccepted() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.b();
    }

    public boolean isConnected() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.g;
    }

    public boolean isCreator() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.e.contains(je1.a);
    }

    public boolean isPrimarySpeaker() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.c();
    }

    public boolean isReported() {
        return this.reported;
    }

    public boolean isScreenCaptureEnabled() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.c.b;
    }

    public boolean isTalking() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.d();
    }

    public boolean isUseable() {
        ke1 ke1Var;
        return (!isReported() || (ke1Var = this.callParticipant) == null || ke1Var.a == null) ? false : true;
    }

    public boolean isVideoEnabled() {
        ke1 ke1Var = this.callParticipant;
        return ke1Var != null && ke1Var.c.f;
    }

    public void setCallParticipant(ke1 ke1Var, LocalIdMappings localIdMappings) {
        this.callParticipant = ke1Var;
        if (ke1Var != null) {
            this.internalId = ke1Var.a;
        }
        localIdMappings.addMappings(this);
    }

    public void setDeviceIndex(int i, LocalIdMappings localIdMappings) {
        ge1 ge1Var;
        GlobalRTCLogger globalRTCLogger = GlobalRTCLogger.INSTANCE;
        StringBuilder sbM = me4.m(i, "updateDeviceIndex ", " for ");
        sbM.append(this.externalId);
        GlobalRTCLogger.log(LOG_TAG, sbM.toString());
        if (this.externalId != null) {
            ParticipantId participantId = this.externalId;
            this.externalId = new ParticipantId(participantId.id, participantId.isAnon, i);
        }
        ge1 ge1Var2 = this.internalId;
        if (ge1Var2 != null) {
            this.internalId = new ge1(ge1Var2.b, i, ge1Var2.a);
        }
        ke1 ke1Var = this.callParticipant;
        if (ke1Var != null && (ge1Var = ke1Var.a) != null) {
            ke1Var.a = new ge1(ge1Var.b, i, ge1Var.a);
            y41 y41Var = ke1Var.p;
            if (y41Var != null) {
                ke1Var.p = new y41(y41Var.a, y41Var.b, i);
            }
        }
        localIdMappings.addMappings(this);
    }

    public void setExternalId(ParticipantId participantId) {
        this.externalId = participantId;
    }

    public void setInternalId(ge1 ge1Var) {
        this.internalId = ge1Var;
        ke1 ke1Var = this.callParticipant;
        if (ke1Var != null) {
            ke1Var.a = ge1Var;
        }
    }

    public void setReported(boolean z) {
        this.reported = z;
    }

    public String toString() {
        return this.externalId + "|" + this.internalId + "|" + this.callParticipant;
    }
}
