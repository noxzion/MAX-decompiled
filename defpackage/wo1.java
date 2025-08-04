package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionListener;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndInfo;

/* loaded from: classes.dex */
public final class wo1 implements qk1 {
    public final /* synthetic */ t97 X;
    public final /* synthetic */ ep1 a;
    public final /* synthetic */ t97 b;
    public final /* synthetic */ t97 c;
    public final /* synthetic */ t97 o;

    public wo1(ep1 ep1Var, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = ep1Var;
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = t97Var4;
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onCallAccepted() {
        Object value;
        zw3 zw3VarJ;
        super.onCallAccepted();
        ((fdc) this.b.getValue()).c();
        ((rz0) ((qz0) this.c.getValue())).a(CallsAudioManager.State.CONVERSATION);
        ep1 ep1Var = this.a;
        grd grdVar = ep1Var.H;
        do {
            value = grdVar.getValue();
            zw3VarJ = ep1Var.j();
            if (!zw3VarJ.f) {
                ep1Var.B(true);
            }
        } while (!grdVar.b(value, zw3.a(zw3VarJ, null, System.currentTimeMillis(), null, null, false, false, false, null, null, 1021)));
        if (ep1Var.k().f) {
            Iterator it = ep1Var.G.iterator();
            while (it.hasNext()) {
                ((vj1) it.next()).onCallAccepted();
            }
            dj1 dj1Var = (dj1) this.o.getValue();
            Context context = (Context) this.X.getValue();
            dj1Var.getClass();
            dj1.d(context);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onCallEnded(ConversationEndInfo conversationEndInfo) {
        ep1.b(this.a, conversationEndInfo.getReason());
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onDestroyed(ConversationDestroyedInfo conversationDestroyedInfo) {
        ep1 ep1Var = this.a;
        b65 b65Var = ep1Var.j().j;
        if (!(b65Var instanceof v55) && !(b65Var instanceof u55) && !(b65Var instanceof w55)) {
            ep1.b(ep1Var, conversationDestroyedInfo.getReason());
        }
        ep1Var.z();
        Iterator it = ep1Var.G.iterator();
        while (it.hasNext()) {
            ((vj1) it.next()).j();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onJoinLinkUpdated(String str) {
        Object value;
        Object value2;
        ep1 ep1Var = this.a;
        ete eteVar = ep1Var.j().a;
        if (eteVar != null) {
            boolean z = eteVar instanceof uk1;
            grd grdVar = ep1Var.H;
            if (z) {
                do {
                    value2 = grdVar.getValue();
                } while (!grdVar.b(value2, zw3.a(ep1Var.j(), new uk1(str, ((uk1) eteVar).d), 0L, null, str, false, false, false, null, null, 1014)));
            } else {
                do {
                    value = grdVar.getValue();
                } while (!grdVar.b(value, zw3.a(ep1Var.j(), null, 0L, null, str, false, false, false, null, null, 1015)));
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onMeInWaitingRoomChanged(boolean z) {
        Object value;
        zw3 zw3VarJ;
        super.onMeInWaitingRoomChanged(z);
        udd.q("CallEngineTag", "me waiting room changed: isMeInWaitingRoom=" + z);
        ep1 ep1Var = this.a;
        grd grdVar = ep1Var.H;
        do {
            value = grdVar.getValue();
            zw3VarJ = ep1Var.j();
        } while (!grdVar.b(value, z ? zw3.a(zw3VarJ, null, 0L, null, null, false, false, false, null, a65.b, 511) : zw3.a(zw3VarJ, null, 0L, null, null, false, false, false, null, y55.b, 511)));
    }

    @Override // defpackage.qk1, ru.ok.android.externcalls.sdk.connection.MediaConnectionListener
    public final void onMediaConnected(MediaConnectionListener.ConnectedInfo connectedInfo) {
        String str;
        boolean zIsFirstConnection = connectedInfo.isFirstConnection();
        ep1 ep1Var = this.a;
        ep1Var.B(zIsFirstConnection);
        if (connectedInfo.isFirstConnection() || (str = ep1Var.j().c) == null) {
            return;
        }
        iq1 iq1VarM = ep1Var.m();
        boolean z = ep1Var.j().h;
        iq1VarM.getClass();
        iq1.c(iq1VarM, "BAD_CONNECTION_ALERT", str, "RECONNECT", null, null, null, z, 56);
    }

    @Override // defpackage.qk1, ru.ok.android.externcalls.sdk.connection.MediaConnectionListener
    public final void onMediaDisconnected(MediaConnectionListener.DisconnectedInfo disconnectedInfo) {
        Object value;
        ep1 ep1Var = this.a;
        grd grdVar = ep1Var.H;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, zw3.a(ep1Var.j(), null, 0L, null, null, false, false, false, null, z55.b, 511)));
        if (ep1Var.j().h) {
            return;
        }
        fdc fdcVarU = ep1Var.u();
        fdcVarU.getClass();
        fdcVarU.c = edc.CONNECTING;
        cg1 cg1VarA = fdcVarU.a();
        if (((Boolean) cg1VarA.f.getValue()).booleanValue()) {
            cg1VarA.a(cg1VarA.b.d, true);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsAdded(List list) {
        ep1.c(this.a);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsChanged(List list) {
        ep1.c(this.a);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsRemoved(List list) {
        ep1.c(this.a);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsUpdated(Collection collection) {
        ep1.c(this.a);
    }
}
