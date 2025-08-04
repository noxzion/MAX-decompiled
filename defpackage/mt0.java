package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class mt0 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};
    public static final char[] g = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final int[] h = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static m1g i;

    public static final void A(Editable editable, int i2, int i3, boolean z, uu7 uu7Var) {
        Class<?> cls = uu7Var.getClass();
        String string = editable.toString();
        List<uu7> listG0 = cs.g0(editable.getSpans(i2, i3, cls));
        for (uu7 uu7Var2 : listG0) {
            if (editable.getSpanStart(uu7Var2) <= i2 && editable.getSpanEnd(uu7Var2) >= i3) {
                B(editable, uu7Var2, i2, i3);
                return;
            }
        }
        if (!z) {
            for (int i4 = i2; i4 < i3; i4++) {
                if (!iu7.G(string.charAt(i4))) {
                    for (Object obj : listG0) {
                        int spanStart = editable.getSpanStart(obj);
                        if (i4 > editable.getSpanEnd(obj) || spanStart > i4) {
                        }
                    }
                }
            }
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                B(editable, (uu7) it.next(), i2, i3);
            }
            return;
        }
        pa2.L(editable, uu7Var, i2, i3);
    }

    public static final void B(Spannable spannable, qt3 qt3Var, int i2, int i3) {
        int spanStart = spannable.getSpanStart(qt3Var);
        if (spanStart == -1) {
            return;
        }
        int spanEnd = spannable.getSpanEnd(qt3Var);
        if (spanStart >= i2 && spanEnd <= i3) {
            spannable.removeSpan(qt3Var);
            return;
        }
        int spanFlags = spannable.getSpanFlags(qt3Var);
        spannable.removeSpan(qt3Var);
        if (spanStart < i2) {
            spannable.setSpan(qt3Var.copy(), spanStart, i2, spanFlags);
        }
        if (spanEnd > i3) {
            spannable.setSpan(qt3Var.copy(), i3, spanEnd, spanFlags);
        }
    }

    public static final void C(Spannable spannable, Class cls, int i2, int i3) {
        try {
            Object[] spans = spannable.getSpans(i2, i3, cls);
            for (Object obj : spans) {
                spannable.removeSpan(obj);
            }
        } catch (Throwable unused) {
        }
    }

    public static String D(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrQ = q(str2);
        if (iArrQ[0] != -1) {
            sb.append(str2);
            z(iArrQ[1], iArrQ[2], sb);
            return sb.toString();
        }
        int[] iArrQ2 = q(str);
        if (iArrQ[3] == 0) {
            sb.append((CharSequence) str, 0, iArrQ2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrQ[2] == 0) {
            sb.append((CharSequence) str, 0, iArrQ2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i2 = iArrQ[1];
        if (i2 != 0) {
            int i3 = iArrQ2[0] + 1;
            sb.append((CharSequence) str, 0, i3);
            sb.append(str2);
            return z(iArrQ[1] + i3, i3 + iArrQ[2], sb);
        }
        if (str2.charAt(i2) == '/') {
            sb.append((CharSequence) str, 0, iArrQ2[1]);
            sb.append(str2);
            int i4 = iArrQ2[1];
            return z(i4, iArrQ[2] + i4, sb);
        }
        int i5 = iArrQ2[0] + 2;
        int i6 = iArrQ2[1];
        if (i5 >= i6 || i6 != iArrQ2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrQ2[2] - 1);
            int i7 = iLastIndexOf == -1 ? iArrQ2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i7);
            sb.append(str2);
            return z(iArrQ2[1], i7 + iArrQ[2], sb);
        }
        sb.append((CharSequence) str, 0, i6);
        sb.append('/');
        sb.append(str2);
        int i8 = iArrQ2[1];
        return z(i8, iArrQ[2] + i8 + 1, sb);
    }

    public static Uri E(String str, String str2) {
        return Uri.parse(D(str, str2));
    }

    public static CharSequence F(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        try {
            if (charSequence instanceof bmd) {
                charSequence = (SpannableString) charSequence;
            } else {
                int i2 = bmd.a;
                charSequence = oa2.F(charSequence, true);
            }
            return charSequence;
        } catch (Throwable th) {
            udd.s("Markdown", "fail to make safeCopy of " + ((Object) charSequence), th);
            return charSequence;
        }
    }

    public static final void I(Field field, s16 s16Var) throws IllegalAccessException, IllegalArgumentException {
        field.set(null, new v97(new h83(3, s16Var)));
    }

    public static void L(wx1 wx1Var) {
        wx1Var.t(3);
        wx1Var.t(8);
        boolean zH = wx1Var.h();
        boolean zH2 = wx1Var.h();
        if (zH) {
            wx1Var.t(5);
        }
        if (zH2) {
            wx1Var.t(6);
        }
    }

    public static void M(wx1 wx1Var) {
        int i2;
        int i3 = wx1Var.i(2);
        if (i3 == 0) {
            wx1Var.t(6);
            return;
        }
        int iX = x(wx1Var, 5, 8, 16) + 1;
        if (i3 == 1) {
            wx1Var.t(iX * 7);
            return;
        }
        if (i3 == 2) {
            boolean zH = wx1Var.h();
            int i4 = zH ? 1 : 5;
            int i5 = zH ? 7 : 5;
            int i6 = zH ? 8 : 6;
            int i7 = 0;
            while (i7 < iX) {
                if (wx1Var.h()) {
                    wx1Var.t(7);
                    i2 = 0;
                } else {
                    if (wx1Var.i(2) == 3 && wx1Var.i(i5) * i4 != 0) {
                        wx1Var.s();
                    }
                    i2 = wx1Var.i(i6) * i4;
                    if (i2 != 0 && i2 != 180) {
                        wx1Var.s();
                    }
                    wx1Var.s();
                }
                if (i2 != 0 && i2 != 180 && wx1Var.h()) {
                    i7++;
                }
                i7++;
            }
        }
    }

    public static dld N(g75 g75Var, boolean z, boolean z2) {
        int i2;
        long j;
        long jO;
        int i3;
        int i4;
        boolean z3;
        int[] iArr;
        long j2;
        boolean z4 = true;
        long jX = g75Var.x();
        long j3 = -1;
        long j4 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (jX != -1 && jX <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j4 = jX;
        }
        int i5 = (int) j4;
        ija ijaVar = new ija(64);
        int i6 = 0;
        int i7 = 0;
        boolean z5 = false;
        while (i7 < i5) {
            ijaVar.D(8);
            if (!g75Var.r(ijaVar.a, i6, 8, z4)) {
                break;
            }
            long jW = ijaVar.w();
            int iG = ijaVar.g();
            if (jW == 1) {
                g75Var.m(8, ijaVar.a, 8);
                i3 = 16;
                ijaVar.F(16);
                jO = ijaVar.o();
                j = jX;
            } else {
                if (jW == 0) {
                    long jX2 = g75Var.x();
                    if (jX2 != j3) {
                        jW = (jX2 - g75Var.s()) + 8;
                    }
                }
                j = jX;
                jO = jW;
                i3 = 8;
            }
            long j5 = i3;
            if (jO < j5) {
                return new kk9();
            }
            i7 += i3;
            if (iG == 1836019574) {
                i5 += (int) jO;
                if (jX == -1 || i5 <= j) {
                    j2 = j;
                } else {
                    j2 = j;
                    i5 = (int) j2;
                }
                jX = j2;
                z4 = true;
            } else {
                if (iG == 1836019558 || iG == 1836475768) {
                    i2 = 1;
                    break;
                }
                if (iG == 1835295092) {
                    z5 = true;
                }
                if ((i7 + jO) - j5 >= i5) {
                    i2 = 0;
                    break;
                }
                int i8 = (int) (jO - j5);
                i7 += i8;
                if (iG != 1718909296) {
                    i4 = 0;
                    z3 = true;
                    if (i8 != 0) {
                        g75Var.t(i8);
                    }
                } else {
                    if (i8 < 8) {
                        return new kk9();
                    }
                    ijaVar.D(i8);
                    i4 = 0;
                    g75Var.m(0, ijaVar.a, i8);
                    if (u(ijaVar.g(), z2)) {
                        z5 = true;
                    }
                    ijaVar.H(4);
                    int iA = ijaVar.a() / 4;
                    if (!z5 && iA > 0) {
                        iArr = new int[iA];
                        int i9 = 0;
                        while (true) {
                            if (i9 >= iA) {
                                z3 = true;
                                break;
                            }
                            int iG2 = ijaVar.g();
                            iArr[i9] = iG2;
                            if (u(iG2, z2)) {
                                z3 = true;
                                z5 = true;
                                break;
                            }
                            i9++;
                        }
                    } else {
                        z3 = true;
                        iArr = null;
                    }
                    if (!z5) {
                        lk9 lk9Var = new lk9();
                        if (iArr != null) {
                            int i10 = rs6.c;
                            if (iArr.length != 0) {
                                new rs6(Arrays.copyOf(iArr, iArr.length));
                            }
                        } else {
                            int i11 = rs6.c;
                        }
                        return lk9Var;
                    }
                }
                i6 = i4;
                z4 = z3;
                jX = j;
            }
            j3 = -1;
        }
        i2 = i6;
        if (!z5) {
            return gf6.X;
        }
        if (z != i2) {
            return i2 != 0 ? smc.o : smc.X;
        }
        return null;
    }

    public static void O(String str, s16 s16Var) {
        sda sdaVar = new sda(s16Var);
        sdaVar.setDaemon(true);
        if (str != null) {
            sdaVar.setName(str);
        }
        sdaVar.start();
    }

    public static final long P(int i2, eq4 eq4Var) {
        if (eq4Var.compareTo(eq4.SECONDS) > 0) {
            return Q(i2, eq4Var);
        }
        return i(eq4.NANOSECONDS.a.convert(i2, eq4Var.a));
    }

    public static final long Q(long j, eq4 eq4Var) {
        eq4 eq4Var2 = eq4.NANOSECONDS;
        long jConvert = eq4Var.a.convert(4611686018426999999L, eq4Var2.a);
        long j2 = -jConvert;
        TimeUnit timeUnit = eq4Var.a;
        return (j2 > j || j > jConvert) ? g(gwf.k(eq4.MILLISECONDS.a.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L)) : i(eq4Var2.a.convert(j, timeUnit));
    }

    public static final void R(bve bveVar) {
        bveVar.c(z24.class, new w8d(0));
        bveVar.c(pf4.class, new w8d(1));
    }

    public static final void S(bve bveVar) {
        bveVar.c(z24.class, new w8d(8));
    }

    public static final void a(lg7 lg7Var, View view, boolean z) {
        float f2 = z ? 0.0f : 1.0f;
        float f3 = z ? 1.0f : 0.0f;
        float f4 = z ? -(dh4.c().getDisplayMetrics().density * 50.0f) : 0.0f;
        float f5 = z ? 0.0f : -(dh4.c().getDisplayMetrics().density * 50.0f);
        view.setTranslationY(f4);
        lg7Var.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f2, f3));
        lg7Var.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f4, f5));
    }

    public static final void b(int i2, int i3, int i4, int i5, View view, View view2) {
        if (view == null) {
            return;
        }
        view.post(new a93(view2, i2, i3, i4, i5, view, 0));
    }

    public static final ObjectAnimator c(View view, boolean z, float f2, float f3, long j) {
        view.setAlpha(f2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f2, f3);
        objectAnimatorOfFloat.setStartDelay(z ? j - 50 : 0L);
        objectAnimatorOfFloat.setDuration(50L);
        return objectAnimatorOfFloat;
    }

    public static qwa d(Context context, float f2, float f3, int i2, int i3, ewa ewaVar) {
        ync yncVarC = udd.C(context);
        float f4 = 16;
        return new qwa((-f2) + a24.X(dh4.c().getDisplayMetrics().density * f4), ((yncVarC.b - f2) - i2) - a24.X(dh4.c().getDisplayMetrics().density * f4), (-f3) + a24.X(dh4.c().getDisplayMetrics().density * f4) + yncVarC.c + ewaVar.a, ((((yncVarC.a - yncVarC.d) - f3) - i3) - a24.X(f4 * dh4.c().getDisplayMetrics().density)) - ewaVar.b);
    }

    public static xz3 e(jac jacVar, String str, mxb mxbVar, int i2) {
        wz3 wz3Var = new wz3(0);
        wz3Var.b = E(str, mxbVar.c);
        wz3Var.g = mxbVar.a;
        wz3Var.h = mxbVar.b;
        String strA = jacVar.a();
        if (strA == null) {
            strA = mxbVar.b(((gj0) jacVar.b.get(0)).a).toString();
        }
        wz3Var.e(strA);
        wz3Var.c(i2);
        return wz3Var.a();
    }

    public static final void f(Spannable spannable, boolean z) {
        Object[] spans;
        int spanStart;
        int spanEnd;
        int length;
        try {
            spans = spannable.getSpans(0, spannable.length(), Object.class);
        } catch (Throwable unused) {
            spans = null;
        }
        if (spans != null) {
            for (Object obj : spans) {
                if (obj == null || ((z && (obj instanceof NoCopySpan)) || (spanStart = spannable.getSpanStart(obj)) < 0 || (spanEnd = spannable.getSpanEnd(obj)) < 0 || spanEnd < spanStart || spanStart > (length = spannable.length()) || spanEnd > length)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public static final long g(long j) {
        long j2 = (j << 1) + 1;
        int i2 = zp4.o;
        int i3 = bq4.a;
        return j2;
    }

    public static final long h(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? g(gwf.k(j, -4611686018427387903L, 4611686018427387903L)) : i(j * 1000000);
    }

    public static final long i(long j) {
        long j2 = j << 1;
        int i2 = zp4.o;
        int i3 = bq4.a;
        return j2;
    }

    public static final void j(View view, boolean z, long j, u16 u16Var) {
        int i2 = o1a.m;
        Object tag = view.getTag(i2);
        if (tag == null) {
            if ((view.getVisibility() == 0) == z) {
                if (u16Var != null) {
                    u16Var.invoke(Boolean.valueOf(view.getVisibility() == 0));
                    return;
                }
                return;
            }
        }
        boolean zF = hhd.f(tag, "fade_in");
        boolean zF2 = hhd.f(tag, "fade_out");
        if (zF && z) {
            return;
        }
        if (!zF2 || z) {
            String str = z ? "fade_in" : "fade_out";
            view.animate().cancel();
            view.clearAnimation();
            Animation animation = view.getAnimation();
            if (animation != null) {
                animation.setAnimationListener(null);
            }
            float f2 = z ? 0.0f : 1.0f;
            float f3 = z ? 1.0f : 0.0f;
            view.animate().setDuration(j).alpha(f3).setInterpolator(z ? new DecelerateInterpolator() : new AccelerateInterpolator()).setListener(new rg(view, i2, str, f2, f3, z, u16Var)).start();
        }
    }

    public static /* synthetic */ void k(View view, boolean z, long j, u16 u16Var, int i2) {
        if ((i2 & 2) != 0) {
            j = 150;
        }
        if ((i2 & 4) != 0) {
            u16Var = null;
        }
        j(view, z, j, u16Var);
    }

    public static final rg6 l(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((rg6) next) instanceof qg6)) {
                break;
            }
        }
        return (rg6) next;
    }

    public static e8c m(kt0 kt0Var, ArrayList arrayList) {
        ts6 ts6VarI = ws6.i();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Bundle bundle = (Bundle) arrayList.get(i2);
            bundle.getClass();
            ts6VarI.a(kt0Var.e(bundle));
        }
        return ts6VarI.j();
    }

    public static List n(kt0 kt0Var, ArrayList arrayList, e8c e8cVar) {
        return arrayList == null ? e8cVar : m(kt0Var, arrayList);
    }

    public static final Field o(Field field, String str) {
        try {
            Field declaredField = ExecutorsRegistrar.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            field.setInt(declaredField, declaredField.getModifiers() & (-17));
            return declaredField;
        } catch (Throwable th) {
            udd.s("ReplaceExecutorRegistrarLogic", "fail to fetch executor field ".concat(str), th);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class p(w67 w67Var) {
        Class clsA = ((vy2) w67Var).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return clsA;
    }

    public static int[] q(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i2 = iIndexOf5 + 2;
        if (i2 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i2) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static final boolean s(View view) {
        Object tag = view.getTag(o1a.m);
        boolean zF = hhd.f(tag, "fade_in");
        boolean zF2 = hhd.f(tag, "fade_out");
        if (tag == null) {
            if (view.getVisibility() != 0) {
                return false;
            }
        } else if (!zF && (zF2 || view.getVisibility() != 0)) {
            return false;
        }
        return true;
    }

    public static boolean u(int i2, boolean z) {
        if ((i2 >>> 8) == 3368816) {
            return true;
        }
        if (i2 == 1751476579 && z) {
            return true;
        }
        int[] iArr = h;
        for (int i3 = 0; i3 < 29; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    public static final rg6 v(List list) {
        Object objPrevious;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (!(((rg6) objPrevious) instanceof qg6)) {
                break;
            }
        }
        return (rg6) objPrevious;
    }

    public static final boolean w(View view, boolean z) {
        if (view != null && view.getVisibility() == 0) {
            return z || view.getAlpha() != 0.0f;
        }
        return false;
    }

    public static int x(wx1 wx1Var, int i2, int i3, int i4) {
        oyb.d(Math.max(Math.max(i2, i3), i4) <= 31);
        int i5 = (1 << i2) - 1;
        int i6 = (1 << i3) - 1;
        kjd.m(kjd.m(i5, i6), 1 << i4);
        if (wx1Var.b() < i2) {
            return -1;
        }
        int i7 = wx1Var.i(i2);
        if (i7 != i5) {
            return i7;
        }
        if (wx1Var.b() < i3) {
            return -1;
        }
        int i8 = wx1Var.i(i3);
        int i9 = i7 + i8;
        if (i8 != i6) {
            return i9;
        }
        if (wx1Var.b() < i4) {
            return -1;
        }
        return i9 + wx1Var.i(i4);
    }

    public static afc y(ija ijaVar) {
        ijaVar.H(1);
        int iX = ijaVar.x();
        long j = ijaVar.b + iX;
        int i2 = iX / 18;
        long[] jArrCopyOf = new long[i2];
        long[] jArrCopyOf2 = new long[i2];
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            long jO = ijaVar.o();
            if (jO == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                break;
            }
            jArrCopyOf[i3] = jO;
            jArrCopyOf2[i3] = ijaVar.o();
            ijaVar.H(2);
            i3++;
        }
        ijaVar.H((int) (j - ijaVar.b));
        return new afc(jArrCopyOf, jArrCopyOf2);
    }

    public static String z(int i2, int i3, StringBuilder sb) {
        int i4;
        int iLastIndexOf;
        if (i2 >= i3) {
            return sb.toString();
        }
        if (sb.charAt(i2) == '/') {
            i2++;
        }
        int i5 = i2;
        int i6 = i5;
        while (i5 <= i3) {
            if (i5 == i3) {
                i4 = i5;
            } else if (sb.charAt(i5) == '/') {
                i4 = i5 + 1;
            } else {
                i5++;
            }
            int i7 = i6 + 1;
            if (i5 == i7 && sb.charAt(i6) == '.') {
                sb.delete(i6, i4);
                i3 -= i4 - i6;
            } else {
                if (i5 == i6 + 2 && sb.charAt(i6) == '.' && sb.charAt(i7) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i6 - 2) + 1;
                    int i8 = iLastIndexOf > i2 ? iLastIndexOf : i2;
                    sb.delete(i8, i4);
                    i3 -= i4 - i8;
                } else {
                    iLastIndexOf = i5 + 1;
                }
                i6 = iLastIndexOf;
            }
            i5 = i6;
        }
        return sb.toString();
    }

    public abstract void G(boolean z);

    public abstract void H(boolean z);

    public abstract void J();

    public abstract void K(int i2);

    public abstract void r(int i2);

    public abstract boolean t();
}
