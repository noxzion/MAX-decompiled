package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class rdd extends w9b {
    public n06 J0;
    public final TextView K0;
    public final AppCompatEditText L0;
    public final AppCompatTextView M0;
    public final OneMeButton N0;
    public final ImageView O0;
    public final ImageView P0;
    public final LinearLayout Q0;
    public final TextView R0;
    public final TextView S0;

    public rdd(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        super(linearLayout);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        textView.setGravity(16);
        nge ngeVar = nte.k;
        ngeVar.b(textView, yq4.b);
        this.K0 = textView;
        final AppCompatEditText appCompatEditText = new AppCompatEditText(context, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.weight = 1.0f;
        float f = 0;
        float f2 = 12;
        appCompatEditText.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), appCompatEditText.getPaddingTop(), a24.X(dh4.c().getDisplayMetrics().density * f2), appCompatEditText.getPaddingBottom());
        appCompatEditText.setLayoutParams(layoutParams);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        appCompatEditText.setEllipsize(truncateAt);
        appCompatEditText.setInputType(524288);
        ngeVar.b(appCompatEditText, yq4.b);
        appCompatEditText.setBackground(null);
        appCompatEditText.setSingleLine(true);
        s59 s59Var = km4.y0;
        appCompatEditText.setHintTextColor(s59Var.r(appCompatEditText).getText().h);
        appCompatEditText.setHint(appCompatEditText.getResources().getText(i8a.C0));
        appCompatEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: pdd
            /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0043  */
            @Override // android.view.View.OnFocusChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onFocusChange(android.view.View r5, boolean r6) {
                /*
                    r4 = this;
                    rdd r5 = r4.a
                    android.widget.ImageView r0 = r5.O0
                    r1 = 1
                    r2 = 0
                    if (r6 == 0) goto L1f
                    androidx.appcompat.widget.AppCompatEditText r4 = r2
                    android.text.Editable r4 = r4.getText()
                    if (r4 == 0) goto L19
                    int r4 = r4.length()
                    if (r4 != 0) goto L17
                    goto L19
                L17:
                    r4 = r2
                    goto L1a
                L19:
                    r4 = r1
                L1a:
                    r4 = r4 ^ r1
                    if (r4 == 0) goto L1f
                    r4 = r1
                    goto L20
                L1f:
                    r4 = r2
                L20:
                    r3 = 8
                    if (r4 == 0) goto L26
                    r4 = r2
                    goto L27
                L26:
                    r4 = r3
                L27:
                    r0.setVisibility(r4)
                    n06 r4 = r5.J0
                    boolean r0 = r4 instanceof defpackage.mdd
                    if (r0 == 0) goto L47
                    android.widget.ImageView r5 = r5.P0
                    if (r6 != 0) goto L43
                    boolean r6 = r4 instanceof defpackage.mdd
                    if (r6 == 0) goto L3b
                    mdd r4 = (defpackage.mdd) r4
                    goto L3c
                L3b:
                    r4 = 0
                L3c:
                    if (r4 == 0) goto L43
                    boolean r4 = r4.i
                    if (r4 != r1) goto L43
                    goto L44
                L43:
                    r2 = r3
                L44:
                    r5.setVisibility(r2)
                L47:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pdd.onFocusChange(android.view.View, boolean):void");
            }
        });
        appCompatEditText.setOnEditorActionListener(new qdd());
        this.L0 = appCompatEditText;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.weight = 1.0f;
        int iX = a24.X(f * dh4.c().getDisplayMetrics().density);
        float f3 = 10;
        appCompatTextView.setPaddingRelative(iX, a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3));
        appCompatTextView.setLayoutParams(layoutParams2);
        appCompatTextView.setEllipsize(truncateAt);
        appCompatTextView.setGravity(16);
        ngeVar.b(appCompatTextView, yq4.b);
        appCompatTextView.setBackground(null);
        appCompatTextView.setSingleLine(true);
        this.M0 = appCompatTextView;
        OneMeButton oneMeButton = new OneMeButton(context, null);
        oneMeButton.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), oneMeButton.getPaddingTop(), a24.X(dh4.c().getDisplayMetrics().density * f2), oneMeButton.getPaddingBottom());
        oneMeButton.setSize(v0a.b);
        oneMeButton.setMode(u0a.b);
        oneMeButton.setAppearance(s0a.a);
        oneMeButton.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.N0 = oneMeButton;
        ImageView imageView = new ImageView(context);
        int i = f8a.w0;
        imageView.setId(i);
        imageView.setVisibility(8);
        float f4 = 24;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(dh4.c().getDisplayMetrics().density * f4));
        int iX2 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        int i2 = ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin;
        int marginEnd = layoutParams3.getMarginEnd();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin;
        layoutParams3.setMarginStart(iX2);
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = i2;
        layoutParams3.setMarginEnd(marginEnd);
        ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = i3;
        imageView.setLayoutParams(layoutParams3);
        a24.Z(imageView, 300L, new wfc(5, this));
        int i4 = phc.o0;
        yn6 icon = s59Var.r(imageView).getIcon();
        Drawable drawableB = gq3.b(imageView.getContext(), i4);
        js.D(drawableB, icon.i);
        imageView.setImageDrawable(drawableB);
        this.O0 = imageView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setId(i);
        imageView2.setVisibility(8);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(dh4.c().getDisplayMetrics().density * f4));
        int iX3 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        int i5 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
        int marginEnd2 = layoutParams4.getMarginEnd();
        int i6 = ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
        layoutParams4.setMarginStart(iX3);
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = i5;
        layoutParams4.setMarginEnd(marginEnd2);
        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = i6;
        imageView2.setLayoutParams(layoutParams4);
        int i7 = phc.t0;
        yn6 icon2 = s59Var.r(imageView2).getIcon();
        Drawable drawableB2 = gq3.b(imageView2.getContext(), i7);
        js.D(drawableB2, icon2.f);
        imageView2.setImageDrawable(drawableB2);
        this.P0 = imageView2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), linearLayout2.getPaddingTop(), a24.X(dh4.c().getDisplayMetrics().density * f2), linearLayout2.getPaddingBottom());
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipToOutline(true);
        linearLayout2.setOutlineProvider(new eu3(a24.X(dh4.c().getDisplayMetrics().density * f2)));
        linearLayout2.setBackgroundColor(s59Var.r(linearLayout2).b().h);
        linearLayout2.addView(textView);
        linearLayout2.addView(appCompatEditText);
        linearLayout2.addView(appCompatTextView);
        linearLayout2.addView(imageView2);
        linearLayout2.addView(imageView);
        this.Q0 = linearLayout2;
        TextView textView2 = new TextView(context);
        textView2.setTextColor(s59Var.r(textView2).getText().b);
        nge ngeVar2 = nte.o;
        ngeVar2.b(textView2, yq4.b);
        textView2.setPaddingRelative(a24.X(f4 * dh4.c().getDisplayMetrics().density), textView2.getPaddingTop(), textView2.getPaddingEnd(), textView2.getPaddingBottom());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
        textView2.setLayoutParams(layoutParams5);
        this.R0 = textView2;
        TextView textView3 = new TextView(context);
        ngeVar2.b(textView3, yq4.b);
        textView3.setText(textView3.getResources().getText(i8a.B0));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
        textView3.setLayoutParams(layoutParams6);
        this.S0 = textView3;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setGravity(16);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(oneMeButton);
        linearLayout.addView(textView2);
        linearLayout.addView(textView3);
        linearLayout.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), linearLayout.getPaddingTop(), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        urd.B(new wua(this, (Continuation) null, 15), linearLayout);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        F(((odd) pg7Var).a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(defpackage.n06 r13) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rdd.F(n06):void");
    }
}
