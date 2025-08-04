package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class uj1 extends ConstraintLayout {
    public tj1 K0;
    public boolean L0;
    public final n7d M0;
    public final AppCompatTextView N0;

    public uj1(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        qda qdaVar = qda.a;
        setBackgroundColor(-15263716);
        kjd.J(this, dh4.c().getDisplayMetrics().density * 16.0f);
        ek8.g(this, new sy6(0, new up0(5, 2, false), 1), null);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(o1a.L);
        float f = 48;
        appCompatImageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        appCompatImageView.setImageResource(n1a.q0);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(-855638017));
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(o1a.q1);
        appCompatTextView.setLayoutParams(new re3(-1, -2));
        appCompatTextView.setGravity(17);
        nte.c.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(-855638017);
        this.N0 = appCompatTextView;
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        appCompatTextView2.setId(o1a.p1);
        appCompatTextView2.setLayoutParams(new re3(-1, -2));
        appCompatTextView2.setGravity(17);
        nte.o.b(appCompatTextView2, yq4.b);
        appCompatTextView2.setTextColor(1895825407);
        appCompatTextView2.setText(r1a.Y);
        OneMeButton oneMeButton = new OneMeButton(context, null);
        oneMeButton.setId(o1a.o1);
        oneMeButton.setLayoutParams(new re3(-2, -2));
        oneMeButton.setMode(u0a.a);
        oneMeButton.setSize(v0a.b);
        oneMeButton.setCustomTheme(qdaVar);
        oneMeButton.setAppearance(s0a.X);
        oneMeButton.setText(r1a.X);
        final int i = 0;
        a24.Z(oneMeButton, 300L, new View.OnClickListener(this) { // from class: sj1
            public final /* synthetic */ uj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                uj1 uj1Var = this.b;
                switch (i) {
                    case 0:
                        tj1 tj1Var = uj1Var.K0;
                        if (tj1Var != null) {
                            smc smcVar = CallScreen.T0;
                            ((xg1) tj1Var).a.z0().w(false, null);
                            break;
                        }
                        break;
                    default:
                        tj1 tj1Var2 = uj1Var.K0;
                        if (tj1Var2 != null) {
                            boolean z = !uj1Var.L0;
                            smc smcVar2 = CallScreen.T0;
                            ((xg1) tj1Var2).a.z0().c.h.a(z);
                            break;
                        }
                        break;
                }
            }
        });
        n7d n7dVar = new n7d(context, null);
        n7dVar.setId(o1a.r1);
        n7dVar.setStartIcon(n1a.r0);
        n7dVar.setTitle(new hge(r1a.Q));
        n7dVar.setType(d7d.b);
        n7dVar.setEndView(new z6d(this.L0, true));
        n7dVar.setOnSwitchCheckedListener(new bk(3, this));
        float[] fArr = new float[8];
        for (int i2 = 0; i2 < 8; i2++) {
            fArr[i2] = dh4.c().getDisplayMetrics().density * 16.0f;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(qda.c.a.g);
        n7dVar.setBackground(shapeDrawable);
        n7dVar.setThemeDepended(j7d.b);
        final int i3 = 1;
        a24.Z(n7dVar, 300L, new View.OnClickListener(this) { // from class: sj1
            public final /* synthetic */ uj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                uj1 uj1Var = this.b;
                switch (i3) {
                    case 0:
                        tj1 tj1Var = uj1Var.K0;
                        if (tj1Var != null) {
                            smc smcVar = CallScreen.T0;
                            ((xg1) tj1Var).a.z0().w(false, null);
                            break;
                        }
                        break;
                    default:
                        tj1 tj1Var2 = uj1Var.K0;
                        if (tj1Var2 != null) {
                            boolean z = !uj1Var.L0;
                            smc smcVar2 = CallScreen.T0;
                            ((xg1) tj1Var2).a.z0().c.h.a(z);
                            break;
                        }
                        break;
                }
            }
        });
        this.M0 = n7dVar;
        addView(appCompatImageView);
        addView(this.N0);
        addView(appCompatTextView2);
        addView(oneMeButton);
        addView(n7dVar);
        bf3 bf3VarP = a06.p(this);
        int id = appCompatImageView.getId();
        bf3VarP.d(id, 3, 0, 3);
        float f2 = 16;
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id, 4));
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 4, this.N0.getId(), 3);
        bf3VarP.g(id).d.W = 2;
        int id2 = this.N0.getId();
        bf3VarP.d(id2, 3, appCompatImageView.getId(), 4);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id2, 4));
        bf3VarP.d(id2, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id2, 4));
        bf3VarP.d(id2, 6, 0, 6);
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        bf3VarP.d(id2, 4, appCompatTextView2.getId(), 3);
        int id3 = appCompatTextView2.getId();
        bf3VarP.d(id3, 3, this.N0.getId(), 4);
        hr1.q(8, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id3, 4));
        bf3VarP.d(id3, 7, 0, 7);
        new hw9(bf3VarP, 7, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        bf3VarP.d(id3, 4, oneMeButton.getId(), 3);
        new hw9(bf3VarP, 4, id3, 4).e(a24.X(5 * dh4.c().getDisplayMetrics().density));
        int id4 = oneMeButton.getId();
        bf3VarP.d(id4, 3, appCompatTextView2.getId(), 4);
        hr1.q(24, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id4, 4));
        bf3VarP.d(id4, 6, 0, 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id4, 4));
        bf3VarP.d(id4, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id4, 4));
        bf3VarP.d(id4, 4, 0, 4);
        new hw9(bf3VarP, 4, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        int id5 = n7dVar.getId();
        bf3VarP.d(id5, 6, 0, 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id5, 4));
        bf3VarP.d(id5, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id5, 4));
        bf3VarP.d(id5, 4, 0, 4);
        new hw9(bf3VarP, 4, id5, 4).e(a24.X(112 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(this);
    }

    public final void setListener(tj1 tj1Var) {
        this.K0 = tj1Var;
    }

    public final void setTitle(mge mgeVar) {
        this.N0.setText(mgeVar.a(getContext()));
    }
}
