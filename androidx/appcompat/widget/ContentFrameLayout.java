package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import defpackage.c9;
import defpackage.cme;
import defpackage.dn;
import defpackage.f7;
import defpackage.i7;
import defpackage.pl8;
import defpackage.s24;
import defpackage.sp3;
import defpackage.zbf;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {
    public TypedValue a;
    public TypedValue b;
    public TypedValue c;
    public TypedValue o;
    public TypedValue w0;
    public TypedValue x0;
    public final Rect y0;
    public sp3 z0;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.y0 = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.w0 == null) {
            this.w0 = new TypedValue();
        }
        return this.w0;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.x0 == null) {
            this.x0 = new TypedValue();
        }
        return this.x0;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.c == null) {
            this.c = new TypedValue();
        }
        return this.c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.o == null) {
            this.o = new TypedValue();
        }
        return this.o;
    }

    public TypedValue getMinWidthMajor() {
        if (this.a == null) {
            this.a = new TypedValue();
        }
        return this.a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.b == null) {
            this.b = new TypedValue();
        }
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp3 sp3Var = this.z0;
        if (sp3Var != null) {
            sp3Var.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        i7 i7Var;
        super.onDetachedFromWindow();
        sp3 sp3Var = this.z0;
        if (sp3Var != null) {
            dn dnVar = (dn) ((c9) sp3Var).b;
            s24 s24Var = dnVar.G0;
            if (s24Var != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) s24Var;
                actionBarOverlayLayout.e();
                ActionMenuView actionMenuView = ((cme) actionBarOverlayLayout.w0).a.a;
                if (actionMenuView != null && (i7Var = actionMenuView.w0) != null) {
                    i7Var.g();
                    f7 f7Var = i7Var.I0;
                    if (f7Var != null && f7Var.b()) {
                        f7Var.j.dismiss();
                    }
                }
            }
            if (dnVar.L0 != null) {
                dnVar.A0.getDecorView().removeCallbacks(dnVar.M0);
                if (dnVar.L0.isShowing()) {
                    try {
                        dnVar.L0.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                dnVar.L0 = null;
            }
            zbf zbfVar = dnVar.N0;
            if (zbfVar != null) {
                zbfVar.b();
            }
            pl8 pl8Var = dnVar.y(0).h;
            if (pl8Var != null) {
                pl8Var.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(sp3 sp3Var) {
        this.z0 = sp3Var;
    }
}
