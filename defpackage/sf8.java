package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class sf8 {
    public int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public Object i;

    public sf8(zz2 zz2Var, k3d k3dVar, ypc ypcVar, wl9 wl9Var, kd3 kd3Var, yz9 yz9Var, i0a i0aVar) {
        this.b = zz2Var;
        this.c = k3dVar;
        this.d = ypcVar;
        this.e = wl9Var;
        this.f = kd3Var;
        this.g = yz9Var;
        this.h = i0aVar;
    }

    public ImageView a() {
        return (ImageView) ((t97) this.i).getValue();
    }

    public void b(int i) {
        ImageView imageViewA;
        float f;
        float f2;
        String str = (String) this.d;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Media viewer. New state media page: ".concat(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "REFRESH" : "LOADING" : "PAUSE" : "PLAY" : "NONE"), null);
        }
        if (i != 1) {
            ek8.d((ViewGroup) this.b, a(), -1);
            c(true);
            if (i == 4) {
                imageViewA = a();
                f = 4;
                f2 = dh4.c().getDisplayMetrics().density;
            } else {
                imageViewA = a();
                f = 14;
                f2 = dh4.c().getDisplayMetrics().density;
            }
            me4.o(f, f2, imageViewA);
        }
        int iT = hr1.t(i);
        if (iT == 0) {
            c(false);
        } else if (iT == 1) {
            a().setImageDrawable((Drawable) ((t97) this.g).getValue());
        } else if (iT == 2) {
            a().setImageDrawable((Drawable) ((t97) this.h).getValue());
        } else if (iT == 3) {
            a().setImageDrawable((ov6) this.e);
        } else {
            if (iT != 4) {
                throw new NoWhenBranchMatchedException();
            }
            a().setImageDrawable((Drawable) ((t97) this.f).getValue());
        }
        this.a = i;
    }

    public void c(boolean z) {
        a().setVisibility(z ? 0 : 8);
    }

    public sf8(v6e v6eVar, za6 za6Var) {
        this.b = v6eVar;
        this.c = za6Var;
        this.d = sf8.class.getName();
        ov6 ov6Var = new ov6();
        ov6Var.b = new int[]{0, rda.d.f.a};
        this.e = ov6Var;
        final int i = 0;
        this.f = ez3.O(3, new s16(this) { // from class: rf8
            public final /* synthetic */ sf8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                sf8 sf8Var = this.b;
                switch (i) {
                    case 0:
                        return js.q(phc.N1, -1, ((ViewGroup) sf8Var.b).getContext());
                    case 1:
                        return js.q(phc.L0, -1, ((ViewGroup) sf8Var.b).getContext());
                    case 2:
                        return js.q(phc.H0, -1, ((ViewGroup) sf8Var.b).getContext());
                    default:
                        ImageView imageView = new ImageView(((ViewGroup) sf8Var.b).getContext());
                        float f = 52;
                        imageView.setLayoutParams(new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), 17));
                        int i2 = qda.f.a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        js.D(shapeDrawable, -1728053248);
                        imageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i2), shapeDrawable, null));
                        me4.o(14, dh4.c().getDisplayMetrics().density, imageView);
                        imageView.setImageDrawable((Drawable) ((t97) sf8Var.g).getValue());
                        a24.Z(imageView, 300L, new eu5(13, sf8Var));
                        return imageView;
                }
            }
        });
        final int i2 = 1;
        this.g = ez3.O(3, new s16(this) { // from class: rf8
            public final /* synthetic */ sf8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                sf8 sf8Var = this.b;
                switch (i2) {
                    case 0:
                        return js.q(phc.N1, -1, ((ViewGroup) sf8Var.b).getContext());
                    case 1:
                        return js.q(phc.L0, -1, ((ViewGroup) sf8Var.b).getContext());
                    case 2:
                        return js.q(phc.H0, -1, ((ViewGroup) sf8Var.b).getContext());
                    default:
                        ImageView imageView = new ImageView(((ViewGroup) sf8Var.b).getContext());
                        float f = 52;
                        imageView.setLayoutParams(new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), 17));
                        int i22 = qda.f.a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        js.D(shapeDrawable, -1728053248);
                        imageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), shapeDrawable, null));
                        me4.o(14, dh4.c().getDisplayMetrics().density, imageView);
                        imageView.setImageDrawable((Drawable) ((t97) sf8Var.g).getValue());
                        a24.Z(imageView, 300L, new eu5(13, sf8Var));
                        return imageView;
                }
            }
        });
        final int i3 = 2;
        this.h = ez3.O(3, new s16(this) { // from class: rf8
            public final /* synthetic */ sf8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                sf8 sf8Var = this.b;
                switch (i3) {
                    case 0:
                        return js.q(phc.N1, -1, ((ViewGroup) sf8Var.b).getContext());
                    case 1:
                        return js.q(phc.L0, -1, ((ViewGroup) sf8Var.b).getContext());
                    case 2:
                        return js.q(phc.H0, -1, ((ViewGroup) sf8Var.b).getContext());
                    default:
                        ImageView imageView = new ImageView(((ViewGroup) sf8Var.b).getContext());
                        float f = 52;
                        imageView.setLayoutParams(new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), 17));
                        int i22 = qda.f.a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        js.D(shapeDrawable, -1728053248);
                        imageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), shapeDrawable, null));
                        me4.o(14, dh4.c().getDisplayMetrics().density, imageView);
                        imageView.setImageDrawable((Drawable) ((t97) sf8Var.g).getValue());
                        a24.Z(imageView, 300L, new eu5(13, sf8Var));
                        return imageView;
                }
            }
        });
        this.a = 1;
        final int i4 = 3;
        this.i = ez3.O(3, new s16(this) { // from class: rf8
            public final /* synthetic */ sf8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                sf8 sf8Var = this.b;
                switch (i4) {
                    case 0:
                        return js.q(phc.N1, -1, ((ViewGroup) sf8Var.b).getContext());
                    case 1:
                        return js.q(phc.L0, -1, ((ViewGroup) sf8Var.b).getContext());
                    case 2:
                        return js.q(phc.H0, -1, ((ViewGroup) sf8Var.b).getContext());
                    default:
                        ImageView imageView = new ImageView(((ViewGroup) sf8Var.b).getContext());
                        float f = 52;
                        imageView.setLayoutParams(new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), 17));
                        int i22 = qda.f.a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        js.D(shapeDrawable, -1728053248);
                        imageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), shapeDrawable, null));
                        me4.o(14, dh4.c().getDisplayMetrics().density, imageView);
                        imageView.setImageDrawable((Drawable) ((t97) sf8Var.g).getValue());
                        a24.Z(imageView, 300L, new eu5(13, sf8Var));
                        return imageView;
                }
            }
        });
    }
}
