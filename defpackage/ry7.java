package defpackage;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class ry7 extends OneMeDraweeView {
    public static final /* synthetic */ k77[] O0 = {new hc9(ry7.class, "imageInfo", "getImageInfo()Lcom/facebook/imagepipeline/image/ImageInfo;"), c3d.g(m7c.a, ry7.class, "imageAttach", "getImageAttach()Lone/me/messages/list/loader/model/ImageAttachConfig;"), new hc9(ry7.class, "overlayDrawable", "getOverlayDrawable()Landroid/graphics/drawable/Drawable;")};
    public final qy7 G0;
    public final t97 H0;
    public int I0;
    public final qy7 J0;
    public final qy7 K0;
    public s16 L0;
    public boolean M0;
    public boolean N0;

    public ry7(Context context) {
        super(context);
        this.G0 = new qy7(this, 0);
        this.H0 = ez3.O(3, new cc3(context, 14));
        this.J0 = new qy7(tp6.m, this);
        this.K0 = new qy7(this, 2);
        this.L0 = new ib7(12);
        r75 r75Var = ((y66) getHierarchy()).e;
        r75Var.A0 = 0;
        if (r75Var.z0 == 1) {
            r75Var.z0 = 0;
        }
    }

    private final sxa getDownloadDrawable() {
        return (sxa) this.H0.getValue();
    }

    private final oq6 getImageInfo() {
        k77 k77Var = O0[0];
        return (oq6) this.G0.b;
    }

    private final void setImageInfo(oq6 oq6Var) {
        this.G0.o1(this, O0[0], oq6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setup(tp6 tp6Var) throws NumberFormatException {
        tr6 tr6VarA;
        y66 y66Var = (y66) getHierarchy();
        y66Var.h(tp6Var.i);
        boolean z = tp6Var.j;
        y66Var.k(z ? getDownloadDrawable() : getOverlayDrawable());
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

    public final int getBlurOffset() {
        return Math.abs(this.I0);
    }

    public final boolean getIgnoreCropCriteria() {
        return this.N0;
    }

    public final tp6 getImageAttach() {
        k77 k77Var = O0[1];
        return (tp6) this.J0.b;
    }

    public final s16 getOnFinalImageSetCallback() {
        return this.L0;
    }

    public final Drawable getOverlayDrawable() {
        k77 k77Var = O0[2];
        return (Drawable) this.K0.b;
    }

    public final boolean getUseMaxDimensionsOnMeasure() {
        return this.M0;
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
            return;
        }
        float f2 = getImageAttach().c / getImageAttach().d;
        this.I0 = 0;
        if (f2 == 1.0f) {
            if (this.M0 || getImageAttach().c > 291) {
                setMeasuredDimension(size, size);
                return;
            } else if (getImageAttach().c > 140) {
                float f3 = 256;
                setMeasuredDimension(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
                return;
            } else {
                float f4 = 140;
                setMeasuredDimension(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                return;
            }
        }
        if (f2 >= 1.0f) {
            if (f2 > 1.0f) {
                if (f2 > 2.3333333f) {
                    int iX = a24.X(72 * dh4.c().getDisplayMetrics().density);
                    int i3 = (int) (size / f2);
                    int i4 = iX - i3;
                    if (i4 <= iX * 0.25f) {
                        setMeasuredDimension(size, iX);
                        return;
                    } else {
                        this.I0 = (i4 * (-1)) / 2;
                        setMeasuredDimension(size, i3);
                        return;
                    }
                }
                if (this.M0 || getImageAttach().c > 291) {
                    setMeasuredDimension(size, (int) (size / f2));
                    return;
                } else if (getImageAttach().c > 212) {
                    setMeasuredDimension(a24.X(dh4.c().getDisplayMetrics().density * 256), (int) (a24.X(r7 * dh4.c().getDisplayMetrics().density) / f2));
                    return;
                } else {
                    setMeasuredDimension(a24.X(dh4.c().getDisplayMetrics().density * 212), (int) (a24.X(r7 * dh4.c().getDisplayMetrics().density) / f2));
                    return;
                }
            }
            return;
        }
        if (f2 < 0.42857143f) {
            int iX2 = a24.X(165 * dh4.c().getDisplayMetrics().density);
            float f5 = 384;
            int iX3 = (int) (a24.X(dh4.c().getDisplayMetrics().density * f5) * f2);
            if (!this.N0 && iX2 - iX3 <= iX2 * 0.25f) {
                setMeasuredDimension(iX2, a24.X(f5 * dh4.c().getDisplayMetrics().density));
                return;
            } else {
                this.I0 = (iX2 - iX3) / 2;
                setMeasuredDimension(iX3, a24.X(f5 * dh4.c().getDisplayMetrics().density));
                return;
            }
        }
        if (this.M0 || getImageAttach().c > 291) {
            float f6 = 384;
            int iX4 = (int) (a24.X(dh4.c().getDisplayMetrics().density * f6) * f2);
            f = iX4 > size ? size / iX4 : 1.0f;
            setMeasuredDimension((int) (iX4 * f), (int) (f * a24.X(f6 * dh4.c().getDisplayMetrics().density)));
            return;
        }
        if (getImageAttach().c <= 120) {
            setMeasuredDimension((int) (a24.X(dh4.c().getDisplayMetrics().density * r7) * f2), a24.X(280 * dh4.c().getDisplayMetrics().density));
        } else {
            float f7 = 345;
            int iX5 = (int) (a24.X(dh4.c().getDisplayMetrics().density * f7) * f2);
            f = iX5 > size ? size / iX5 : 1.0f;
            setMeasuredDimension((int) (iX5 * f), (int) (f * a24.X(f7 * dh4.c().getDisplayMetrics().density)));
        }
    }

    @Override // one.me.sdk.uikit.common.views.OneMeDraweeView
    public final void p(oq6 oq6Var, Animatable animatable) {
        if (getImageAttach().e && animatable != null) {
            animatable.start();
        }
        setImageInfo(oq6Var);
        this.L0.invoke();
    }

    public final boolean r() {
        return this.I0 < 0;
    }

    public final void setIgnoreCropCriteria(boolean z) {
        this.N0 = z;
    }

    public final void setImageAttach(tp6 tp6Var) {
        this.J0.o1(this, O0[1], tp6Var);
    }

    public final void setOnFinalImageSetCallback(s16 s16Var) {
        this.L0 = s16Var;
    }

    public final void setOverlayDrawable(Drawable drawable) {
        this.K0.o1(this, O0[2], drawable);
    }

    public final void setUseMaxDimensionsOnMeasure(boolean z) {
        this.M0 = z;
    }
}
