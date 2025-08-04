package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes2.dex */
public final class hca extends ConstraintLayout implements mhe {
    public static final /* synthetic */ k77[] R0 = {new hc9(hca.class, "leftElement", "getLeftElement()Lone/me/sdk/snackbar/OneMeSnackbarModel$Left;"), c3d.g(m7c.a, hca.class, "rightElement", "getRightElement()Lone/me/sdk/snackbar/OneMeSnackbarModel$Right;")};
    public final gca K0;
    public final gca L0;
    public final t97 M0;
    public final t97 N0;
    public final t97 O0;
    public final AppCompatTextView P0;
    public final t97 Q0;

    public hca(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K0 = new gca(this, 0);
        this.L0 = new gca(this, 1);
        this.M0 = ez3.O(3, new t2a(context, 3));
        this.N0 = ez3.O(3, new t2a(context, 4));
        this.O0 = ez3.O(3, new t2a(context, 5));
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(daa.e);
        appCompatTextView.setLayoutParams(new re3(a24.X(0 * dh4.c().getDisplayMetrics().density), -2));
        nte.k.b(appCompatTextView, yq4.b);
        s59 s59Var = km4.y0;
        s59Var.r(appCompatTextView);
        appCompatTextView.setTextColor(-1);
        appCompatTextView.setMaxLines(2);
        this.P0 = appCompatTextView;
        this.Q0 = ez3.O(3, new t2a(context, 6));
        setId(daa.b);
        setLayoutParams(new re3(-1, -2));
        setMinimumHeight(a24.X(56 * dh4.c().getDisplayMetrics().density));
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        setPadding(iX, iX, iX, iX);
        setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 16.0f));
        setBackgroundColor(s59Var.r(this).b().c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLeft(zba zbaVar) {
        if (zbaVar instanceof vba) {
            setupLeftContrastIcon(((vba) zbaVar).a);
            return;
        }
        if (zbaVar instanceof xba) {
            setupLeftNegativeIcon(((xba) zbaVar).a);
            return;
        }
        boolean z = zbaVar instanceof uba;
        t97 t97Var = this.M0;
        if (z) {
            uba ubaVar = (uba) zbaVar;
            int i = ubaVar.a;
            AppCompatImageView appCompatImageView = (AppCompatImageView) t97Var.getValue();
            appCompatImageView.setId(daa.c);
            appCompatImageView.setImageDrawable(gq3.b(appCompatImageView.getContext(), i));
            appCompatImageView.setImageTintList(ColorStateList.valueOf(ubaVar.b));
            jjd.f(this, appCompatImageView, null);
            return;
        }
        if (!(zbaVar instanceof yba)) {
            if (!(zbaVar instanceof wba)) {
                throw new NoWhenBranchMatchedException();
            }
            if (t97Var.a()) {
                ((AppCompatImageView) t97Var.getValue()).setVisibility(8);
                return;
            }
            return;
        }
        cv3 cv3Var = (cv3) this.N0.getValue();
        cv3Var.setId(daa.c);
        float f = 28;
        cv3Var.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        cv3Var.setMaxValue(MultiFileUploader.UPLOAD_NEXT_INTERVAL);
        jjd.f(this, cv3Var, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRight(eca ecaVar) {
        boolean zF = hhd.f(ecaVar, aca.a);
        t97 t97Var = this.O0;
        if (zF) {
            OneMeButton oneMeButton = (OneMeButton) t97Var.getValue();
            oneMeButton.setId(daa.d);
            oneMeButton.setText(eaa.a);
            oneMeButton.setMode(u0a.o);
            jjd.f(this, oneMeButton, null);
            return;
        }
        if (hhd.f(ecaVar, bca.a)) {
            OneMeButton oneMeButton2 = (OneMeButton) t97Var.getValue();
            oneMeButton2.setId(daa.d);
            oneMeButton2.d(Integer.valueOf(phc.G0), true);
            oneMeButton2.setMode(u0a.c);
            jjd.f(this, oneMeButton2, null);
            return;
        }
        if (hhd.f(ecaVar, cca.a)) {
            if (t97Var.a()) {
                ((OneMeButton) t97Var.getValue()).setVisibility(8);
            }
        } else {
            if (!(ecaVar instanceof dca)) {
                throw new NoWhenBranchMatchedException();
            }
            setupRightTextButton(((dca) ecaVar).a);
        }
    }

    private final void setupLeftContrastIcon(int i) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.M0.getValue();
        appCompatImageView.setId(daa.c);
        appCompatImageView.setImageDrawable(gq3.b(appCompatImageView.getContext(), i));
        km4.y0.r(appCompatImageView);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(-1));
        jjd.f(this, appCompatImageView, null);
    }

    private final void setupLeftNegativeIcon(int i) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.M0.getValue();
        appCompatImageView.setId(daa.c);
        appCompatImageView.setImageDrawable(gq3.b(appCompatImageView.getContext(), i));
        appCompatImageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView).getIcon().c));
        jjd.f(this, appCompatImageView, null);
    }

    private final void setupRightTextButton(mge mgeVar) {
        OneMeButton oneMeButton = (OneMeButton) this.O0.getValue();
        oneMeButton.setId(daa.d);
        oneMeButton.setText(mgeVar.a(oneMeButton.getContext()));
        oneMeButton.setMode(u0a.o);
        jjd.f(this, oneMeButton, null);
    }

    public final zba getLeftElement() {
        k77 k77Var = R0[0];
        return (zba) this.K0.b;
    }

    public final eca getRightElement() {
        k77 k77Var = R0[1];
        return (eca) this.L0.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setBackgroundColor(pdaVar.b().c);
        Integer numValueOf = -1;
        this.P0.setTextColor(-1);
        t97 t97Var = this.M0;
        if (t97Var.a()) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) t97Var.getValue();
            zba leftElement = getLeftElement();
            if (!(leftElement instanceof vba)) {
                if (leftElement instanceof xba) {
                    numValueOf = Integer.valueOf(pdaVar.getIcon().c);
                } else if (!(leftElement instanceof yba)) {
                    if (leftElement instanceof uba) {
                        numValueOf = Integer.valueOf(((uba) leftElement).b);
                    } else {
                        if (!hhd.f(leftElement, wba.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        numValueOf = null;
                    }
                }
            }
            if (numValueOf != null) {
                appCompatImageView.setImageTintList(ColorStateList.valueOf(numValueOf.intValue()));
            }
        }
    }

    public final void setCaption(CharSequence charSequence) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.Q0.getValue();
        appCompatTextView.setId(daa.a);
        appCompatTextView.setText(charSequence);
        appCompatTextView.setVisibility(charSequence == null ? 8 : 0);
        jjd.f(this, appCompatTextView, null);
        y();
    }

    public final void setLeftElement(zba zbaVar) {
        this.K0.o1(this, R0[0], zbaVar);
    }

    public final void setRightBtnAction$snackbar_release(View.OnClickListener onClickListener) {
        t97 t97Var = this.O0;
        if (t97Var.a()) {
            OneMeButton oneMeButton = (OneMeButton) t97Var.getValue();
            if (onClickListener == null) {
                oneMeButton.setOnClickListener(null);
            } else {
                a24.Z(oneMeButton, 300L, onClickListener);
            }
        }
    }

    public final void setRightElement(eca ecaVar) {
        this.L0.o1(this, R0[1], ecaVar);
    }

    public final void setTitle(CharSequence charSequence) {
        AppCompatTextView appCompatTextView = this.P0;
        appCompatTextView.setText(charSequence);
        jjd.f(this, appCompatTextView, null);
        y();
    }

    public final void y() {
        boolean z = ek8.L(this.M0) || ek8.L(this.N0);
        t97 t97Var = this.O0;
        boolean zL = ek8.L(t97Var);
        t97 t97Var2 = this.Q0;
        boolean zL2 = ek8.L(t97Var2);
        bf3 bf3VarP = a06.p(this);
        AppCompatTextView appCompatTextView = this.P0;
        og0 og0Var = new og0(appCompatTextView.getId(), 4, bf3VarP);
        if (z) {
            hr1.q(12, dh4.c().getDisplayMetrics().density, og0Var.C(daa.c));
        } else {
            og0Var.D(0);
        }
        og0Var.G(0);
        if (zL) {
            hr1.q(12, dh4.c().getDisplayMetrics().density, og0Var.q(((OneMeButton) t97Var.getValue()).getId()));
        } else {
            og0Var.p(0);
        }
        if (zL2) {
            og0Var.f(((AppCompatTextView) t97Var2.getValue()).getId());
        } else {
            og0Var.e(0);
        }
        if (z) {
            og0 og0Var2 = new og0(daa.c, 4, bf3VarP);
            og0Var2.D(0);
            og0Var2.G(0);
            og0Var2.e(0);
        }
        if (zL2) {
            og0 og0Var3 = new og0(((AppCompatTextView) t97Var2.getValue()).getId(), 4, bf3VarP);
            if (z) {
                hr1.q(12, dh4.c().getDisplayMetrics().density, og0Var3.C(daa.c));
            } else {
                og0Var3.D(0);
            }
            if (zL) {
                hr1.q(12, dh4.c().getDisplayMetrics().density, og0Var3.q(((OneMeButton) t97Var.getValue()).getId()));
            } else {
                og0Var3.p(0);
            }
            hr1.q(2, dh4.c().getDisplayMetrics().density, og0Var3.E(appCompatTextView.getId()));
        }
        if (zL) {
            og0 og0Var4 = new og0(((OneMeButton) t97Var.getValue()).getId(), 4, bf3VarP);
            og0Var4.G(0);
            og0Var4.p(0);
            og0Var4.e(0);
        }
        bf3VarP.a(this);
    }

    public final void setTitle(int i) {
        setTitle(d8.u(getContext(), i));
    }

    public final void setCaption(int i) {
        setCaption(d8.u(getContext(), i));
    }
}
