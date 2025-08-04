package defpackage;

import android.view.View;
import android.view.ViewGroup;
import kotlin.coroutines.Continuation;
import one.me.pinbars.PinBarsWidget;

/* loaded from: classes2.dex */
public final class bva extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PinBarsWidget Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bva(View view, Continuation continuation, PinBarsWidget pinBarsWidget) {
        super(2, continuation);
        this.Y = pinBarsWidget;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        bva bvaVar = (bva) n((yva) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        bvaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bva bvaVar = new bva(this.Z, continuation, this.Y);
        bvaVar.X = obj;
        return bvaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        yva yvaVar = (yva) this.X;
        ViewGroup viewGroup = (ViewGroup) this.Z;
        int i = PinBarsWidget.x0;
        PinBarsWidget pinBarsWidget = this.Y;
        pinBarsWidget.getClass();
        Continuation continuation = null;
        if (yvaVar instanceof xva) {
            if (pinBarsWidget.Y == null) {
                c8a c8aVar = new c8a(pinBarsWidget.getContext());
                c8aVar.setId(z7a.f);
                c8aVar.setCloseBtnClickListener(new uua(pinBarsWidget, i));
                c8aVar.setOnClickListener(new uua(pinBarsWidget, 1));
                urd.B(new z9(3, continuation, 29), c8aVar);
                pinBarsWidget.Y = c8aVar;
                int childCount = viewGroup.getChildCount();
                viewGroup.addView(c8aVar, childCount < 0 ? childCount : 0);
            }
            c8a c8aVar2 = pinBarsWidget.Y;
            if (c8aVar2 != null) {
                xva xvaVar = (xva) yvaVar;
                CharSequence charSequenceA = xvaVar.b.a(pinBarsWidget.getContext());
                if (charSequenceA == null) {
                    charSequenceA = "";
                }
                c8aVar2.setSubtitle(charSequenceA);
                c8aVar2.setCloseButtonVisibility(xvaVar.c);
            }
        } else {
            viewGroup.removeView(viewGroup.findViewById(z7a.f));
            pinBarsWidget.Y = null;
        }
        return jue.a;
    }
}
