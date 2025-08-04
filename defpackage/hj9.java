package defpackage;

import androidx.recyclerview.widget.a;
import com.google.android.material.tabs.TabLayout;
import kotlin.coroutines.Continuation;
import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes2.dex */
public final class hj9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ NeuroAvatarsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj9(Continuation continuation, NeuroAvatarsScreen neuroAvatarsScreen) {
        super(2, continuation);
        this.Y = neuroAvatarsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hj9 hj9Var = (hj9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hj9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hj9 hj9Var = new hj9(continuation, this.Y);
        hj9Var.X = obj;
        return hj9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ni9 ni9Var = (ni9) this.X;
        Integer num = ni9Var.b;
        NeuroAvatarsScreen neuroAvatarsScreen = this.Y;
        if (num != null && num.intValue() >= 0) {
            k77[] k77VarArr = NeuroAvatarsScreen.Q0;
            neuroAvatarsScreen.m0().E0();
            neuroAvatarsScreen.N0.c = true;
            yi9 yi9Var = new yi9(neuroAvatarsScreen.getContext(), 0);
            yi9Var.a = num.intValue();
            a layoutManager = neuroAvatarsScreen.m0().getLayoutManager();
            if (layoutManager != null) {
                layoutManager.J0(yi9Var);
            }
        }
        int i = ni9Var.a;
        if (i >= 0) {
            k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
            if (neuroAvatarsScreen.p0().getSelectedTabPosition() != i) {
                neuroAvatarsScreen.p0().stopNestedScroll();
                j9e j9eVarH = neuroAvatarsScreen.p0().h(i);
                if (j9eVarH != null) {
                    TabLayout tabLayout = j9eVarH.f;
                    if (tabLayout == null) {
                        throw new IllegalArgumentException("Tab not attached to a TabLayout");
                    }
                    tabLayout.o(j9eVarH, true);
                }
            }
        }
        return jue.a;
    }
}
