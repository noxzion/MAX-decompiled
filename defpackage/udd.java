package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Rational;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import java.io.IOException;
import java.security.Principal;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class udd {
    public static volatile tdd a;
    public static volatile ArrayList b;
    public static final hk9 c = new hk9(10);
    public static final boolean[] d = new boolean[3];
    public static volatile fn6 e;

    public static a4d A(Context context, long j, String str) {
        a4d a4dVar = new a4d();
        new ore(a4dVar, context, str, j).start();
        return a4dVar;
    }

    public static SharedPreferences B(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static ync C(Context context) {
        int iWidth;
        int iHeight;
        int safeInsetTop;
        int safeInsetBottom;
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = ek8.F(context).getMaximumWindowMetrics().getBounds();
            Insets insets = ek8.F(context).getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.systemBars());
            iWidth = bounds.width();
            iHeight = bounds.height();
            safeInsetTop = insets.top;
            safeInsetBottom = insets.bottom;
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ek8.F(context).getDefaultDisplay().getMetrics(displayMetrics);
            iWidth = displayMetrics.widthPixels;
            iHeight = displayMetrics.heightPixels;
            DisplayCutout cutout = ek8.F(context).getDefaultDisplay().getCutout();
            safeInsetTop = cutout != null ? cutout.getSafeInsetTop() : 0;
            DisplayCutout cutout2 = ek8.F(context).getDefaultDisplay().getCutout();
            safeInsetBottom = cutout2 != null ? cutout2.getSafeInsetBottom() : 0;
        }
        int i = iHeight;
        int i2 = iWidth;
        double d2 = i / i2;
        return new ync(i, i2, safeInsetTop, safeInsetBottom, swb.D(context).compareTo(vf4.o) < 0, d2 >= 2.33d, d2 <= 1.8d);
    }

    public static List D(Context context) {
        Bundle bundle;
        String string;
        if (b == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        hr1.r(Class.forName(string, false, udd.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context));
                        arrayList.add(null);
                    } catch (Exception unused) {
                    }
                }
            }
            if (b == null) {
                b = arrayList;
            }
        }
        return b;
    }

    public static tdd E(Context context) {
        if (a == null) {
            try {
                a = (tdd) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, udd.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
            } catch (Exception unused) {
            }
            if (a == null) {
                a = new tdd();
            }
        }
        return a;
    }

    public static SpannableString F(CharSequence charSequence, List list, pda pdaVar) {
        if (charSequence == null || charSequence.length() == 0) {
            return new SpannableString("");
        }
        SpannableString spannableString = new SpannableString(charSequence);
        if (charSequence.length() != 0 && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fsc fscVar = (fsc) it.next();
                spannableString.setSpan(new whe(pdaVar, new qq9(12)), fscVar.a, fscVar.b, 17);
            }
        }
        return spannableString;
    }

    public static SpannableString G(pda pdaVar, q1b q1bVar, List list) {
        CharSequence charSequence = q1bVar.a;
        return charSequence.length() == 0 ? new SpannableString("") : F(ehe.e(charSequence.toString()), list, pdaVar);
    }

    public static final void H(String str, String str2, Throwable th) {
        fn6 fn6Var = e;
        if (fn6Var != null) {
            tn7 tn7Var = tn7.Y;
            if (str2 == null) {
                str2 = "";
            }
            fn6Var.a(tn7Var, str, str2, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : th);
        }
    }

    public static final void I(String str, String str2, Object... objArr) {
        fn6 fn6Var = e;
        if (fn6Var == null) {
            return;
        }
        if (objArr.length == 0) {
            fn6Var.d(tn7.Y, str, str2, null);
        } else {
            fn6Var.a(tn7.Y, str, str2, (8 & 8) != 0 ? null : objArr, (8 & 16) != 0 ? null : null);
        }
    }

    public static boolean J(String str, List list) {
        return !nqc.a.r().d(str, list).isEmpty();
    }

    public static final void K(tn7 tn7Var, String str, String str2, Object... objArr) {
        int iOrdinal = tn7Var.ordinal();
        if (iOrdinal == 0) {
            P(str, str2, Arrays.copyOf(objArr, objArr.length));
            return;
        }
        if (iOrdinal == 1) {
            p(str, str2, Arrays.copyOf(objArr, objArr.length));
            return;
        }
        if (iOrdinal == 2) {
            I(str, str2, Arrays.copyOf(objArr, objArr.length));
            return;
        }
        if (iOrdinal == 3) {
            T(str, str2, Arrays.copyOf(objArr, objArr.length));
            return;
        }
        if (iOrdinal == 4) {
            t(str, str2, Arrays.copyOf(objArr, objArr.length));
            return;
        }
        if (iOrdinal != 5) {
            throw new NoWhenBranchMatchedException();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        fn6 fn6Var = e;
        if (fn6Var != null) {
            fn6Var.a(tn7.x0, str, str2, (8 & 8) != 0 ? null : objArrCopyOf, (8 & 16) != 0 ? null : null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.dv0 L(defpackage.ye6 r24) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udd.L(ye6):dv0");
    }

    public static Object M(s16 s16Var, Continuation continuation) {
        return xs7.U(bw4.a, new c07(s16Var, null), continuation);
    }

    public static void N(Context context, String str, ov7 ov7Var, boolean z) {
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context);
        View viewInflate = z ? LayoutInflater.from(context).inflate(zrb.dialog_progress_with_text, (ViewGroup) null) : LayoutInflater.from(context).inflate(zrb.dialog_progress_horizontal, (ViewGroup) null);
        if (z) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(yqb.dialog_progress__text);
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
                appCompatTextView.setTextColor(wceVarE.J);
                appCompatTextView.setTextSize(13.0f);
            }
        } else {
            ov7Var.a.f = str;
        }
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(yqb.dialog_progress__progress);
        if (progressBar != null) {
            progressBar.setIndeterminate(z);
            progressBar.setMax(100);
            js.E(progressBar, wceVarE.k);
        }
        ov7Var.f(viewInflate);
    }

    public static CharSequence O(CharSequence charSequence, List list, String[] strArr) {
        if (charSequence.length() != 0 && !list.isEmpty() && strArr.length != 0) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str.length() != 0) {
                        String str2 = strArr[i];
                        Pattern pattern = ehe.a;
                        if (str2.regionMatches(true, 0, str, 0, str.length())) {
                            return (i == 0 || h0e.a0(charSequence.toString(), strArr[i], 0, false, 6) <= 10) ? charSequence : new SpannableString(new SpannableStringBuilder().append((CharSequence) "...").append(charSequence.subSequence((int) Math.max(0.0d, r12 - 10), charSequence.length())));
                        }
                    }
                }
                i++;
            }
        }
        return charSequence;
    }

    public static final void P(String str, String str2, Object... objArr) {
        fn6 fn6Var = e;
        if (fn6Var == null) {
            return;
        }
        if (objArr.length == 0) {
            fn6Var.d(tn7.o, str, str2, null);
        } else {
            fn6Var.a(tn7.o, str, str2, (8 & 8) != 0 ? null : objArr, (8 & 16) != 0 ? null : null);
        }
    }

    public static final void R(String str, IOException iOException, String str2, Object... objArr) {
        fn6 fn6Var = e;
        if (fn6Var == null) {
            return;
        }
        if (objArr.length == 0) {
            fn6Var.a(tn7.Z, str, str2, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : iOException);
        } else {
            fn6Var.a(tn7.Z, str, str2, objArr, iOException);
        }
    }

    public static final void S(String str, String str2, Throwable th) {
        fn6 fn6Var = e;
        if (fn6Var != null) {
            fn6Var.a(tn7.Z, str, str2, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : th);
        }
    }

    public static final void T(String str, String str2, Object... objArr) {
        R(str, null, str2, Arrays.copyOf(objArr, objArr.length));
    }

    public static StringBuilder a(StringBuilder sb, X509Certificate x509Certificate) {
        Principal subjectDN = x509Certificate.getSubjectDN();
        if (subjectDN != null) {
            sb.append("subjectDN=");
            sb.append(subjectDN.getName());
            sb.append(';');
            sb.append(' ');
        }
        Principal issuerDN = x509Certificate.getIssuerDN();
        if (issuerDN != null) {
            sb.append("issuerDN=");
            sb.append(issuerDN.getName());
            sb.append(';');
            sb.append(' ');
        }
        Date notBefore = x509Certificate.getNotBefore();
        if (notBefore != null) {
            sb.append("notBefore=");
            sb.append(notBefore);
            sb.append(';');
            sb.append(' ');
        }
        Date notAfter = x509Certificate.getNotAfter();
        if (notAfter != null) {
            sb.append("notAfter=");
            sb.append(notAfter);
            sb.append(';');
            sb.append(' ');
        }
        return sb;
    }

    public static final int b(int i, int i2, int i3) {
        return Math.min(Math.max(0, i3 - i), i2);
    }

    public static final void c(SpannableStringBuilder spannableStringBuilder, char c2, Object... objArr) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(c2);
        int length2 = spannableStringBuilder.length();
        for (Object obj : objArr) {
            spannableStringBuilder.setSpan(obj, length, length2, 33);
        }
    }

    public static final void d(SpannableStringBuilder spannableStringBuilder, String str, Object... objArr) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        int length2 = spannableStringBuilder.length();
        for (Object obj : objArr) {
            spannableStringBuilder.setSpan(obj, length, length2, 33);
        }
    }

    public static boolean e(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        return f == f2 && f2 == fArr[2];
    }

    public static ax f() throws InterruptedException {
        ax axVar = ax.j.f;
        if (axVar == null) {
            long jNanoTime = System.nanoTime();
            ax.class.wait(ax.h);
            if (ax.j.f != null || System.nanoTime() - jNanoTime < ax.i) {
                return null;
            }
            return ax.j;
        }
        long jNanoTime2 = axVar.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            long j = jNanoTime2 / 1000000;
            ax.class.wait(j, (int) (jNanoTime2 - (1000000 * j)));
            return null;
        }
        ax.j.f = axVar.f;
        axVar.f = null;
        return axVar;
    }

    public static j93 g(j93 j93Var, boolean z, boolean z2) {
        j93 j93VarB = j93Var.b();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            ws6 ws6Var = j93Var.a;
            if (i >= ws6Var.size()) {
                j93VarB.c(arrayList);
                return j93VarB.a();
            }
            ws6 ws6Var2 = ((hs4) ws6Var.get(i)).a;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < ws6Var2.size(); i2++) {
                gs4 gs4Var = (gs4) ws6Var2.get(i2);
                fs4 fs4VarA = gs4Var.a();
                if (i2 == 0) {
                    l68 l68Var = gs4Var.a;
                    r58 r58VarA = l68Var.e.a();
                    r58VarA.e(oze.h0(0L) + l68Var.e.a);
                    t58 t58VarA = r58VarA.a();
                    q58 q58VarA = l68Var.a();
                    q58VarA.b(t58VarA);
                    fs4VarA.d(q58VarA.a());
                }
                if (z) {
                    fs4VarA.e();
                }
                if (z2) {
                    fs4VarA.f();
                }
                arrayList2.add(fs4VarA.a());
            }
            arrayList.add(new hs4(arrayList2));
            i++;
        }
    }

    public static j93 h(j93 j93Var, long j, long j2, long j3, boolean z, boolean z2) {
        gs4 gs4Var = (gs4) ((hs4) j93Var.a.get(0)).a.get(0);
        r58 r58Var = new r58();
        r58Var.f(j);
        r58Var.d(j2);
        r58Var.g(z);
        t58 t58VarA = r58Var.a();
        q58 q58VarA = gs4Var.a.a();
        q58VarA.b(t58VarA);
        l68 l68VarA = q58VarA.a();
        qs4 qs4Var = gs4Var.g;
        if (z2) {
            qs4Var = new qs4(qs4Var.a, ws6.m());
        }
        fs4 fs4VarA = gs4Var.a();
        fs4VarA.d(l68VarA);
        fs4VarA.b(j3);
        fs4VarA.c(qs4Var);
        gs4 gs4VarA = fs4VarA.a();
        j93 j93VarB = j93Var.b();
        j93VarB.c(ws6.n(new hs4(gs4VarA, new gs4[0])));
        return j93VarB.a();
    }

    public static HashMap i(Rect rect, boolean z, Rational rational, int i, int i2, int i3, HashMap map) {
        RectF rectF;
        boolean z2 = false;
        e07.j("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF2 = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF3 = new RectF(rect);
        for (Map.Entry entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF4 = new RectF(0.0f, 0.0f, ((va0) entry.getValue()).a.getWidth(), ((va0) entry.getValue()).a.getHeight());
            matrix.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.CENTER);
            map2.put((mye) entry.getKey(), matrix);
            RectF rectF5 = new RectF();
            matrix.mapRect(rectF5, rectF4);
            rectF3.intersect(rectF5);
        }
        Rational rationalO = am7.o(i, rational);
        if (i2 != 3) {
            Matrix matrix2 = new Matrix();
            RectF rectF6 = new RectF(0.0f, 0.0f, rationalO.getNumerator(), rationalO.getDenominator());
            if (i2 == 0) {
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.START);
            } else if (i2 == 1) {
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.CENTER);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException(wn6.h(i2, "Unexpected scale type: "));
                }
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.END);
            }
            RectF rectF7 = new RectF();
            matrix2.mapRect(rectF7, rectF6);
            boolean z3 = (i3 == 1) ^ z;
            boolean z4 = i == 0 && !z3;
            boolean z5 = i == 90 && z3;
            if (z4 || z5) {
                rectF3 = rectF7;
            } else {
                boolean z6 = i == 0 && z3;
                boolean z7 = i == 270 && !z3;
                if (z6 || z7) {
                    float fCenterX = rectF3.centerX();
                    float f = fCenterX + fCenterX;
                    rectF = new RectF(f - rectF7.right, rectF7.top, f - rectF7.left, rectF7.bottom);
                } else {
                    boolean z8 = i == 90 && !z3;
                    boolean z9 = i == 180 && z3;
                    if (z8 || z9) {
                        float fCenterY = rectF3.centerY();
                        float f2 = fCenterY + fCenterY;
                        rectF = new RectF(rectF7.left, f2 - rectF7.bottom, rectF7.right, f2 - rectF7.top);
                    } else {
                        boolean z10 = i == 180 && !z3;
                        if (i == 270 && z3) {
                            z2 = true;
                        }
                        if (!z10 && !z2) {
                            throw new IllegalArgumentException("Invalid argument: mirrored " + z3 + " rotation " + i);
                        }
                        float fCenterY2 = rectF3.centerY();
                        float f3 = fCenterY2 + fCenterY2;
                        RectF rectF8 = new RectF(rectF7.left, f3 - rectF7.bottom, rectF7.right, f3 - rectF7.top);
                        float fCenterX2 = rectF3.centerX();
                        float f4 = fCenterX2 + fCenterX2;
                        rectF3 = new RectF(f4 - rectF8.right, rectF8.top, f4 - rectF8.left, rectF8.bottom);
                    }
                }
                rectF3 = rectF;
            }
        }
        HashMap map3 = new HashMap();
        RectF rectF9 = new RectF();
        Matrix matrix3 = new Matrix();
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix3);
            matrix3.mapRect(rectF9, rectF3);
            Rect rect2 = new Rect();
            rectF9.round(rect2);
            map3.put((mye) entry2.getKey(), rect2);
        }
        return map3;
    }

    public static final void j(int i, int i2, int i3, int i4, int i5) {
        ez3.l(i4 >= 0, "count (%d) ! >= 0", Integer.valueOf(i4));
        ez3.l(i >= 0, "offset (%d) ! >= 0", Integer.valueOf(i));
        ez3.l(i3 >= 0, "otherOffset (%d) ! >= 0", Integer.valueOf(i3));
        ez3.l(i + i4 <= i5, "offset (%d) + count (%d) ! <= %d", Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5));
        ez3.l(i3 + i4 <= i2, "otherOffset (%d) + count (%d) ! <= %d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i2));
    }

    public static void k(gf3 gf3Var, id7 id7Var, ff3 ff3Var) {
        ff3Var.o = -1;
        ff3Var.p = -1;
        int i = gf3Var.p0[0];
        int[] iArr = ff3Var.p0;
        if (i != 2 && iArr[0] == 4) {
            me3 me3Var = ff3Var.I;
            int i2 = me3Var.g;
            int iQ = gf3Var.q();
            me3 me3Var2 = ff3Var.K;
            int i3 = iQ - me3Var2.g;
            me3Var.i = id7Var.k(me3Var);
            me3Var2.i = id7Var.k(me3Var2);
            id7Var.d(me3Var.i, i2);
            id7Var.d(me3Var2.i, i3);
            ff3Var.o = 2;
            ff3Var.Y = i2;
            int i4 = i3 - i2;
            ff3Var.U = i4;
            int i5 = ff3Var.b0;
            if (i4 < i5) {
                ff3Var.U = i5;
            }
        }
        if (gf3Var.p0[1] == 2 || iArr[1] != 4) {
            return;
        }
        me3 me3Var3 = ff3Var.J;
        int i6 = me3Var3.g;
        int iK = gf3Var.k();
        me3 me3Var4 = ff3Var.L;
        int i7 = iK - me3Var4.g;
        me3Var3.i = id7Var.k(me3Var3);
        me3Var4.i = id7Var.k(me3Var4);
        id7Var.d(me3Var3.i, i6);
        id7Var.d(me3Var4.i, i7);
        if (ff3Var.a0 > 0 || ff3Var.g0 == 8) {
            me3 me3Var5 = ff3Var.M;
            nld nldVarK = id7Var.k(me3Var5);
            me3Var5.i = nldVarK;
            id7Var.d(nldVarK, ff3Var.a0 + i6);
        }
        ff3Var.p = 2;
        ff3Var.Z = i6;
        int i8 = i7 - i6;
        ff3Var.V = i8;
        int i9 = ff3Var.c0;
        if (i8 < i9) {
            ff3Var.V = i9;
        }
    }

    public static Class l(String str, boolean z) {
        if (z && TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (Exception e2) {
            StringBuilder sbM = hr1.m("An exception occurred while finding class for name ", str, ". ");
            sbM.append(e2.getMessage());
            throw new RuntimeException(sbM.toString());
        }
    }

    public static final void m(String str, s16 s16Var) {
        fn6 fn6Var = e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, (String) s16Var.invoke(), null);
        }
    }

    public static final void n(String str, String str2) {
        q(str, str2);
    }

    public static final void o(String str, String str2, Throwable th) {
        fn6 fn6Var = e;
        if (fn6Var != null) {
            tn7 tn7Var = tn7.X;
            if (str2 == null) {
                str2 = "";
            }
            fn6Var.a(tn7Var, str, str2, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : th);
        }
    }

    public static final void p(String str, String str2, Object... objArr) {
        fn6 fn6Var = e;
        if (fn6Var == null) {
            return;
        }
        if (objArr.length == 0) {
            fn6Var.d(tn7.X, str, str2, null);
        } else {
            fn6Var.a(tn7.X, str, str2, (8 & 8) != 0 ? null : objArr, (8 & 16) != 0 ? null : null);
        }
    }

    public static /* synthetic */ void q(String str, String str2) {
        p(str, str2, new Object[0]);
    }

    public static final void r(String str, String str2) {
        s(str, str2, null);
    }

    public static final void s(String str, String str2, Throwable th) {
        fn6 fn6Var = e;
        if (fn6Var != null) {
            tn7 tn7Var = tn7.w0;
            if (str2 == null) {
                str2 = "";
            }
            fn6Var.a(tn7Var, str, str2, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : th);
        }
    }

    public static final void t(String str, String str2, Object... objArr) {
        fn6 fn6Var = e;
        if (fn6Var != null) {
            fn6Var.a(tn7.w0, str, str2, (8 & 8) != 0 ? null : objArr, (8 & 16) != 0 ? null : null);
        }
    }

    public static final void u(String str, Throwable th, String str2, Object... objArr) {
        fn6 fn6Var = e;
        if (fn6Var != null) {
            fn6Var.a(tn7.w0, str, str2, objArr, th);
        }
    }

    public static final boolean v(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x009d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x00a0. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x08c0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x08e8  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x097c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0984  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x099a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x09a2  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x09c3  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x09e5  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x09ed  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int w(char[] r40, char[] r41, int r42) {
        /*
            Method dump skipped, instructions count: 7048
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udd.w(char[], char[], int):int");
    }

    public static gb5 x(String str) {
        gb5 gb5Var;
        gb5[] gb5VarArr = gb5.b;
        int length = gb5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                gb5Var = null;
                break;
            }
            gb5Var = gb5VarArr[i];
            if (hhd.f(gb5Var.a, str)) {
                break;
            }
            i++;
        }
        return gb5Var == null ? gb5.UNKNOWN : gb5Var;
    }

    public static List z(String str, List list) {
        return nqc.a.r().d(ehe.e(str), list);
    }

    public abstract void y(nad nadVar, float f, float f2);
}
