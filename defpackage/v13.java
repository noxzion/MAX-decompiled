package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class v13 {
    public static final /* synthetic */ k77[] k;
    public final Context a;
    public final View b;
    public int c;
    public int d;
    public final xp0 e = new xp0();
    public final yj f = new yj(this);
    public u16 g = new t13(0);
    public float[] h = a06.c;
    public final int i = a24.X(1 * dh4.c().getDisplayMetrics().density);
    public final yr j;

    static {
        hc9 hc9Var = new hc9(v13.class, "imageAttaches", "getImageAttaches()Ljava/util/List;");
        m7c.a.getClass();
        k = new k77[]{hc9Var};
    }

    public v13(Context context, View view) {
        this.a = context;
        this.b = view;
        view.addOnAttachStateChangeListener(new ck(3, this));
        this.j = new yr(0);
    }

    public static int d(int i) {
        return (int) Math.rint(i * 0.4f);
    }

    public final q13 a(int i, int i2) {
        lfc lfcVarE;
        int length = this.h.length;
        for (int i3 = 0; i3 < length; i3++) {
            mn4 mn4VarC = this.e.c(i3);
            up6 up6Var = mn4VarC instanceof up6 ? (up6) mn4VarC : null;
            if (up6Var != null && (lfcVarE = up6Var.e()) != null && lfcVarE.getBounds().contains(i, i2)) {
                k77 k77Var = k[0];
                q13 q13Var = (q13) o23.Y(i3, (List) this.f.b);
                if (q13Var == null) {
                    return null;
                }
                return q13Var;
            }
        }
        return null;
    }

    public final void b(int i, int i2) {
        lfc lfcVarE;
        int length = this.h.length;
        int i3 = i;
        for (int i4 = 0; i4 < length; i4++) {
            xp0 xp0Var = this.e;
            mn4 mn4VarC = xp0Var.c(i4);
            up6 up6Var = mn4VarC instanceof up6 ? (up6) mn4VarC : null;
            if (up6Var != null && (lfcVarE = up6Var.e()) != null) {
                int i5 = up6Var.Z + i3;
                int i6 = this.c + i;
                int i7 = this.i;
                if (i5 > i6) {
                    i2 += ((up6) xp0Var.c(i4 - 1)).w0 + i7;
                    i3 = i;
                }
                lfcVarE.setBounds(i3, i2, up6Var.Z + i3, up6Var.w0 + i2);
                i3 += up6Var.Z + i7;
            }
        }
    }

    public final void c(int i) {
        xp0 xp0Var;
        int i2;
        String str;
        boolean z;
        double d;
        boolean z2;
        int iD;
        boolean z3;
        if (this.h.length == 0) {
            return;
        }
        xp0 xp0Var2 = this.e;
        if (((ArrayList) xp0Var2.b).size() <= 0) {
            return;
        }
        this.d = 0;
        String str2 = "Array is empty.";
        if (this.h.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        float f = i;
        double d2 = 0.45f * f;
        double d3 = f * 0.6f;
        int iJ = gwf.j((int) Math.rint(((int) Math.rint(d2)) / r4[0]), (int) Math.rint(d2), (int) Math.rint(d3));
        int length = this.h.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = this.i;
            if (i3 >= length) {
                this.d -= i6;
                this.c = i;
                return;
            }
            mn4 mn4VarC = xp0Var2.c(i3);
            up6 up6Var = mn4VarC instanceof up6 ? (up6) mn4VarC : null;
            if (up6Var == null) {
                xp0Var = xp0Var2;
                i2 = length;
                str = str2;
                d = d2;
            } else {
                float f2 = iJ;
                xp0Var = xp0Var2;
                int i7 = iJ;
                i2 = length;
                int iRint = (int) Math.rint(this.h[i3] * f2);
                float[] fArr = this.h;
                if (fArr.length == 0) {
                    throw new NoSuchElementException(str2);
                }
                if (fArr[0] <= 1.0f || i3 != 0) {
                    str = str2;
                    z = false;
                } else {
                    z = true;
                    str = str2;
                }
                if (i3 == fArr.length - 1) {
                    z2 = true;
                    d = d2;
                } else {
                    d = d2;
                    z2 = false;
                }
                boolean z4 = i3 < fArr.length - 1 && Float.compare(fArr[i3], fArr[i3 + 1]) == 0;
                if (z || z2) {
                    iJ = (!z || this.h.length <= 3) ? i7 : (int) Math.rint(d3);
                    iD = i - i4;
                    z3 = true;
                } else {
                    if (z4 && i5 == 0) {
                        iD = i / 2;
                    } else if (i5 == 1) {
                        iD = i - i4;
                    } else {
                        int i8 = i - i4;
                        iD = i8 - iRint < d(i) ? i8 - d(i) < d(i) ? i8 : i8 - d(i) : iRint < d(i) ? d(i) : (int) Math.rint(f2 * this.h[i3]);
                    }
                    iJ = i7;
                    z3 = false;
                }
                boolean z5 = (i5 != 1 || z3) ? z3 : true;
                up6Var.w0 = iJ;
                up6Var.Z = iD;
                i5++;
                i4 += iD + i6;
                if (z5) {
                    this.d = iJ + i6 + this.d;
                    iJ = gwf.j((int) Math.rint(((int) Math.rint(d)) / this.h[i3]), (int) Math.rint(d), (int) Math.rint(d3));
                    i4 = 0;
                    i5 = 0;
                }
            }
            i3++;
            xp0Var2 = xp0Var;
            length = i2;
            str2 = str;
            d2 = d;
        }
    }

    public final void e(int i, int i2, int[] iArr) {
        sxa sxaVar;
        lfc lfcVarE;
        int length = this.h.length;
        for (int i3 = 0; i3 < length; i3++) {
            mn4 mn4VarC = this.e.c(i3);
            up6 up6Var = mn4VarC instanceof up6 ? (up6) mn4VarC : null;
            if (up6Var != null && (sxaVar = (sxa) this.j.get(up6Var)) != null && (lfcVarE = up6Var.e()) != null && lfcVarE.getBounds().contains(i, i2)) {
                sxaVar.setHotspot(sxaVar.getBounds().centerX(), sxaVar.getBounds().centerY());
                sxaVar.setState(iArr);
                return;
            }
        }
    }

    public final void f() {
        Iterator it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            ((sxa) ((Map.Entry) it.next()).getValue()).onThemeChanged(km4.y0.n(this.a).g());
        }
    }

    public final boolean g(Drawable drawable) {
        int i = 0;
        while (true) {
            xp0 xp0Var = this.e;
            if (i >= ((ArrayList) xp0Var.b).size()) {
                if (o23.R(this.j.values(), drawable)) {
                    break;
                }
                return false;
            }
            if (drawable == xp0Var.c(i).e()) {
                break;
            }
            i++;
        }
        return true;
    }
}
