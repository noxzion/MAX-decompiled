package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;
import defpackage.cq0;
import defpackage.eaf;
import defpackage.sw2;
import defpackage.ylb;

/* loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {
    public static final int[] y0 = {R.attr.state_checked};
    public boolean o;
    public boolean w0;
    public boolean x0;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, ylb.imageButtonStyle);
        this.w0 = true;
        this.x0 = true;
        eaf.j(this, new cq0(1, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.o;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        return this.o ? View.mergeDrawableStates(super.onCreateDrawableState(i + 1), y0) : super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof sw2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        sw2 sw2Var = (sw2) parcelable;
        super.onRestoreInstanceState(sw2Var.a);
        setChecked(sw2Var.c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        sw2 sw2Var = new sw2(super.onSaveInstanceState());
        sw2Var.c = this.o;
        return sw2Var;
    }

    public void setCheckable(boolean z) {
        if (this.w0 != z) {
            this.w0 = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.w0 || this.o == z) {
            return;
        }
        this.o = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z) {
        this.x0 = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.x0) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.o);
    }
}
