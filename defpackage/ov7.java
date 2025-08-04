package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ov7 extends tc {
    public static final int e = wlb.alertDialogStyle;
    public static final int f = kvb.MaterialAlertDialog_MaterialComponents;
    public static final int g = wlb.materialAlertDialogTheme;
    public final lw7 c;
    public final Rect d;

    /* JADX WARN: Illegal instructions before constructor call */
    public ov7(Context context) {
        int i = g;
        TypedValue typedValueD = bm3.D(context, i);
        int i2 = typedValueD == null ? 0 : typedValueD.data;
        int i3 = e;
        int i4 = f;
        Context contextA = tw7.a(context, null, i3, i4);
        contextA = i2 != 0 ? new ar3(contextA, i2) : contextA;
        TypedValue typedValueD2 = bm3.D(context, i);
        super(contextA, typedValueD2 == null ? 0 : typedValueD2.data);
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        int[] iArr = xvb.MaterialAlertDialog;
        she.a(context2, null, i3, i4);
        she.b(context2, null, iArr, i3, i4, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, iArr, i3, i4);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.MaterialAlertDialog_backgroundInsetStart, context2.getResources().getDimensionPixelSize(vmb.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.MaterialAlertDialog_backgroundInsetTop, context2.getResources().getDimensionPixelSize(vmb.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.MaterialAlertDialog_backgroundInsetEnd, context2.getResources().getDimensionPixelSize(vmb.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.MaterialAlertDialog_backgroundInsetBottom, context2.getResources().getDimensionPixelSize(vmb.mtrl_alert_dialog_background_inset_bottom));
        typedArrayObtainStyledAttributes.recycle();
        if (context2.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        this.d = new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        int iQ = vx3.q(wlb.colorSurface, context2, ov7.class.getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(null, xvb.MaterialAlertDialog, i3, i4);
        int color = typedArrayObtainStyledAttributes2.getColor(xvb.MaterialAlertDialog_backgroundTint, iQ);
        typedArrayObtainStyledAttributes2.recycle();
        lw7 lw7Var = new lw7(context2, null, i3, i4);
        lw7Var.j(context2);
        lw7Var.l(ColorStateList.valueOf(color));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
        float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= 0.0f) {
            buf bufVarE = lw7Var.a.a.e();
            bufVarE.e = new a0(dimension);
            bufVarE.f = new a0(dimension);
            bufVarE.g = new a0(dimension);
            bufVarE.h = new a0(dimension);
            lw7Var.setShapeAppearanceModel(bufVarE.c());
        }
        this.c = lw7Var;
    }

    public final void b(int i) {
        pc pcVar = this.a;
        pcVar.f = pcVar.a.getText(i);
    }

    public final ov7 c(int i, x06 x06Var) {
        return (ov7) super.setNegativeButton(i, x06Var);
    }

    @Override // defpackage.tc
    public final uc create() {
        uc ucVarCreate = super.create();
        Window window = ucVarCreate.getWindow();
        View decorView = window.getDecorView();
        lw7 lw7Var = this.c;
        if (lw7Var instanceof lw7) {
            WeakHashMap weakHashMap = eaf.a;
            lw7Var.k(t9f.i(decorView));
        }
        Rect rect = this.d;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) lw7Var, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new oy6(ucVarCreate, rect));
        return ucVarCreate;
    }

    public final ov7 d(int i, DialogInterface.OnClickListener onClickListener) {
        return (ov7) super.setPositiveButton(i, onClickListener);
    }

    public final ov7 e(CharSequence charSequence) {
        return (ov7) super.setTitle(charSequence);
    }

    public final ov7 f(View view) {
        return (ov7) super.setView(view);
    }

    @Override // defpackage.tc
    public final tc setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (ov7) super.setNegativeButton(i, onClickListener);
    }

    @Override // defpackage.tc
    public final tc setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (ov7) super.setPositiveButton(i, onClickListener);
    }

    @Override // defpackage.tc
    public final tc setTitle(CharSequence charSequence) {
        return (ov7) super.setTitle(charSequence);
    }

    @Override // defpackage.tc
    public final tc setView(View view) {
        return (ov7) super.setView(view);
    }
}
