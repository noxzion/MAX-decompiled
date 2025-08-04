package defpackage;

import one.me.messages.list.ui.MessagesListWidget;
import one.me.profile.screens.members.ChatMembersScreen;

/* loaded from: classes2.dex */
public final class oh2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oh2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatMembersScreen.y0;
                ((ChatMembersScreen) obj).n0().q();
                return jueVar;
            case 1:
                return (aq2) obj;
            case 2:
                return (Boolean) ((hc3) obj).c2.invoke();
            case 3:
                return Class.forName((String) obj);
            default:
                k77[] k77VarArr2 = MessagesListWidget.b1;
                zz8 zz8VarT0 = ((MessagesListWidget) obj).t0();
                ktd ktdVar = (ktd) zz8VarT0.G1.getValue();
                if (ktdVar != null) {
                    ((luf) zz8VarT0.Y0.getValue()).a(new u0d(new t0d(zz8VarT0.b.a, ktdVar.a, 1)));
                }
                tt6 tt6Var = (tt6) xv8.a.getAccessor().e();
                if (tt6Var != null) {
                    tt6Var.f(z3d.N(new st6(qt6.b, 1), new st6(qt6.Y, 1)), mnc.CHAT);
                }
                return jueVar;
        }
    }
}
