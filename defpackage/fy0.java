package defpackage;

import java.util.Iterator;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;

/* loaded from: classes.dex */
public final /* synthetic */ class fy0 implements ParticipantStatesManager.Listener {
    public final /* synthetic */ int a;
    public final /* synthetic */ qk1 b;

    public /* synthetic */ fy0(qk1 qk1Var, int i) {
        this.a = i;
        this.b = qk1Var;
    }

    @Override // ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager.Listener
    public final void onParticipantStateChanged(ParticipantStatesManager participantStatesManager, ParticipantStatesManager.StateChangedEvent stateChangedEvent) {
        ConversationParticipant me2;
        switch (this.a) {
            case 0:
                py0 py0Var = (py0) this.b;
                Conversation conversationA = py0Var.d().a();
                Object obj = null;
                ParticipantId externalId = (conversationA == null || (me2 = conversationA.getMe()) == null) ? null : me2.getExternalId();
                Iterator<T> it = stateChangedEvent.getChanges().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (hhd.f(((ParticipantStatesManager.ParticipantStateChange) next).getParticipantId(), externalId)) {
                            obj = next;
                        }
                    }
                }
                ParticipantStatesManager.ParticipantStateChange participantStateChange = (ParticipantStatesManager.ParticipantStateChange) obj;
                if (participantStateChange != null && py0Var.x0.compareAndSet(!participantStateChange.isOn(), participantStateChange.isOn())) {
                    py0Var.C0.g(va.a);
                    break;
                }
                break;
            default:
                ((oka) this.b).d();
                break;
        }
    }
}
