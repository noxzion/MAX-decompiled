package defpackage;

import android.widget.TextView;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.raisehand.RaiseHandActionBottomSheet;

/* loaded from: classes.dex */
public final class exb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RaiseHandActionBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exb(RaiseHandActionBottomSheet raiseHandActionBottomSheet, Continuation continuation) {
        super(2, continuation);
        this.Y = raiseHandActionBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        exb exbVar = (exb) n((ixb) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        exbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        exb exbVar = new exb(this.Y, continuation);
        exbVar.X = obj;
        return exbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ixb ixbVar = (ixb) this.X;
        k77[] k77VarArr = RaiseHandActionBottomSheet.F0;
        RaiseHandActionBottomSheet raiseHandActionBottomSheet = this.Y;
        raiseHandActionBottomSheet.getClass();
        k77[] k77VarArr2 = RaiseHandActionBottomSheet.F0;
        ((TextView) raiseHandActionBottomSheet.D0.T0(raiseHandActionBottomSheet, k77VarArr2[0])).setText(ixbVar.a.a(raiseHandActionBottomSheet.getContext()));
        n0c n0cVar = raiseHandActionBottomSheet.E0;
        mge mgeVar = ixbVar.b;
        if (mgeVar != null) {
            ((TextView) n0cVar.T0(raiseHandActionBottomSheet, k77VarArr2[1])).setText(mgeVar.a(raiseHandActionBottomSheet.getContext()));
        }
        ((TextView) n0cVar.T0(raiseHandActionBottomSheet, k77VarArr2[1])).setVisibility(mgeVar == null ? 8 : 0);
        return jue.a;
    }
}
