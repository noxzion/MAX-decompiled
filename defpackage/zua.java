package defpackage;

import android.graphics.Point;
import android.view.View;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.pinbars.PinBarsWidget;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes2.dex */
public final class zua extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PinBarsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zua(Continuation continuation, PinBarsWidget pinBarsWidget) {
        super(2, continuation);
        this.Y = pinBarsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zua zuaVar = (zua) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zuaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zua zuaVar = new zua(continuation, this.Y);
        zuaVar.X = obj;
        return zuaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jme jmeVar;
        wx3.H(obj);
        j40 j40Var = (j40) this.X;
        boolean zF = hhd.f(j40Var, h40.a);
        PinBarsWidget pinBarsWidget = this.Y;
        if (zF) {
            int i = PinBarsWidget.x0;
            jme jmeVar2 = pinBarsWidget.a;
            if (jmeVar2 != null) {
                jmeVar2.dismiss();
            }
            pinBarsWidget.a = null;
        } else {
            if (!(j40Var instanceof i40)) {
                throw new NoWhenBranchMatchedException();
            }
            mge mgeVar = ((i40) j40Var).a;
            y49 y49Var = pinBarsWidget.X;
            if (y49Var != null) {
                if (!y49Var.isLaidOut() || y49Var.isLayoutRequested()) {
                    y49Var.addOnLayoutChangeListener(new gva(y49Var, pinBarsWidget, (hge) mgeVar));
                } else {
                    int[] iArr = new int[2];
                    View tooltipAnchor = y49Var.getTooltipAnchor();
                    tooltipAnchor.getLocationOnScreen(iArr);
                    Point point = new Point(me4.p(18, dh4.c().getDisplayMetrics().density, (jjd.o(pinBarsWidget.getContext()) - iArr[0]) - (tooltipAnchor.getWidth() / 2)), tooltipAnchor.getHeight() + iArr[1]);
                    jme jmeVar3 = pinBarsWidget.a;
                    if (jmeVar3 != null && jmeVar3.isShowing() && (jmeVar = pinBarsWidget.a) != null) {
                        jmeVar.dismiss();
                    }
                    jme jmeVar4 = new jme(pinBarsWidget.getContext(), tooltipAnchor, yr3.z0, (s16) null, 1, 3, 8);
                    jmeVar4.d(mgeVar);
                    jmeVar4.e(point, 8388661, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
                    jmeVar4.setOnDismissListener(new am8(1, pinBarsWidget));
                    pinBarsWidget.a = jmeVar4;
                }
            }
        }
        return jue.a;
    }
}
