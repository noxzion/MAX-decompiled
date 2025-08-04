package defpackage;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class i09 extends l5e implements i26 {
    public final /* synthetic */ long X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ MotionEvent Z;
    public final /* synthetic */ MessagesListWidget w0;
    public final /* synthetic */ int x0;
    public final /* synthetic */ sf7 y0;
    public final /* synthetic */ View z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i09(long j, String str, MotionEvent motionEvent, MessagesListWidget messagesListWidget, int i, sf7 sf7Var, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.X = j;
        this.Y = str;
        this.Z = motionEvent;
        this.w0 = messagesListWidget;
        this.x0 = i;
        this.y0 = sf7Var;
        this.z0 = viewGroup;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        i09 i09Var = (i09) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        i09Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new i09(this.X, this.Y, this.Z, this.w0, this.x0, this.y0, (ViewGroup) this.z0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        List listB;
        wx3.H(obj);
        wia wiaVar = new wia("messages:context_menu:message_id", new Long(this.X));
        String str = this.Y;
        Bundle bundleJ = jjd.j(wiaVar, new wia("messages:context_menu:link_url", str));
        mq3 mq3VarK = pfa.a(1).k();
        MotionEvent motionEvent = this.Z;
        mq3 mq3VarI = mq3VarK.f(motionEvent.getRawX(), motionEvent.getRawY()).h(bundleJ).i(new lge(str));
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.w0;
        messagesListWidget.t0().getClass();
        int iT = hr1.t(this.x0);
        if (iT == 0) {
            listB = p23.B(new pq3(this.y0 == sf7.X ? vhc.h : vhc.f, new hge(whc.h), Integer.valueOf(phc.D0), (Integer) null, 20), new pq3(vhc.b, new hge(whc.e), Integer.valueOf(phc.u), (Integer) null, 20));
        } else if (iT == 1) {
            listB = p23.B(new pq3(vhc.f, new hge(whc.j), Integer.valueOf(phc.c0), (Integer) null, 20), new pq3(vhc.b, new hge(whc.g), Integer.valueOf(phc.u), (Integer) null, 20));
        } else {
            if (iT != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listB = p23.B(new pq3(vhc.f, new hge(whc.i), Integer.valueOf(phc.D0), (Integer) null, 20), new pq3(vhc.b, new hge(whc.f), Integer.valueOf(phc.u), (Integer) null, 20));
        }
        mq3VarI.e(listB).build().q(messagesListWidget);
        lp.K(this.z0, je6.LONG_PRESS);
        return jue.a;
    }
}
