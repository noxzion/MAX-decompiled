package defpackage;

import android.widget.LinearLayout;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.profile.ProfileScreen;
import one.me.profileedit.ProfileEditScreen;
import one.me.sdk.arch.Widget;

/* loaded from: classes.dex */
public final /* synthetic */ class db1 implements em {
    public final /* synthetic */ int a;
    public final /* synthetic */ p85 b;
    public final /* synthetic */ Widget c;

    public /* synthetic */ db1(p85 p85Var, Widget widget, int i) {
        this.a = i;
        this.b = p85Var;
        this.c = widget;
    }

    @Override // defpackage.cm
    public final void U(fm fmVar, int i) {
        Widget widget = this.c;
        p85 p85Var = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallLinkInfoScreen.F0;
                float interpolation = p85Var.getInterpolation(Math.abs(i) / fmVar.getTotalScrollRange());
                k77[] k77VarArr2 = CallLinkInfoScreen.F0;
                CallLinkInfoScreen callLinkInfoScreen = (CallLinkInfoScreen) widget;
                ((LinearLayout) callLinkInfoScreen.Z.T0(callLinkInfoScreen, k77VarArr2[0])).setAlpha(1.0f - interpolation);
                ((nea) callLinkInfoScreen.x0.T0(callLinkInfoScreen, k77VarArr2[2])).setTitleAlpha(interpolation);
                break;
            case 1:
                k77[] k77VarArr3 = CallOpponentsListWidget.L0;
                float interpolation2 = p85Var.getInterpolation(Math.abs(i) / fmVar.getTotalScrollRange());
                float f = 1.0f - interpolation2;
                CallOpponentsListWidget callOpponentsListWidget = (CallOpponentsListWidget) widget;
                callOpponentsListWidget.m0().setAlpha(f);
                kjd.U(callOpponentsListWidget.m0(), f > 0.1f);
                callOpponentsListWidget.o0().setTitleAlpha(interpolation2);
                break;
            case 2:
                k77[] k77VarArr4 = ProfileEditScreen.C0;
                float interpolation3 = p85Var.getInterpolation(Math.abs(i) / fmVar.getTotalScrollRange());
                ProfileEditScreen profileEditScreen = (ProfileEditScreen) widget;
                ((LinearLayout) profileEditScreen.x0.T0(profileEditScreen, ProfileEditScreen.C0[3])).setAlpha(1.0f - interpolation3);
                profileEditScreen.l0().setTitleAlpha(interpolation3);
                break;
            default:
                k77[] k77VarArr5 = ProfileScreen.H0;
                float interpolation4 = p85Var.getInterpolation(Math.abs(i) / fmVar.getTotalScrollRange());
                ProfileScreen profileScreen = (ProfileScreen) widget;
                ((LinearLayout) profileScreen.w0.T0(profileScreen, ProfileScreen.H0[3])).setAlpha(1.0f - interpolation4);
                profileScreen.o0().setTitleAlpha(interpolation4);
                break;
        }
    }
}
