package ru.ok.messages.settings.view;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.widget.SeekBar;
import defpackage.e44;
import defpackage.fa7;
import defpackage.ga7;
import defpackage.k6;
import defpackage.o2a;
import defpackage.qn;
import defpackage.vl;
import defpackage.yhc;
import defpackage.zg4;
import ru.ok.messages.settings.FrgBaseSettings;

/* loaded from: classes2.dex */
public class LedSeekBar extends qn implements SeekBar.OnSeekBarChangeListener {
    public final int b;
    public fa7 c;
    public final int[] o;
    public final ShapeDrawable w0;

    public LedSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = ((o2a) vl.b()).n().c.u();
        getContext();
        zg4 zg4VarB = zg4.b();
        int i = zg4VarB.n;
        this.b = zg4VarB.b;
        int dimension = (int) getResources().getDimension(yhc.d);
        setPadding(dimension, 0, dimension, 0);
        setProgressDrawable(new k6(this));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        this.w0 = shapeDrawable;
        shapeDrawable.setBounds(0, 0, i, i);
        this.w0.setIntrinsicHeight(i);
        this.w0.setIntrinsicWidth(i);
        setThumb(this.w0);
        setThumbOffset(i / 2);
        setOnSeekBarChangeListener(this);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int[] iArr = this.o;
        int length = (int) ((iArr.length / getMax()) * i);
        if (length > iArr.length - 1) {
            length = iArr.length - 1;
        }
        this.w0.getPaint().setColor(this.o[length]);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        int progress = getProgress();
        int[] iArr = this.o;
        int length = (int) ((iArr.length / getMax()) * progress);
        if (length > iArr.length - 1) {
            length = iArr.length - 1;
        }
        float max = getMax() / this.o.length;
        setProgress((int) ((max / 2.0f) + (length * max)));
        fa7 fa7Var = this.c;
        if (fa7Var != null) {
            int i = this.o[length];
            e44 e44Var = (e44) fa7Var;
            ga7 ga7Var = (ga7) e44Var.b;
            FrgBaseSettings frgBaseSettings = (FrgBaseSettings) e44Var.c;
            if (frgBaseSettings != null) {
                frgBaseSettings.v1(ga7Var.P0.a, Integer.valueOf(i));
            } else {
                ga7Var.getClass();
            }
        }
    }

    public void setColor(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.o;
            if (i3 >= iArr.length) {
                break;
            }
            if (i == iArr[i3]) {
                i2 = i3;
                break;
            }
            i3++;
        }
        float max = getMax() / this.o.length;
        setProgress((int) ((max / 2.0f) + (i2 * max)));
    }

    public void setListener(fa7 fa7Var) {
        this.c = fa7Var;
    }
}
