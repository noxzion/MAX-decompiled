package one.me.calls.ui.bottomsheet.raisehand;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a06;
import defpackage.a24;
import defpackage.bf3;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.exb;
import defpackage.ez3;
import defpackage.fe2;
import defpackage.fxb;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.inc;
import defpackage.jjd;
import defpackage.k77;
import defpackage.khb;
import defpackage.le1;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nte;
import defpackage.o1a;
import defpackage.pda;
import defpackage.qda;
import defpackage.r1a;
import defpackage.s0a;
import defpackage.t97;
import defpackage.u0a;
import defpackage.v0a;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.x54;
import defpackage.yq4;
import kotlin.Metadata;
import one.me.calls.ui.bottomsheet.raisehand.RaiseHandActionBottomSheet;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/calls/ui/bottomsheet/raisehand/RaiseHandActionBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "Lle1;", "opponentId", "(Ljava/lang/String;Lle1;Lx54;)V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class RaiseHandActionBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] F0;
    public final t97 C0;
    public final n0c D0;
    public final n0c E0;

    static {
        khb khbVar = new khb(RaiseHandActionBottomSheet.class, "titleView", "getTitleView()Landroid/widget/TextView;", 0);
        n7c n7cVar = m7c.a;
        F0 = new k77[]{khbVar, wn6.e(n7cVar, RaiseHandActionBottomSheet.class, "subtitleView", "getSubtitleView()Landroid/widget/TextView;", 0), wn6.f(RaiseHandActionBottomSheet.class, "positiveBtn", "getPositiveBtn()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(RaiseHandActionBottomSheet.class, "negativeBtn", "getNegativeBtn()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar)};
    }

    public RaiseHandActionBottomSheet(String str, le1 le1Var, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str)), new wia("opponent_id", le1Var)));
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(((fxb) this.C0.getValue()).o, new exb(this, null), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final pda p0() {
        return qda.a;
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        TextView textView = new TextView(constraintLayout.getContext());
        textView.setId(o1a.Y0);
        nte.c.b(textView, yq4.b);
        qda qdaVar = qda.a;
        textView.setTextColor(-855638017);
        textView.setGravity(17);
        float f = 24;
        textView.setPadding(0, a24.X(dh4.c().getDisplayMetrics().density * f), 0, 0);
        TextView textView2 = new TextView(constraintLayout.getContext());
        textView2.setId(o1a.X0);
        nte.o.b(textView2, yq4.b);
        textView2.setTextColor(1895825407);
        textView2.setGravity(17);
        OneMeButton oneMeButton = new OneMeButton(constraintLayout.getContext(), null);
        oneMeButton.setId(o1a.V0);
        s0a s0aVar = s0a.c;
        oneMeButton.setAppearance(s0aVar);
        v0a v0aVar = v0a.c;
        oneMeButton.setSize(v0aVar);
        oneMeButton.setMode(u0a.b);
        oneMeButton.setCustomTheme(qdaVar);
        oneMeButton.setText(r1a.h1);
        final int i = 0;
        a24.Z(oneMeButton, 300L, new View.OnClickListener(this) { // from class: dxb
            public final /* synthetic */ RaiseHandActionBottomSheet b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RaiseHandActionBottomSheet raiseHandActionBottomSheet = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = RaiseHandActionBottomSheet.F0;
                        raiseHandActionBottomSheet.r0(true);
                        break;
                    default:
                        k77[] k77VarArr2 = RaiseHandActionBottomSheet.F0;
                        fxb fxbVar = (fxb) raiseHandActionBottomSheet.C0.getValue();
                        po1 po1Var = fxbVar.c;
                        le1 id = po1Var.d().a.getId();
                        le1 le1Var = fxbVar.b;
                        boolean zF = hhd.f(le1Var, id);
                        vx0 vx0Var = po1Var.l;
                        if (zF) {
                            py0 py0Var = (py0) vx0Var;
                            ParticipantStatesManager participantStatesManagerF = py0Var.f();
                            if (participantStatesManagerF != null) {
                                participantStatesManagerF.setOwnHandRaised(false);
                            }
                            py0Var.x0.set(false);
                        } else {
                            py0 py0Var2 = (py0) vx0Var;
                            ParticipantStatesManager participantStatesManagerF2 = py0Var2.f();
                            if (participantStatesManagerF2 != null) {
                                participantStatesManagerF2.lowerHandParticipant(xja.d(le1Var));
                            }
                            py0Var2.C0.g(hb.a);
                        }
                        raiseHandActionBottomSheet.r0(true);
                        break;
                }
            }
        });
        OneMeButton oneMeButton2 = new OneMeButton(constraintLayout.getContext(), null);
        oneMeButton2.setId(o1a.W0);
        oneMeButton2.setAppearance(s0aVar);
        oneMeButton2.setSize(v0aVar);
        oneMeButton2.setMode(u0a.a);
        oneMeButton2.setCustomTheme(qdaVar);
        oneMeButton2.setText(r1a.i1);
        final int i2 = 1;
        a24.Z(oneMeButton2, 300L, new View.OnClickListener(this) { // from class: dxb
            public final /* synthetic */ RaiseHandActionBottomSheet b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RaiseHandActionBottomSheet raiseHandActionBottomSheet = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = RaiseHandActionBottomSheet.F0;
                        raiseHandActionBottomSheet.r0(true);
                        break;
                    default:
                        k77[] k77VarArr2 = RaiseHandActionBottomSheet.F0;
                        fxb fxbVar = (fxb) raiseHandActionBottomSheet.C0.getValue();
                        po1 po1Var = fxbVar.c;
                        le1 id = po1Var.d().a.getId();
                        le1 le1Var = fxbVar.b;
                        boolean zF = hhd.f(le1Var, id);
                        vx0 vx0Var = po1Var.l;
                        if (zF) {
                            py0 py0Var = (py0) vx0Var;
                            ParticipantStatesManager participantStatesManagerF = py0Var.f();
                            if (participantStatesManagerF != null) {
                                participantStatesManagerF.setOwnHandRaised(false);
                            }
                            py0Var.x0.set(false);
                        } else {
                            py0 py0Var2 = (py0) vx0Var;
                            ParticipantStatesManager participantStatesManagerF2 = py0Var2.f();
                            if (participantStatesManagerF2 != null) {
                                participantStatesManagerF2.lowerHandParticipant(xja.d(le1Var));
                            }
                            py0Var2.C0.g(hb.a);
                        }
                        raiseHandActionBottomSheet.r0(true);
                        break;
                }
            }
        });
        constraintLayout.addView(textView, -1, -2);
        constraintLayout.addView(textView2, -1, -2);
        constraintLayout.addView(oneMeButton2, 0, -2);
        constraintLayout.addView(oneMeButton, 0, -2);
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = textView.getId();
        bf3VarP.d(id, 3, 0, 3);
        hr1.q(16, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id, 4));
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 4, textView2.getId(), 3);
        bf3VarP.g(id).d.W = 2;
        int id2 = textView2.getId();
        bf3VarP.d(id2, 3, textView.getId(), 4);
        float f2 = 4;
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id2, 4));
        bf3VarP.d(id2, 7, 0, 7);
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 4, oneMeButton2.getId(), 3);
        int id3 = oneMeButton2.getId();
        bf3VarP.d(id3, 3, textView2.getId(), 4);
        new hw9(bf3VarP, 3, id3, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id3, 7, oneMeButton.getId(), 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 4, 0, 3);
        int id4 = oneMeButton.getId();
        bf3VarP.d(id4, 3, oneMeButton2.getId(), 3);
        bf3VarP.d(id4, 7, 0, 7);
        bf3VarP.d(id4, 6, oneMeButton2.getId(), 7);
        new hw9(bf3VarP, 6, id4, 4).e(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id4, 4, oneMeButton2.getId(), 4);
        bf3VarP.a(constraintLayout);
        return constraintLayout;
    }

    public RaiseHandActionBottomSheet(Bundle bundle) {
        super(bundle);
        this.C0 = createViewModelLazy(fxb.class, new wq9(19, new fe2(bundle, 8)));
        this.D0 = viewBinding(o1a.Y0);
        this.E0 = viewBinding(o1a.X0);
        viewBinding(o1a.W0);
        viewBinding(o1a.V0);
    }
}
