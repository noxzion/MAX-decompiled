package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class ed1 extends jgd {
    public final raf X;
    public final Executor Y;
    public final dd1 Z;
    public final s16 w0;
    public final s16 x0;
    public final s16 y0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ed1(raf rafVar, dd1 dd1Var, s16 s16Var, dk1 dk1Var, s51 s51Var, int i) {
        ExecutorService executorServiceA = nqc.a.p().a();
        dk1Var = (i & 16) != 0 ? null : dk1Var;
        s51Var = (i & 32) != 0 ? null : s51Var;
        super(executorServiceA);
        this.X = rafVar;
        this.Y = executorServiceA;
        this.Z = dd1Var;
        this.w0 = s16Var;
        this.x0 = dk1Var;
        this.y0 = s51Var;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public final void r(chd chdVar, int i) {
        s(chdVar, i, hw4.a);
    }

    @Override // defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void s(chd chdVar, int i, List list) {
        s16 s16Var;
        if ((chdVar instanceof cd1 ? (cd1) chdVar : null) != null) {
            if (this.X != raf.c) {
                ((cd1) chdVar).K0.setMode(qm1.b);
            } else if (j() == 1 && (s16Var = this.y0) != null && ((Number) s16Var.invoke()).intValue() == 0) {
                ((cd1) chdVar).K0.setMode(qm1.X);
            } else {
                ((cd1) chdVar).K0.setMode(qm1.a);
            }
        }
        int iK = K();
        View view = chdVar.a;
        if (view.getWidth() != iK || view.getHeight() != iK) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = iK;
            layoutParams.height = iK;
            view.setLayoutParams(layoutParams);
        }
        mu muVar = this.o;
        if (((v91) muVar.f.get(i)).getL0() != 1) {
            chdVar.A((pg7) muVar.f.get(i));
            return;
        }
        if (list.isEmpty()) {
            chdVar.A((pg7) muVar.f.get(i));
            return;
        }
        cd1 cd1Var = (cd1) chdVar;
        rg5 rg5Var = new rg5(myc.L(new xi5(new es(2, list), new o8(28), oyc.a), x51.o));
        while (rg5Var.hasNext()) {
            r91 r91Var = (r91) rg5Var.next();
            boolean z = r91Var instanceof n91;
            sm1 sm1Var = cd1Var.K0;
            if (z) {
                n91 n91Var = (n91) r91Var;
                sm1Var.K(n91Var.b, n91Var.a);
            } else if (r91Var instanceof o91) {
                sm1Var.setRaiseHand(((o91) r91Var).a);
            } else if (r91Var instanceof m91) {
                sm1Var.G(((m91) r91Var).a);
            } else if (r91Var instanceof p91) {
                sm1Var.I(((p91) r91Var).a);
            } else if (r91Var instanceof k91) {
                sm1Var.setAvatar(((k91) r91Var).a);
            } else if (r91Var instanceof l91) {
                sm1Var.setButtonAction(((l91) r91Var).a);
            } else {
                if (!(r91Var instanceof q91)) {
                    throw new NoWhenBranchMatchedException();
                }
                sm1Var.setOpponentVideo(((q91) r91Var).a);
            }
        }
    }

    public final int K() {
        int iOrdinal = this.X.ordinal();
        if (iOrdinal == 0) {
            return a24.X(96 * dh4.c().getDisplayMetrics().density);
        }
        if (iOrdinal == 1) {
            return a24.X(0 * dh4.c().getDisplayMetrics().density);
        }
        if (iOrdinal == 2) {
            return -1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        return ((v91) this.o.f.get(i)).getL0();
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int iK = K();
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(iK, iK));
        qda qdaVar = qda.a;
        dd1 dd1Var = this.Z;
        if (i == 2) {
            Context context = viewGroup.getContext();
            j91 j91Var = new j91(context, null);
            j91Var.setOrientation(1);
            j91Var.setBackgroundColor(-14803164);
            kjd.J(j91Var, dh4.c().getDisplayMetrics().density * 20.0f);
            float f = 28;
            float f2 = 16;
            j91Var.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f2));
            AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
            appCompatImageView.setId(View.generateViewId());
            j91Var.setGravity(17);
            appCompatImageView.setImageResource(cnb.ic_invite_opponents_43);
            appCompatImageView.setImageTintList(ColorStateList.valueOf(-855638017));
            AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
            appCompatTextView.setId(View.generateViewId());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            float f3 = 0;
            float f4 = 4;
            layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4));
            appCompatTextView.setLayoutParams(layoutParams);
            appCompatTextView.setGravity(17);
            nte.j.b(appCompatTextView, yq4.b);
            appCompatTextView.setTextColor(-855638017);
            appCompatTextView.setText(ftb.call_item_invite_opponent_preview_title);
            AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
            appCompatTextView2.setId(View.generateViewId());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f4 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f2));
            appCompatTextView2.setLayoutParams(layoutParams2);
            appCompatTextView2.setGravity(17);
            nte.m.b(appCompatTextView2, yq4.b);
            appCompatTextView2.setTextColor(1895825407);
            appCompatTextView2.setText(ftb.call_item_invite_opponent_preview_description);
            OneMeButton oneMeButton = new OneMeButton(context, null);
            oneMeButton.setId(View.generateViewId());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(8 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
            oneMeButton.setLayoutParams(layoutParams3);
            oneMeButton.setMode(u0a.b);
            oneMeButton.setSize(v0a.b);
            oneMeButton.setAppearance(s0a.a);
            oneMeButton.setText(ftb.call_item_invite_opponent_preview_button_share);
            a24.Z(oneMeButton, 300L, new d5(10, j91Var));
            oneMeButton.setCustomTheme(qdaVar);
            float f5 = 38;
            j91Var.addView(appCompatImageView, a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(f5 * dh4.c().getDisplayMetrics().density));
            j91Var.addView(appCompatTextView);
            j91Var.addView(appCompatTextView2);
            j91Var.addView(oneMeButton);
            j91Var.setId(uob.call_invite_opponent_preview);
            j91Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            frameLayout.addView(j91Var);
            return new bd1(frameLayout, (i91) dd1Var);
        }
        if (i != 3) {
            if (i == 4) {
                View in1Var = new in1(viewGroup.getContext());
                in1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                frameLayout.addView(in1Var);
                return new rx0(frameLayout, 4);
            }
            sm1 sm1Var = new sm1(viewGroup.getContext(), null);
            sm1Var.setId(uob.call_opponent);
            int iOrdinal = this.X.ordinal();
            qm1 qm1Var = qm1.b;
            if (iOrdinal != 0 && iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                qm1Var = qm1.a;
            }
            sm1Var.setMode(qm1Var);
            sm1Var.setCustomTheme(qdaVar);
            sm1Var.setCallSpeakerMediator(this.x0);
            sm1Var.setVideoLayoutUpdatesControllerProvider(this.w0);
            frameLayout.addView(sm1Var, -1, -1);
            return new cd1(frameLayout, dd1Var);
        }
        Context context2 = viewGroup.getContext();
        final rj1 rj1Var = new rj1(context2, null);
        rj1Var.setBackgroundColor(-14342611);
        kjd.J(rj1Var, dh4.c().getDisplayMetrics().density * 20.0f);
        AppCompatTextView appCompatTextView3 = new AppCompatTextView(context2, null);
        appCompatTextView3.setId(o1a.X);
        appCompatTextView3.setLayoutParams(new re3(-1, -2));
        appCompatTextView3.setGravity(17);
        nte.b.b(appCompatTextView3, yq4.b);
        appCompatTextView3.setTextColor(-855638017);
        appCompatTextView3.setText(ftb.call_item_join_by_link_preview_title);
        dgc dgcVar = new dgc(context2, null);
        dgcVar.setId(o1a.T);
        dgcVar.y(n1a.D, -1);
        dgcVar.setAccessibility(Integer.valueOf(r1a.F));
        dgcVar.setMode(yfc.X);
        float f6 = 32;
        dgcVar.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f6), a24.X(f6 * dh4.c().getDisplayMetrics().density)));
        dgcVar.setButtonPadding(a24.X(3 * dh4.c().getDisplayMetrics().density));
        final int i2 = 0;
        a24.Z(dgcVar, 300L, new View.OnClickListener() { // from class: pj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        qj1 qj1Var = rj1Var.K0;
                        if (qj1Var != null) {
                            qj1Var.h();
                            break;
                        }
                        break;
                    case 1:
                        qj1 qj1Var2 = rj1Var.K0;
                        if (qj1Var2 != null) {
                            qj1Var2.d();
                            break;
                        }
                        break;
                    case 2:
                        qj1 qj1Var3 = rj1Var.K0;
                        if (qj1Var3 != null) {
                            qj1Var3.c();
                            break;
                        }
                        break;
                    default:
                        qj1 qj1Var4 = rj1Var.K0;
                        if (qj1Var4 != null) {
                            qj1Var4.l();
                            break;
                        }
                        break;
                }
            }
        });
        dgc dgcVar2 = new dgc(context2, null);
        dgcVar2.setId(o1a.U);
        yfc yfcVar = yfc.a;
        dgcVar2.setMode(yfcVar);
        float f7 = 56;
        dgcVar2.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f7), a24.X(dh4.c().getDisplayMetrics().density * f7)));
        float f8 = 6;
        dgcVar2.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f8));
        dgcVar2.y(n1a.G, -855638017);
        int i3 = r1a.T;
        dgcVar2.setTitle(new hge(i3));
        dgcVar2.setAccessibility(Integer.valueOf(i3));
        final int i4 = 1;
        a24.Z(dgcVar2, 300L, new View.OnClickListener() { // from class: pj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        qj1 qj1Var = rj1Var.K0;
                        if (qj1Var != null) {
                            qj1Var.h();
                            break;
                        }
                        break;
                    case 1:
                        qj1 qj1Var2 = rj1Var.K0;
                        if (qj1Var2 != null) {
                            qj1Var2.d();
                            break;
                        }
                        break;
                    case 2:
                        qj1 qj1Var3 = rj1Var.K0;
                        if (qj1Var3 != null) {
                            qj1Var3.c();
                            break;
                        }
                        break;
                    default:
                        qj1 qj1Var4 = rj1Var.K0;
                        if (qj1Var4 != null) {
                            qj1Var4.l();
                            break;
                        }
                        break;
                }
            }
        });
        dgc dgcVar3 = new dgc(context2, null);
        dgcVar3.setId(o1a.W);
        dgcVar3.setMode(yfcVar);
        dgcVar3.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f7), a24.X(dh4.c().getDisplayMetrics().density * f7)));
        dgcVar3.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f8));
        dgcVar3.y(n1a.o0, -855638017);
        int i5 = r1a.V;
        dgcVar3.setTitle(new hge(i5));
        dgcVar3.setAccessibility(Integer.valueOf(i5));
        final int i6 = 2;
        a24.Z(dgcVar3, 300L, new View.OnClickListener() { // from class: pj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        qj1 qj1Var = rj1Var.K0;
                        if (qj1Var != null) {
                            qj1Var.h();
                            break;
                        }
                        break;
                    case 1:
                        qj1 qj1Var2 = rj1Var.K0;
                        if (qj1Var2 != null) {
                            qj1Var2.d();
                            break;
                        }
                        break;
                    case 2:
                        qj1 qj1Var3 = rj1Var.K0;
                        if (qj1Var3 != null) {
                            qj1Var3.c();
                            break;
                        }
                        break;
                    default:
                        qj1 qj1Var4 = rj1Var.K0;
                        if (qj1Var4 != null) {
                            qj1Var4.l();
                            break;
                        }
                        break;
                }
            }
        });
        dgc dgcVar4 = new dgc(context2, null);
        dgcVar4.setId(o1a.V);
        dgcVar4.setMode(yfcVar);
        dgcVar4.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f7), a24.X(f7 * dh4.c().getDisplayMetrics().density)));
        dgcVar4.setButtonPadding(a24.X(f8 * dh4.c().getDisplayMetrics().density));
        dgcVar4.y(n1a.m0, -855638017);
        int i7 = r1a.U;
        dgcVar4.setTitle(new hge(i7));
        dgcVar4.setAccessibility(Integer.valueOf(i7));
        final int i8 = 3;
        a24.Z(dgcVar4, 300L, new View.OnClickListener() { // from class: pj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i8) {
                    case 0:
                        qj1 qj1Var = rj1Var.K0;
                        if (qj1Var != null) {
                            qj1Var.h();
                            break;
                        }
                        break;
                    case 1:
                        qj1 qj1Var2 = rj1Var.K0;
                        if (qj1Var2 != null) {
                            qj1Var2.d();
                            break;
                        }
                        break;
                    case 2:
                        qj1 qj1Var3 = rj1Var.K0;
                        if (qj1Var3 != null) {
                            qj1Var3.c();
                            break;
                        }
                        break;
                    default:
                        qj1 qj1Var4 = rj1Var.K0;
                        if (qj1Var4 != null) {
                            qj1Var4.l();
                            break;
                        }
                        break;
                }
            }
        });
        rj1Var.addView(appCompatTextView3);
        rj1Var.addView(dgcVar);
        rj1Var.addView(dgcVar2);
        rj1Var.addView(dgcVar3);
        rj1Var.addView(dgcVar4);
        bf3 bf3VarP = a06.p(rj1Var);
        int id = dgcVar.getId();
        bf3VarP.d(id, 3, 0, 3);
        float f9 = 12;
        hr1.q(f9, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id, 4));
        bf3VarP.d(id, 7, 0, 7);
        new hw9(bf3VarP, 7, id, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f9));
        int id2 = appCompatTextView3.getId();
        bf3VarP.d(id2, 3, dgcVar.getId(), 4);
        bf3VarP.d(id2, 7, 0, 7);
        hr1.q(f9, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id2, 4));
        bf3VarP.d(id2, 6, 0, 6);
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f9));
        int id3 = dgcVar2.getId();
        bf3VarP.d(id3, 3, appCompatTextView3.getId(), 4);
        hr1.q(4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        new hw9(bf3VarP, 6, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f9));
        bf3VarP.d(id3, 7, dgcVar4.getId(), 6);
        bf3VarP.d(id3, 4, 0, 4);
        new hw9(bf3VarP, 4, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f9));
        int id4 = dgcVar4.getId();
        bf3VarP.d(id4, 3, dgcVar2.getId(), 3);
        bf3VarP.d(id4, 6, dgcVar2.getId(), 7);
        bf3VarP.d(id4, 7, dgcVar3.getId(), 6);
        bf3VarP.d(id4, 4, dgcVar2.getId(), 4);
        int id5 = dgcVar3.getId();
        bf3VarP.d(id5, 3, dgcVar4.getId(), 3);
        bf3VarP.d(id5, 6, dgcVar4.getId(), 7);
        bf3VarP.d(id5, 7, 0, 7);
        new hw9(bf3VarP, 7, id5, 4).e(a24.X(f9 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id5, 4, dgcVar4.getId(), 4);
        bf3VarP.a(rj1Var);
        rj1Var.setId(uob.call_copy_link_preview);
        rj1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(rj1Var);
        return new bd1(frameLayout, (qj1) dd1Var);
    }
}
