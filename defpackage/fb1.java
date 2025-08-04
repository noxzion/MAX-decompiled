package defpackage;

import android.content.Intent;
import kotlin.coroutines.Continuation;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class fb1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallLinkInfoScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb1(Continuation continuation, CallLinkInfoScreen callLinkInfoScreen) {
        super(2, continuation);
        this.Y = callLinkInfoScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fb1 fb1Var = (fb1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fb1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fb1 fb1Var = new fb1(continuation, this.Y);
        fb1Var.X = obj;
        return fb1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof a34) {
            j61.c.R1((a34) sg9Var);
        } else {
            boolean z = sg9Var instanceof q81;
            CallLinkInfoScreen callLinkInfoScreen = this.Y;
            if (z) {
                k77[] k77VarArr = CallLinkInfoScreen.F0;
                callLinkInfoScreen.l0().d(2, 1);
                j61 j61Var = j61.c;
                String string = callLinkInfoScreen.getContext().getString(j1a.o);
                String string2 = ((q81) sg9Var).b.toString();
                String name = CallLinkInfoScreen.class.getName();
                j61Var.getClass();
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", string2);
                intent.setType(HTTP.PLAIN_TEXT_TYPE);
                j61Var.P1().b(":chats/share", jjd.j(new wia("ru.ok.tamtam.extra.DATA", intent), new wia("ru.ok.tamtam.extra.SHARE_TITLE", string), new wia("tag", name)));
            } else if (sg9Var instanceof r81) {
                k77[] k77VarArr2 = CallLinkInfoScreen.F0;
                callLinkInfoScreen.l0().d(3, 1);
                String str = oyb.g;
                oyb.R(callLinkInfoScreen.getContext(), ((r81) sg9Var).b);
            } else if (sg9Var instanceof p81) {
                k77[] k77VarArr3 = CallLinkInfoScreen.F0;
                callLinkInfoScreen.l0().d(1, 1);
                hhd.q(callLinkInfoScreen.getContext(), ((p81) sg9Var).b.toString());
                if (hhd.y()) {
                    hge hgeVar = new hge(j1a.n);
                    int i = h1a.e;
                    hba hbaVar = new hba(callLinkInfoScreen);
                    hbaVar.h(hgeVar);
                    hbaVar.f(new vba(i));
                    hbaVar.j();
                }
            } else if (sg9Var instanceof s81) {
                mge mgeVar = ((s81) sg9Var).b;
                k77[] k77VarArr4 = CallLinkInfoScreen.F0;
                callLinkInfoScreen.getClass();
                hba hbaVar2 = new hba(callLinkInfoScreen);
                hbaVar2.h(mgeVar);
                hbaVar2.f(wba.a);
                hbaVar2.j();
            }
        }
        return jue.a;
    }
}
