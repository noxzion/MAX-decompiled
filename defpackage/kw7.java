package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class kw7 extends Drawable.ConstantState {
    public ead a;
    public zs4 b;
    public ColorStateList c;
    public ColorStateList d;
    public final ColorStateList e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public Rect h;
    public final float i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public final float o;
    public int p;
    public int q;
    public int r;
    public final int s;
    public final boolean t;
    public final Paint.Style u;

    public kw7(ead eadVar) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        this.u = Paint.Style.FILL_AND_STROKE;
        this.a = eadVar;
        this.b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        lw7 lw7Var = new lw7(this);
        lw7Var.X = true;
        return lw7Var;
    }

    public kw7(kw7 kw7Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        this.u = Paint.Style.FILL_AND_STROKE;
        this.a = kw7Var.a;
        this.b = kw7Var.b;
        this.k = kw7Var.k;
        this.c = kw7Var.c;
        this.d = kw7Var.d;
        this.g = kw7Var.g;
        this.f = kw7Var.f;
        this.l = kw7Var.l;
        this.i = kw7Var.i;
        this.r = kw7Var.r;
        this.p = kw7Var.p;
        this.t = kw7Var.t;
        this.j = kw7Var.j;
        this.m = kw7Var.m;
        this.n = kw7Var.n;
        this.o = kw7Var.o;
        this.q = kw7Var.q;
        this.s = kw7Var.s;
        this.e = kw7Var.e;
        this.u = kw7Var.u;
        if (kw7Var.h != null) {
            this.h = new Rect(kw7Var.h);
        }
    }
}
