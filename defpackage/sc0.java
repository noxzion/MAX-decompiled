package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import ru.ok.messages.views.widgets.TamAvatarView;

/* loaded from: classes2.dex */
public abstract class sc0 extends View {
    public boolean A0;
    public boolean B0;
    public mn4 a;
    public Drawable b;
    public lc0 c;
    public w6a o;
    public t52 w0;
    public pc0 x0;
    public i03 y0;
    public o2b z0;

    static {
        Math.round(Resources.getSystem().getDisplayMetrics().density * 40.0f);
    }

    public final void a(tf3 tf3Var, boolean z) {
        Drawable drawableB;
        tr6 tr6VarA;
        this.A0 = z;
        int i = this.z0.b(tf3Var.n()).a;
        int i2 = (i == 10 || i == 20 || i == 40) ? ((TamAvatarView) this).B0 ? zhc.y0 : zhc.x0 : 0;
        if (i2 == 0) {
            drawableB = null;
        } else {
            drawableB = gq3.b(getContext(), i2);
            if (i == 40) {
                c(drawableB);
            }
        }
        this.b = drawableB;
        lc0 lc0Var = new lc0(this.o, this.w0, this.x0, tf3Var);
        this.c = lc0Var;
        mn4 mn4Var = this.a;
        if (mn4Var != null) {
            ln4 ln4Var = mn4Var.o;
            ln4Var.getClass();
            ((y66) ln4Var).i(lc0Var.c(getContext()), 1);
        }
        i03 i03Var = this.y0;
        mn4 mn4Var2 = this.a;
        Uri uriB = this.c.b(i03Var.p());
        rr6 rr6Var = rr6.a;
        if (uriB == null || r1g.p(uriB.getPath())) {
            tr6VarA = null;
        } else {
            ur6 ur6VarD = ur6.d(uriB);
            ur6VarD.g = rr6Var;
            ur6VarD.l = getPostprocessor();
            tr6VarA = ur6VarD.a();
            a06.u().f(tr6VarA, null);
        }
        ywa ywaVar = a06.a.get();
        ywaVar.l = mn4Var2.X;
        ywaVar.k = true;
        if (tr6VarA != null) {
            ywaVar.e = tr6VarA;
        }
        if (tr6VarA == null) {
            mn4Var2.i(null);
        } else {
            mn4Var2.i(ywaVar.a());
        }
    }

    public final void b(Canvas canvas) {
        if (!this.A0 || this.b == null) {
            return;
        }
        double width = (int) ((getWidth() / 2.0f) - (getContext().getResources().getDisplayMetrics().density * 0.5f));
        canvas.save();
        canvas.translate((((int) ((-0.6946583704589973d) * width)) + r0) - (this.b.getIntrinsicWidth() / 2.0f), (r0 + (-((int) (width * (-0.7193398003386512d))))) - (this.b.getIntrinsicHeight() / 2.0f));
        Drawable drawable = this.b;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.b.getIntrinsicHeight());
        this.b.draw(canvas);
        canvas.restore();
    }

    public abstract void c(Drawable drawable);

    public mn4 getDraweeHolder() {
        return this.a;
    }

    public Drawable getForegroundCompat() {
        return getForeground();
    }

    public k1b getPostprocessor() {
        return new pha();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mn4 mn4Var = this.a;
        if (mn4Var != null) {
            mn4Var.g();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mn4 mn4Var = this.a;
        if (mn4Var != null) {
            mn4Var.h();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            super.onDraw(canvas);
            return;
        }
        int width = getWidth();
        int height = getHeight();
        lfc lfcVarE = this.a.e();
        try {
            lfcVarE.setBounds(0, 0, width, height);
            lfcVarE.draw(canvas);
        } catch (Throwable th) {
            udd.s("sc0", "failure to onDraw", th);
        }
        if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, getHeight() / 2.0f);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        super.onDrawForeground(canvas);
        b(canvas);
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        mn4 mn4Var = this.a;
        if (mn4Var != null) {
            mn4Var.g();
        }
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        mn4 mn4Var = this.a;
        if (mn4Var != null) {
            mn4Var.h();
        }
    }

    public void setForegroundCompat(Drawable drawable) {
        setForeground(drawable);
    }

    public void setSmallOnlineImage(boolean z) {
        this.B0 = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        mn4 mn4Var = this.a;
        if (mn4Var == null || mn4Var.e() != drawable) {
            return super.verifyDrawable(drawable);
        }
        return true;
    }
}
