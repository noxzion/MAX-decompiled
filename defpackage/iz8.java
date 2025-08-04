package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class iz8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ MessageModel Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz8(zz8 zz8Var, MessageModel messageModel, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = messageModel;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((iz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new iz8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            String str = this.Y.F0;
            MessageModel messageModel = this.Z;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, "On unreadScrollButton clicked, current messageModel=".concat(messageModel.m()), null);
            }
            String str2 = this.Y.F0;
            MessageModel messageModel2 = this.Z;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, str2, "onUnreadScrollButtonClicked: current messageModel=".concat(messageModel2.m()), null);
            }
            i22 i22Var = (i22) this.Y.r1.a.getValue();
            if (i22Var == null) {
                return jueVar;
            }
            long jM = i22Var.m();
            long c = i22Var.c.getC();
            if (jM >= c || this.Z.c >= jM) {
                String str3 = this.Y.F0;
                fn6 fn6Var3 = udd.e;
                if (fn6Var3 != null && fn6Var3.c()) {
                    tn7 tn7Var = tn7.X;
                    StringBuilder sbK = hr1.k(jM, "onUnreadScrollButtonClicked: selfReadMark=", " >= lastMessageTime=");
                    sbK.append(c);
                    fn6Var3.d(tn7Var, str3, sbK.toString(), null);
                }
                zz8 zz8Var = this.Y;
                this.X = 1;
                zz8Var.F(c, true);
                if (jueVar == pu3Var) {
                    return pu3Var;
                }
            } else {
                tw8 tw8Var = (tw8) this.Y.s1.getValue();
                List list = tw8Var.a;
                int iF = tw8Var.f(jM);
                if (iF < 0) {
                    iF = Math.abs(iF) - 1;
                }
                MessageModel messageModel3 = (MessageModel) o23.Y(iF, list);
                if (messageModel3 == null) {
                    String str4 = this.Y.F0;
                    fn6 fn6Var4 = udd.e;
                    if (fn6Var4 != null && fn6Var4.c()) {
                        fn6Var4.d(tn7.X, str4, "onUnreadScrollButtonClicked: message with ts=selfReadMark is not loaded, load around it", null);
                    }
                    ((fw) this.Y.o).r(jM);
                    epc epcVar = this.Y.A1;
                    epcVar.getClass();
                    epcVar.a.setValue(new bpc(jM, false, false, false, false));
                } else if (messageModel3.c == this.Z.c) {
                    String str5 = this.Y.F0;
                    fn6 fn6Var5 = udd.e;
                    if (fn6Var5 != null && fn6Var5.c()) {
                        fn6Var5.d(tn7.X, str5, us8.i(c, "onUnreadScrollButtonClicked: message with ts=selfReadMark is loaded and is last on screen, scroll to lastMessageTime="), null);
                    }
                    zz8 zz8Var2 = this.Y;
                    this.X = 2;
                    zz8Var2.F(c, false);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else {
                    String str6 = this.Y.F0;
                    fn6 fn6Var6 = udd.e;
                    if (fn6Var6 != null && fn6Var6.c()) {
                        fn6Var6.d(tn7.X, str6, "onUnreadScrollButtonClicked: message with ts=selfReadMark is loaded, scroll to it", null);
                    }
                    epc epcVar2 = this.Y.A1;
                    long j = messageModel3.c;
                    epcVar2.getClass();
                    epcVar2.a.setValue(new bpc(j, true, true, true, false));
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
