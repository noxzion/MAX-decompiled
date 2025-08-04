package defpackage;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class xp6 extends OneMeDraweeView {
    public static final /* synthetic */ k77[] N0 = {new hc9(xp6.class, "overlayDrawable", "getOverlayDrawable()Landroid/graphics/drawable/Drawable;"), c3d.g(m7c.a, xp6.class, "imageAttach", "getImageAttach()Lone/me/messages/list/loader/model/ImageAttachConfig;"), new hc9(xp6.class, "imageInfo", "getImageInfo()Lcom/facebook/imagepipeline/image/ImageInfo;")};
    public static final nv4 O0 = new nv4();
    public final wp6 G0;
    public final wp6 H0;
    public s16 I0;
    public final wp6 J0;
    public int K0;
    public int L0;
    public final t97 M0;

    public xp6(Context context) {
        super(context);
        this.G0 = new wp6(this, 1);
        this.H0 = new wp6(tp6.m, this);
        this.I0 = new fs5(12);
        this.J0 = new wp6(this, 0);
        this.M0 = ez3.O(3, new cc3(context, 9));
        setId(a7a.M);
        r75 r75Var = ((y66) getHierarchy()).e;
        r75Var.A0 = 0;
        if (r75Var.z0 == 1) {
            r75Var.z0 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setup(tp6 tp6Var) throws NumberFormatException {
        tr6 tr6VarA;
        y66 y66Var = (y66) getHierarchy();
        y66Var.h(tp6Var.i);
        boolean z = tp6Var.j;
        y66Var.k(z ? (Drawable) this.M0.getValue() : getOverlayDrawable());
        tr6 tr6VarA2 = null;
        hbc hbcVar = tp6Var.h;
        if (z) {
            tr6VarA = null;
        } else {
            ur6 ur6VarD = ur6.d(tp6Var.b);
            ur6VarD.d = hbcVar;
            tr6VarA = ur6VarD.a();
        }
        Uri uri = tp6Var.g;
        if (uri != null) {
            ur6 ur6VarD2 = ur6.d(uri);
            ur6VarD2.d = hbcVar;
            tr6VarA2 = ur6VarD2.a();
        }
        o(tr6VarA, tr6VarA2);
    }

    public final tp6 getImageAttach() {
        k77 k77Var = N0[1];
        return (tp6) this.H0.b;
    }

    public final oq6 getImageInfo() {
        k77 k77Var = N0[2];
        return (oq6) this.J0.b;
    }

    public final int getMeasuredLayoutHeight() {
        return this.K0;
    }

    public final int getMeasuredLayoutWidth() {
        return this.L0;
    }

    public final s16 getOnFinalImageSetCallback() {
        return this.I0;
    }

    public final Drawable getOverlayDrawable() {
        k77 k77Var = N0[0];
        return (Drawable) this.G0.b;
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
            return;
        }
        int i3 = getImageAttach().c;
        int i4 = getImageAttach().d;
        if (i3 <= 0 || i4 <= 0) {
            i4 = size / 2;
            i3 = size;
        }
        int i5 = getImageAttach().f;
        int iX = a24.X(120 * dh4.c().getDisplayMetrics().density);
        int iMin = Math.min(size, size);
        int i6 = iMin / 2;
        float f = i4;
        float f2 = i3;
        int i7 = (int) ((f / f2) * iMin);
        nv4 nv4Var = O0;
        if (iMin >= i6 && i7 >= iX && i7 <= i5) {
            urd.E(iMin, i7, i3, i4, nv4Var);
        } else if (i7 < iX) {
            urd.E(iMin, iX, i3, i4, nv4Var);
        } else {
            int i8 = (int) ((f2 / f) * i5);
            if (i8 < i6 || i5 < iX) {
                urd.E(i6, i5, i3, i4, nv4Var);
            } else {
                urd.E(i8, i5, i3, i4, nv4Var);
            }
        }
        this.K0 = nv4Var.c;
        this.L0 = nv4Var.b;
        setMeasuredDimension(nv4Var.d, nv4Var.e);
    }

    @Override // one.me.sdk.uikit.common.views.OneMeDraweeView
    public final void p(oq6 oq6Var, Animatable animatable) {
        if (getImageAttach().e && animatable != null) {
            animatable.start();
        }
        setImageInfo(oq6Var);
        this.I0.invoke();
    }

    public final void setImageAttach(tp6 tp6Var) {
        this.H0.o1(this, N0[1], tp6Var);
    }

    public final void setImageInfo(oq6 oq6Var) {
        this.J0.o1(this, N0[2], oq6Var);
    }

    public final void setOnFinalImageSetCallback(s16 s16Var) {
        this.I0 = s16Var;
    }

    public final void setOverlayDrawable(Drawable drawable) {
        this.G0.o1(this, N0[0], drawable);
    }
}
