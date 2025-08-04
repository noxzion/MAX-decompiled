package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionListener;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndInfo;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;

/* loaded from: classes.dex */
public final class oka implements aka, qk1 {
    public final t0c A0;
    public final t97 X;
    public final t97 Y;
    public final r7e Z = new r7e(new qk8(19, this));
    public final ro1 a;
    public final km1 b;
    public final rb1 c;
    public final t97 o;
    public final AtomicReference w0;
    public final hcd x0;
    public qod y0;
    public qod z0;

    public oka(t97 t97Var, t97 t97Var2, ro1 ro1Var, km1 km1Var, rb1 rb1Var, t97 t97Var3, t97 t97Var4) {
        this.a = ro1Var;
        this.b = km1Var;
        this.c = rb1Var;
        this.o = t97Var;
        this.X = t97Var4;
        this.Y = t97Var2;
        AtomicReference atomicReference = new AtomicReference(new bka(qja.c));
        this.w0 = atomicReference;
        hcd hcdVarA = icd.a(1, 1, 2);
        this.x0 = hcdVarA;
        ((vp1) t97Var3.getValue()).d(this);
        this.A0 = ez3.d0(new gka(ez3.z(new gka(new u09(new ik5(ez3.h0(hcdVarA, new ox2(3, (Continuation) null, 6)), 2), 11), this, 1)), this, 2), ro1Var, ucd.b, atomicReference.get());
    }

    public final void b() {
        Conversation conversationA = ((bt3) this.o.getValue()).a();
        ParticipantStatesManager participantStatesManager = conversationA != null ? conversationA.getParticipantStatesManager() : null;
        if (participantStatesManager != null) {
            participantStatesManager.removeHandListener((ParticipantStatesManager.Listener) this.Z.getValue());
        }
        qod qodVar = this.y0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.y0 = null;
        qod qodVar2 = this.z0;
        if (qodVar2 != null) {
            qodVar2.cancel((CancellationException) null);
        }
        this.z0 = null;
        if (this.w0.get() != null) {
            e(new bka(c()));
        }
    }

    public final qja c() {
        return ((bka) this.w0.get()).a;
    }

    public final void d() {
        this.x0.g(((bt3) this.o.getValue()).a());
    }

    public final void e(bka bkaVar) {
        AtomicReference atomicReference = this.w0;
        Object obj = atomicReference.get();
        while (!atomicReference.compareAndSet(obj, bkaVar) && atomicReference.get() == obj) {
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onCallEnded(ConversationEndInfo conversationEndInfo) {
        b();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onCallParticipantsNetworkStatusChanged(List list) {
        d();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onDestroyed(ConversationDestroyedInfo conversationDestroyedInfo) {
        b();
    }

    @Override // defpackage.qk1, ru.ok.android.externcalls.sdk.connection.MediaConnectionListener
    public final void onMediaConnected(MediaConnectionListener.ConnectedInfo connectedInfo) {
        if (connectedInfo.isFirstConnection()) {
            d();
        }
    }

    @Override // defpackage.qk1, ru.ok.android.externcalls.sdk.connection.MediaConnectionListener
    public final void onMediaDisconnected(MediaConnectionListener.DisconnectedInfo disconnectedInfo) {
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsAdded(List list) {
        d();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsChanged(List list) {
        d();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsRemoved(List list) {
        d();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsUpdated(Collection collection) {
        d();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onRolesChanged(ConversationParticipant conversationParticipant) {
        d();
    }
}
