package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;

/* loaded from: classes2.dex */
public final class vyb extends ViewGroup implements mhe {
    public final TextView A0;
    public final t3a B0;
    public final uyb C0;
    public final uyb D0;
    public final uyb E0;
    public boolean a;
    public ValueAnimator b;
    public final Paint c;
    public float o;
    public int w0;
    public int x0;
    public int y0;
    public int z0;
    public static final /* synthetic */ k77[] G0 = {new hc9(vyb.class, "isOwn", "isOwn()Z"), c3d.g(m7c.a, vyb.class, "reaction", "getReaction()Lru/ok/tamtam/models/message/reactions/Reaction;"), new hc9(vyb.class, NewHtcHomeBadger.COUNT, "getCount()I")};
    public static final xhd F0 = new xhd();
    public static final r7e H0 = new r7e(new k6b(15));

    public vyb(Context context) {
        super(context);
        this.c = new Paint(1);
        this.o = -1.0f;
        TextView textView = new TextView(context);
        nge ngeVar = nte.a;
        jp2.a.b(textView, yq4.b);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        textView.setTextColor(-1);
        this.A0 = textView;
        t3a t3aVar = new t3a(context);
        t3aVar.setHasBackground(false);
        F0.getClass();
        t3aVar.setReplaceInterpolator((PathInterpolator) H0.getValue());
        t3aVar.setTypography(jp2.h);
        this.B0 = t3aVar;
        this.C0 = new uyb(this, 0);
        this.D0 = new uyb(new ryb(""), this);
        this.E0 = new uyb(this, 2);
        setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 48.0f));
        addView(textView);
        addView(t3aVar);
    }

    private final float getEmojiCenterX() {
        TextView textView = this.A0;
        return (textView.getWidth() / 2.0f) + textView.getLeft();
    }

    public final void a(boolean z) {
        float f;
        long j;
        int i = 0;
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            vx3.f(valueAnimator);
        }
        float measuredWidth = getMeasuredWidth() - getEmojiCenterX();
        if (this.o == -1.0f) {
            this.o = z ? measuredWidth : 0.0f;
        }
        float f2 = this.o;
        Float fValueOf = Float.valueOf(f2);
        if (!(!(f2 == 0.0f))) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : measuredWidth;
        if (!z) {
            fFloatValue = this.o;
        }
        float f3 = z ? 0.0f : measuredWidth;
        Float fValueOf2 = Float.valueOf(fFloatValue);
        Float fValueOf3 = Float.valueOf(f3);
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = fValueOf3.floatValue();
        if (z) {
            f = this.o / measuredWidth;
            j = 350;
        } else {
            f = 1 - (this.o / measuredWidth);
            j = 500;
        }
        long j2 = (long) (f * j);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue2, fFloatValue3);
        valueAnimatorOfFloat.setDuration(j2);
        this.B0.setReplaceDuration(j2);
        F0.getClass();
        valueAnimatorOfFloat.setInterpolator((PathInterpolator) H0.getValue());
        valueAnimatorOfFloat.addUpdateListener(new c00(14, this));
        valueAnimatorOfFloat.addListener(new tyb(this, fFloatValue2, i));
        valueAnimatorOfFloat.addListener(new mf(6, this));
        valueAnimatorOfFloat.start();
        this.b = valueAnimatorOfFloat;
    }

    public final boolean b() {
        k77 k77Var = G0[0];
        return ((Boolean) this.C0.b).booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.a;
        Paint paint = this.c;
        t3a t3aVar = this.B0;
        if (z) {
            paint.setColor(this.x0);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
            float emojiCenterX = getEmojiCenterX();
            if (((int) this.o) + emojiCenterX > t3aVar.getRight()) {
                t3aVar.setTextColor(this.y0);
            } else {
                t3aVar.setTextColor(this.z0);
            }
            paint.setColor(this.w0);
            TextView textView = this.A0;
            canvas.drawCircle(emojiCenterX, (textView.getHeight() / 2.0f) + textView.getTop(), this.o, paint);
        } else {
            paint.setColor(b() ? this.w0 : this.x0);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
            t3aVar.setTextColor(b() ? this.y0 : this.z0);
        }
        super.dispatchDraw(canvas);
    }

    public final int getCount() {
        k77 k77Var = G0[2];
        return ((Number) this.E0.b).intValue();
    }

    public final ryb getReaction() {
        k77 k77Var = G0[1];
        return (ryb) this.D0.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iX = a24.X(10 * dh4.c().getDisplayMetrics().density);
        TextView textView = this.A0;
        n1g.D(textView, iX, (getMeasuredHeight() / 2) - (textView.getMeasuredHeight() / 2), 0, 12);
        int iB = rf0.b(4, dh4.c().getDisplayMetrics().density, textView.getMeasuredWidth(), iX);
        int measuredHeight = getMeasuredHeight() / 2;
        t3a t3aVar = this.B0;
        n1g.D(t3aVar, iB, measuredHeight - (t3aVar.getMeasuredHeight() / 2), 0, 12);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iX = a24.X(10 * dh4.c().getDisplayMetrics().density) * 2;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(a24.X(20 * dh4.c().getDisplayMetrics().density), 1073741824);
        TextView textView = this.A0;
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int iB = rf0.b(4, dh4.c().getDisplayMetrics().density, textView.getMeasuredWidth(), iX);
        t3a t3aVar = this.B0;
        t3aVar.measure(0, 0);
        setMeasuredDimension(t3aVar.getMeasuredWidth() + iB, Math.max(a24.X(28 * dh4.c().getDisplayMetrics().density), t3aVar.getMeasuredHeight()));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
    }

    public final void setCount(int i) {
        this.E0.o1(this, G0[2], Integer.valueOf(i));
    }

    public final void setOnChipClickListener(u16 u16Var) {
        a24.Z(this, 300L, new xv5(this, 23, u16Var));
    }

    public final void setOwn(boolean z) {
        this.C0.o1(this, G0[0], Boolean.valueOf(z));
    }

    public final void setReaction(ryb rybVar) {
        this.D0.o1(this, G0[1], rybVar);
    }
}
