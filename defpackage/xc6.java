package defpackage;

import android.content.Context;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class xc6 extends ConstraintLayout implements mhe {
    public final jca K0;
    public final TextView L0;
    public final TextView M0;
    public final OneMeButton N0;

    public xc6(Context context) {
        super(context);
        jca jcaVar = new jca(context);
        jcaVar.setId(z7a.c);
        this.K0 = jcaVar;
        TextView textView = new TextView(context);
        textView.setId(z7a.e);
        textView.setText(context.getString(b8a.c));
        nte.n.b(textView, yq4.b);
        this.L0 = textView;
        TextView textView2 = new TextView(context);
        textView2.setId(z7a.d);
        nte.r.b(textView2, yq4.b);
        this.M0 = textView2;
        OneMeButton oneMeButton = new OneMeButton(context, null);
        oneMeButton.setId(z7a.b);
        oneMeButton.setSize(v0a.a);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setAppearance(s0a.c);
        oneMeButton.setText(b8a.b);
        this.N0 = oneMeButton;
        setLayoutParams(new re3(-1, -2));
        addView(jcaVar, 0, -2);
        addView(oneMeButton, 0, -2);
        addView(textView, 0, -2);
        addView(textView2, 0, -2);
        onThemeChanged(km4.y0.r(this));
        bf3 bf3VarP = a06.p(this);
        int id = jcaVar.getId();
        bf3VarP.d(id, 6, 0, 6);
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id, 4));
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, 0, 4);
        bf3VarP.g(id).d.l0 = true;
        int id2 = textView.getId();
        bf3VarP.d(id2, 6, jcaVar.getId(), 7);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id2, 4));
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 4, textView2.getId(), 4);
        bf3VarP.d(id2, 7, oneMeButton.getId(), 6);
        float f2 = 9;
        new hw9(bf3VarP, 7, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        bf3VarP.g(id2).d.l0 = true;
        bf3VarP.g(id2).d.W = 2;
        int id3 = textView2.getId();
        bf3VarP.d(id3, 6, jcaVar.getId(), 7);
        new hw9(bf3VarP, 6, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3VarP.d(id3, 3, textView.getId(), 3);
        bf3VarP.d(id3, 4, 0, 4);
        bf3VarP.d(id3, 7, oneMeButton.getId(), 6);
        new hw9(bf3VarP, 7, id3, 4).e(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3VarP.g(id3).d.l0 = true;
        int id4 = oneMeButton.getId();
        bf3VarP.d(id4, 7, 0, 7);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id4, 4));
        bf3VarP.d(id4, 3, 0, 3);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id4, 4));
        bf3VarP.d(id4, 4, 0, 4);
        new hw9(bf3VarP, 4, id4, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3VarP.g(id4).d.l0 = true;
        bf3VarP.a(this);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.L0.setTextColor(pdaVar.getText().e);
        this.M0.setTextColor(pdaVar.getText().f);
        this.N0.e();
    }

    public final void setJoinAction(s16 s16Var) {
        OneMeButton oneMeButton = this.N0;
        if (s16Var == null) {
            oneMeButton.setOnClickListener(null);
        } else {
            a24.Z(oneMeButton, 300L, new q6(11, s16Var));
        }
    }
}
