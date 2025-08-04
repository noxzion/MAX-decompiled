package defpackage;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionListener;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;

/* loaded from: classes.dex */
public final class p71 extends taf implements qk1 {
    public final so1 X;
    public final vp1 Y;
    public final xk1 Z;
    public final boolean b;
    public final long c;
    public final n11 o;
    public final qz0 w0;
    public final grd x0;
    public final grd y0;

    public p71(boolean z, long j, String str, String str2, n11 n11Var, so1 so1Var, vp1 vp1Var, w6a w6aVar, xk1 xk1Var, qz0 qz0Var) {
        this.b = z;
        this.c = j;
        this.o = n11Var;
        this.X = so1Var;
        this.Y = vp1Var;
        this.Z = xk1Var;
        this.w0 = qz0Var;
        grd grdVarA = hrd.a(new l71(new y11((Long) null, str, new mc0(new ub0(t5a.a(str, w6aVar), j), str2 != null ? new String(Base64.decode(str2, 0), StandardCharsets.UTF_8) : null), 9), z, xk1Var.b(z)));
        this.x0 = grdVarA;
        this.y0 = grdVarA;
        vp1Var.d(this);
        xs7.E(this.a, null, null, new o71(this, null), 3);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onCallAccepted() {
        grd grdVar;
        Object value;
        super.onCallAccepted();
        do {
            grdVar = this.x0;
            value = grdVar.getValue();
        } while (!grdVar.b(value, new m71(true)));
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onDestroyed(ConversationDestroyedInfo conversationDestroyedInfo) {
        grd grdVar;
        Object value;
        do {
            grdVar = this.x0;
            value = grdVar.getValue();
        } while (!grdVar.b(value, new m71(false)));
    }

    @Override // defpackage.qk1, ru.ok.android.externcalls.sdk.connection.MediaConnectionListener
    public final void onMediaConnected(MediaConnectionListener.ConnectedInfo connectedInfo) {
        grd grdVar;
        Object value;
        do {
            grdVar = this.x0;
            value = grdVar.getValue();
        } while (!grdVar.b(value, new m71(true)));
    }

    @Override // defpackage.qk1, ru.ok.android.externcalls.sdk.connection.MediaConnectionListener
    public final void onMediaDisconnected(MediaConnectionListener.DisconnectedInfo disconnectedInfo) {
    }

    public final void q() {
        grd grdVar;
        Object value;
        ((ep1) this.X).e();
        MicrophoneManager microphoneManagerC = ((rz0) this.w0).c();
        if (microphoneManagerC != null) {
            microphoneManagerC.setMicEnabled(true);
        }
        oc1.c.P1().b(":call-active?place=".concat(""), null);
        do {
            grdVar = this.x0;
            value = grdVar.getValue();
        } while (!grdVar.b(value, new m71(true)));
    }
}
