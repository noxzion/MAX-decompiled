package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class a76 extends on4 {
    public a76(Context context) throws Throwable {
        super(context);
        i(context, null);
    }

    public final void i(Context context, AttributeSet attributeSet) throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        boolean z5;
        Context context2 = context;
        n06.s();
        n06.s();
        z66 z66Var = new z66(context.getResources());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, uvb.GenericDraweeHierarchy);
            try {
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                boolean z6 = true;
                int i6 = 0;
                boolean z7 = true;
                boolean z8 = true;
                boolean z9 = true;
                boolean z10 = true;
                boolean z11 = true;
                boolean z12 = true;
                boolean z13 = true;
                int integer = 0;
                int dimensionPixelSize = 0;
                while (i6 < indexCount) {
                    try {
                        int index = typedArrayObtainStyledAttributes.getIndex(i6);
                        if (index == uvb.GenericDraweeHierarchy_actualImageScaleType) {
                            z66Var.l = urd.x(typedArrayObtainStyledAttributes, index);
                        } else if (index == uvb.GenericDraweeHierarchy_placeholderImage) {
                            z66Var.d = urd.t(context2, typedArrayObtainStyledAttributes, index);
                        } else {
                            i3 = indexCount;
                            if (index == uvb.GenericDraweeHierarchy_pressedStateOverlayImage) {
                                Drawable drawableT = urd.t(context2, typedArrayObtainStyledAttributes, index);
                                if (drawableT == null) {
                                    z66Var.o = null;
                                } else {
                                    StateListDrawable stateListDrawable = new StateListDrawable();
                                    stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableT);
                                    z66Var.o = stateListDrawable;
                                }
                            } else if (index == uvb.GenericDraweeHierarchy_progressBarImage) {
                                z66Var.j = urd.t(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == uvb.GenericDraweeHierarchy_fadeDuration) {
                                z66Var.b = typedArrayObtainStyledAttributes.getInt(index, 0);
                            } else if (index == uvb.GenericDraweeHierarchy_viewAspectRatio) {
                                z66Var.c = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                            } else if (index == uvb.GenericDraweeHierarchy_placeholderImageScaleType) {
                                z66Var.e = urd.x(typedArrayObtainStyledAttributes, index);
                            } else if (index == uvb.GenericDraweeHierarchy_retryImage) {
                                z66Var.f = urd.t(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == uvb.GenericDraweeHierarchy_retryImageScaleType) {
                                z66Var.g = urd.x(typedArrayObtainStyledAttributes, index);
                            } else if (index == uvb.GenericDraweeHierarchy_failureImage) {
                                z66Var.h = urd.t(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == uvb.GenericDraweeHierarchy_failureImageScaleType) {
                                z66Var.i = urd.x(typedArrayObtainStyledAttributes, index);
                            } else if (index == uvb.GenericDraweeHierarchy_progressBarImageScaleType) {
                                z66Var.k = urd.x(typedArrayObtainStyledAttributes, index);
                            } else {
                                if (index == uvb.GenericDraweeHierarchy_progressBarAutoRotateInterval) {
                                    integer = typedArrayObtainStyledAttributes.getInteger(index, integer);
                                } else {
                                    int i7 = integer;
                                    if (index == uvb.GenericDraweeHierarchy_backgroundImage) {
                                        z66Var.m = urd.t(context2, typedArrayObtainStyledAttributes, index);
                                    } else if (index == uvb.GenericDraweeHierarchy_overlayImage) {
                                        Drawable drawableT2 = urd.t(context2, typedArrayObtainStyledAttributes, index);
                                        if (drawableT2 == null) {
                                            z66Var.n = null;
                                        } else {
                                            z66Var.n = Arrays.asList(drawableT2);
                                        }
                                    } else if (index == uvb.GenericDraweeHierarchy_roundAsCircle) {
                                        urd.w(z66Var).b = typedArrayObtainStyledAttributes.getBoolean(index, false);
                                    } else {
                                        if (index == uvb.GenericDraweeHierarchy_roundedCornerRadius) {
                                            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dimensionPixelSize);
                                        } else {
                                            int i8 = dimensionPixelSize;
                                            if (index == uvb.GenericDraweeHierarchy_roundTopLeft) {
                                                z7 = typedArrayObtainStyledAttributes.getBoolean(index, z7);
                                            } else if (index == uvb.GenericDraweeHierarchy_roundTopRight) {
                                                z9 = typedArrayObtainStyledAttributes.getBoolean(index, z9);
                                            } else if (index == uvb.GenericDraweeHierarchy_roundBottomLeft) {
                                                z13 = typedArrayObtainStyledAttributes.getBoolean(index, z13);
                                            } else if (index == uvb.GenericDraweeHierarchy_roundBottomRight) {
                                                z11 = typedArrayObtainStyledAttributes.getBoolean(index, z11);
                                            } else if (index == uvb.GenericDraweeHierarchy_roundTopStart) {
                                                z8 = typedArrayObtainStyledAttributes.getBoolean(index, z8);
                                            } else if (index == uvb.GenericDraweeHierarchy_roundTopEnd) {
                                                z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                                            } else if (index == uvb.GenericDraweeHierarchy_roundBottomStart) {
                                                z6 = typedArrayObtainStyledAttributes.getBoolean(index, z6);
                                            } else if (index == uvb.GenericDraweeHierarchy_roundBottomEnd) {
                                                z12 = typedArrayObtainStyledAttributes.getBoolean(index, z12);
                                            } else if (index == uvb.GenericDraweeHierarchy_roundWithOverlayColor) {
                                                pgc pgcVarW = urd.w(z66Var);
                                                i4 = i8;
                                                pgcVarW.d = typedArrayObtainStyledAttributes.getColor(index, 0);
                                                pgcVarW.a = 1;
                                                i5 = i7;
                                                int i9 = i5;
                                                dimensionPixelSize = i4;
                                                integer = i9;
                                            } else {
                                                i4 = i8;
                                                if (index == uvb.GenericDraweeHierarchy_roundingBorderWidth) {
                                                    pgc pgcVarW2 = urd.w(z66Var);
                                                    float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                                    pgcVarW2.getClass();
                                                    if (dimensionPixelSize2 >= 0.0f) {
                                                        i5 = i7;
                                                        z5 = true;
                                                    } else {
                                                        i5 = i7;
                                                        z5 = false;
                                                    }
                                                    ez3.k("the border width cannot be < 0", z5);
                                                    pgcVarW2.e = dimensionPixelSize2;
                                                } else {
                                                    i5 = i7;
                                                    if (index == uvb.GenericDraweeHierarchy_roundingBorderColor) {
                                                        urd.w(z66Var).f = typedArrayObtainStyledAttributes.getColor(index, 0);
                                                    } else if (index == uvb.GenericDraweeHierarchy_roundingBorderPadding) {
                                                        pgc pgcVarW3 = urd.w(z66Var);
                                                        float dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                                        pgcVarW3.getClass();
                                                        ez3.k("the padding cannot be < 0", dimensionPixelSize3 >= 0.0f);
                                                        pgcVarW3.g = dimensionPixelSize3;
                                                    }
                                                }
                                                int i92 = i5;
                                                dimensionPixelSize = i4;
                                                integer = i92;
                                            }
                                            dimensionPixelSize = i8;
                                        }
                                        integer = i7;
                                    }
                                    i4 = dimensionPixelSize;
                                    i5 = i7;
                                    int i922 = i5;
                                    dimensionPixelSize = i4;
                                    integer = i922;
                                }
                                i6++;
                                context2 = context;
                                indexCount = i3;
                            }
                            int i10 = dimensionPixelSize;
                            i5 = integer;
                            i4 = i10;
                            int i9222 = i5;
                            dimensionPixelSize = i4;
                            integer = i9222;
                            i6++;
                            context2 = context;
                            indexCount = i3;
                        }
                        i3 = indexCount;
                        int i102 = dimensionPixelSize;
                        i5 = integer;
                        i4 = i102;
                        int i92222 = i5;
                        dimensionPixelSize = i4;
                        integer = i92222;
                        i6++;
                        context2 = context;
                        indexCount = i3;
                    } catch (Throwable th) {
                        th = th;
                        typedArrayObtainStyledAttributes.recycle();
                        context.getResources().getConfiguration().getLayoutDirection();
                        throw th;
                    }
                }
                int i11 = dimensionPixelSize;
                int i12 = integer;
                typedArrayObtainStyledAttributes.recycle();
                if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
                    z = z7 && z10;
                    z2 = z9 && z8;
                    z3 = z11 && z6;
                    z4 = z13 && z12;
                    i2 = i11;
                    i = i12;
                } else {
                    z = z7 && z8;
                    z2 = z9 && z10;
                    i2 = i11;
                    i = i12;
                    boolean z14 = z11 && z12;
                    z4 = z13 && z6;
                    z3 = z14;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            i = 0;
            i2 = 0;
        }
        if (z66Var.j == null || i <= 0) {
            f = 0.0f;
        } else {
            Drawable drawable = z66Var.j;
            drawable.getClass();
            g80 g80Var = new g80(drawable);
            f = 0.0f;
            g80Var.Z = 0.0f;
            g80Var.w0 = false;
            g80Var.X = i;
            g80Var.Y = true;
            z66Var.j = g80Var;
        }
        if (i2 > 0) {
            urd.w(z66Var).c(z ? i2 : f, z2 ? i2 : f, z3 ? i2 : f, z4 ? i2 : f);
        }
        n06.s();
        setAspectRatio(z66Var.c);
        setHierarchy(z66Var.a());
        n06.s();
    }

    public a76(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        i(context, attributeSet);
    }

    public a76(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        i(context, attributeSet);
    }
}
