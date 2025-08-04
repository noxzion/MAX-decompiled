package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.feature.ConversationFeatureManager;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.media.mute.MediaMuteManager;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipantsUpdate;

/* loaded from: classes.dex */
public final class py0 implements vx0 {
    public static final /* synthetic */ k77[] G0;
    public final r7e A0;
    public final r7e B0;
    public final hcd C0;
    public final hcd D0;
    public final grd E0;
    public final grd F0;
    public final r7e X = new r7e(new by0(this, 1));
    public final AtomicReference Y = new AtomicReference(new bs(0));
    public final grd Z;
    public final ro1 a;
    public final km1 b;
    public final t97 c;
    public final t97 o;
    public final grd w0;
    public final AtomicBoolean x0;
    public qod y0;
    public final e3 z0;

    static {
        hc9 hc9Var = new hc9(py0.class, "usersUpdateJob", "getUsersUpdateJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        G0 = new k77[]{hc9Var};
    }

    public py0(final t97 t97Var, final t97 t97Var2, final t97 t97Var3, final t97 t97Var4, ro1 ro1Var, t97 t97Var5, km1 km1Var) {
        this.a = ro1Var;
        this.b = km1Var;
        this.c = t97Var;
        this.o = t97Var5;
        grd grdVarA = hrd.a(iw4.a);
        this.Z = grdVarA;
        this.w0 = grdVarA;
        this.x0 = new AtomicBoolean(false);
        this.z0 = hwf.t();
        this.A0 = new r7e(new s16() { // from class: ey0
            @Override // defpackage.s16
            public final Object invoke() {
                return new ky0(this.a, t97Var2, t97Var3, t97Var4, t97Var);
            }
        });
        this.B0 = new r7e(new by0(this, 2));
        hcd hcdVarA = icd.a(1, 1, 2);
        this.C0 = hcdVarA;
        this.D0 = hcdVarA;
        grd grdVarA2 = hrd.a(ea.h);
        this.E0 = grdVarA2;
        this.F0 = grdVarA2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x01a8 -> B:50:0x01b3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.py0 r20, defpackage.bs r21, kotlin.coroutines.Continuation r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py0.b(py0, bs, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static boolean h(k88 k88Var) {
        return k88Var != k88.c;
    }

    public final void c(le1 le1Var, boolean z) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "CallAdminSettingsController", "Update user from waiting room " + le1Var + " with apply state=" + z, null);
        }
        ParticipantId participantIdD = xja.d(le1Var);
        if (z) {
            Conversation conversationA = d().a();
            if (conversationA != null) {
                conversationA.promoteParticipant(participantIdD, true);
            }
        } else {
            Conversation conversationA2 = d().a();
            if (conversationA2 != null) {
                conversationA2.removeParticipant(participantIdD);
            }
        }
        if (z) {
            return;
        }
        this.Y.getAndUpdate(new zx0(2, le1Var));
        j();
    }

    public final bt3 d() {
        return (bt3) this.c.getValue();
    }

    public final MediaMuteManager e() {
        Conversation conversationA = d().a();
        if (conversationA != null) {
            return conversationA.getMediaMuteManager();
        }
        return null;
    }

    public final ParticipantStatesManager f() {
        Conversation conversationA = d().a();
        if (conversationA != null) {
            return conversationA.getParticipantStatesManager();
        }
        return null;
    }

    public final ConversationFeatureManager g() {
        Conversation conversationA = d().a();
        if (conversationA != null) {
            return conversationA.getFeatureManager();
        }
        return null;
    }

    public final void i(boolean z) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "CallAdminSettingsController", us8.k("Screen record change state to ", z), null);
        }
        e51 e51Var = e51.b;
        if (z) {
            ConversationFeatureManager conversationFeatureManagerG = g();
            if (conversationFeatureManagerG != null) {
                ConversationFeatureManager.enableFeatureForAll$default(conversationFeatureManagerG, e51Var, null, null, 6, null);
                return;
            }
            return;
        }
        ConversationFeatureManager conversationFeatureManagerG2 = g();
        if (conversationFeatureManagerG2 != null) {
            ConversationFeatureManager.enableFeatureForRoles$default(conversationFeatureManagerG2, e51Var, z3d.N(je1.b, je1.a), null, null, 12, null);
        }
    }

    public final void j() {
        qod qodVarE = xs7.E(this.a, null, null, new my0(this, null), 3);
        this.z0.o1(this, G0[0], qodVarE);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsAdded(List list) {
        this.Y.getAndUpdate(new zx0(0, list));
        j();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onRolesChanged(ConversationParticipant conversationParticipant) {
        grd grdVar;
        Object value;
        ConversationParticipant me2;
        super.onRolesChanged(conversationParticipant);
        ParticipantId externalId = null;
        ParticipantId externalId2 = conversationParticipant != null ? conversationParticipant.getExternalId() : null;
        Conversation conversationA = d().a();
        if (conversationA != null && (me2 = conversationA.getMe()) != null) {
            externalId = me2.getExternalId();
        }
        if (hhd.f(externalId2, externalId)) {
            do {
                grdVar = this.E0;
                value = grdVar.getValue();
            } while (!grdVar.b(value, ea.a((ea) value, (conversationParticipant != null ? conversationParticipant.isAdmin() : false) || (conversationParticipant != null ? conversationParticipant.isCreator() : false), false, false, false, false, false, 126)));
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onWaitingRoomEnabledChanged(boolean z) {
        Object value;
        super.onWaitingRoomEnabledChanged(z);
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "CallAdminSettingsController", us8.k("Waiting room change state updating ", z), null);
        }
        grd grdVar = this.E0;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, ea.a((ea) value, false, false, false, false, false, z, 63)));
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
        super.onWaitingRoomParticipantsChanged(waitingRoomParticipantsUpdate);
        this.Y.getAndUpdate(new zx0(1, waitingRoomParticipantsUpdate));
        j();
    }
}
