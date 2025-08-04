package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import one.me.calls.ui.bottomsheet.previewjoinlink.CallJoinLinkPreviewWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final /* synthetic */ class ha1 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallJoinLinkPreviewWidget b;

    public /* synthetic */ ha1(CallJoinLinkPreviewWidget callJoinLinkPreviewWidget, int i) {
        this.a = i;
        this.b = callJoinLinkPreviewWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        final int i = 1;
        final int i2 = 0;
        yfc yfcVar = yfc.a;
        final CallJoinLinkPreviewWidget callJoinLinkPreviewWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallJoinLinkPreviewWidget.F0;
                return new we1(new r7e(new ha1(callJoinLinkPreviewWidget, 4)), new jrf(callJoinLinkPreviewWidget, 0));
            case 1:
                k77[] k77VarArr2 = CallJoinLinkPreviewWidget.F0;
                OneMeButton oneMeButton = new OneMeButton(callJoinLinkPreviewWidget.getContext(), null);
                oneMeButton.setId(View.generateViewId());
                oneMeButton.setText(r1a.b0);
                oneMeButton.setCustomTheme(qda.a);
                oneMeButton.setMode(u0a.a);
                oneMeButton.setSize(v0a.c);
                oneMeButton.setAppearance(s0a.o);
                a24.Z(oneMeButton, 300L, new View.OnClickListener() { // from class: ja1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CallJoinLinkPreviewWidget callJoinLinkPreviewWidget2 = callJoinLinkPreviewWidget;
                        switch (i) {
                            case 0:
                                k77[] k77VarArr3 = CallJoinLinkPreviewWidget.F0;
                                callJoinLinkPreviewWidget2.q0();
                                break;
                            default:
                                k77[] k77VarArr4 = CallJoinLinkPreviewWidget.F0;
                                ga1 ga1VarP0 = callJoinLinkPreviewWidget2.p0();
                                y91 y91Var = (y91) ga1VarP0.B0.getValue();
                                hy7 hy7Var = y91Var.c;
                                hy7 hy7Var2 = hy7.b;
                                taf.o(ga1VarP0.E0, new o81(ga1VarP0.b, hy7Var == hy7Var2, y91Var.b == hy7Var2, y91Var.d));
                                break;
                        }
                    }
                });
                return oneMeButton;
            case 2:
                k77[] k77VarArr3 = CallJoinLinkPreviewWidget.F0;
                return gq3.b(callJoinLinkPreviewWidget.getContext(), n1a.X);
            case 3:
                k77[] k77VarArr4 = CallJoinLinkPreviewWidget.F0;
                return gq3.b(callJoinLinkPreviewWidget.getContext(), n1a.Y);
            case 4:
                k77[] k77VarArr5 = CallJoinLinkPreviewWidget.F0;
                return callJoinLinkPreviewWidget.getRouter();
            case 5:
                k77[] k77VarArr6 = CallJoinLinkPreviewWidget.F0;
                return gq3.b(callJoinLinkPreviewWidget.getContext(), n1a.A0);
            case 6:
                k77[] k77VarArr7 = CallJoinLinkPreviewWidget.F0;
                return gq3.b(callJoinLinkPreviewWidget.getContext(), n1a.C0);
            case 7:
                k77[] k77VarArr8 = CallJoinLinkPreviewWidget.F0;
                TextView textView = new TextView(callJoinLinkPreviewWidget.getContext());
                textView.setId(o1a.a0);
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity(17);
                textView.setText(r1a.c0);
                nte.i.b(textView, yq4.b);
                textView.setTextColor(-855638017);
                return textView;
            case 8:
                k77[] k77VarArr9 = CallJoinLinkPreviewWidget.F0;
                dgc dgcVar = new dgc(callJoinLinkPreviewWidget.getContext(), null);
                dgcVar.setId(o1a.Y);
                dgcVar.setContentDescription(dgcVar.getContext().getString(r1a.F));
                dgcVar.y(n1a.E, -855638017);
                a24.Z(dgcVar, 300L, new View.OnClickListener() { // from class: ja1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CallJoinLinkPreviewWidget callJoinLinkPreviewWidget2 = callJoinLinkPreviewWidget;
                        switch (i2) {
                            case 0:
                                k77[] k77VarArr32 = CallJoinLinkPreviewWidget.F0;
                                callJoinLinkPreviewWidget2.q0();
                                break;
                            default:
                                k77[] k77VarArr42 = CallJoinLinkPreviewWidget.F0;
                                ga1 ga1VarP0 = callJoinLinkPreviewWidget2.p0();
                                y91 y91Var = (y91) ga1VarP0.B0.getValue();
                                hy7 hy7Var = y91Var.c;
                                hy7 hy7Var2 = hy7.b;
                                taf.o(ga1VarP0.E0, new o81(ga1VarP0.b, hy7Var == hy7Var2, y91Var.b == hy7Var2, y91Var.d));
                                break;
                        }
                    }
                });
                float f = 40;
                dgcVar.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                dgcVar.setButtonPadding(a24.X(3 * dh4.c().getDisplayMetrics().density));
                dgcVar.setMode(yfcVar);
                return dgcVar;
            case 9:
                k77[] k77VarArr10 = CallJoinLinkPreviewWidget.F0;
                jca jcaVar = new jca(callJoinLinkPreviewWidget.getContext());
                jcaVar.setId(o1a.Z);
                jcaVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                return jcaVar;
            case 10:
                k77[] k77VarArr11 = CallJoinLinkPreviewWidget.F0;
                dgc dgcVar2 = new dgc(callJoinLinkPreviewWidget.getContext(), null);
                dgcVar2.setId(o1a.b0);
                dgcVar2.setAccessibility(Integer.valueOf(r1a.a0));
                dgcVar2.setTextColor(-855638017);
                dgcVar2.setListener(new agc() { // from class: ia1
                    @Override // defpackage.agc
                    public final void b() {
                        hy7 hy7Var = hy7.b;
                        CallJoinLinkPreviewWidget callJoinLinkPreviewWidget2 = callJoinLinkPreviewWidget;
                        switch (i2) {
                            case 0:
                                k77[] k77VarArr12 = CallJoinLinkPreviewWidget.F0;
                                callJoinLinkPreviewWidget2.p0().r(!(((y91) callJoinLinkPreviewWidget2.p0().B0.getValue()).b == hy7Var));
                                break;
                            default:
                                k77[] k77VarArr13 = CallJoinLinkPreviewWidget.F0;
                                callJoinLinkPreviewWidget2.p0().s(!(((y91) callJoinLinkPreviewWidget2.p0().B0.getValue()).c == hy7Var));
                                break;
                        }
                    }
                });
                dgcVar2.setMode(yfcVar);
                dgcVar2.y(n1a.W, -855638017);
                float f2 = 54;
                dgcVar2.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                dgcVar2.setButtonPadding(a24.X(5 * dh4.c().getDisplayMetrics().density));
                return dgcVar2;
            default:
                k77[] k77VarArr12 = CallJoinLinkPreviewWidget.F0;
                dgc dgcVar3 = new dgc(callJoinLinkPreviewWidget.getContext(), null);
                dgcVar3.setId(o1a.e0);
                dgcVar3.y(n1a.z0, -855638017);
                dgcVar3.setAccessibility(Integer.valueOf(r1a.d0));
                dgcVar3.setTextColor(-855638017);
                dgcVar3.setMode(yfcVar);
                dgcVar3.setListener(new agc() { // from class: ia1
                    @Override // defpackage.agc
                    public final void b() {
                        hy7 hy7Var = hy7.b;
                        CallJoinLinkPreviewWidget callJoinLinkPreviewWidget2 = callJoinLinkPreviewWidget;
                        switch (i) {
                            case 0:
                                k77[] k77VarArr122 = CallJoinLinkPreviewWidget.F0;
                                callJoinLinkPreviewWidget2.p0().r(!(((y91) callJoinLinkPreviewWidget2.p0().B0.getValue()).b == hy7Var));
                                break;
                            default:
                                k77[] k77VarArr13 = CallJoinLinkPreviewWidget.F0;
                                callJoinLinkPreviewWidget2.p0().s(!(((y91) callJoinLinkPreviewWidget2.p0().B0.getValue()).c == hy7Var));
                                break;
                        }
                    }
                });
                float f3 = 54;
                dgcVar3.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                dgcVar3.setButtonPadding(a24.X(5 * dh4.c().getDisplayMetrics().density));
                return dgcVar3;
        }
    }
}
