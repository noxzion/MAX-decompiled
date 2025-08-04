package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.UnaryOperator;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipantsUpdate;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final /* synthetic */ class zx0 implements UnaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zx0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                bs bsVar = (bs) obj;
                if (bsVar.isEmpty()) {
                    return bsVar;
                }
                List list = (List) this.b;
                ArrayList arrayList = new ArrayList(q23.H(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(xja.b(((ConversationParticipant) it.next()).getExternalId()).a));
                }
                bs bsVar2 = new bs(0);
                ur urVar = new ur(bsVar);
                while (urVar.hasNext()) {
                    Object next = urVar.next();
                    if (!arrayList.contains(Long.valueOf(((Number) next).longValue()))) {
                        bsVar2.add(next);
                    }
                }
                return bsVar2;
            case 1:
                WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate = (WaitingRoomParticipantsUpdate) this.b;
                List<ParticipantId> list2 = waitingRoomParticipantsUpdate.participantsIds;
                bs bsVar3 = new bs(0);
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    bsVar3.add(Long.valueOf(xja.b((ParticipantId) it2.next()).a));
                }
                if (waitingRoomParticipantsUpdate.hasAdded) {
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.X, "CallAdminSettingsController", "Waiting room added new users=" + bsVar3, null);
                    }
                } else if (waitingRoomParticipantsUpdate.hasRemoved) {
                    fn6 fn6Var2 = udd.e;
                    if (fn6Var2 != null && fn6Var2.c()) {
                        fn6Var2.d(tn7.X, "CallAdminSettingsController", "Waiting room remove users=" + bsVar3, null);
                    }
                } else {
                    fn6 fn6Var3 = udd.e;
                    if (fn6Var3 != null && fn6Var3.c()) {
                        fn6Var3.d(tn7.X, "CallAdminSettingsController", "Waiting room update users=" + bsVar3, null);
                    }
                }
                return new bs((Collection) bsVar3);
            case 2:
                bs bsVar4 = (bs) obj;
                bsVar4.remove(Long.valueOf(((le1) this.b).a));
                return bsVar4;
            case 3:
                CallsAudioManager callsAudioManager = (CallsAudioManager) obj;
                if (callsAudioManager != null) {
                    return callsAudioManager;
                }
                bo1 bo1Var = ((rz0) this.b).a;
                bo1Var.getClass();
                CallsAudioManager.Builder disabledAudioDeviceUsagePolicy = new CallsAudioManager.Builder().setContext((Context) bo1Var.a.getValue()).setProximityTracker(bo1Var.c).setVideoTracker(new rgc(20, new zn1(0, 0, d11.class, bo1Var.b.getValue(), "isVideoEnabled", "isVideoEnabled()Z"))).setDisabledAudioDeviceUsagePolicy(new ao1());
                ((q0a) bo1Var.d.getValue()).getClass();
                vqc vqcVar = (vqc) ((xzc) bo1Var.e.getValue());
                vqcVar.getClass();
                if (((int) vqcVar.o(PmsKey.f24debugmode, 0)) == 3) {
                    disabledAudioDeviceUsagePolicy.setLogger((yn1) bo1Var.f.getValue());
                }
                return disabledAudioDeviceUsagePolicy.build();
            case 4:
                return (eb2) this.b;
            case 5:
                return ((k68) this.b).x();
            case 6:
                return (s78) this.b;
            case 7:
                return (gsd) this.b;
            case 8:
                return (ln7) this.b;
            case 9:
                return (eja) this.b;
            case 10:
                Set setV0 = o23.v0((Set) obj);
                setV0.add((zta) this.b);
                return setV0;
            default:
                return Long.valueOf(((oud) ((wsc) this.b)).o);
        }
    }
}
