package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.pinbars.PinBarsWidget;

/* loaded from: classes2.dex */
public final class cva extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PinBarsWidget Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cva(View view, Continuation continuation, PinBarsWidget pinBarsWidget) {
        super(2, continuation);
        this.Y = pinBarsWidget;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cva cvaVar = (cva) n((v49) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cvaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cva cvaVar = new cva(this.Z, continuation, this.Y);
        cvaVar.X = obj;
        return cvaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        x49 x49Var;
        int i = 3;
        int i2 = 2;
        wx3.H(obj);
        v49 v49Var = (v49) this.X;
        ViewGroup viewGroup = (ViewGroup) this.Z;
        int i3 = PinBarsWidget.x0;
        PinBarsWidget pinBarsWidget = this.Y;
        pinBarsWidget.getClass();
        Continuation continuation = null;
        if (v49Var instanceof u49) {
            if (pinBarsWidget.X == null) {
                y49 y49Var = new y49(pinBarsWidget.getContext(), null);
                y49Var.setId(z7a.g);
                y49Var.setOnCloseClickListener(new uua(pinBarsWidget, i2));
                y49Var.setOnPlaybackSpeedClick(new e98(18, pinBarsWidget));
                y49Var.setOnPlaybackClickListener(new uua(pinBarsWidget, i));
                a24.Z(y49Var, 300L, new uua(pinBarsWidget, 4));
                y49Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                urd.B(new z9(i, continuation, 28), y49Var);
                pinBarsWidget.X = y49Var;
                int childCount = viewGroup.getChildCount();
                if (1 <= childCount) {
                    childCount = 1;
                }
                viewGroup.addView(y49Var, childCount);
            }
            y49 y49Var2 = pinBarsWidget.X;
            if (y49Var2 != null) {
                u49 u49Var = (u49) v49Var;
                y49Var2.setIsPlaying(u49Var.d);
                y49Var2.setTitle(u49Var.a.a(y49Var2.getContext()));
                y49Var2.setSubtitle(u49Var.b.a(y49Var2.getContext()));
                int iOrdinal = u49Var.c.ordinal();
                if (iOrdinal == 0) {
                    x49Var = x49.a;
                } else if (iOrdinal == 1) {
                    x49Var = x49.b;
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    x49Var = x49.c;
                }
                y49Var2.setPlaybackSpeed(x49Var);
                y49Var2.setProgress(((Number) pinBarsWidget.l0().C0.a.getValue()).floatValue());
            }
        } else {
            viewGroup.removeView(viewGroup.findViewById(z7a.g));
            pinBarsWidget.X = null;
        }
        return jue.a;
    }
}
