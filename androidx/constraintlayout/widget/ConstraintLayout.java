package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.afc;
import defpackage.bd6;
import defpackage.bf3;
import defpackage.ff3;
import defpackage.gf3;
import defpackage.ghb;
import defpackage.gwb;
import defpackage.id7;
import defpackage.jf3;
import defpackage.pe3;
import defpackage.qe3;
import defpackage.re3;
import defpackage.scd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.EglBase;
import org.webrtc.PeerConnectionFactory;
import org.xmlpull.v1.XmlPullParserException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static scd J0;
    public int A0;
    public bf3 B0;
    public afc C0;
    public int D0;
    public HashMap E0;
    public final SparseArray F0;
    public final ghb G0;
    public int H0;
    public int I0;
    public final SparseArray a;
    public final ArrayList b;
    public final gf3 c;
    public int o;
    public int w0;
    public int x0;
    public int y0;
    public boolean z0;

    public ConstraintLayout(Context context) throws XmlPullParserException, IOException, NumberFormatException {
        super(context);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new gf3();
        this.o = 0;
        this.w0 = 0;
        this.x0 = Integer.MAX_VALUE;
        this.y0 = Integer.MAX_VALUE;
        this.z0 = true;
        this.A0 = 257;
        this.B0 = null;
        this.C0 = null;
        this.D0 = -1;
        this.E0 = new HashMap();
        this.F0 = new SparseArray();
        this.G0 = new ghb(this, this);
        this.H0 = 0;
        this.I0 = 0;
        r(null, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static scd getSharedValues() {
        if (J0 == null) {
            scd scdVar = new scd();
            new SparseIntArray();
            new HashMap();
            J0 = scdVar;
        }
        return J0;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof re3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Object tag;
        int size;
        ArrayList arrayList = this.b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((pe3) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.z0 = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new re3(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        re3 re3Var = new re3(context, attributeSet);
        re3Var.a = -1;
        re3Var.b = -1;
        re3Var.c = -1.0f;
        re3Var.d = true;
        re3Var.e = -1;
        re3Var.f = -1;
        re3Var.g = -1;
        re3Var.h = -1;
        re3Var.i = -1;
        re3Var.j = -1;
        re3Var.k = -1;
        re3Var.l = -1;
        re3Var.m = -1;
        re3Var.n = -1;
        re3Var.o = -1;
        re3Var.p = -1;
        re3Var.q = 0;
        re3Var.r = 0.0f;
        re3Var.s = -1;
        re3Var.t = -1;
        re3Var.u = -1;
        re3Var.v = -1;
        re3Var.w = Integer.MIN_VALUE;
        re3Var.x = Integer.MIN_VALUE;
        re3Var.y = Integer.MIN_VALUE;
        re3Var.z = Integer.MIN_VALUE;
        re3Var.A = Integer.MIN_VALUE;
        re3Var.B = Integer.MIN_VALUE;
        re3Var.C = Integer.MIN_VALUE;
        re3Var.D = 0;
        re3Var.E = 0.5f;
        re3Var.F = 0.5f;
        re3Var.G = null;
        re3Var.H = -1.0f;
        re3Var.I = -1.0f;
        re3Var.J = 0;
        re3Var.K = 0;
        re3Var.L = 0;
        re3Var.M = 0;
        re3Var.N = 0;
        re3Var.O = 0;
        re3Var.P = 0;
        re3Var.Q = 0;
        re3Var.R = 1.0f;
        re3Var.S = 1.0f;
        re3Var.T = -1;
        re3Var.U = -1;
        re3Var.V = -1;
        re3Var.W = false;
        re3Var.X = false;
        re3Var.Y = null;
        re3Var.Z = 0;
        re3Var.a0 = true;
        re3Var.b0 = true;
        re3Var.c0 = false;
        re3Var.d0 = false;
        re3Var.e0 = false;
        re3Var.f0 = -1;
        re3Var.g0 = -1;
        re3Var.h0 = -1;
        re3Var.i0 = -1;
        re3Var.j0 = Integer.MIN_VALUE;
        re3Var.k0 = Integer.MIN_VALUE;
        re3Var.l0 = 0.5f;
        re3Var.p0 = new ff3();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gwb.ConstraintLayout_Layout);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = qe3.a.get(index);
            switch (i2) {
                case 1:
                    re3Var.V = typedArrayObtainStyledAttributes.getInt(index, re3Var.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.p);
                    re3Var.p = resourceId;
                    if (resourceId == -1) {
                        re3Var.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    re3Var.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.q);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, re3Var.r) % 360.0f;
                    re3Var.r = f;
                    if (f < 0.0f) {
                        re3Var.r = (360.0f - f) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    re3Var.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, re3Var.a);
                    break;
                case 6:
                    re3Var.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, re3Var.b);
                    break;
                case 7:
                    re3Var.c = typedArrayObtainStyledAttributes.getFloat(index, re3Var.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.e);
                    re3Var.e = resourceId2;
                    if (resourceId2 == -1) {
                        re3Var.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.f);
                    re3Var.f = resourceId3;
                    if (resourceId3 == -1) {
                        re3Var.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.g);
                    re3Var.g = resourceId4;
                    if (resourceId4 == -1) {
                        re3Var.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.h);
                    re3Var.h = resourceId5;
                    if (resourceId5 == -1) {
                        re3Var.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case Protos.Attaches.Attach.PRESENT /* 12 */:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.i);
                    re3Var.i = resourceId6;
                    if (resourceId6 == -1) {
                        re3Var.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.j);
                    re3Var.j = resourceId7;
                    if (resourceId7 == -1) {
                        re3Var.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case Protos.Attaches.Attach.LOCATION /* 14 */:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.k);
                    re3Var.k = resourceId8;
                    if (resourceId8 == -1) {
                        re3Var.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.l);
                    re3Var.l = resourceId9;
                    if (resourceId9 == -1) {
                        re3Var.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.m);
                    re3Var.m = resourceId10;
                    if (resourceId10 == -1) {
                        re3Var.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case LangUtils.HASH_SEED /* 17 */:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.s);
                    re3Var.s = resourceId11;
                    if (resourceId11 == -1) {
                        re3Var.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.t);
                    re3Var.t = resourceId12;
                    if (resourceId12 == -1) {
                        re3Var.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.u);
                    re3Var.u = resourceId13;
                    if (resourceId13 == -1) {
                        re3Var.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.v);
                    re3Var.v = resourceId14;
                    if (resourceId14 == -1) {
                        re3Var.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    re3Var.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.w);
                    break;
                case 22:
                    re3Var.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.x);
                    break;
                case 23:
                    re3Var.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.y);
                    break;
                case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                    re3Var.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.z);
                    break;
                case 25:
                    re3Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.A);
                    break;
                case 26:
                    re3Var.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.B);
                    break;
                case 27:
                    re3Var.W = typedArrayObtainStyledAttributes.getBoolean(index, re3Var.W);
                    break;
                case 28:
                    re3Var.X = typedArrayObtainStyledAttributes.getBoolean(index, re3Var.X);
                    break;
                case 29:
                    re3Var.E = typedArrayObtainStyledAttributes.getFloat(index, re3Var.E);
                    break;
                case 30:
                    re3Var.F = typedArrayObtainStyledAttributes.getFloat(index, re3Var.F);
                    break;
                case 31:
                    re3Var.L = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 32:
                    re3Var.M = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 33:
                    try {
                        re3Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.N);
                        break;
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, re3Var.N) == -2) {
                            re3Var.N = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        re3Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.P);
                        break;
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, re3Var.P) == -2) {
                            re3Var.P = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    re3Var.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, re3Var.R));
                    re3Var.L = 2;
                    break;
                case 36:
                    try {
                        re3Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.O);
                        break;
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, re3Var.O) == -2) {
                            re3Var.O = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case LangUtils.HASH_OFFSET /* 37 */:
                    try {
                        re3Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.Q);
                        break;
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, re3Var.Q) == -2) {
                            re3Var.Q = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    re3Var.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, re3Var.S));
                    re3Var.M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            bf3.k(re3Var, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            re3Var.H = typedArrayObtainStyledAttributes.getFloat(index, re3Var.H);
                            break;
                        case 46:
                            re3Var.I = typedArrayObtainStyledAttributes.getFloat(index, re3Var.I);
                            break;
                        case 47:
                            re3Var.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            re3Var.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            re3Var.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, re3Var.T);
                            break;
                        case 50:
                            re3Var.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, re3Var.U);
                            break;
                        case 51:
                            re3Var.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.n);
                            re3Var.n = resourceId15;
                            if (resourceId15 == -1) {
                                re3Var.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, re3Var.o);
                            re3Var.o = resourceId16;
                            if (resourceId16 == -1) {
                                re3Var.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            re3Var.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.D);
                            break;
                        case 55:
                            re3Var.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, re3Var.C);
                            break;
                        default:
                            switch (i2) {
                                case EglBase.EGL_OPENGL_ES3_BIT /* 64 */:
                                    bf3.j(re3Var, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    bf3.j(re3Var, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    re3Var.Z = typedArrayObtainStyledAttributes.getInt(index, re3Var.Z);
                                    break;
                                case 67:
                                    re3Var.d = typedArrayObtainStyledAttributes.getBoolean(index, re3Var.d);
                                    break;
                            }
                    }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        re3Var.a();
        return re3Var;
    }

    public int getMaxHeight() {
        return this.y0;
    }

    public int getMaxWidth() {
        return this.x0;
    }

    public int getMinHeight() {
        return this.w0;
    }

    public int getMinWidth() {
        return this.o;
    }

    public int getOptimizationLevel() {
        return this.c.D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        gf3 gf3Var = this.c;
        if (gf3Var.j == null) {
            int id2 = getId();
            if (id2 != -1) {
                gf3Var.j = getContext().getResources().getResourceEntryName(id2);
            } else {
                gf3Var.j = "parent";
            }
        }
        if (gf3Var.h0 == null) {
            gf3Var.h0 = gf3Var.j;
        }
        Iterator it = gf3Var.q0.iterator();
        while (it.hasNext()) {
            ff3 ff3Var = (ff3) it.next();
            View view = (View) ff3Var.f0;
            if (view != null) {
                if (ff3Var.j == null && (id = view.getId()) != -1) {
                    ff3Var.j = getContext().getResources().getResourceEntryName(id);
                }
                if (ff3Var.h0 == null) {
                    ff3Var.h0 = ff3Var.j;
                }
            }
        }
        gf3Var.n(sb);
        return sb.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            re3 re3Var = (re3) childAt.getLayoutParams();
            ff3 ff3Var = re3Var.p0;
            if (childAt.getVisibility() != 8 || re3Var.d0 || re3Var.e0 || zIsInEditMode) {
                int iR = ff3Var.r();
                int iS = ff3Var.s();
                childAt.layout(iR, iS, ff3Var.q() + iR, ff3Var.k() + iS);
            }
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((pe3) arrayList.get(i6)).j();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0520  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r24, int r25) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        ff3 ff3VarQ = q(view);
        if ((view instanceof Guideline) && !(ff3VarQ instanceof bd6)) {
            re3 re3Var = (re3) view.getLayoutParams();
            bd6 bd6Var = new bd6();
            re3Var.p0 = bd6Var;
            re3Var.d0 = true;
            bd6Var.S(re3Var.V);
        }
        if (view instanceof pe3) {
            pe3 pe3Var = (pe3) view;
            pe3Var.k();
            ((re3) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.b;
            if (!arrayList.contains(pe3Var)) {
                arrayList.add(pe3Var);
            }
        }
        this.a.put(view.getId(), view);
        this.z0 = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.a.remove(view.getId());
        ff3 ff3VarQ = q(view);
        this.c.q0.remove(ff3VarQ);
        ff3VarQ.C();
        this.b.remove(view);
        this.z0 = true;
    }

    public final ff3 q(View view) {
        if (view == this) {
            return this.c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof re3) {
            return ((re3) view.getLayoutParams()).p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof re3) {
            return ((re3) view.getLayoutParams()).p0;
        }
        return null;
    }

    public final void r(AttributeSet attributeSet, int i) throws XmlPullParserException, IOException, NumberFormatException {
        gf3 gf3Var = this.c;
        gf3Var.f0 = this;
        ghb ghbVar = this.G0;
        gf3Var.u0 = ghbVar;
        gf3Var.s0.g = ghbVar;
        this.a.put(getId(), this);
        this.B0 = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, gwb.ConstraintLayout_Layout, i, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == gwb.ConstraintLayout_Layout_android_minWidth) {
                    this.o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.o);
                } else if (index == gwb.ConstraintLayout_Layout_android_minHeight) {
                    this.w0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.w0);
                } else if (index == gwb.ConstraintLayout_Layout_android_maxWidth) {
                    this.x0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.x0);
                } else if (index == gwb.ConstraintLayout_Layout_android_maxHeight) {
                    this.y0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.y0);
                } else if (index == gwb.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.A0 = typedArrayObtainStyledAttributes.getInt(index, this.A0);
                } else if (index == gwb.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            s(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.C0 = null;
                        }
                    }
                } else if (index == gwb.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        bf3 bf3Var = new bf3();
                        this.B0 = bf3Var;
                        bf3Var.h(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.B0 = null;
                    }
                    this.D0 = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        gf3Var.D0 = this.A0;
        id7.p = gf3Var.W(512);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.z0 = true;
        super.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(int r10) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException, java.lang.NumberFormatException {
        /*
            r9 = this;
            afc r0 = new afc
            android.content.Context r1 = r9.getContext()
            r0.<init>()
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r0.a = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r0.b = r2
            android.content.res.Resources r2 = r1.getResources()
            android.content.res.XmlResourceParser r10 = r2.getXml(r10)
            int r2 = r10.getEventType()     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            r3 = 0
        L24:
            r4 = 1
            if (r2 == r4) goto Lab
            if (r2 == 0) goto L9c
            r5 = 2
            if (r2 == r5) goto L2e
            goto L9f
        L2e:
            java.lang.String r2 = r10.getName()     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            int r6 = r2.hashCode()     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            r7 = 4
            r8 = 3
            switch(r6) {
                case -1349929691: goto L68;
                case 80204913: goto L5e;
                case 1382829617: goto L55;
                case 1657696882: goto L4b;
                case 1901439077: goto L3c;
                default: goto L3b;
            }     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
        L3b:
            goto L72
        L3c:
            java.lang.String r4 = "Variant"
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            if (r2 == 0) goto L72
            r4 = r8
            goto L73
        L46:
            r10 = move-exception
            goto La4
        L48:
            r10 = move-exception
            goto La8
        L4b:
            java.lang.String r4 = "layoutDescription"
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            if (r2 == 0) goto L72
            r4 = 0
            goto L73
        L55:
            java.lang.String r6 = "StateSet"
            boolean r2 = r2.equals(r6)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            if (r2 == 0) goto L72
            goto L73
        L5e:
            java.lang.String r4 = "State"
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            if (r2 == 0) goto L72
            r4 = r5
            goto L73
        L68:
            java.lang.String r4 = "ConstraintSet"
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            if (r2 == 0) goto L72
            r4 = r7
            goto L73
        L72:
            r4 = -1
        L73:
            if (r4 == r5) goto L8d
            if (r4 == r8) goto L7e
            if (r4 == r7) goto L7a
            goto L9f
        L7a:
            r0.D(r1, r10)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            goto L9f
        L7e:
            se3 r2 = new se3     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            r2.<init>(r1, r10)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            if (r3 == 0) goto L9f
            java.lang.Object r4 = r3.o     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            r4.add(r2)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            goto L9f
        L8d:
            hw9 r3 = new hw9     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            r3.<init>(r1, r10)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            java.lang.Object r2 = r0.a     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            android.util.SparseArray r2 = (android.util.SparseArray) r2     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            int r4 = r3.b     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            r2.put(r4, r3)     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            goto L9f
        L9c:
            r10.getName()     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
        L9f:
            int r2 = r10.next()     // Catch: java.io.IOException -> L46 org.xmlpull.v1.XmlPullParserException -> L48
            goto L24
        La4:
            r10.printStackTrace()
            goto Lab
        La8:
            r10.printStackTrace()
        Lab:
            r9.C0 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.s(int):void");
    }

    public void setConstraintSet(bf3 bf3Var) {
        this.B0 = bf3Var;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.a;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.y0) {
            return;
        }
        this.y0 = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.x0) {
            return;
        }
        this.x0 = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.w0) {
            return;
        }
        this.w0 = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.o) {
            return;
        }
        this.o = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(jf3 jf3Var) {
        afc afcVar = this.C0;
        if (afcVar != null) {
            afcVar.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.A0 = i;
        gf3 gf3Var = this.c;
        gf3Var.D0 = i;
        id7.p = gf3Var.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x04db A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v9, types: [int] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(defpackage.gf3 r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 1756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.t(gf3, int, int, int):void");
    }

    public final void v(ff3 ff3Var, re3 re3Var, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.a.get(i);
        ff3 ff3Var2 = (ff3) sparseArray.get(i);
        if (ff3Var2 == null || view == null || !(view.getLayoutParams() instanceof re3)) {
            return;
        }
        re3Var.c0 = true;
        if (i2 == 6) {
            re3 re3Var2 = (re3) view.getLayoutParams();
            re3Var2.c0 = true;
            re3Var2.p0.E = true;
        }
        ff3Var.i(6).b(ff3Var2.i(i2), re3Var.D, re3Var.C, true);
        ff3Var.E = true;
        ff3Var.i(3).j();
        ff3Var.i(5).j();
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) throws XmlPullParserException, IOException, NumberFormatException {
        super(context, attributeSet);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new gf3();
        this.o = 0;
        this.w0 = 0;
        this.x0 = Integer.MAX_VALUE;
        this.y0 = Integer.MAX_VALUE;
        this.z0 = true;
        this.A0 = 257;
        this.B0 = null;
        this.C0 = null;
        this.D0 = -1;
        this.E0 = new HashMap();
        this.F0 = new SparseArray();
        this.G0 = new ghb(this, this);
        this.H0 = 0;
        this.I0 = 0;
        r(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) throws XmlPullParserException, IOException, NumberFormatException {
        super(context, attributeSet, i);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new gf3();
        this.o = 0;
        this.w0 = 0;
        this.x0 = Integer.MAX_VALUE;
        this.y0 = Integer.MAX_VALUE;
        this.z0 = true;
        this.A0 = 257;
        this.B0 = null;
        this.C0 = null;
        this.D0 = -1;
        this.E0 = new HashMap();
        this.F0 = new SparseArray();
        this.G0 = new ghb(this, this);
        this.H0 = 0;
        this.I0 = 0;
        r(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        re3 re3Var = new re3(layoutParams);
        re3Var.a = -1;
        re3Var.b = -1;
        re3Var.c = -1.0f;
        re3Var.d = true;
        re3Var.e = -1;
        re3Var.f = -1;
        re3Var.g = -1;
        re3Var.h = -1;
        re3Var.i = -1;
        re3Var.j = -1;
        re3Var.k = -1;
        re3Var.l = -1;
        re3Var.m = -1;
        re3Var.n = -1;
        re3Var.o = -1;
        re3Var.p = -1;
        re3Var.q = 0;
        re3Var.r = 0.0f;
        re3Var.s = -1;
        re3Var.t = -1;
        re3Var.u = -1;
        re3Var.v = -1;
        re3Var.w = Integer.MIN_VALUE;
        re3Var.x = Integer.MIN_VALUE;
        re3Var.y = Integer.MIN_VALUE;
        re3Var.z = Integer.MIN_VALUE;
        re3Var.A = Integer.MIN_VALUE;
        re3Var.B = Integer.MIN_VALUE;
        re3Var.C = Integer.MIN_VALUE;
        re3Var.D = 0;
        re3Var.E = 0.5f;
        re3Var.F = 0.5f;
        re3Var.G = null;
        re3Var.H = -1.0f;
        re3Var.I = -1.0f;
        re3Var.J = 0;
        re3Var.K = 0;
        re3Var.L = 0;
        re3Var.M = 0;
        re3Var.N = 0;
        re3Var.O = 0;
        re3Var.P = 0;
        re3Var.Q = 0;
        re3Var.R = 1.0f;
        re3Var.S = 1.0f;
        re3Var.T = -1;
        re3Var.U = -1;
        re3Var.V = -1;
        re3Var.W = false;
        re3Var.X = false;
        re3Var.Y = null;
        re3Var.Z = 0;
        re3Var.a0 = true;
        re3Var.b0 = true;
        re3Var.c0 = false;
        re3Var.d0 = false;
        re3Var.e0 = false;
        re3Var.f0 = -1;
        re3Var.g0 = -1;
        re3Var.h0 = -1;
        re3Var.i0 = -1;
        re3Var.j0 = Integer.MIN_VALUE;
        re3Var.k0 = Integer.MIN_VALUE;
        re3Var.l0 = 0.5f;
        re3Var.p0 = new ff3();
        return re3Var;
    }
}
