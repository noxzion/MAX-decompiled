package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class rj4 extends FrameLayout {
    public tg a;
    public final AppCompatTextView b;
    public final ShapeDrawable c;
    public final fs o;
    public qe4 w0;

    public rj4(Context context, int i) {
        super(context);
        zg4 zg4VarB = zg4.b();
        Resources resources = context.getResources();
        fs fsVar = new fs();
        fsVar.addFrame(resources.getDrawable(zhc.z0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.G0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.H0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.I0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.J0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.K0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.L0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.M0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.N0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.A0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.B0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.C0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.D0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.E0), 50);
        fsVar.addFrame(resources.getDrawable(zhc.F0), 50);
        this.o = fsVar;
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext(), null);
        appCompatImageView.setImageDrawable(this.o);
        int i2 = zg4VarB.t;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = zg4VarB.i;
        if (i == 1) {
            appCompatImageView.setRotationY(180.0f);
        }
        addView(appCompatImageView, layoutParams);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.b = appCompatTextView;
        appCompatTextView.setTextColor(-1);
        this.b.setTextSize(zg4VarB.F);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = zg4VarB.i;
        addView(this.b, layoutParams2);
        int color = Color.parseColor("#40FFFFFF");
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.c = shapeDrawable;
        shapeDrawable.getPaint().setColor(color);
        setBackground(this.c);
        int iB = dh4.b((int) 180.0f);
        if (i == 1) {
            float f = iB;
            setCorners(new float[]{0.0f, 0.0f, f, f, f, f, 0.0f, 0.0f});
        } else {
            float f2 = iB;
            setCorners(new float[]{f2, f2, 0.0f, 0.0f, 0.0f, 0.0f, f2, f2});
        }
    }

    private void setCorners(float[] fArr) {
        this.c.setShape(new RoundRectShape(fArr, null, null));
    }

    public final void a() {
        if (getVisibility() == 8) {
            return;
        }
        if (this.a == null) {
            setVisibility(8);
            return;
        }
        qe4 qe4Var = this.w0;
        if (qe4Var != null) {
            qe4Var.r();
        }
        this.o.stop();
        this.w0 = this.a.g(this);
    }

    public final void b() {
        if (getVisibility() == 0) {
            return;
        }
        if (this.a == null) {
            setVisibility(0);
            return;
        }
        if (this.o.isRunning()) {
            return;
        }
        qe4 qe4Var = this.w0;
        if (qe4Var != null) {
            qe4Var.r();
        }
        this.o.start();
        this.w0 = this.a.j(this);
    }

    public final void c(int i) {
        if (i == 0) {
            this.b.setText("");
        } else {
            this.b.setText(getResources().getString(cic.v2, Integer.valueOf(i)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o.stop();
        qe4 qe4Var = this.w0;
        if (qe4Var != null) {
            qe4Var.r();
        }
    }

    public void setAnimations(tg tgVar) {
        this.a = tgVar;
    }
}
