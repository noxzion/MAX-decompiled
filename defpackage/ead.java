package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* loaded from: classes.dex */
public final class ead {
    public udd a = new kgc();
    public udd b = new kgc();
    public udd c = new kgc();
    public udd d = new kgc();
    public du3 e = new a0(0.0f);
    public du3 f = new a0(0.0f);
    public du3 g = new a0(0.0f);
    public du3 h = new a0(0.0f);
    public qr4 i = new qr4(0);
    public qr4 j = new qr4(0);
    public qr4 k = new qr4(0);
    public qr4 l = new qr4(0);

    public static buf a(Context context, int i, int i2, a0 a0Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(xvb.ShapeAppearance);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(xvb.ShapeAppearance_cornerFamily, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(xvb.ShapeAppearance_cornerFamilyTopLeft, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(xvb.ShapeAppearance_cornerFamilyTopRight, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(xvb.ShapeAppearance_cornerFamilyBottomRight, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(xvb.ShapeAppearance_cornerFamilyBottomLeft, i3);
            du3 du3VarC = c(typedArrayObtainStyledAttributes, xvb.ShapeAppearance_cornerSize, a0Var);
            du3 du3VarC2 = c(typedArrayObtainStyledAttributes, xvb.ShapeAppearance_cornerSizeTopLeft, du3VarC);
            du3 du3VarC3 = c(typedArrayObtainStyledAttributes, xvb.ShapeAppearance_cornerSizeTopRight, du3VarC);
            du3 du3VarC4 = c(typedArrayObtainStyledAttributes, xvb.ShapeAppearance_cornerSizeBottomRight, du3VarC);
            du3 du3VarC5 = c(typedArrayObtainStyledAttributes, xvb.ShapeAppearance_cornerSizeBottomLeft, du3VarC);
            buf bufVar = new buf();
            udd uddVarT = ez3.t(i4);
            bufVar.a = uddVarT;
            buf.d(uddVarT);
            bufVar.e = du3VarC2;
            udd uddVarT2 = ez3.t(i5);
            bufVar.b = uddVarT2;
            buf.d(uddVarT2);
            bufVar.f = du3VarC3;
            udd uddVarT3 = ez3.t(i6);
            bufVar.c = uddVarT3;
            buf.d(uddVarT3);
            bufVar.g = du3VarC4;
            udd uddVarT4 = ez3.t(i7);
            bufVar.d = uddVarT4;
            buf.d(uddVarT4);
            bufVar.h = du3VarC5;
            return bufVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static buf b(Context context, AttributeSet attributeSet, int i, int i2) {
        a0 a0Var = new a0(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvb.MaterialShape, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, a0Var);
    }

    public static du3 c(TypedArray typedArray, int i, du3 du3Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return du3Var;
        }
        int i2 = typedValuePeekValue.type;
        return i2 == 5 ? new a0(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new m8c(typedValuePeekValue.getFraction(1.0f, 1.0f)) : du3Var;
    }

    public final boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(qr4.class) && this.j.getClass().equals(qr4.class) && this.i.getClass().equals(qr4.class) && this.k.getClass().equals(qr4.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof kgc) && (this.a instanceof kgc) && (this.c instanceof kgc) && (this.d instanceof kgc));
    }

    public final buf e() {
        buf bufVar = new buf();
        bufVar.a = this.a;
        bufVar.b = this.b;
        bufVar.c = this.c;
        bufVar.d = this.d;
        bufVar.e = this.e;
        bufVar.f = this.f;
        bufVar.g = this.g;
        bufVar.h = this.h;
        bufVar.i = this.i;
        bufVar.j = this.j;
        bufVar.k = this.k;
        bufVar.l = this.l;
        return bufVar;
    }
}
