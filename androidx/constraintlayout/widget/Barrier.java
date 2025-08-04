package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.ff3;
import defpackage.gwb;
import defpackage.jg0;
import defpackage.pe3;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Barrier extends pe3 {
    public int A0;
    public jg0 B0;
    public int z0;

    public Barrier(Context context) {
        super(context);
        this.a = new int[32];
        this.y0 = new HashMap();
        this.c = context;
        h(null);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.B0.t0;
    }

    public int getMargin() {
        return this.B0.u0;
    }

    public int getType() {
        return this.z0;
    }

    @Override // defpackage.pe3
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        jg0 jg0Var = new jg0();
        jg0Var.s0 = 0;
        jg0Var.t0 = true;
        jg0Var.u0 = 0;
        jg0Var.v0 = false;
        this.B0 = jg0Var;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, gwb.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == gwb.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == gwb.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.B0.t0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == gwb.ConstraintLayout_Layout_barrierMargin) {
                    this.B0.u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.o = this.B0;
        k();
    }

    @Override // defpackage.pe3
    public final void i(ff3 ff3Var, boolean z) {
        int i = this.z0;
        this.A0 = i;
        if (z) {
            if (i == 5) {
                this.A0 = 1;
            } else if (i == 6) {
                this.A0 = 0;
            }
        } else if (i == 5) {
            this.A0 = 0;
        } else if (i == 6) {
            this.A0 = 1;
        }
        if (ff3Var instanceof jg0) {
            ((jg0) ff3Var).s0 = this.A0;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.B0.t0 = z;
    }

    public void setDpMargin(int i) {
        this.B0.u0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.B0.u0 = i;
    }

    public void setType(int i) {
        this.z0 = i;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
