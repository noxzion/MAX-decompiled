package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class rn extends mn {
    public final SeekBar X;
    public Drawable Y;
    public ColorStateList Z;
    public PorterDuff.Mode w0;
    public boolean x0;
    public boolean y0;

    public rn(SeekBar seekBar) {
        super(0, seekBar);
        this.Z = null;
        this.w0 = null;
        this.x0 = false;
        this.y0 = false;
        this.X = seekBar;
    }

    @Override // defpackage.mn
    public final void Q(AttributeSet attributeSet, int i) {
        super.Q(attributeSet, i);
        SeekBar seekBar = this.X;
        ydc ydcVarD = ydc.D(seekBar.getContext(), attributeSet, nwb.AppCompatSeekBar, i, 0);
        SeekBar seekBar2 = this.X;
        Context context = seekBar2.getContext();
        int[] iArr = nwb.AppCompatSeekBar;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(seekBar2, context, iArr, attributeSet, (TypedArray) ydcVarD.c, i, 0);
        Drawable drawableZ = ydcVarD.z(nwb.AppCompatSeekBar_android_thumb);
        if (drawableZ != null) {
            seekBar.setThumb(drawableZ);
        }
        Drawable drawableY = ydcVarD.y(nwb.AppCompatSeekBar_tickMark);
        Drawable drawable = this.Y;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.Y = drawableY;
        if (drawableY != null) {
            drawableY.setCallback(seekBar);
            vm4.b(drawableY, seekBar.getLayoutDirection());
            if (drawableY.isStateful()) {
                drawableY.setState(seekBar.getDrawableState());
            }
            X();
        }
        seekBar.invalidate();
        int i2 = nwb.AppCompatSeekBar_tickMarkTintMode;
        TypedArray typedArray = (TypedArray) ydcVarD.c;
        if (typedArray.hasValue(i2)) {
            this.w0 = bn4.c(typedArray.getInt(nwb.AppCompatSeekBar_tickMarkTintMode, -1), this.w0);
            this.y0 = true;
        }
        if (typedArray.hasValue(nwb.AppCompatSeekBar_tickMarkTint)) {
            this.Z = ydcVarD.w(nwb.AppCompatSeekBar_tickMarkTint);
            this.x0 = true;
        }
        ydcVarD.E();
        X();
    }

    public final void X() {
        Drawable drawable = this.Y;
        if (drawable != null) {
            if (this.x0 || this.y0) {
                Drawable drawableMutate = drawable.mutate();
                this.Y = drawableMutate;
                if (this.x0) {
                    um4.h(drawableMutate, this.Z);
                }
                if (this.y0) {
                    um4.i(this.Y, this.w0);
                }
                if (this.Y.isStateful()) {
                    this.Y.setState(this.X.getDrawableState());
                }
            }
        }
    }

    public final void Y(Canvas canvas) {
        if (this.Y != null) {
            int max = this.X.getMax();
            if (max > 1) {
                int intrinsicWidth = this.Y.getIntrinsicWidth();
                int intrinsicHeight = this.Y.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.Y.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.Y.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
