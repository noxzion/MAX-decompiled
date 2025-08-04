package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;

/* loaded from: classes.dex */
public final class nwa implements qk1 {
    public final t0c X;
    public final t97 Y;
    public final vp1 a;
    public final lwa b;
    public cf1 c;
    public final grd o;

    public nwa(aka akaVar, so1 so1Var, vp1 vp1Var, lwa lwaVar, t97 t97Var) {
        r7e r7eVarD = z11.a.getAccessor().d(ro1.class);
        r7e r7eVarD2 = bh1.a.getAccessor().d(po1.class);
        this.a = vp1Var;
        this.b = lwaVar;
        grd grdVarA = hrd.a(new bga(null, null, null, false, false, true, null, ize.o, false, null));
        this.o = grdVarA;
        this.X = new t0c(grdVarA);
        t97 t97VarO = ez3.O(3, new qga(17));
        this.Y = t97VarO;
        vp1Var.d(this);
        Continuation continuation = null;
        ez3.N(new ck5(((f5f) t97VarO.getValue()).d, new kwa(2, null), 5), (ou3) r7eVarD.getValue());
        ez3.N(new v11(new v11(new u09(((po1) r7eVarD2.getValue()).o, 20), ((oka) akaVar).A0, new wua(3, continuation, 2), 4), ((ep1) so1Var).I, new od1((Object) this, t97Var, continuation, 6), 4), (ou3) r7eVarD.getValue());
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onDestroyed(ConversationDestroyedInfo conversationDestroyedInfo) {
        super.onDestroyed(conversationDestroyedInfo);
        this.b.b();
        this.c = null;
    }
}
