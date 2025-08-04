package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.apache.http.cookie.ClientCookie;
import org.webrtc.PeerConnectionFactory;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class o0f extends f0f {
    public static final PorterDuff.Mode y0 = PorterDuff.Mode.SRC_IN;
    public boolean X;
    public boolean Y;
    public final float[] Z;
    public m0f b;
    public PorterDuffColorFilter c;
    public ColorFilter o;
    public final Matrix w0;
    public final Rect x0;

    public o0f() {
        this.Y = true;
        this.Z = new float[9];
        this.w0 = new Matrix();
        this.x0 = new Rect();
        m0f m0fVar = new m0f();
        m0fVar.c = null;
        m0fVar.d = y0;
        m0fVar.b = new l0f();
        this.b = m0fVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return false;
        }
        um4.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.x0;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.o;
        if (colorFilter == null) {
            colorFilter = this.c;
        }
        Matrix matrix = this.w0;
        canvas.getMatrix(matrix);
        float[] fArr = this.Z;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && vm4.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        m0f m0fVar = this.b;
        Bitmap bitmap = m0fVar.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != m0fVar.f.getHeight()) {
            m0fVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            m0fVar.k = true;
        }
        if (this.Y) {
            m0f m0fVar2 = this.b;
            if (m0fVar2.k || m0fVar2.g != m0fVar2.c || m0fVar2.h != m0fVar2.d || m0fVar2.j != m0fVar2.e || m0fVar2.i != m0fVar2.b.getRootAlpha()) {
                m0f m0fVar3 = this.b;
                m0fVar3.f.eraseColor(0);
                Canvas canvas2 = new Canvas(m0fVar3.f);
                l0f l0fVar = m0fVar3.b;
                l0fVar.a(l0fVar.g, l0f.p, canvas2, iMin, iMin2);
                m0f m0fVar4 = this.b;
                m0fVar4.g = m0fVar4.c;
                m0fVar4.h = m0fVar4.d;
                m0fVar4.i = m0fVar4.b.getRootAlpha();
                m0fVar4.j = m0fVar4.e;
                m0fVar4.k = false;
            }
        } else {
            m0f m0fVar5 = this.b;
            m0fVar5.f.eraseColor(0);
            Canvas canvas3 = new Canvas(m0fVar5.f);
            l0f l0fVar2 = m0fVar5.b;
            l0fVar2.a(l0fVar2.g, l0f.p, canvas3, iMin, iMin2);
        }
        m0f m0fVar6 = this.b;
        if (m0fVar6.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (m0fVar6.l == null) {
                Paint paint2 = new Paint();
                m0fVar6.l = paint2;
                paint2.setFilterBitmap(true);
            }
            m0fVar6.l.setAlpha(m0fVar6.b.getRootAlpha());
            m0fVar6.l.setColorFilter(colorFilter);
            paint = m0fVar6.l;
        }
        canvas.drawBitmap(m0fVar6.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getAlpha() : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.a;
        return drawable != null ? um4.c(drawable) : this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.a != null) {
            return new n0f(this.a.getConstantState());
        }
        this.b.a = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.isAutoMirrored() : this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            m0f m0fVar = this.b;
            if (m0fVar != null) {
                l0f l0fVar = m0fVar.b;
                if (l0fVar.n == null) {
                    l0fVar.n = Boolean.valueOf(l0fVar.g.a());
                }
                if (l0fVar.n.booleanValue() || ((colorStateList = this.b.c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.X && super.mutate() == this) {
            m0f m0fVar = this.b;
            m0f m0fVar2 = new m0f();
            m0fVar2.c = null;
            m0fVar2.d = y0;
            if (m0fVar != null) {
                m0fVar2.a = m0fVar.a;
                l0f l0fVar = new l0f(m0fVar.b);
                m0fVar2.b = l0fVar;
                if (m0fVar.b.e != null) {
                    l0fVar.e = new Paint(m0fVar.b.e);
                }
                if (m0fVar.b.d != null) {
                    m0fVar2.b.d = new Paint(m0fVar.b.d);
                }
                m0fVar2.c = m0fVar.c;
                m0fVar2.d = m0fVar.d;
                m0fVar2.e = m0fVar.e;
            }
            this.b = m0fVar2;
            this.X = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        m0f m0fVar = this.b;
        ColorStateList colorStateList = m0fVar.c;
        if (colorStateList == null || (mode = m0fVar.d) == null) {
            z = false;
        } else {
            this.c = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        l0f l0fVar = m0fVar.b;
        if (l0fVar.n == null) {
            l0fVar.n = Boolean.valueOf(l0fVar.g.a());
        }
        if (l0fVar.n.booleanValue()) {
            boolean zB = m0fVar.b.g.b(iArr);
            m0fVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.b.b.getRootAlpha() != i) {
            this.b.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.b.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.o = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            h2g.z(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.a;
        if (drawable != null) {
            um4.h(drawable, colorStateList);
            return;
        }
        m0f m0fVar = this.b;
        if (m0fVar.c != colorStateList) {
            m0fVar.c = colorStateList;
            this.c = a(colorStateList, m0fVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.a;
        if (drawable != null) {
            um4.i(drawable, mode);
            return;
        }
        m0f m0fVar = this.b;
        if (m0fVar.d != mode) {
            m0fVar.d = mode;
            this.c = a(m0fVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        l0f l0fVar;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        Paint.Join join;
        Paint.Cap cap;
        Paint.Join join2;
        Drawable drawable = this.a;
        if (drawable != null) {
            um4.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        m0f m0fVar = this.b;
        m0fVar.b = new l0f();
        TypedArray typedArrayO = hwf.o(resources, theme, attributeSet, mt0.a);
        m0f m0fVar2 = this.b;
        l0f l0fVar2 = m0fVar2.b;
        int i4 = !hwf.i(xmlPullParser, "tintMode") ? -1 : typedArrayO.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i5 = 3;
        if (i4 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i4 != 5) {
            if (i4 != 9) {
                switch (i4) {
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        m0fVar2.d = mode;
        int i6 = 1;
        ColorStateList colorStateListA = null;
        boolean z3 = false;
        if (hwf.i(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayO.getValue(1, typedValue);
            int i7 = typedValue.type;
            if (i7 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i7 >= 28 && i7 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayO.getResources();
                int resourceId = typedArrayO.getResourceId(1, 0);
                ThreadLocal threadLocal = i33.a;
                try {
                    colorStateListA = i33.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception unused) {
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            m0fVar2.c = colorStateList;
        }
        boolean z4 = m0fVar2.e;
        if (hwf.i(xmlPullParser, "autoMirrored")) {
            z4 = typedArrayO.getBoolean(5, z4);
        }
        m0fVar2.e = z4;
        float f = l0fVar2.j;
        if (hwf.i(xmlPullParser, "viewportWidth")) {
            f = typedArrayO.getFloat(7, f);
        }
        l0fVar2.j = f;
        float f2 = l0fVar2.k;
        if (hwf.i(xmlPullParser, "viewportHeight")) {
            f2 = typedArrayO.getFloat(8, f2);
        }
        l0fVar2.k = f2;
        if (l0fVar2.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayO.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 > 0.0f) {
            l0fVar2.h = typedArrayO.getDimension(3, l0fVar2.h);
            float dimension = typedArrayO.getDimension(2, l0fVar2.i);
            l0fVar2.i = dimension;
            if (l0fVar2.h <= 0.0f) {
                throw new XmlPullParserException(typedArrayO.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = l0fVar2.getAlpha();
                if (hwf.i(xmlPullParser, "alpha")) {
                    alpha = typedArrayO.getFloat(4, alpha);
                }
                l0fVar2.setAlpha(alpha);
                String string = typedArrayO.getString(0);
                if (string != null) {
                    l0fVar2.m = string;
                    l0fVar2.o.put(string, l0fVar2);
                }
                typedArrayO.recycle();
                m0fVar.a = getChangingConfigurations();
                m0fVar.k = true;
                m0f m0fVar3 = this.b;
                l0f l0fVar3 = m0fVar3.b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(l0fVar3.g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z5 = true;
                while (eventType != i6 && (xmlPullParser.getDepth() >= depth || eventType != i5)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        i0f i0fVar = (i0f) arrayDeque.peek();
                        boolean zEquals = ClientCookie.PATH_ATTR.equals(name);
                        i = depth;
                        yr yrVar = l0fVar3.o;
                        if (zEquals) {
                            h0f h0fVar = new h0f();
                            h0fVar.f = 0.0f;
                            h0fVar.h = 1.0f;
                            h0fVar.i = 1.0f;
                            h0fVar.j = 0.0f;
                            h0fVar.k = 1.0f;
                            h0fVar.l = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            h0fVar.m = cap2;
                            Paint.Join join3 = Paint.Join.MITER;
                            h0fVar.n = join3;
                            l0fVar = l0fVar3;
                            h0fVar.o = 4.0f;
                            TypedArray typedArrayO2 = hwf.o(resources, theme, attributeSet, mt0.c);
                            if (hwf.i(xmlPullParser, "pathData")) {
                                String string2 = typedArrayO2.getString(0);
                                if (string2 != null) {
                                    h0fVar.b = string2;
                                }
                                String string3 = typedArrayO2.getString(2);
                                if (string3 != null) {
                                    h0fVar.a = h2g.e(string3);
                                }
                                h0fVar.g = hwf.g(typedArrayO2, xmlPullParser, theme, "fillColor", 1);
                                float f3 = h0fVar.i;
                                if (hwf.i(xmlPullParser, "fillAlpha")) {
                                    f3 = typedArrayO2.getFloat(12, f3);
                                }
                                h0fVar.i = f3;
                                int i8 = !hwf.i(xmlPullParser, "strokeLineCap") ? -1 : typedArrayO2.getInt(8, -1);
                                Paint.Cap cap3 = h0fVar.m;
                                if (i8 != 0) {
                                    join = join3;
                                    if (i8 != 1) {
                                        cap = i8 != 2 ? cap3 : Paint.Cap.SQUARE;
                                    } else {
                                        cap = Paint.Cap.ROUND;
                                    }
                                } else {
                                    join = join3;
                                    cap = cap2;
                                }
                                h0fVar.m = cap;
                                int i9 = !hwf.i(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayO2.getInt(9, -1);
                                Paint.Join join4 = h0fVar.n;
                                if (i9 == 0) {
                                    join2 = join;
                                } else if (i9 != 1) {
                                    join2 = i9 != 2 ? join4 : Paint.Join.BEVEL;
                                } else {
                                    join2 = Paint.Join.ROUND;
                                }
                                h0fVar.n = join2;
                                float f4 = h0fVar.o;
                                if (hwf.i(xmlPullParser, "strokeMiterLimit")) {
                                    f4 = typedArrayO2.getFloat(10, f4);
                                }
                                h0fVar.o = f4;
                                h0fVar.e = hwf.g(typedArrayO2, xmlPullParser, theme, "strokeColor", 3);
                                float f5 = h0fVar.h;
                                if (hwf.i(xmlPullParser, "strokeAlpha")) {
                                    f5 = typedArrayO2.getFloat(11, f5);
                                }
                                h0fVar.h = f5;
                                float f6 = h0fVar.f;
                                if (hwf.i(xmlPullParser, "strokeWidth")) {
                                    f6 = typedArrayO2.getFloat(4, f6);
                                }
                                h0fVar.f = f6;
                                float f7 = h0fVar.k;
                                if (hwf.i(xmlPullParser, "trimPathEnd")) {
                                    f7 = typedArrayO2.getFloat(6, f7);
                                }
                                h0fVar.k = f7;
                                float f8 = h0fVar.l;
                                if (hwf.i(xmlPullParser, "trimPathOffset")) {
                                    f8 = typedArrayO2.getFloat(7, f8);
                                }
                                h0fVar.l = f8;
                                float f9 = h0fVar.j;
                                if (hwf.i(xmlPullParser, "trimPathStart")) {
                                    f9 = typedArrayO2.getFloat(5, f9);
                                }
                                h0fVar.j = f9;
                                int i10 = h0fVar.c;
                                if (hwf.i(xmlPullParser, "fillType")) {
                                    i10 = typedArrayO2.getInt(13, i10);
                                }
                                h0fVar.c = i10;
                            }
                            typedArrayO2.recycle();
                            i0fVar.b.add(h0fVar);
                            if (h0fVar.getPathName() != null) {
                                yrVar.put(h0fVar.getPathName(), h0fVar);
                            }
                            m0fVar3.a |= h0fVar.d;
                            z2 = false;
                            i2 = 1;
                            z5 = false;
                        } else {
                            l0fVar = l0fVar3;
                            if ("clip-path".equals(name)) {
                                g0f g0fVar = new g0f();
                                if (hwf.i(xmlPullParser, "pathData")) {
                                    TypedArray typedArrayO3 = hwf.o(resources, theme, attributeSet, mt0.d);
                                    String string4 = typedArrayO3.getString(0);
                                    if (string4 != null) {
                                        g0fVar.b = string4;
                                    }
                                    String string5 = typedArrayO3.getString(1);
                                    if (string5 != null) {
                                        g0fVar.a = h2g.e(string5);
                                    }
                                    g0fVar.c = !hwf.i(xmlPullParser, "fillType") ? 0 : typedArrayO3.getInt(2, 0);
                                    typedArrayO3.recycle();
                                }
                                i0fVar.b.add(g0fVar);
                                if (g0fVar.getPathName() != null) {
                                    yrVar.put(g0fVar.getPathName(), g0fVar);
                                }
                                m0fVar3.a = g0fVar.d | m0fVar3.a;
                            } else if ("group".equals(name)) {
                                i0f i0fVar2 = new i0f();
                                TypedArray typedArrayO4 = hwf.o(resources, theme, attributeSet, mt0.b);
                                float f10 = i0fVar2.c;
                                if (hwf.i(xmlPullParser, "rotation")) {
                                    f10 = typedArrayO4.getFloat(5, f10);
                                }
                                i0fVar2.c = f10;
                                i2 = 1;
                                i0fVar2.d = typedArrayO4.getFloat(1, i0fVar2.d);
                                i0fVar2.e = typedArrayO4.getFloat(2, i0fVar2.e);
                                float f11 = i0fVar2.f;
                                if (hwf.i(xmlPullParser, "scaleX")) {
                                    f11 = typedArrayO4.getFloat(3, f11);
                                }
                                i0fVar2.f = f11;
                                float f12 = i0fVar2.g;
                                if (hwf.i(xmlPullParser, "scaleY")) {
                                    f12 = typedArrayO4.getFloat(4, f12);
                                }
                                i0fVar2.g = f12;
                                float f13 = i0fVar2.h;
                                if (hwf.i(xmlPullParser, "translateX")) {
                                    f13 = typedArrayO4.getFloat(6, f13);
                                }
                                i0fVar2.h = f13;
                                float f14 = i0fVar2.i;
                                if (hwf.i(xmlPullParser, "translateY")) {
                                    f14 = typedArrayO4.getFloat(7, f14);
                                }
                                i0fVar2.i = f14;
                                z2 = false;
                                String string6 = typedArrayO4.getString(0);
                                if (string6 != null) {
                                    i0fVar2.l = string6;
                                }
                                i0fVar2.c();
                                typedArrayO4.recycle();
                                i0fVar.b.add(i0fVar2);
                                arrayDeque.push(i0fVar2);
                                if (i0fVar2.getGroupName() != null) {
                                    yrVar.put(i0fVar2.getGroupName(), i0fVar2);
                                }
                                m0fVar3.a = i0fVar2.k | m0fVar3.a;
                            }
                            z2 = false;
                            i2 = 1;
                        }
                        z = z2;
                        i3 = 3;
                    } else {
                        l0fVar = l0fVar3;
                        i = depth;
                        i2 = i6;
                        z = z3;
                        i3 = 3;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i5 = i3;
                    z3 = z;
                    i6 = i2;
                    depth = i;
                    l0fVar3 = l0fVar;
                }
                if (!z5) {
                    this.c = a(m0fVar.c, m0fVar.d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayO.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayO.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public o0f(m0f m0fVar) {
        this.Y = true;
        this.Z = new float[9];
        this.w0 = new Matrix();
        this.x0 = new Rect();
        this.b = m0fVar;
        this.c = a(m0fVar.c, m0fVar.d);
    }
}
