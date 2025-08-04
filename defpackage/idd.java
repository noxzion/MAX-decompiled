package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class idd extends Drawable implements Animatable, mhe {
    public static final /* synthetic */ k77[] E0 = {new hc9(idd.class, "colorState", "getColorState()Lone/me/sdk/uikit/common/emptyview/ShineAnimatedDrawable$Companion$ColorState;"), c3d.g(m7c.a, idd.class, "rotationValues", "getRotationValues()[F"), new hc9(idd.class, "rotationDirection", "getRotationDirection()Lone/me/sdk/uikit/common/emptyview/ShineAnimatedDrawable$Companion$RotateDirection;"), new hc9(idd.class, "rotationDuration", "getRotationDuration()J"), new hc9(idd.class, "scaleValues", "getScaleValues()[F"), new hc9(idd.class, "scaleDuration", "getScaleDuration()J"), new hc9(idd.class, "shapeHeight", "getShapeHeight()Ljava/lang/Integer;"), new hc9(idd.class, "isScaleAnimationEnabled", "isScaleAnimationEnabled()Z")};
    public static final float[] F0 = {1.0f, 0.33f, 1.0f};
    public static final float[] G0 = {0.0f, 359.0f};
    public final hdd A0;
    public final hdd B0;
    public final hdd C0;
    public final hdd D0;
    public final hhb X;
    public final ObjectAnimator Y;
    public final ObjectAnimator Z;
    public final Context a;
    public final ShapeDrawable[] b;
    public final wia[] c;
    public final hhb o;
    public final hdd w0;
    public final hdd x0;
    public final hdd y0;
    public final hdd z0;

    public idd(Context context) {
        this.a = context;
        s59 s59Var = km4.y0;
        this.b = new ShapeDrawable[]{a06.d(s59Var.n(context).g().f().a.a), a06.d(s59Var.n(context).g().f().a.b), a06.d(s59Var.n(context).g().f().a.c), a06.d(s59Var.n(context).g().f().a.d)};
        wia[] wiaVarArr = new wia[4];
        for (int i = 0; i < 4; i++) {
            wiaVarArr[i] = new wia(new hhb("x"), new hhb("y"));
        }
        this.c = wiaVarArr;
        hhb hhbVar = new hhb("scaleXY", 1.0f);
        this.o = hhbVar;
        hhb hhbVar2 = new hhb("rotation", 0.0f);
        this.X = hhbVar2;
        float[] fArr = F0;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, hhbVar, Arrays.copyOf(fArr, fArr.length));
        objectAnimatorOfFloat.setDuration(8000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        final int i2 = 0;
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: edd
            public final /* synthetic */ idd b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i2) {
                    case 0:
                        this.b.invalidateSelf();
                        break;
                    default:
                        this.b.invalidateSelf();
                        break;
                }
            }
        });
        this.Y = objectAnimatorOfFloat;
        float[] fArr2 = G0;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, hhbVar2, Arrays.copyOf(fArr2, fArr2.length));
        objectAnimatorOfFloat2.setDuration(8000L);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        final int i3 = 1;
        objectAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: edd
            public final /* synthetic */ idd b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        this.b.invalidateSelf();
                        break;
                    default:
                        this.b.invalidateSelf();
                        break;
                }
            }
        });
        this.Z = objectAnimatorOfFloat2;
        this.w0 = new hdd(this, 0);
        this.x0 = new hdd(fArr2, this, 1);
        this.y0 = new hdd(this, 2);
        this.z0 = new hdd(this, 3);
        this.A0 = new hdd(fArr, this, 4);
        this.B0 = new hdd(this, 5);
        this.C0 = new hdd(this, 6);
        this.D0 = new hdd(this, 7);
    }

    public final void a(pda pdaVar) {
        int[] iArr;
        int i = 0;
        k77 k77Var = E0[0];
        int iOrdinal = ((fdd) this.w0.b).ordinal();
        if (iOrdinal == 0) {
            iArr = new int[]{pdaVar.f().a.a, pdaVar.f().a.b, pdaVar.f().a.c, pdaVar.f().a.d};
        } else if (iOrdinal == 1) {
            iArr = new int[]{-12940805, -10285313, -5616385, -16745729};
        } else if (iOrdinal == 2) {
            iArr = new int[]{-16745729, -13908427, -14904446, -15024573};
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iArr = new int[]{-9803158, -6645094, -8882570, -10197916};
        }
        int length = iArr.length;
        int i2 = 0;
        while (i < length) {
            this.b[i2].getPaint().setColor(iArr[i]);
            i++;
            i2++;
        }
    }

    public final void b(fdd fddVar) {
        this.w0.o1(this, E0[0], fddVar);
    }

    public final void c(boolean z) {
        this.D0.o1(this, E0[7], Boolean.valueOf(z));
    }

    public final void d() {
        k77 k77Var = E0[7];
        if (((Boolean) this.D0.b).booleanValue()) {
            ObjectAnimator objectAnimator = this.Y;
            if (objectAnimator.isRunning()) {
                return;
            }
            objectAnimator.start();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        float fCenterX = getBounds().centerX();
        float fCenterY = getBounds().centerY();
        canvas.rotate(this.X.a, fCenterX, fCenterY);
        float f = this.o.a;
        canvas.scale(f, f, fCenterX, fCenterY);
        ShapeDrawable[] shapeDrawableArr = this.b;
        int length = shapeDrawableArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            ShapeDrawable shapeDrawable = shapeDrawableArr[i];
            int i3 = i2 + 1;
            wia wiaVar = this.c[i2];
            hhb hhbVar = (hhb) wiaVar.a;
            hhb hhbVar2 = (hhb) wiaVar.b;
            float f2 = hhbVar.a;
            float f3 = hhbVar2.a;
            int iSave = canvas.save();
            canvas.translate(f2, f3);
            try {
                shapeDrawable.draw(canvas);
                canvas.restoreToCount(iSave);
                i++;
                i2 = i3;
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.Z.isRunning() || this.Y.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        k77 k77Var = E0[6];
        Integer num = (Integer) this.C0.b;
        int iIntValue = num != null ? num.intValue() : Math.min(rect.width() / 2, rect.height() / 2);
        int i = iIntValue / 2;
        int i2 = 0;
        for (ShapeDrawable shapeDrawable : this.b) {
            float f = iIntValue;
            shapeDrawable.getShape().resize(f, f);
            shapeDrawable.setBounds(0, 0, iIntValue, iIntValue);
        }
        wia[] wiaVarArr = this.c;
        int length = wiaVarArr.length;
        int i3 = 0;
        while (i2 < length) {
            wia wiaVar = wiaVarArr[i2];
            int i4 = i3 + 1;
            float f2 = i;
            double d = i3 * 1.5707964f;
            float fCos = (((float) Math.cos(d)) * f2) + rect.left + i;
            float fSin = (f2 * ((float) Math.sin(d))) + rect.top + i;
            ((hhb) wiaVar.a).a = fCos;
            ((hhb) wiaVar.b).a = fSin;
            i2++;
            i3 = i4;
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        a(pdaVar);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        for (ShapeDrawable shapeDrawable : this.b) {
            shapeDrawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        for (ShapeDrawable shapeDrawable : this.b) {
            shapeDrawable.getPaint().setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        udd.q("ShineAnimatedDrawable", "start()");
        d();
        this.Z.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        udd.q("ShineAnimatedDrawable", "stop()");
        ObjectAnimator objectAnimator = this.Y;
        if (objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        this.Z.cancel();
    }
}
