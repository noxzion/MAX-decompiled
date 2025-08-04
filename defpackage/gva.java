package defpackage;

import android.graphics.Point;
import android.view.View;
import one.me.pinbars.PinBarsWidget;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes2.dex */
public final class gva implements View.OnLayoutChangeListener {
    public final /* synthetic */ y49 a;
    public final /* synthetic */ PinBarsWidget b;
    public final /* synthetic */ mge c;

    public gva(y49 y49Var, PinBarsWidget pinBarsWidget, hge hgeVar) {
        this.a = y49Var;
        this.b = pinBarsWidget;
        this.c = hgeVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        jme jmeVar;
        view.removeOnLayoutChangeListener(this);
        int[] iArr = new int[2];
        View tooltipAnchor = this.a.getTooltipAnchor();
        tooltipAnchor.getLocationOnScreen(iArr);
        PinBarsWidget pinBarsWidget = this.b;
        Point point = new Point(me4.p(18, dh4.c().getDisplayMetrics().density, (jjd.o(pinBarsWidget.getContext()) - iArr[0]) - (tooltipAnchor.getWidth() / 2)), tooltipAnchor.getHeight() + iArr[1]);
        jme jmeVar2 = pinBarsWidget.a;
        if (jmeVar2 != null && jmeVar2.isShowing() && (jmeVar = pinBarsWidget.a) != null) {
            jmeVar.dismiss();
        }
        jme jmeVar3 = new jme(pinBarsWidget.getContext(), tooltipAnchor, yr3.z0, (s16) null, 1, 3, 8);
        jmeVar3.d(this.c);
        jmeVar3.e(point, 8388661, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
        jmeVar3.setOnDismissListener(new am8(1, pinBarsWidget));
        pinBarsWidget.a = jmeVar3;
    }
}
