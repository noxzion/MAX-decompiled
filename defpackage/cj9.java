package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes2.dex */
public final class cj9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ NeuroAvatarsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj9(Continuation continuation, NeuroAvatarsScreen neuroAvatarsScreen) {
        super(2, continuation);
        this.Y = neuroAvatarsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cj9 cj9Var = (cj9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cj9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cj9 cj9Var = new cj9(continuation, this.Y);
        cj9Var.X = obj;
        return cj9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        k77[] k77VarArr = NeuroAvatarsScreen.Q0;
        NeuroAvatarsScreen neuroAvatarsScreen = this.Y;
        neuroAvatarsScreen.getClass();
        int i = 0;
        ((lj9) neuroAvatarsScreen.B0.T0(neuroAvatarsScreen, NeuroAvatarsScreen.Q0[8])).setVisibility(list.isEmpty() ? 0 : 8);
        neuroAvatarsScreen.p0().setVisibility(list.isEmpty() ^ true ? 0 : 8);
        hda hdaVarP0 = neuroAvatarsScreen.p0();
        neuroAvatarsScreen.O0.getClass();
        hdaVarP0.k();
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            gda gdaVar = new gda(hdaVarP0.getContext());
            gdaVar.setTabItem((sz9) obj2);
            j9e j9eVarI = hdaVarP0.i();
            j9eVarI.e = gdaVar;
            l9e l9eVar = j9eVarI.g;
            if (l9eVar != null) {
                l9eVar.e();
            }
            ArrayList arrayList = hdaVarP0.b;
            hdaVarP0.b(j9eVarI, arrayList.size(), arrayList.isEmpty());
            i = i2;
        }
        return jue.a;
    }
}
