package ru.ok.messages.messages.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.re;
import defpackage.wx2;
import defpackage.zvb;
import java.util.Formatter;
import java.util.IllegalFormatException;
import java.util.Locale;

/* loaded from: classes2.dex */
public class Chronometer extends AppCompatTextView {
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public String D0;
    public Formatter E0;
    public Locale F0;
    public final Object[] G0;
    public StringBuilder H0;
    public final StringBuilder I0;
    public boolean J0;
    public final re K0;
    public long y0;
    public boolean z0;

    public Chronometer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.G0 = new Object[1];
        this.I0 = new StringBuilder(8);
        this.K0 = new re(11, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zvb.Chronometer, 0, 0);
        setFormat(typedArrayObtainStyledAttributes.getString(zvb.Chronometer_format));
        setCountDown(typedArrayObtainStyledAttributes.getBoolean(zvb.Chronometer_countDown, false));
        typedArrayObtainStyledAttributes.recycle();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.y0 = jElapsedRealtime;
        k(jElapsedRealtime);
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Chronometer.class.getName();
    }

    public long getBase() {
        return this.y0;
    }

    public String getFormat() {
        return this.D0;
    }

    public wx2 getOnChronometerTickListener() {
        return null;
    }

    public final void j() {
        boolean z = this.z0 && this.A0 && isShown();
        if (z != this.B0) {
            re reVar = this.K0;
            if (z) {
                k(SystemClock.elapsedRealtime());
                postDelayed(reVar, 1000L);
            } else {
                removeCallbacks(reVar);
            }
            this.B0 = z;
        }
    }

    public final synchronized void k(long j) {
        try {
            long j2 = (this.J0 ? this.y0 - j : j - this.y0) / 1000;
            if (j2 < 0) {
                j2 = -j2;
            }
            String elapsedTime = DateUtils.formatElapsedTime(this.I0, j2);
            if (this.D0 != null) {
                Locale locale = Locale.getDefault(Locale.Category.DISPLAY);
                if (this.E0 == null || !locale.equals(this.F0)) {
                    this.F0 = locale;
                    this.E0 = new Formatter(this.H0, locale);
                }
                this.H0.setLength(0);
                Object[] objArr = this.G0;
                objArr[0] = elapsedTime;
                try {
                    this.E0.format(this.D0, objArr);
                    elapsedTime = this.H0.toString();
                } catch (IllegalFormatException unused) {
                    if (!this.C0) {
                        this.C0 = true;
                    }
                }
            }
            setText(elapsedTime);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.z0 = false;
        j();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.z0 = i == 0;
        j();
    }

    public void setBase(long j) {
        this.y0 = j;
        k(SystemClock.elapsedRealtime());
    }

    public void setCountDown(boolean z) {
        this.J0 = z;
        k(SystemClock.elapsedRealtime());
    }

    public void setFormat(String str) {
        this.D0 = str;
        if (str == null || this.H0 != null) {
            return;
        }
        this.H0 = new StringBuilder(str.length() * 2);
    }

    public void setOnChronometerTickListener(wx2 wx2Var) {
    }

    public void setStarted(boolean z) {
        this.A0 = z;
        j();
    }
}
