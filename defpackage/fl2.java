package defpackage;

import android.net.Uri;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes.dex */
public final class fl2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fl2 fl2Var = (fl2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fl2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fl2 fl2Var = new fl2(continuation, this.Y);
        fl2Var.X = obj;
        return fl2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wz7 wz7Var = (wz7) this.X;
        String name = this.Y.getClass().getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "got mediaBarViewModel.upEvents " + wz7Var + " " + this.Y.lifecycleOwner.R().d + "," + this.Y.getViewLifecycleOwner().R().d, null);
        }
        if (hhd.f(wz7Var, rz7.a)) {
            MessageWriteWidget messageWriteWidgetC0 = this.Y.C0();
            if (messageWriteWidgetC0 != null) {
                messageWriteWidgetC0.p0().setText(messageWriteWidgetC0.X.f.k);
            }
        } else if (hhd.f(wz7Var, qz7.a)) {
            MessageWriteWidget messageWriteWidgetC02 = this.Y.C0();
            if (messageWriteWidgetC02 != null) {
                messageWriteWidgetC02.p0().setText(messageWriteWidgetC02.X.f.k);
            }
            ChatScreen chatScreen = this.Y;
            chatScreen.getClass();
            ((az1) chatScreen.T0.T0(chatScreen, ChatScreen.n1[10])).setVisibility(8);
        } else if (hhd.f(wz7Var, sz7.a)) {
            taf.o(this.Y.D0().w0, gx8.a);
        } else if (wz7Var instanceof vz7) {
            nn2 nn2VarL0 = this.Y.L0();
            vz7 vz7Var = (vz7) wz7Var;
            CharSequence charSequence = vz7Var.a;
            List list = vz7Var.b;
            boolean z = vz7Var.c;
            Long lW = this.Y.B0().w();
            pt8 pt8VarV = this.Y.B0().v();
            nn2VarL0.B(charSequence, list, z, lW, pt8VarV != null ? pt8VarV.a() : null);
        } else if (wz7Var instanceof tz7) {
            nn2 nn2VarL02 = this.Y.L0();
            Uri uri = ((tz7) wz7Var).a;
            Long lW2 = this.Y.B0().w();
            pt8 pt8VarV2 = this.Y.B0().v();
            jv5 jv5VarA = pt8VarV2 != null ? pt8VarV2.a() : null;
            i22 i22Var = (i22) nn2VarL02.Z0.a.getValue();
            if (i22Var != null) {
                nn2VarL02.M0.o1(nn2VarL02, nn2.g1[0], xs7.D(nn2VarL02.a, ((n3a) nn2VarL02.u()).b(), ru3.b, new wm2(uri, i22Var.a, nn2VarL02, lW2, jv5VarA, null)));
            }
        } else if (wz7Var instanceof uz7) {
            nn2 nn2VarL03 = this.Y.L0();
            uz7 uz7Var = (uz7) wz7Var;
            dm7 dm7Var = uz7Var.a;
            float f = uz7Var.b;
            long j = uz7Var.c;
            Long lW3 = this.Y.B0().w();
            pt8 pt8VarV3 = this.Y.B0().v();
            nn2VarL03.A(dm7Var, f, j, lW3, pt8VarV3 != null ? pt8VarV3.a() : null);
        } else {
            if (!(wz7Var instanceof pz7)) {
                throw new NoWhenBranchMatchedException();
            }
            pz7 pz7Var = (pz7) wz7Var;
            this.Y.L0().t(pz7Var.a, this.Y.B0().u(), pz7Var.b, pz7Var.c);
            nu8.C(this.Y.B0(), null, null, null, 14);
        }
        return jue.a;
    }
}
