package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class f81 extends Drawable implements Animatable {
    public static final /* synthetic */ k77[] w0;
    public final t97 X;
    public final idd Y;
    public final yj Z;
    public final Context a;
    public final Path b = new Path();
    public final hg c;
    public final ObjectAnimator o;

    static {
        hc9 hc9Var = new hc9(f81.class, "backgroundColor", "getBackgroundColor$calls_ui_release()Lone/me/calls/ui/animation/CallIndicatorWaveDrawable$Companion$BackgroundColor;");
        m7c.a.getClass();
        w0 = new k77[]{hc9Var};
    }

    public f81(Context context) {
        this.a = context;
        hg hgVar = new hg("waveX", 0);
        this.c = hgVar;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((Object) null, hgVar, 0, context.getResources().getDisplayMetrics().widthPixels);
        objectAnimatorOfInt.setDuration(1200L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.addUpdateListener(new c00(4, this));
        this.o = objectAnimatorOfInt;
        this.X = ez3.O(3, new c6(23, this));
        idd iddVarA = a();
        this.Y = iddVarA;
        this.Z = new yj(this);
        idd iddVarA2 = a();
        iddVarA.getClass();
        k77 k77Var = idd.E0[0];
        iddVarA2.b((fdd) iddVarA.w0.b);
    }

    public final idd a() {
        return (idd) this.X.getValue();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        hg hgVar = this.c;
        int iSave = canvas.save();
        try {
            if (this.o.isRunning()) {
                canvas.translate(-hgVar.a, 0.0f);
                Path path = this.b;
                canvas.clipOutPath(path);
                canvas.translate(getBounds().width(), 0.0f);
                canvas.clipOutPath(path);
                canvas.translate(hgVar.a - getBounds().width(), 0.0f);
                yj yjVar = this.Z;
                k77 k77Var = w0[0];
                int iOrdinal = ((e81) yjVar.b).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    canvas.drawColor(-15263716);
                }
            }
            a().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return a().isRunning() || this.o.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float fWidth = rect.width();
        float fHeight = rect.height();
        int iMax = Math.max(rect.height(), rect.width());
        idd iddVarA = a();
        iddVarA.C0.o1(iddVarA, idd.E0[6], Integer.valueOf(iMax / 2));
        a().setBounds(new Rect(0, 0, rect.width(), iMax));
        float f = 15;
        float f2 = 2;
        float fX = fHeight - (a24.X(dh4.c().getDisplayMetrics().density * f) / f2);
        Path path = this.b;
        path.rewind();
        path.moveTo(0.0f, fX);
        float f3 = fWidth / 3.0f;
        path.cubicTo(f3, fHeight - a24.X(dh4.c().getDisplayMetrics().density * f), f3 * f2, fHeight, fWidth, fHeight - (a24.X(f * dh4.c().getDisplayMetrics().density) / f2));
        path.lineTo(fWidth, fHeight);
        path.lineTo(0.0f, fHeight);
        path.lineTo(0.0f, fX);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        a().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        a().a(qda.a);
        a().start();
        this.o.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        a().a(qda.a);
        a().stop();
        this.o.cancel();
    }
}
