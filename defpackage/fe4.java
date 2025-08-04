package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class fe4 extends w9b {
    public fe4(Context context) {
        OneMeButton oneMeButton = new OneMeButton(context, null);
        super(oneMeButton);
        oneMeButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        oneMeButton.setGravity(17);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.c);
        oneMeButton.setAppearance(s0a.b);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        View view = this.a;
        ((OneMeButton) view).setText(((ge4) pg7Var).a.a(view.getContext()));
    }
}
