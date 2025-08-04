package ru.ok.messages.settings.view;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import com.google.android.material.ComGoogleAndroidMaterialR$style;
import defpackage.dh4;
import defpackage.fi0;
import defpackage.pjd;
import defpackage.vmb;
import defpackage.xvb;
import defpackage.zg4;
import defpackage.zvb;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u0019\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lru/ok/messages/settings/view/SliderWithCustomTicks;", "Lpjd;", "", "", "valueFrom", "Ljue;", "setValueFrom", "(F)V", "valueTo", "setValueTo", "stepSize", "setStepSize", "", "color", "setBackgroundColor", "(I)V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class SliderWithCustomTicks extends pjd implements fi0 {
    public final int O1;
    public float[] P1;
    public boolean Q1;
    public final Paint R1;
    public final Paint S1;
    public final Paint T1;
    public final int U1;
    public final float V1;

    public SliderWithCustomTicks(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.value});
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setValue(typedArrayObtainStyledAttributes.getFloat(0, 0.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.O1 = getResources().getDimensionPixelOffset(vmb.mtrl_slider_track_height);
        this.P1 = new float[0];
        this.Q1 = true;
        Paint paint = new Paint(1);
        this.R1 = paint;
        Paint paint2 = new Paint(1);
        this.S1 = paint2;
        Paint paint3 = new Paint(1);
        this.T1 = paint3;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, xvb.Slider, 0, ComGoogleAndroidMaterialR$style.Widget_MaterialComponents_Slider);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(xvb.Slider_tickColor);
        int i = zHasValue ? xvb.Slider_tickColor : xvb.Slider_tickColorInactive;
        int i2 = zHasValue ? xvb.Slider_tickColor : xvb.Slider_tickColorActive;
        paint.setColor(typedArrayObtainStyledAttributes2.getColor(i, 0));
        paint2.setColor(typedArrayObtainStyledAttributes2.getColor(i2, 0));
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, zvb.SliderWithCustomTicks, 0, 0);
        int i3 = zvb.SliderWithCustomTicks_tickRadius;
        zg4.b();
        this.U1 = typedArrayObtainStyledAttributes3.getDimensionPixelSize(i3, dh4.b((int) 4.0f));
        this.V1 = typedArrayObtainStyledAttributes3.getDimension(zvb.SliderWithCustomTicks_normalValue, 0.0f);
        typedArrayObtainStyledAttributes3.recycle();
        if (getBackground() instanceof ColorDrawable) {
            paint3.setColor(((ColorDrawable) getBackground()).getColor());
        }
        this.E0.add(this);
    }

    @Override // defpackage.xi0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = 0;
        if (this.Q1 && getStepSize() > 0.0f) {
            int iMin = Math.min((int) (((getValueTo() - getValueFrom()) / getStepSize()) + 1), (getTrackWidth() / (getTrackHeight() * 2)) + 1) * 2;
            if (this.P1.length != iMin) {
                this.P1 = new float[iMin];
            }
            float trackWidth = getTrackWidth() / (r2 - 1);
            for (int i2 = 0; i2 < iMin; i2 += 2) {
                this.P1[i2] = ((i2 / 2) * trackWidth) + getTrackSidePadding();
                this.P1[i2 + 1] = this.O1;
            }
            this.Q1 = false;
        }
        if (getStepSize() <= 0.0f) {
            return;
        }
        int value = (int) (getValue() - getValueFrom());
        int valueFrom = (int) (this.V1 - getValueFrom());
        float f = this.U1;
        int length = this.P1.length / 2;
        while (i < length) {
            Paint paint = this.T1;
            Paint paint2 = this.R1;
            Paint paint3 = this.S1;
            if (i == valueFrom && i != value) {
                float[] fArr = this.P1;
                int i3 = i * 2;
                int i4 = i3 + 1;
                canvas.drawCircle(fArr[i3], fArr[i4], getThumbRadius(), i < value ? paint3 : paint2);
                float[] fArr2 = this.P1;
                canvas.drawCircle(fArr2[i3], fArr2[i4], f, paint);
                float[] fArr3 = this.P1;
                float f2 = fArr3[i3];
                float f3 = fArr3[i4];
                float f4 = f / 2.0f;
                if (i < value) {
                    paint2 = paint3;
                }
                canvas.drawCircle(f2, f3, f4, paint2);
            } else if (i < value) {
                float[] fArr4 = this.P1;
                int i5 = i * 2;
                int i6 = i5 + 1;
                canvas.drawCircle(fArr4[i5], fArr4[i6], f, paint3);
                float[] fArr5 = this.P1;
                canvas.drawCircle(fArr5[i5], fArr5[i6], f / 2.0f, paint);
            } else if (i > value) {
                float[] fArr6 = this.P1;
                int i7 = i * 2;
                int i8 = i7 + 1;
                canvas.drawCircle(fArr6[i7], fArr6[i8], f, paint2);
                float[] fArr7 = this.P1;
                canvas.drawCircle(fArr7[i7], fArr7[i8], f / 2.0f, paint);
            }
            i++;
        }
    }

    @Override // defpackage.xi0, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Q1 = true;
    }

    @Override // android.view.View
    @SuppressLint({"ResourceType"})
    public void setBackgroundColor(int color) {
        super.setBackgroundColor(color);
        this.T1.setColor(color);
    }

    @Override // defpackage.pjd
    public void setStepSize(float stepSize) {
        super.setStepSize(stepSize);
        this.Q1 = true;
    }

    @Override // defpackage.pjd
    public void setValueFrom(float valueFrom) {
        super.setValueFrom(valueFrom);
        this.Q1 = true;
    }

    @Override // defpackage.pjd
    public void setValueTo(float valueTo) {
        super.setValueTo(valueTo);
        this.Q1 = true;
    }
}
