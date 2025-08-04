package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class y7a extends LinearLayout implements mhe {
    public final EditText A0;
    public z2 B0;
    public x7a a;
    public u16 b;
    public v3a c;
    public final p7c o;
    public boolean w0;
    public final AppCompatImageView x0;
    public final AppCompatTextView y0;
    public final AppCompatImageView z0;

    public y7a(Context context) {
        super(context, null);
        this.o = new p7c("^[+\\d][\\d\\s\\u00A0-]*$");
        InputFilter[] inputFilterArr = {new InputFilter() { // from class: w7a
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return this.a.o.a(charSequence) ? charSequence : "";
            }
        }};
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(View.generateViewId());
        this.x0 = appCompatImageView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(qhc.O);
        nge ngeVar = nte.k;
        ngeVar.b(appCompatTextView, yq4.b);
        float f = 4;
        float f2 = 0;
        appCompatTextView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        this.y0 = appCompatTextView;
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
        appCompatImageView2.setId(View.generateViewId());
        appCompatImageView2.setImageResource(phc.Y);
        this.z0 = appCompatImageView2;
        tka tkaVar = new tka(context, new e98(10, this));
        EditText editText = new EditText(context);
        editText.setId(qhc.P);
        editText.setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(a24.X(8 * dh4.c().getDisplayMetrics().density), 0, 0, 0);
        editText.setLayoutParams(layoutParams);
        ngeVar.b(editText, yq4.b);
        editText.setAutofillHints("phone");
        editText.setBackground(null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setSize(a24.W(dh4.c().getDisplayMetrics().density * 1.5d), editText.getLineHeight());
        editText.setTextCursorDrawable(gradientDrawable);
        editText.setFilters(inputFilterArr);
        editText.setKeyListener(DigitsKeyListener.getInstance("0123456789 -()"));
        editText.setImportantForAutofill(1);
        editText.setInputType(3);
        editText.setSingleLine(true);
        editText.setSaveEnabled(false);
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.setCustomSelectionActionModeCallback(tkaVar);
        editText.setCustomInsertionActionModeCallback(tkaVar);
        editText.setOnFocusChangeListener(new tz2(2, this));
        editText.setOnKeyListener(new ru8(1, this));
        this.A0 = editText;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setGravity(16);
        float f3 = 12;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f3), getPaddingTop(), a24.X(f3 * dh4.c().getDisplayMetrics().density), getPaddingBottom());
        setOrientation(0);
        setMinimumHeight(a24.X(52 * dh4.c().getDisplayMetrics().density));
        setClipToOutline(true);
        setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 16.0f));
        addView(appCompatImageView);
        addView(appCompatTextView);
        addView(appCompatImageView2);
        addView(editText);
        onThemeChanged(km4.y0.r(this));
        z2 z2Var = new z2(5, this);
        editText.addTextChangedListener(z2Var);
        this.B0 = z2Var;
    }

    public final String getCode() {
        return String.valueOf(this.y0.getText());
    }

    public final u16 getOnWindowFocusChanged() {
        return this.b;
    }

    public final String getPhone() {
        CharSequence text = this.y0.getText();
        Editable text2 = this.A0.getText();
        StringBuilder sb = new StringBuilder();
        sb.append((Object) text);
        sb.append((Object) text2);
        return sb.toString();
    }

    public final x7a getPhoneFormatterProvider() {
        return this.a;
    }

    public final String getPhoneWithoutCode() {
        return String.valueOf(this.A0.getText());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.A0.removeTextChangedListener(this.B0);
        this.B0 = null;
        this.a = null;
        super.onDetachedFromWindow();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setBackgroundColor(pdaVar.b().a.g);
        EditText editText = this.A0;
        Drawable textCursorDrawable = editText.getTextCursorDrawable();
        GradientDrawable gradientDrawable = textCursorDrawable instanceof GradientDrawable ? (GradientDrawable) textCursorDrawable : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(ColorStateList.valueOf(-16745729));
        }
        editText.setTextColor(pdaVar.getText().e);
        editText.setHintTextColor(pdaVar.getText().f);
        this.z0.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().i));
        this.y0.setTextColor(pdaVar.getText().e);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        u16 u16Var = this.b;
        if (u16Var != null) {
            u16Var.invoke(Boolean.valueOf(z));
        }
    }

    public final void setCountry(v3a v3aVar) {
        Drawable drawableB;
        this.c = v3aVar;
        AppCompatImageView appCompatImageView = this.x0;
        Integer num = v3aVar.o;
        if (num != null) {
            drawableB = gq3.b(getContext(), num.intValue());
        } else {
            drawableB = null;
        }
        appCompatImageView.setImageDrawable(drawableB);
        this.y0.setText("+" + v3aVar.b);
    }

    public final void setHint(CharSequence charSequence) {
        this.A0.setHint(charSequence);
    }

    public final void setOnCountryViewClickListener(s16 s16Var) {
        q6 q6Var = new q6(16, s16Var);
        this.x0.setOnClickListener(q6Var);
        this.y0.setOnClickListener(q6Var);
        this.z0.setOnClickListener(q6Var);
    }

    public final void setOnWindowFocusChanged(u16 u16Var) {
        this.b = u16Var;
    }

    public final void setPhoneFormatterProvider(x7a x7aVar) {
        this.a = x7aVar;
    }

    public final void setText(CharSequence charSequence) {
        EditText editText = this.A0;
        editText.setText(charSequence, TextView.BufferType.NORMAL);
        try {
            editText.setSelection(charSequence.length());
        } catch (IndexOutOfBoundsException e) {
            udd.s(y7a.class.getName(), e.toString(), e);
        }
    }
}
