package defpackage;

import android.content.Context;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import one.me.inviteactions.invitebyphone.InviteByPhoneScreen;

/* loaded from: classes.dex */
public final class i17 extends ConstraintLayout implements mhe {
    public final /* synthetic */ InviteByPhoneScreen K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i17(InviteByPhoneScreen inviteByPhoneScreen, Context context) {
        super(context);
        this.K0 = inviteByPhoneScreen;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        k77[] k77VarArr = InviteByPhoneScreen.F0;
        InviteByPhoneScreen inviteByPhoneScreen = this.K0;
        inviteByPhoneScreen.getClass();
        k77[] k77VarArr2 = InviteByPhoneScreen.F0;
        ((TextView) inviteByPhoneScreen.Y.T0(inviteByPhoneScreen, k77VarArr2[1])).setTextColor(pdaVar.getText().e);
        ((TextView) inviteByPhoneScreen.Z.T0(inviteByPhoneScreen, k77VarArr2[2])).setTextColor(pdaVar.getText().f);
        AppCompatTextView appCompatTextView = inviteByPhoneScreen.z0;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(pdaVar.getText().b);
        }
        inviteByPhoneScreen.n0().onThemeChanged(pdaVar);
        inviteByPhoneScreen.m0().e();
        ((nea) inviteByPhoneScreen.y0.T0(inviteByPhoneScreen, k77VarArr2[5])).onThemeChanged(pdaVar);
    }
}
