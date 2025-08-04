package defpackage;

import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class cd1 extends chd {
    public final pm1 J0;
    public final sm1 K0;

    public cd1(FrameLayout frameLayout, pm1 pm1Var) {
        super(frameLayout);
        this.J0 = pm1Var;
        this.K0 = (sm1) frameLayout.findViewById(uob.call_opponent);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        s91 s91Var = (s91) pg7Var;
        CharSequence charSequence = s91Var.c;
        String str = s91Var.o;
        sm1 sm1Var = this.K0;
        sm1Var.K(str, charSequence);
        sm1Var.G(s91Var.w0);
        sm1Var.I(s91Var.Y);
        sm1Var.setAvatar(s91Var.X);
        sm1Var.setRaiseHand(s91Var.z0);
        sm1Var.setOpponentVideo(s91Var.D0);
        sm1Var.setButtonAction(s91Var.E0);
        sm1Var.l1 = s91Var.a;
        sm1Var.f1 = this.J0;
    }
}
