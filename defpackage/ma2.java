package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ma2 implements ho2, jte {
    public final Context a;
    public final s16 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final r7e i;
    public final r7e j;
    public final r7e k;
    public final r7e l;
    public final r7e m;
    public final r7e n;
    public final r7e o;
    public final r7e p;
    public final r7e q;
    public final r7e r;
    public final r7e s;
    public final ja2 t = new ja2(this);
    public final String u = ma2.class.getName();
    public final la2 v;

    public ma2(Context context, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, pae paeVar, t97 t97Var6, jq2 jq2Var) {
        this.a = context;
        this.b = jq2Var;
        this.c = t97Var2;
        this.d = t97Var;
        this.e = t97Var4;
        this.f = t97Var3;
        this.g = t97Var5;
        this.h = t97Var6;
        final int i = 3;
        this.i = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        int i2 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i2);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i3 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i3);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i4 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i4);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i5 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i5);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i6 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i6);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i7 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i7);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i8 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i8);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i9 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i9);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i2 = 5;
        this.j = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i3 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i3);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i4 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i4);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i5 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i5);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i6 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i6);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i7 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i7);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i8 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i8);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i9 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i9);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i3 = 6;
        this.k = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i4 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i4);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i5 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i5);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i6 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i6);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i7 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i7);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i8 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i8);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i9 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i9);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i4 = 7;
        this.l = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i42 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i42);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i5 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i5);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i6 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i6);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i7 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i7);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i8 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i8);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i9 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i9);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i5 = 8;
        this.m = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i42 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i42);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i52 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i52);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i6 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i6);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i7 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i7);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i8 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i8);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i9 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i9);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i6 = 9;
        this.n = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i42 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i42);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i52 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i52);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i62 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i62);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i7 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i7);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i8 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i8);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i9 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i9);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i7 = 10;
        this.o = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i42 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i42);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i52 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i52);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i62 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i62);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i72 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i72);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i8 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i8);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i9 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i9);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i8 = 0;
        this.p = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i42 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i42);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i52 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i52);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i62 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i62);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i72 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i72);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i82 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i82);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i9 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i9);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i9 = 1;
        this.q = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i42 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i42);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i52 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i52);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i62 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i62);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i72 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i72);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i82 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i82);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i92 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i92);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i10 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i10);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i10 = 2;
        this.r = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i42 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i42);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i52 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i52);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i62 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i62);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i72 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i72);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i82 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i82);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i92 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i92);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i102 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i102);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i11 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i11);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        final int i11 = 4;
        this.s = new r7e(new s16(this) { // from class: fa2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        int i22 = phc.x1;
                        Context context2 = this.b.a;
                        Drawable drawableN = am7.n(context2, i22);
                        if (drawableN == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN, rf0.d(km4.y0, context2).c);
                        return drawableN;
                    case 1:
                        int i32 = phc.j2;
                        Context context3 = this.b.a;
                        Drawable drawableN2 = am7.n(context3, i32);
                        if (drawableN2 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN2, rf0.d(km4.y0, context3).c);
                        return drawableN2;
                    case 2:
                        int i42 = phc.H1;
                        Context context4 = this.b.a;
                        Drawable drawableN3 = am7.n(context4, i42);
                        if (drawableN3 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN3, rf0.d(km4.y0, context4).b);
                        return drawableN3;
                    case 3:
                        int i52 = phc.Y1;
                        Context context5 = this.b.a;
                        Drawable drawableN4 = am7.n(context5, i52);
                        if (drawableN4 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN4, rf0.d(km4.y0, context5).i);
                        return drawableN4;
                    case 4:
                        return new bi5(new kte(km4.y0.n(this.b.a).g(), new hd1(12)), vh5.a, 4);
                    case 5:
                        int i62 = phc.q;
                        Context context6 = this.b.a;
                        Drawable drawableN5 = am7.n(context6, i62);
                        if (drawableN5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN5, rf0.d(km4.y0, context6).i);
                        return drawableN5;
                    case 6:
                        int i72 = phc.z;
                        Context context7 = this.b.a;
                        Drawable drawableN6 = am7.n(context7, i72);
                        if (drawableN6 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN6, rf0.d(km4.y0, context7).i);
                        return drawableN6;
                    case 7:
                        int i82 = phc.n1;
                        Context context8 = this.b.a;
                        Drawable drawableN7 = am7.n(context8, i82);
                        if (drawableN7 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN7, rf0.d(km4.y0, context8).i);
                        return drawableN7;
                    case 8:
                        int i92 = phc.Q;
                        Context context9 = this.b.a;
                        Drawable drawableN8 = am7.n(context9, i92);
                        if (drawableN8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN8, rf0.d(km4.y0, context9).i);
                        return drawableN8;
                    case 9:
                        int i102 = phc.y1;
                        Context context10 = this.b.a;
                        Drawable drawableN9 = am7.n(context10, i102);
                        if (drawableN9 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN9, rf0.d(km4.y0, context10).i);
                        return drawableN9;
                    default:
                        int i112 = phc.l2;
                        Context context11 = this.b.a;
                        Drawable drawableN10 = am7.n(context11, i112);
                        if (drawableN10 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        js.D(drawableN10, rf0.d(km4.y0, context11).i);
                        return drawableN10;
                }
            }
        });
        this.v = new la2(t97Var2, t97Var, this);
        context.registerComponentCallbacks(new ga2(0, this));
        ez3.N(new ck5((t0c) km4.y0.n(context).x0, new ka2(this, null), 5), n1g.a(((n3a) paeVar).a()));
    }

    public static /* synthetic */ SpannableString e(ma2 ma2Var, i22 i22Var, xm8 xm8Var, int i) {
        return ma2Var.d(i22Var, xm8Var, i, false);
    }

    public final boolean a(int i, i22 i22Var, xm8 xm8Var, SpannableStringBuilder spannableStringBuilder, boolean z) {
        if (i != 1 && !z && !xm8Var.a.v()) {
            s59 s59Var = km4.y0;
            Context context = this.a;
            int i2 = 6;
            tf3 tf3Var = xm8Var.b;
            if (tf3Var == null || tf3Var.n() != ((Number) this.b.invoke()).longValue()) {
                if (i22Var.H()) {
                    az9 az9Var = new az9(context, dz9.a);
                    String strP = tf3Var.p(fj0.a);
                    if (strP != null) {
                        try {
                            az9Var.c(strP);
                        } catch (Throwable th) {
                            udd.s(this.u, "fail to set avatar url", th);
                            ((pv3) this.h.getValue()).a("ONEME-4183", th);
                            az9Var.b(new ub0(tf3Var.m(), tf3Var.n()));
                        }
                    } else {
                        az9Var.b(new ub0(tf3Var.m(), tf3Var.n()));
                    }
                    udd.c(spannableStringBuilder, (char) 8203, new bi5(az9Var, (vh5) null, i2));
                    spannableStringBuilder.append((char) 8288);
                    udd.c(spannableStringBuilder, (char) 8203, new wld(a24.X(4 * dh4.c().getDisplayMetrics().density)));
                    spannableStringBuilder.append((char) 8288);
                    udd.d(spannableStringBuilder, String.valueOf(tf3Var.d()), new whe(s59Var.n(context).g(), new hd1(9)));
                    spannableStringBuilder.append((char) 8288);
                    if (tf3Var.u()) {
                        spannableStringBuilder.append(" ");
                        spannableStringBuilder.setSpan(new c1f(context, 1, true, new hd1(10)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((char) 8288);
                    }
                    udd.d(spannableStringBuilder, ":", new whe(s59Var.n(context).g(), new hd1(11)));
                    spannableStringBuilder.append((char) 8288);
                    udd.c(spannableStringBuilder, (char) 8203, new wld(a24.X(6 * dh4.c().getDisplayMetrics().density)));
                    return true;
                }
            } else if (i22Var.H()) {
                udd.d(spannableStringBuilder, hr1.g(context.getString(whc.E), ":"), new whe(s59Var.n(context).g(), new hd1(13)));
                spannableStringBuilder.append((char) 8288);
                udd.c(spannableStringBuilder, (char) 8203, new wld(a24.X(6 * dh4.c().getDisplayMetrics().density)));
                spannableStringBuilder.append((char) 8288);
                return true;
            }
        }
        return false;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, xm8 xm8Var, boolean z) {
        List list;
        Drawable drawable;
        o00 o00VarD;
        o00 o00VarD2;
        vo8 vo8Var = xm8Var.a;
        dyc dycVarK = pw4.a;
        if (vo8Var == null) {
            udd.s(this.u, "Empty MessageDb while process message", null);
        } else if (vo8Var.o()) {
            dycVarK = cs.K(new Drawable[]{(Drawable) this.i.getValue()});
        } else if (vo8Var.u()) {
            dycVarK = cs.K(new Drawable[]{(Drawable) this.j.getValue()});
        } else if (vo8Var.w()) {
            dycVarK = cs.K(new Drawable[]{(Drawable) this.k.getValue()});
        } else if (vo8Var.s()) {
            dycVarK = cs.K(new Drawable[]{(Drawable) this.l.getValue()});
        } else if (vo8Var.x()) {
            dycVarK = cs.K(new Drawable[]{(Drawable) this.m.getValue()});
        } else if (vo8Var.t()) {
            o00 o00VarD3 = vo8Var.d();
            if (o00VarD3 == null || !o00VarD3.d() || (o00VarD2 = vo8Var.d()) == null || !o00VarD2.b()) {
                o00 o00VarD4 = vo8Var.d();
                if (o00VarD4 == null || !o00VarD4.d()) {
                    o00 o00VarD5 = vo8Var.d();
                    if (o00VarD5 == null || o00VarD5.d() || (o00VarD = vo8Var.d()) == null || !o00VarD.b()) {
                        o00 o00VarD6 = vo8Var.d();
                        r7e r7eVar = this.n;
                        drawable = (o00VarD6 == null || !o00VarD6.d()) ? (Drawable) r7eVar.getValue() : (Drawable) r7eVar.getValue();
                    } else {
                        drawable = (Drawable) this.p.getValue();
                    }
                } else {
                    drawable = (Drawable) this.o.getValue();
                }
            } else {
                drawable = (Drawable) this.q.getValue();
            }
            dycVarK = cs.K(new Drawable[]{drawable});
        } else {
            jj7 jj7Var = vo8Var.D0;
            dyc dycVarS = (jj7Var == null || (list = (List) jj7Var.a) == null) ? null : myc.S(myc.Q(new es(2, list), new ka(this, 3, xm8Var)), 3);
            if (dycVarS != null) {
                dycVarK = dycVarS;
            }
        }
        List listU = myc.U(dycVarK);
        if (!(!listU.isEmpty())) {
            listU = null;
        }
        if (listU != null) {
            if (!z) {
                udd.c(spannableStringBuilder, (char) 8203, new wld(a24.X(6 * dh4.c().getDisplayMetrics().density)));
                spannableStringBuilder.append((char) 8288);
            }
            int i = 0;
            for (Object obj : listU) {
                int i2 = i + 1;
                if (i < 0) {
                    p23.G();
                    throw null;
                }
                udd.c(spannableStringBuilder, (char) 8203, new bi5((Drawable) obj, vh5.a, 4));
                spannableStringBuilder.append((char) 8288);
                if (i < listU.size() - 1) {
                    udd.c(spannableStringBuilder, (char) 8203, new wld(a24.X(2 * dh4.c().getDisplayMetrics().density)));
                    spannableStringBuilder.append((char) 8288);
                }
                i = i2;
            }
            udd.c(spannableStringBuilder, (char) 8203, new wld(a24.X(6 * dh4.c().getDisplayMetrics().density)));
            spannableStringBuilder.append((char) 8288);
        }
    }

    public final void c(int i, i22 i22Var, xm8 xm8Var, SpannableStringBuilder spannableStringBuilder, boolean z) throws Resources.NotFoundException {
        Object[] spans;
        vo8 vo8Var = xm8Var.a;
        Object[] spans2 = null;
        bmd bmdVar = null;
        if (vo8Var == null) {
            udd.s(this.u, "Empty MessageDb while process message", null);
            return;
        }
        if (vo8Var.B()) {
            String strF = ((dhe) this.e.getValue()).f(this.a, (w6a) this.d.getValue(), xm8Var.a, false, true, true, false, ((Number) this.b.invoke()).longValue(), false);
            if (strF != null) {
                spannableStringBuilder.append((CharSequence) strF);
                return;
            }
            return;
        }
        if (vo8Var.u()) {
            spannableStringBuilder.append((CharSequence) dhe.j(this.a, vo8Var.e(), (zf3) this.g.getValue(), false, false));
            return;
        }
        if (vo8Var.A()) {
            o1b o1bVar = xm8Var.X;
            o1bVar.f = i22Var;
            w6a w6aVar = o1bVar.a;
            o1bVar.i(i22Var, w6aVar.f(), w6aVar.e());
            CharSequence charSequence = o1bVar.g;
            if (charSequence != null) {
                int i2 = bmd.a;
                bmd bmdVarF = oa2.F(charSequence, true);
                try {
                    spans = bmdVarF.getSpans(0, bmdVarF.length(), ClickableSpan.class);
                } catch (Throwable unused) {
                    spans = null;
                }
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spans;
                if (clickableSpanArr != null) {
                    for (ClickableSpan clickableSpan : clickableSpanArr) {
                        bmdVarF.removeSpan(clickableSpan);
                    }
                }
                try {
                    spans2 = bmdVarF.getSpans(0, bmdVarF.length(), URLSpan.class);
                } catch (Throwable unused2) {
                }
                URLSpan[] uRLSpanArr = (URLSpan[]) spans2;
                if (uRLSpanArr != null) {
                    int length = uRLSpanArr.length;
                    while (i < length) {
                        bmdVarF.removeSpan(uRLSpanArr[i]);
                        i++;
                    }
                }
                bmdVar = bmdVarF;
            }
            if (bmdVar != null) {
                spannableStringBuilder.append((CharSequence) bmdVar);
                return;
            }
            return;
        }
        if (vo8Var.v()) {
            t00 t00VarF = vo8Var.f();
            if ((t00VarF != null ? t00VarF.a : null) == s00.y0) {
                if (!z) {
                    udd.c(spannableStringBuilder, (char) 8203, new wld(a24.X(6 * dh4.c().getDisplayMetrics().density)));
                    spannableStringBuilder.append((char) 8288);
                }
                spannableStringBuilder.append((CharSequence) this.a.getString(rhc.r0));
                spannableStringBuilder.append(": ");
                spannableStringBuilder.append((CharSequence) e(this, i22Var, xm8Var.o, 1));
                return;
            }
        }
        if (vo8Var.t()) {
            spannableStringBuilder.append((CharSequence) dhe.h(this.a, vo8Var, false, true, ((Number) this.b.invoke()).longValue()));
            return;
        }
        if (vo8Var.o() && xm8Var.a() != null) {
            xm8 xm8VarA = xm8Var.a();
            while (xm8VarA.a() != null) {
                xm8VarA = xm8VarA.a();
            }
            spannableStringBuilder.append((CharSequence) d(i22Var, xm8VarA, i, true));
            return;
        }
        if (i == 2) {
            i22Var.g0();
            CharSequence charSequence2 = i22Var.z0;
            CharSequence charSequence3 = (((charSequence2 == null || charSequence2.length() == 0) ? 1 : 0) ^ 1) != 0 ? charSequence2 : null;
            if (charSequence3 != null) {
                spannableStringBuilder.append(charSequence3);
                return;
            }
            return;
        }
        if (i == 1) {
            int iE = (int) (ah4.e(nte.l.g(yq4.b)) * dh4.c().getDisplayMetrics().density);
            o1b o1bVar2 = xm8Var.X;
            o1bVar2.f = i22Var;
            if (!o1bVar2.q) {
                vo8 vo8Var2 = o1bVar2.d;
                String strA = o1bVar2.a(i22Var, vo8Var2);
                w6a w6aVar2 = o1bVar2.a;
                o1bVar2.j = w6aVar2.j(w6aVar2.j.b(iE, strA), vo8Var2.V0, iE);
                o1bVar2.q = true;
            }
            CharSequence charSequence4 = o1bVar2.j;
            if (charSequence4 != null) {
                spannableStringBuilder.append(charSequence4);
            }
        }
    }

    public final SpannableString d(i22 i22Var, xm8 xm8Var, int i, boolean z) {
        Object kccVar;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            boolean z2 = a(i, i22Var, xm8Var, spannableStringBuilder, z) || spannableStringBuilder.length() == 0;
            b(spannableStringBuilder, xm8Var, z2);
            c(i, i22Var, xm8Var, spannableStringBuilder, z2);
            kccVar = jue.a;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s(this.u, "FAILURE process last message for chatRow", thA);
            ((pv3) this.h.getValue()).a("ONEME-16071", new IllegalStateException("FAILURE process last message for chatRow", thA));
        }
        for (Object obj : spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), uu7.class)) {
            spannableStringBuilder.removeSpan((uu7) obj);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final CharSequence f(long j) {
        yb9 yb9Var;
        Map mapA = ((iv6) this.c.getValue()).a(j);
        if (mapA == null) {
            return null;
        }
        if (mapA.isEmpty()) {
            yb9Var = pq7.a;
        } else {
            yb9 yb9Var2 = new yb9(mapA.size());
            for (Map.Entry entry : mapA.entrySet()) {
                yb9Var2.e(((Number) entry.getKey()).longValue(), entry.getValue());
            }
            yb9Var = yb9Var2;
        }
        if (yb9Var == null) {
            return null;
        }
        return (CharSequence) this.v.c(new ia2(j, yb9Var));
    }
}
