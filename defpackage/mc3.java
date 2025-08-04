package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class mc3 extends LinearLayout implements mhe {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public final LinkedHashMap o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.view.View, one.me.sdk.uikit.common.button.OneMeButton] */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, mc3] */
    public mc3(ConfirmationBottomSheet confirmationBottomSheet, CharSequence charSequence, CharSequence charSequence2, ArrayList arrayList, Context context) {
        ImageView imageView;
        TextView textView;
        ?? textView2;
        int i;
        s0a s0aVar;
        super(context);
        int i2 = 1;
        k77[] k77VarArr = ConfirmationBottomSheet.K0;
        confirmationBottomSheet.getClass();
        k77[] k77VarArr2 = ConfirmationBottomSheet.K0;
        k77 k77Var = k77VarArr2[0];
        Integer num = (Integer) confirmationBottomSheet.C0.a(confirmationBottomSheet);
        if (num != null) {
            int iIntValue = num.intValue();
            imageView = new ImageView(getContext());
            imageView.setBackground(new ShapeDrawable(new OvalShape()));
            int iX = a24.X(24 * dh4.c().getDisplayMetrics().density);
            imageView.setPadding(iX, iX, iX, iX);
            imageView.setImageResource(iIntValue);
            float f = 80;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
            layoutParams.gravity = 1;
            layoutParams.topMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
            layoutParams.bottomMargin = a24.X(5 * dh4.c().getDisplayMetrics().density);
            addView(imageView, layoutParams);
        } else {
            imageView = null;
        }
        this.a = imageView;
        TextView textView3 = new TextView(getContext());
        nte.c.b(textView3, yq4.b);
        textView3.setText(charSequence);
        int i3 = 17;
        textView3.setGravity(17);
        float f2 = 12;
        textView3.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), textView3.getPaddingTop(), a24.X(dh4.c().getDisplayMetrics().density * f2), textView3.getPaddingBottom());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 17;
        float f3 = 16;
        layoutParams2.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
        k77 k77Var2 = k77VarArr2[2];
        layoutParams2.bottomMargin = a24.X(((mge) confirmationBottomSheet.E0.a(confirmationBottomSheet)) == null ? dh4.c().getDisplayMetrics().density * f3 : dh4.c().getDisplayMetrics().density * f2);
        addView(textView3, layoutParams2);
        this.b = textView3;
        if (charSequence2 != null) {
            textView = new TextView(getContext());
            nte.m.b(textView, yq4.b);
            textView.setText(charSequence2);
            textView.setGravity(17);
            textView.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), textView.getPaddingTop(), a24.X(f2 * dh4.c().getDisplayMetrics().density), textView.getPaddingBottom());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.gravity = 17;
            layoutParams3.bottomMargin = a24.X(f3 * dh4.c().getDisplayMetrics().density);
            addView(textView, layoutParams3);
        } else {
            textView = null;
        }
        this.c = textView;
        int iS = ju7.S(q23.H(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS >= 16 ? iS : 16);
        for (Object obj : arrayList) {
            kc3 kc3Var = (kc3) obj;
            int i4 = kc3Var.a;
            boolean z = kc3Var.o;
            mge mgeVar = kc3Var.b;
            if (z) {
                CharSequence charSequenceA = mgeVar.a(getContext());
                textView2 = new OneMeButton(getContext(), null);
                textView2.setText(charSequenceA);
                int i5 = kc3Var.c;
                textView2.setMode(i5 == 3 ? u0a.a : u0a.b);
                int iT = hr1.t(i5);
                if (iT == 0) {
                    s0aVar = s0a.b;
                } else if (iT == 1 || iT == 2) {
                    s0aVar = s0a.c;
                } else {
                    if (iT != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    s0aVar = s0a.o;
                }
                textView2.setAppearance(s0aVar);
                a24.Z(textView2, 300L, new ic3(i4, i2, confirmationBottomSheet));
                float f4 = 15;
                textView2.setPadding(textView2.getPaddingLeft(), a24.X(dh4.c().getDisplayMetrics().density * f4), textView2.getPaddingRight(), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams4.gravity = 17;
                layoutParams4.bottomMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
                addView(textView2, layoutParams4);
                i = 0;
                i3 = 17;
            } else {
                CharSequence charSequenceA2 = mgeVar.a(getContext());
                textView2 = new TextView(getContext());
                nte.A.b(textView2, yq4.b);
                textView2.setText(charSequenceA2);
                textView2.setGravity(17);
                i = 0;
                a24.Z(textView2, 300L, new ic3(i4, i, confirmationBottomSheet));
                float f5 = 15;
                textView2.setPadding(textView2.getPaddingLeft(), a24.X(dh4.c().getDisplayMetrics().density * f5), textView2.getPaddingRight(), a24.X(f5 * dh4.c().getDisplayMetrics().density));
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                i3 = 17;
                layoutParams5.gravity = 17;
                addView(textView2, layoutParams5);
            }
            linkedHashMap.put(textView2, obj);
        }
        this.o = linkedHashMap;
        setOrientation(1);
        setGravity(i3);
        onThemeChanged(km4.y0.r(this));
    }

    public final Map<View, kc3> getButtonViews() {
        return this.o;
    }

    public final TextView getDescriptionView() {
        return this.c;
    }

    public final ImageView getIconView() {
        return this.a;
    }

    public final TextView getTitleView() {
        return this.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        int i;
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().h));
            Drawable background = imageView.getBackground();
            if (background != null) {
                background.setTint(pdaVar.b().a.g);
            }
        }
        this.b.setTextColor(pdaVar.getText().e);
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(pdaVar.getText().f);
        }
        for (Map.Entry entry : this.o.entrySet()) {
            View view = (View) entry.getKey();
            kc3 kc3Var = (kc3) entry.getValue();
            if (view instanceof OneMeButton) {
                ((OneMeButton) view).e();
            } else if (view instanceof TextView) {
                TextView textView2 = (TextView) view;
                int iT = hr1.t(kc3Var.c);
                if (iT == 0) {
                    i = pdaVar.getText().b;
                } else if (iT == 1) {
                    i = pdaVar.getText().g;
                } else if (iT == 2) {
                    i = pdaVar.getText().e;
                } else {
                    if (iT != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = -16745729;
                }
                textView2.setTextColor(i);
            } else {
                continue;
            }
        }
    }
}
