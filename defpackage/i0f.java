package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i0f extends j0f {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public final int k;
    public String l;

    public i0f() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.l = null;
    }

    @Override // defpackage.j0f
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((j0f) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.j0f
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return zB;
            }
            zB |= ((j0f) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.l;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i0f(i0f i0fVar, yr yrVar) {
        g0f g0fVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.l = null;
        this.c = i0fVar.c;
        this.d = i0fVar.d;
        this.e = i0fVar.e;
        this.f = i0fVar.f;
        this.g = i0fVar.g;
        this.h = i0fVar.h;
        this.i = i0fVar.i;
        String str = i0fVar.l;
        this.l = str;
        this.k = i0fVar.k;
        if (str != null) {
            yrVar.put(str, this);
        }
        matrix.set(i0fVar.j);
        ArrayList arrayList = i0fVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof i0f) {
                this.b.add(new i0f((i0f) obj, yrVar));
            } else {
                if (obj instanceof h0f) {
                    h0f h0fVar = (h0f) obj;
                    h0f h0fVar2 = new h0f(h0fVar);
                    h0fVar2.f = 0.0f;
                    h0fVar2.h = 1.0f;
                    h0fVar2.i = 1.0f;
                    h0fVar2.j = 0.0f;
                    h0fVar2.k = 1.0f;
                    h0fVar2.l = 0.0f;
                    h0fVar2.m = Paint.Cap.BUTT;
                    h0fVar2.n = Paint.Join.MITER;
                    h0fVar2.o = 4.0f;
                    h0fVar2.e = h0fVar.e;
                    h0fVar2.f = h0fVar.f;
                    h0fVar2.h = h0fVar.h;
                    h0fVar2.g = h0fVar.g;
                    h0fVar2.c = h0fVar.c;
                    h0fVar2.i = h0fVar.i;
                    h0fVar2.j = h0fVar.j;
                    h0fVar2.k = h0fVar.k;
                    h0fVar2.l = h0fVar.l;
                    h0fVar2.m = h0fVar.m;
                    h0fVar2.n = h0fVar.n;
                    h0fVar2.o = h0fVar.o;
                    g0fVar = h0fVar2;
                } else if (obj instanceof g0f) {
                    g0fVar = new g0f((g0f) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.b.add(g0fVar);
                Object obj2 = g0fVar.b;
                if (obj2 != null) {
                    yrVar.put(obj2, g0fVar);
                }
            }
        }
    }
}
