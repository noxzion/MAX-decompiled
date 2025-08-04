package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.afc;
import defpackage.egc;
import defpackage.emb;
import defpackage.fwb;
import defpackage.hvb;
import defpackage.qlb;
import defpackage.zl3;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {
    public static final int[] x0 = {R.attr.colorBackground};
    public static final zl3 y0 = new zl3();
    public boolean a;
    public boolean b;
    public final Rect c;
    public final Rect o;
    public final afc w0;

    /* JADX WARN: Illegal instructions before constructor call */
    public CardView(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateListValueOf;
        int i = qlb.cardViewStyle;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.c = rect;
        this.o = new Rect();
        afc afcVar = new afc(this);
        this.w0 = afcVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fwb.CardView, i, hvb.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(fwb.CardView_cardBackgroundColor)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(fwb.CardView_cardBackgroundColor);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(x0);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(emb.cardview_light_background) : getResources().getColor(emb.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(fwb.CardView_cardCornerRadius, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(fwb.CardView_cardElevation, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(fwb.CardView_cardMaxElevation, 0.0f);
        this.a = typedArrayObtainStyledAttributes.getBoolean(fwb.CardView_cardUseCompatPadding, false);
        this.b = typedArrayObtainStyledAttributes.getBoolean(fwb.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(fwb.CardView_contentPadding, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(fwb.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(fwb.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(fwb.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(fwb.CardView_contentPaddingBottom, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(fwb.CardView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(fwb.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        zl3 zl3Var = y0;
        egc egcVar = new egc(colorStateListValueOf, dimension);
        afcVar.a = egcVar;
        setBackgroundDrawable(egcVar);
        setClipToOutline(true);
        setElevation(dimension2);
        zl3Var.k(afcVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((egc) ((Drawable) this.w0.a)).h;
    }

    public float getCardElevation() {
        return ((CardView) this.w0.b).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.c.left;
    }

    public int getContentPaddingRight() {
        return this.c.right;
    }

    public int getContentPaddingTop() {
        return this.c.top;
    }

    public float getMaxCardElevation() {
        return ((egc) ((Drawable) this.w0.a)).e;
    }

    public boolean getPreventCornerOverlap() {
        return this.b;
    }

    public float getRadius() {
        return ((egc) ((Drawable) this.w0.a)).a;
    }

    public boolean getUseCompatPadding() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        egc egcVar = (egc) ((Drawable) this.w0.a);
        if (colorStateListValueOf == null) {
            egcVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        egcVar.h = colorStateListValueOf;
        egcVar.b.setColor(colorStateListValueOf.getColorForState(egcVar.getState(), egcVar.h.getDefaultColor()));
        egcVar.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((CardView) this.w0.b).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        y0.k(this.w0, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.b) {
            this.b = z;
            zl3 zl3Var = y0;
            afc afcVar = this.w0;
            zl3Var.k(afcVar, ((egc) ((Drawable) afcVar.a)).e);
        }
    }

    public void setRadius(float f) {
        egc egcVar = (egc) ((Drawable) this.w0.a);
        if (f == egcVar.a) {
            return;
        }
        egcVar.a = f;
        egcVar.b(null);
        egcVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.a != z) {
            this.a = z;
            zl3 zl3Var = y0;
            afc afcVar = this.w0;
            zl3Var.k(afcVar, ((egc) ((Drawable) afcVar.a)).e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        egc egcVar = (egc) ((Drawable) this.w0.a);
        if (colorStateList == null) {
            egcVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        egcVar.h = colorStateList;
        egcVar.b.setColor(colorStateList.getColorForState(egcVar.getState(), egcVar.h.getDefaultColor()));
        egcVar.invalidateSelf();
    }
}
