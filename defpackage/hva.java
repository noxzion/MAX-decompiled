package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes2.dex */
public final class hva extends ConstraintLayout implements mhe {
    public static final /* synthetic */ int R0 = 0;
    public final ImageView K0;
    public final TextView L0;
    public final TextView M0;
    public final hc3 N0;
    public final TextView O0;
    public final TextView P0;
    public s16 Q0;

    public hva(Context context) {
        super(context);
        this.Q0 = new qga(15);
        nea neaVar = new nea(context, 6);
        neaVar.setId(mqb.oneme_settings_privacy_pin_code_toolbar);
        neaVar.setBackgroundColor(0);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new e98(19, this)));
        neaVar.setLayoutParams(new re3(-1, -2));
        addView(neaVar);
        ImageView imageView = new ImageView(context);
        imageView.setId(mqb.oneme_settings_privacy_setup_pin_code_lock);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        s59 s59Var = km4.y0;
        shapeDrawable.setTint(s59Var.r(imageView).b().j);
        imageView.setBackground(shapeDrawable);
        float f = 16;
        me4.o(f, dh4.c().getDisplayMetrics().density, imageView);
        imageView.setImageResource(zhc.q0);
        imageView.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView).getIcon().i));
        float f2 = 64;
        imageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
        addView(imageView);
        this.K0 = imageView;
        TextView textView = new TextView(context);
        textView.setId(mqb.oneme_settings_privacy_setup_pin_code_title);
        nge ngeVar = nte.i;
        ngeVar.b(textView, yq4.b);
        textView.setTextColor(s59Var.r(textView).getText().e);
        textView.setSingleLine(true);
        textView.setLayoutParams(new re3(-2, -2));
        addView(textView);
        this.L0 = textView;
        TextView textView2 = new TextView(context);
        textView2.setId(mqb.oneme_settings_privacy_setup_pin_code_description);
        textView2.setVisibility(8);
        nte.l.b(textView2, yq4.b);
        textView2.setTextColor(s59Var.r(textView2).getText().f);
        re3 re3Var = new re3(-2, -2);
        textView2.setGravity(1);
        textView2.setLayoutParams(re3Var);
        addView(textView2);
        this.M0 = textView2;
        hc3 hc3Var = new hc3(context, null);
        hc3Var.setId(mqb.oneme_settings_privacy_setup_pin_code_input);
        hc3Var.setKeyboardOpen(new qga(16));
        hc3Var.setCountCells(4);
        hc3Var.setLayoutParams(new re3(-2, -2));
        hc3Var.setSecure(true);
        hc3Var.setDisableInputsForError(false);
        afa.a(hc3Var, new eb3(hc3Var, hc3Var, 1));
        hc3Var.setKeyboardOpen(new qk8(28, hc3Var));
        addView(hc3Var);
        this.N0 = hc3Var;
        TextView textView3 = new TextView(context);
        textView3.setId(mqb.oneme_settings_privacy_setup_pin_code_error);
        textView3.setVisibility(8);
        textView3.setTextAlignment(4);
        nte.o.b(textView3, yq4.b);
        textView3.setSingleLine(true);
        textView3.setLayoutParams(new re3(-2, -2));
        addView(textView3);
        this.O0 = textView3;
        TextView textView4 = new TextView(context);
        textView4.setId(mqb.oneme_settings_privacy_setup_pin_code_forgot);
        textView4.setVisibility(8);
        textView4.setText(oub.oneme_settings_privacy_forgot_pin_code);
        textView4.isSingleLine();
        ngeVar.b(textView4, yq4.b);
        textView4.setTextAlignment(4);
        textView4.setLayoutParams(new re3(-2, -2));
        addView(textView4);
        this.P0 = textView4;
        onThemeChanged(s59Var.r(this));
        bf3 bf3VarP = a06.p(this);
        int id = neaVar.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        int id2 = imageView.getId();
        bf3VarP.d(id2, 3, neaVar.getId(), 4);
        float f3 = 24;
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id2, 4));
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 7, 0, 7);
        int id3 = textView.getId();
        bf3VarP.d(id3, 3, imageView.getId(), 4);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        float f4 = 12;
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id3, 4));
        bf3VarP.d(id3, 7, 0, 7);
        new hw9(bf3VarP, 7, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f4));
        int id4 = textView2.getId();
        bf3VarP.d(id4, 3, textView.getId(), 4);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id4, 4));
        bf3VarP.d(id4, 6, 0, 6);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id4, 4));
        bf3VarP.d(id4, 7, 0, 7);
        new hw9(bf3VarP, 7, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f4));
        int id5 = hc3Var.getId();
        bf3VarP.d(id5, 3, textView.getId(), 4);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id5, 4));
        bf3VarP.d(id5, 6, 0, 6);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id5, 4));
        bf3VarP.d(id5, 7, 0, 7);
        new hw9(bf3VarP, 7, id5, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f4));
        int id6 = textView3.getId();
        bf3VarP.d(id6, 3, hc3Var.getId(), 4);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id6, 4));
        bf3VarP.d(id6, 6, 0, 6);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id6, 4));
        bf3VarP.d(id6, 7, 0, 7);
        new hw9(bf3VarP, 7, id6, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f4));
        int id7 = textView4.getId();
        bf3VarP.d(id7, 6, 0, 6);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id7, 4));
        bf3VarP.d(id7, 7, 0, 7);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id7, 4));
        bf3VarP.d(id7, 4, 0, 4);
        new hw9(bf3VarP, 4, id7, 4).e(a24.X(f3 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(this);
    }

    public final s16 getOnBackPress() {
        return this.Q0;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setBackgroundColor(pdaVar.b().i);
        ImageView imageView = this.K0;
        imageView.getBackground().setTint(pdaVar.b().j);
        imageView.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().i));
        this.L0.setTextColor(pdaVar.getText().e);
        this.M0.setTextColor(pdaVar.getText().f);
        this.N0.onThemeChanged(pdaVar);
        this.O0.setTextColor(pdaVar.getText().b);
        this.P0.setTextColor(-16745729);
    }

    public final void setDescription(Integer num) {
        TextView textView = this.M0;
        if (num != null) {
            textView.setText(num.intValue());
            textView.setVisibility(0);
        } else {
            textView.setText((CharSequence) null);
            textView.setVisibility(8);
        }
        int id = textView.getVisibility() == 0 ? textView.getId() : this.L0.getId();
        bf3 bf3VarP = a06.p(this);
        new og0(this.N0.getId(), 4, bf3VarP).E(id).e(a24.X(16 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(this);
    }

    public final void setErrorText(CharSequence charSequence) {
        TextView textView = this.O0;
        textView.setText(charSequence);
        boolean z = !(charSequence == null || charSequence.length() == 0);
        float f = z ? 1.0f : 0.0f;
        textView.setAlpha(z ? 0.0f : 1.0f);
        textView.animate().setDuration(200L).alpha(f).withEndAction(new t50(this, z, 11)).start();
    }

    public final void setForgotPinCodeClickListener(s16 s16Var) {
        TextView textView = this.P0;
        if (s16Var != null) {
            textView.setVisibility(0);
            a24.Z(textView, 300L, new q6(18, s16Var));
        } else {
            textView.setVisibility(8);
            textView.setOnClickListener(null);
        }
    }

    public final void setListener(dc3 dc3Var) {
        this.N0.setListener(dc3Var);
    }

    public final void setLocked(boolean z) {
        this.K0.setImageResource(z ? zhc.X : zhc.q0);
    }

    public final void setOnBackPress(s16 s16Var) {
        this.Q0 = s16Var;
    }

    public final void setState(ec3 ec3Var) {
        this.N0.setState(ec3Var);
    }

    public final void setTitle(int i) {
        this.L0.setText(i);
    }
}
