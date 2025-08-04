package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.coroutines.Continuation;
import one.me.pinbars.PinBarsWidget;

/* loaded from: classes2.dex */
public final class eva extends l5e implements o26 {
    public /* synthetic */ v49 X;
    public /* synthetic */ yva Y;
    public /* synthetic */ lue Z;
    public /* synthetic */ wc6 w0;
    public final /* synthetic */ PinBarsWidget x0;
    public final /* synthetic */ View y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eva(View view, Continuation continuation, PinBarsWidget pinBarsWidget) {
        super(5, continuation);
        this.x0 = pinBarsWidget;
        this.y0 = view;
    }

    @Override // defpackage.o26
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        PinBarsWidget pinBarsWidget = this.x0;
        eva evaVar = new eva(this.y0, (Continuation) obj5, pinBarsWidget);
        evaVar.X = (v49) obj;
        evaVar.Y = (yva) obj2;
        evaVar.Z = (lue) obj3;
        evaVar.w0 = (wc6) obj4;
        jue jueVar = jue.a;
        evaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        lue lueVar;
        lue lueVar2;
        wx3.H(obj);
        v49 v49Var = this.X;
        yva yvaVar = this.Y;
        lue lueVar3 = this.Z;
        wc6 wc6Var = this.w0;
        boolean z = yvaVar instanceof wva;
        Continuation continuation = null;
        View view = this.y0;
        PinBarsWidget pinBarsWidget = this.x0;
        if (z && (v49Var instanceof t49) && lueVar3 != null && (wc6Var instanceof vc6)) {
            if (pinBarsWidget.Z == null) {
                pue pueVar = new pue(pinBarsWidget.getContext());
                pueVar.setId(z7a.i);
                pueVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                pueVar.setOnAddContactClickListener(new uua(pinBarsWidget, 5));
                pueVar.setOnBlockContactClickListener(new uua(pinBarsWidget, 6));
                urd.B(new wua(3, continuation, i), pueVar);
                pinBarsWidget.Z = pueVar;
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                viewGroup.addView(pueVar, childCount < 0 ? childCount : 0);
            }
            oue oueVar = pinBarsWidget.l0().o;
            if (oueVar != null && (lueVar2 = (lue) oueVar.i.a.getValue()) != null) {
                long jM = ((lqc) ((f03) oueVar.g.getValue())).m();
                di3 di3Var = oueVar.b.a;
                di3Var.getClass();
                tic.a(new ci3(0, lueVar2.a, jM, di3Var), di3Var.m, null, new ak0(28), null);
            }
        } else {
            View viewFindViewById = view.findViewById(z7a.i);
            if (viewFindViewById != null) {
                int i = PinBarsWidget.x0;
                oue oueVar2 = pinBarsWidget.l0().o;
                if (oueVar2 != null && (lueVar = (lue) oueVar2.i.a.getValue()) != null) {
                    di3 di3Var2 = oueVar2.b.a;
                    di3Var2.getClass();
                    tic.a(new ci3(0, lueVar.a, 0L, di3Var2), di3Var2.m, null, new ak0(28), null);
                }
                ((ViewGroup) view).removeView(viewFindViewById);
                pinBarsWidget.Z = null;
            }
        }
        return jue.a;
    }
}
