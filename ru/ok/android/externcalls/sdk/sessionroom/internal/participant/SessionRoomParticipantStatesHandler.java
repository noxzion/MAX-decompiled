package ru.ok.android.externcalls.sdk.sessionroom.internal.participant;

import defpackage.hhd;
import defpackage.je1;
import defpackage.jj1;
import defpackage.ju7;
import defpackage.ke1;
import defpackage.kj1;
import defpackage.lj1;
import defpackage.lx0;
import defpackage.mj1;
import defpackage.mx0;
import defpackage.nj1;
import defpackage.nx0;
import defpackage.ox0;
import defpackage.px0;
import defpackage.qx0;
import defpackage.s16;
import defpackage.u2d;
import defpackage.v2d;
import defpackage.w2d;
import defpackage.wia;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010&R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lru/ok/android/externcalls/sdk/sessionroom/internal/participant/SessionRoomParticipantStatesHandler;", "Lnj1;", "Lqx0;", "Lru/ok/android/externcalls/sdk/participant/state/internal/ParticipantStatesManagerImpl;", "participantStatesManager", "Lkotlin/Function0;", "", "isMeCreatorOrAdmin", "<init>", "(Lru/ok/android/externcalls/sdk/participant/state/internal/ParticipantStatesManagerImpl;Ls16;)V", "", "Lke1;", "participants", "Ljue;", "dismissAssistanceRequestIfAdminAppearedInRoom", "(Ljava/util/Collection;)V", "dismissAssistanceRequestIfNecessary", "()V", "lowerMyHandAndDismissAssistanceRequestIfNecessary", "Ljj1;", "params", "onCurrentParticipantActiveRoomChanged", "(Ljj1;)V", "Llx0;", "onActiveParticipantsAdded", "(Llx0;)V", "Lpx0;", "onActiveParticipantUpdated", "(Lpx0;)V", "Lmx0;", "onActiveParticipantsChanged", "(Lmx0;)V", "Lnx0;", "onActiveParticipantsDeAnonimized", "(Lnx0;)V", "Lox0;", "onActiveParticipantsRemoved", "(Lox0;)V", "Lru/ok/android/externcalls/sdk/participant/state/internal/ParticipantStatesManagerImpl;", "Ls16;", "Lw2d;", "roomId", "Lw2d;", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class SessionRoomParticipantStatesHandler implements nj1, qx0 {
    private final s16 isMeCreatorOrAdmin;
    private final ParticipantStatesManagerImpl participantStatesManager;
    private w2d roomId = u2d.a;

    public SessionRoomParticipantStatesHandler(ParticipantStatesManagerImpl participantStatesManagerImpl, s16 s16Var) {
        this.participantStatesManager = participantStatesManagerImpl;
        this.isMeCreatorOrAdmin = s16Var;
    }

    private final void dismissAssistanceRequestIfAdminAppearedInRoom(Collection<ke1> participants) {
        if (this.roomId instanceof u2d) {
            return;
        }
        Iterator<ke1> it = participants.iterator();
        while (it.hasNext()) {
            List list = it.next().e;
            if (list.contains(je1.b) || list.contains(je1.a)) {
                dismissAssistanceRequestIfNecessary();
                return;
            }
        }
    }

    private final void dismissAssistanceRequestIfNecessary() {
        if (this.participantStatesManager.isAssistanceRequested()) {
            this.participantStatesManager.setAssistanceRequested(false);
        }
    }

    private final void lowerMyHandAndDismissAssistanceRequestIfNecessary() {
        ParticipantStatesManagerImpl participantStatesManagerImpl = this.participantStatesManager;
        ParticipantStatesManagerImpl.State state = ParticipantStatesManagerImpl.State.HAND_RAISED;
        ParticipantStatesManagerImpl.Companion companion = ParticipantStatesManagerImpl.INSTANCE;
        ParticipantStatesManagerImpl.updateMyStates$default(participantStatesManagerImpl, ju7.T(new wia(state, companion.getSTATE_OFF()), new wia(ParticipantStatesManagerImpl.State.ASSISTANCE_REQUESTED, companion.getSTATE_OFF())), null, null, 6, null);
    }

    @Override // defpackage.qx0
    public void onActiveParticipantUpdated(px0 params) {
        dismissAssistanceRequestIfAdminAppearedInRoom(params.b);
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsAdded(lx0 params) {
        dismissAssistanceRequestIfAdminAppearedInRoom(params.a);
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsChanged(mx0 params) {
        dismissAssistanceRequestIfAdminAppearedInRoom(params.a);
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsDeAnonimized(nx0 params) {
        dismissAssistanceRequestIfAdminAppearedInRoom(params.a);
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsRemoved(ox0 params) {
    }

    @Override // defpackage.nj1
    public void onCurrentParticipantActiveRoomChanged(jj1 params) {
        w2d w2dVar = this.roomId;
        w2d w2dVar2 = params.a;
        if (hhd.f(w2dVar, w2dVar2)) {
            return;
        }
        lowerMyHandAndDismissAssistanceRequestIfNecessary();
        if (((Boolean) this.isMeCreatorOrAdmin.invoke()).booleanValue() && (w2dVar2 instanceof v2d)) {
            ParticipantStatesManagerImpl.resetStates$default(this.participantStatesManager, ParticipantStatesManagerImpl.State.ASSISTANCE_REQUESTED, (v2d) w2dVar2, null, null, 12, null);
        }
        this.roomId = w2dVar2;
    }

    @Override // defpackage.nj1
    public /* bridge */ /* synthetic */ void onCurrentParticipantInvitedToRoom(kj1 kj1Var) {
    }

    @Override // defpackage.nj1
    public /* bridge */ /* synthetic */ void onRoomRemoved(lj1 lj1Var) {
    }

    @Override // defpackage.nj1
    public /* bridge */ /* synthetic */ void onRoomUpdated(mj1 mj1Var) {
    }
}
