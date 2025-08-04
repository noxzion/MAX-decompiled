package defpackage;

import one.me.startconversation.channel.PickSubscribersScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class oqa implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PickSubscribersScreen b;

    public /* synthetic */ oqa(PickSubscribersScreen pickSubscribersScreen, int i) {
        this.a = i;
        this.b = pickSubscribersScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        PickSubscribersScreen pickSubscribersScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = PickSubscribersScreen.D0;
                ex9 onBackPressedDispatcher = pickSubscribersScreen.getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                    break;
                }
                break;
            default:
                mpd mpdVar = (mpd) obj;
                mpdVar.a2();
                k77[] k77VarArr2 = PickSubscribersScreen.D0;
                pickSubscribersScreen.getClass();
                k77 k77Var = PickSubscribersScreen.D0[1];
                mpdVar.R1(mpdVar.Z1(((Number) pickSubscribersScreen.y0.a(pickSubscribersScreen)).longValue()));
                break;
        }
        return jueVar;
    }
}
