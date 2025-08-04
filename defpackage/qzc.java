package defpackage;

import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.devmenu.server.ServerHostBottomSheet;

/* loaded from: classes.dex */
public final class qzc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ServerHostBottomSheet Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qzc(Continuation continuation, ServerHostBottomSheet serverHostBottomSheet, View view) {
        super(2, continuation);
        this.Y = serverHostBottomSheet;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qzc qzcVar = (qzc) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qzcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qzc qzcVar = new qzc(continuation, this.Y, this.Z);
        qzcVar.X = obj;
        return qzcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ik6 ik6Var = (ik6) this.X;
        boolean z = ik6Var instanceof fk6;
        ServerHostBottomSheet serverHostBottomSheet = this.Y;
        if (z) {
            bm3.p(serverHostBottomSheet);
            serverHostBottomSheet.r0(true);
        } else {
            boolean z2 = ik6Var instanceof gk6;
            View view = this.Z;
            if (z2) {
                TransitionManager.beginDelayedTransition((ViewGroup) view, serverHostBottomSheet.D0);
                k77[] k77VarArr = ServerHostBottomSheet.K0;
                ((RecyclerView) serverHostBottomSheet.F0.T0(serverHostBottomSheet, k77VarArr[0])).setVisibility(8);
                ((LinearLayout) serverHostBottomSheet.H0.T0(serverHostBottomSheet, k77VarArr[2])).setVisibility(0);
                mda mdaVar = (mda) serverHostBottomSheet.I0.T0(serverHostBottomSheet, k77VarArr[3]);
                String str = ((gk6) ik6Var).a;
                if (str == null) {
                    str = "";
                }
                mdaVar.setText(str);
            } else {
                if (!(ik6Var instanceof hk6)) {
                    throw new NoWhenBranchMatchedException();
                }
                TransitionManager.beginDelayedTransition((ViewGroup) view, serverHostBottomSheet.D0);
                k77[] k77VarArr2 = ServerHostBottomSheet.K0;
                ((RecyclerView) serverHostBottomSheet.F0.T0(serverHostBottomSheet, k77VarArr2[0])).setVisibility(8);
                ((LinearLayout) serverHostBottomSheet.H0.T0(serverHostBottomSheet, k77VarArr2[2])).setVisibility(8);
                ((a9a) serverHostBottomSheet.G0.T0(serverHostBottomSheet, k77VarArr2[1])).setVisibility(0);
            }
        }
        return jue.a;
    }
}
