package defpackage;

import android.view.View;
import java.util.Collections;
import one.me.chats.forward.ForwardPickerScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class vv5 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForwardPickerScreen b;

    public /* synthetic */ vv5(ForwardPickerScreen forwardPickerScreen, int i) {
        this.a = i;
        this.b = forwardPickerScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        ForwardPickerScreen forwardPickerScreen = this.b;
        switch (this.a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k77[] k77VarArr = ForwardPickerScreen.M0;
                forwardPickerScreen.B0(zBooleanValue);
                break;
            case 1:
                k77[] k77VarArr2 = ForwardPickerScreen.M0;
                ex9 onBackPressedDispatcher = forwardPickerScreen.getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                    break;
                }
                break;
            default:
                k77[] k77VarArr3 = ForwardPickerScreen.M0;
                pfa.a(1).j((View) obj).e(forwardPickerScreen.A0() ? Collections.singletonList(new pq3(c2a.e, new hge(e2a.b), Integer.valueOf(phc.r1), (Integer) null, 20)) : Collections.singletonList(new pq3(c2a.f, new hge(e2a.c), Integer.valueOf(phc.q1), (Integer) null, 20))).b().build().q(forwardPickerScreen);
                break;
        }
        return jueVar;
    }
}
