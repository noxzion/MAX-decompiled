package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class n06 {
    public static m06 a;
    public static final Object[] b = new Object[0];
    public static final Object c = new Object();
    public static final ns7 d = new ns7(18);
    public static r4g e;

    public static void A(h1e h1eVar, int i, nf3 nf3Var) {
        long jK = h1eVar.k(i);
        List listQ = h1eVar.q(jK);
        if (listQ.isEmpty()) {
            return;
        }
        if (i == h1eVar.u() - 1) {
            throw new IllegalStateException();
        }
        long jK2 = h1eVar.k(i + 1) - h1eVar.k(i);
        if (jK2 > 0) {
            nf3Var.accept(new xw3(jK, jK2, listQ));
        }
    }

    public static void B(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        um4.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void C(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = eaf.a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static final Object[] D(Collection collection) {
        int size = collection.size();
        Object[] objArr = b;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i2);
            }
            i = i2;
        }
    }

    public static final Object[] E(Collection collection, Object[] objArr) {
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Object[] objArrCopyOf = size <= objArr.length ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                if (objArrCopyOf != objArr) {
                    return Arrays.copyOf(objArrCopyOf, i2);
                }
                objArr[i2] = null;
                return objArr;
            }
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void F(defpackage.h1e r13, defpackage.t1e r14, defpackage.nf3 r15) {
        /*
            long r0 = r14.b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto Le
            r4 = r5
            goto L27
        Le:
            int r4 = r13.h(r0)
            r6 = -1
            if (r4 != r6) goto L19
            int r4 = r13.u()
        L19:
            if (r4 <= 0) goto L27
            int r6 = r4 + (-1)
            long r6 = r13.k(r6)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L27
            int r4 = r4 + (-1)
        L27:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L52
            int r2 = r13.u()
            if (r4 >= r2) goto L52
            java.util.List r11 = r13.q(r0)
            long r2 = r13.k(r4)
            boolean r6 = r11.isEmpty()
            if (r6 != 0) goto L52
            long r7 = r14.b
            int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r6 >= 0) goto L52
            xw3 r12 = new xw3
            long r9 = r2 - r7
            r6 = r12
            r6.<init>(r7, r9, r11)
            r15.accept(r12)
            r2 = 1
            goto L53
        L52:
            r2 = r5
        L53:
            r3 = r4
        L54:
            int r6 = r13.u()
            if (r3 >= r6) goto L60
            A(r13, r3, r15)
            int r3 = r3 + 1
            goto L54
        L60:
            boolean r14 = r14.a
            if (r14 == 0) goto L89
            if (r2 == 0) goto L68
            int r4 = r4 + (-1)
        L68:
            if (r5 >= r4) goto L70
            A(r13, r5, r15)
            int r5 = r5 + 1
            goto L68
        L70:
            if (r2 == 0) goto L89
            xw3 r14 = new xw3
            java.util.List r11 = r13.q(r0)
            long r7 = r13.k(r4)
            long r2 = r13.k(r4)
            long r9 = r0 - r2
            r6 = r14
            r6.<init>(r7, r9, r11)
            r15.accept(r14)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n06.F(h1e, t1e, nf3):void");
    }

    public static final void G(bve bveVar) {
        bveVar.e(znc.class, new vrd(16));
        bveVar.e(SystemServicesManager$PushTokenGeneratedListener.class, new vrd(17));
        bveVar.e(b9e.class, new vrd(18));
        bveVar.c(pp7.class, new w8d(12));
        bveVar.e(x0f.class, new vrd(19));
        bveVar.e(kdf.class, new vrd(20));
        bveVar.e(aq.class, new vrd(21));
        bveVar.e(rf4.class, new vrd(22));
        bveVar.e(tf4.class, new vrd(23));
        bveVar.e(sma.class, new vrd(24));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(defpackage.rj5 r4, java.lang.Object r5, java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof defpackage.pl5
            if (r0 == 0) goto L13
            r0 = r7
            pl5 r0 = (defpackage.pl5) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            pl5 r0 = new pl5
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r6 = r0.o
            defpackage.wx3.H(r7)
            goto L3f
        L31:
            defpackage.wx3.H(r7)
            r0.o = r6
            r0.Y = r3
            java.lang.Object r4 = r4.a(r5, r0)
            if (r4 != r1) goto L3f
            return
        L3f:
            kotlinx.coroutines.flow.internal.AbortFlowException r4 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r4.<init>(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n06.a(rj5, java.lang.Object, java.lang.Object, kotlin.coroutines.Continuation):void");
    }

    public static void b(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                um4.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                um4.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                um4.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static void c(View view, bea beaVar, pda pdaVar) {
        OneMeButton oneMeButton;
        boolean z = beaVar instanceof zda;
        s0a s0aVar = s0a.c;
        u0a u0aVar = u0a.o;
        v0a v0aVar = v0a.b;
        if (z) {
            jea jeaVar = ((zda) beaVar).a;
            if (!(jeaVar instanceof gea)) {
                if (!(jeaVar instanceof iea) && !(jeaVar instanceof hea)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            } else {
                oneMeButton = view instanceof OneMeButton ? (OneMeButton) view : null;
                if (oneMeButton != null) {
                    oneMeButton.setSize(v0aVar);
                    oneMeButton.setMode(u0aVar);
                    oneMeButton.setAppearance(s0aVar);
                    return;
                }
                return;
            }
        }
        if (!(beaVar instanceof vda) && !(beaVar instanceof wda)) {
            if (!(beaVar instanceof yda)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        oneMeButton = view instanceof OneMeButton ? (OneMeButton) view : null;
        if (oneMeButton != null) {
            oneMeButton.setSize(v0aVar);
            oneMeButton.setMode(u0aVar);
            oneMeButton.setAppearance(s0aVar);
            oneMeButton.setCustomTheme(pdaVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v16 */
    public static void d(View view, dea deaVar, boolean z) {
        boolean z2 = deaVar instanceof aea;
        v0a v0aVar = v0a.b;
        s0a s0aVar = s0a.c;
        u0a u0aVar = u0a.o;
        if (!z2) {
            if (deaVar instanceof cea) {
                OneMeButton oneMeButton = view instanceof OneMeButton ? (OneMeButton) view : null;
                if (oneMeButton != null) {
                    oneMeButton.setSize(v0a.a);
                    oneMeButton.setMode(u0aVar);
                    oneMeButton.setAppearance(s0aVar);
                    return;
                }
                return;
            }
            if (!(deaVar instanceof xda) && !(deaVar instanceof wda)) {
                if (!(deaVar instanceof yda)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            oneMeButton = view instanceof OneMeButton ? (OneMeButton) view : 0;
            if (oneMeButton != 0) {
                oneMeButton.setSize(v0aVar);
                oneMeButton.setMode(u0aVar);
                oneMeButton.setAppearance(s0aVar);
                return;
            }
            return;
        }
        aea aeaVar = (aea) deaVar;
        jea jeaVar = z ? aeaVar.b : aeaVar.a;
        if (jeaVar instanceof iea) {
            raa raaVar = view instanceof raa ? (raa) view : null;
            if (raaVar != null) {
                raaVar.setCollapsedStyle(naa.b);
                return;
            }
            return;
        }
        if (jeaVar instanceof gea) {
            OneMeButton oneMeButton2 = view instanceof OneMeButton ? (OneMeButton) view : null;
            if (oneMeButton2 != null) {
                oneMeButton2.setSize(v0aVar);
                oneMeButton2.setMode(u0aVar);
                oneMeButton2.setAppearance(s0aVar);
                return;
            }
            return;
        }
        if (!(jeaVar instanceof hea)) {
            if (jeaVar != null) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
            if (imageView != null) {
                urd.B(new f5c((hea) jeaVar, (Continuation) oneMeButton, 6), imageView);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v12 */
    public static void e(View view, dea deaVar, boolean z) {
        boolean z2 = deaVar instanceof aea;
        s0a s0aVar = s0a.c;
        s0a s0aVar2 = s0a.o;
        if (!z2) {
            if (!(deaVar instanceof cea) && !(deaVar instanceof xda) && !(deaVar instanceof wda)) {
                if (!(deaVar instanceof yda)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            oneMeButton = view instanceof OneMeButton ? (OneMeButton) view : 0;
            if (oneMeButton != 0) {
                oneMeButton.setSize(v0a.b);
                oneMeButton.setMode(u0a.o);
                if (z) {
                    s0aVar = s0aVar2;
                }
                oneMeButton.setAppearance(s0aVar);
                return;
            }
            return;
        }
        aea aeaVar = (aea) deaVar;
        jea jeaVar = z ? aeaVar.b : aeaVar.a;
        u0a u0aVar = z ? u0a.a : u0a.b;
        if (jeaVar instanceof iea) {
            raa raaVar = view instanceof raa ? (raa) view : null;
            if (raaVar != null) {
                raaVar.setCollapsedStyle(naa.a);
                return;
            }
            return;
        }
        if (jeaVar instanceof gea) {
            OneMeButton oneMeButton = view instanceof OneMeButton ? (OneMeButton) view : null;
            if (oneMeButton != null) {
                oneMeButton.setSize(v0a.a);
                oneMeButton.setMode(u0aVar);
                if (z) {
                    s0aVar = s0aVar2;
                }
                oneMeButton.setAppearance(s0aVar);
                return;
            }
            return;
        }
        if (!(jeaVar instanceof hea)) {
            if (jeaVar != null) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
            if (imageView != null) {
                urd.B(new wua(view, oneMeButton, 19, false), imageView);
            }
        }
    }

    public static final vgc f(rr3 rr3Var, wr3 wr3Var, wr3 wr3Var2) {
        vgc vgcVar = new vgc(rr3Var, null, null, null, false, -1);
        vgcVar.c(wr3Var2);
        vgcVar.a(wr3Var);
        return vgcVar;
    }

    public static final void g(String str) {
        s();
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static ImageView.ScaleType l(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    public static final void m() {
        s();
    }

    public static String n(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static String o(tf3 tf3Var, q00 q00Var) {
        String strD;
        if (tf3Var != null && (strD = tf3Var.d()) != null && strD.length() != 0) {
            String strD2 = tf3Var.d();
            return strD2 == null ? "" : strD2;
        }
        if (q00Var.d.length() <= 0) {
            return "Unknown";
        }
        String str = q00Var.d;
        String str2 = q00Var.e;
        return (str2 == null || str2.isEmpty()) ? str : me4.i(str, " ", str2);
    }

    public static Set p() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static m06 s() {
        hk9 hk9Var;
        m06 m06Var = a;
        if (m06Var != null) {
            return m06Var;
        }
        synchronized (n06.class) {
            hk9Var = new hk9(9);
            a = hk9Var;
        }
        return hk9Var;
    }

    public static boolean t(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean u(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    public static boolean v(XmlPullParser xmlPullParser, String str) {
        return u(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    public static final boolean w() {
        s();
        return false;
    }

    public static String x(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e2);
                    StringBuilder sbM = hr1.m("<", str2, " threw ");
                    sbM.append(e2.getClass().getName());
                    sbM.append(">");
                    string = sbM.toString();
                }
            }
            objArr[i2] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i3 = 0;
        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static float y(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static si9 z(ws8 ws8Var) {
        int iK;
        String strM;
        String strM2;
        try {
            iK = jjd.K(ws8Var);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
            iK = 0;
        }
        if (iK == 0) {
            return null;
        }
        hw4 hw4Var = hw4.a;
        String str = null;
        List listT = hw4Var;
        for (int i = 0; i < iK; i++) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th2) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
                Iterator it2 = uzc.a.iterator();
                while (it2.hasNext()) {
                    ((ny9) it2.next()).getClass();
                    ny9.a(th2);
                }
                int iT2 = hr1.t(m4b.a);
                if (iT2 != 0) {
                    if (iT2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th2;
                }
                strM = null;
            }
            if (strM != null) {
                if (strM.equals("name")) {
                    try {
                        strM2 = jjd.M(ws8Var);
                    } catch (Throwable th3) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                        Iterator it3 = uzc.a.iterator();
                        while (it3.hasNext()) {
                            ((ny9) it3.next()).getClass();
                            ny9.a(th3);
                        }
                        int iT3 = hr1.t(m4b.a);
                        if (iT3 != 0) {
                            if (iT3 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th3;
                        }
                        strM2 = null;
                    }
                    if (strM2 != null) {
                        str = strM2;
                    }
                } else if (strM.equals("avatars")) {
                    ArrayList arrayListT = jjd.T(ws8Var, new dd9(18));
                    listT = arrayListT != null ? o23.T(arrayListT) : null;
                    if (listT == null) {
                        listT = hw4Var;
                    }
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th4) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th4);
                        Iterator it4 = uzc.a.iterator();
                        while (it4.hasNext()) {
                            ((ny9) it4.next()).getClass();
                            ny9.a(th4);
                        }
                        int iT4 = hr1.t(m4b.a);
                        if (iT4 != 0) {
                            if (iT4 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th4;
                        }
                    }
                }
            }
        }
        if (str == null || str.length() == 0 || listT.isEmpty()) {
            return null;
        }
        if (str != null) {
            return new si9(str, listT);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public ok h(Context context, Looper looper, h2d h2dVar, Object obj, oa6 oa6Var, pa6 pa6Var) {
        return i(context, looper, h2dVar, obj, oa6Var, pa6Var);
    }

    public ok i(Context context, Looper looper, h2d h2dVar, Object obj, oa6 oa6Var, pa6 pa6Var) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public abstract List k(String str, List list);

    public abstract mge q();

    public abstract Integer r();
}
