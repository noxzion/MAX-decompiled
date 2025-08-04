package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import defpackage.bdf;
import defpackage.ff3;
import defpackage.gwb;
import defpackage.qj5;
import defpackage.sj0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Flow extends bdf {
    public qj5 B0;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // defpackage.bdf, defpackage.pe3
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        qj5 qj5Var = new qj5();
        qj5Var.s0 = 0;
        qj5Var.t0 = 0;
        qj5Var.u0 = 0;
        qj5Var.v0 = 0;
        qj5Var.w0 = 0;
        qj5Var.x0 = 0;
        qj5Var.y0 = false;
        qj5Var.z0 = 0;
        qj5Var.A0 = 0;
        qj5Var.B0 = new sj0(0);
        qj5Var.C0 = null;
        qj5Var.D0 = -1;
        qj5Var.E0 = -1;
        qj5Var.F0 = -1;
        qj5Var.G0 = -1;
        qj5Var.H0 = -1;
        qj5Var.I0 = -1;
        qj5Var.J0 = 0.5f;
        qj5Var.K0 = 0.5f;
        qj5Var.L0 = 0.5f;
        qj5Var.M0 = 0.5f;
        qj5Var.N0 = 0.5f;
        qj5Var.O0 = 0.5f;
        qj5Var.P0 = 0;
        qj5Var.Q0 = 0;
        qj5Var.R0 = 2;
        qj5Var.S0 = 2;
        qj5Var.T0 = 0;
        qj5Var.U0 = -1;
        qj5Var.V0 = 0;
        qj5Var.W0 = new ArrayList();
        qj5Var.X0 = null;
        qj5Var.Y0 = null;
        qj5Var.Z0 = null;
        qj5Var.b1 = 0;
        this.B0 = qj5Var;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, gwb.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == gwb.ConstraintLayout_Layout_android_orientation) {
                    this.B0.V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_android_padding) {
                    qj5 qj5Var2 = this.B0;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    qj5Var2.s0 = dimensionPixelSize;
                    qj5Var2.t0 = dimensionPixelSize;
                    qj5Var2.u0 = dimensionPixelSize;
                    qj5Var2.v0 = dimensionPixelSize;
                } else if (index == gwb.ConstraintLayout_Layout_android_paddingStart) {
                    qj5 qj5Var3 = this.B0;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    qj5Var3.u0 = dimensionPixelSize2;
                    qj5Var3.w0 = dimensionPixelSize2;
                    qj5Var3.x0 = dimensionPixelSize2;
                } else if (index == gwb.ConstraintLayout_Layout_android_paddingEnd) {
                    this.B0.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_android_paddingLeft) {
                    this.B0.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_android_paddingTop) {
                    this.B0.s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_android_paddingRight) {
                    this.B0.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_android_paddingBottom) {
                    this.B0.t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_wrapMode) {
                    this.B0.T0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.B0.D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.B0.E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.B0.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.B0.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.B0.G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.B0.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.B0.J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == gwb.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.B0.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == gwb.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.B0.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == gwb.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.B0.M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == gwb.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.B0.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == gwb.ConstraintLayout_Layout_flow_verticalBias) {
                    this.B0.K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == gwb.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.B0.R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == gwb.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.B0.S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == gwb.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.B0.P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_verticalGap) {
                    this.B0.Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == gwb.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.B0.U0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.o = this.B0;
        k();
    }

    @Override // defpackage.pe3
    public final void i(ff3 ff3Var, boolean z) {
        qj5 qj5Var = this.B0;
        int i = qj5Var.u0;
        if (i > 0 || qj5Var.v0 > 0) {
            if (z) {
                qj5Var.w0 = qj5Var.v0;
                qj5Var.x0 = i;
            } else {
                qj5Var.w0 = i;
                qj5Var.x0 = qj5Var.v0;
            }
        }
    }

    @Override // defpackage.bdf
    public final void l(qj5 qj5Var, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (qj5Var == null) {
            setMeasuredDimension(0, 0);
        } else {
            qj5Var.V(mode, size, mode2, size2);
            setMeasuredDimension(qj5Var.z0, qj5Var.A0);
        }
    }

    @Override // defpackage.pe3, android.view.View
    public final void onMeasure(int i, int i2) {
        l(this.B0, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.B0.L0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.B0.F0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.B0.M0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.B0.G0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.B0.R0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.B0.J0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.B0.P0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.B0.D0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.B0.N0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.B0.H0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.B0.O0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.B0.I0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.B0.U0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.B0.V0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        qj5 qj5Var = this.B0;
        qj5Var.s0 = i;
        qj5Var.t0 = i;
        qj5Var.u0 = i;
        qj5Var.v0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.B0.t0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.B0.w0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.B0.x0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.B0.s0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.B0.S0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.B0.K0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.B0.Q0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.B0.E0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.B0.T0 = i;
        requestLayout();
    }
}
