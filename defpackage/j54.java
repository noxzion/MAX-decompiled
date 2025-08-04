package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import androidx.camera.core.ImageCaptureException;
import androidx.recyclerview.widget.a;
import com.google.android.flexbox.FlexboxLayoutManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j54 implements lg, h1e {
    public Object X;
    public Object a;
    public Object b;
    public Object c;
    public Object o;

    public j54(t97 t97Var, t97 t97Var2, t97 t97Var3, Set set) {
        this.a = t97Var3;
        this.b = set;
        this.c = t97Var;
        this.o = t97Var2;
        AtomicReference atomicReference = new AtomicReference(qw4.a);
        this.X = atomicReference;
        if (!set.isEmpty()) {
            atomicReference.updateAndGet(new at5(this, 1, new LinkedHashSet()));
        }
    }

    public void A(int i) {
        long[] jArr = (long[]) this.X;
        if (jArr == null) {
            this.X = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.X = Arrays.copyOf((long[]) this.X, Math.max(jArr.length * 2, i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B(int r26, int r27, defpackage.cj5 r28, int r29, int r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j54.B(int, int, cj5, int, int, boolean):void");
    }

    public int C() {
        int iL;
        gt0.i();
        e07.p("The ImageReader is not initialized.", ((yic) this.b) != null);
        yic yicVar = (yic) this.b;
        synchronized (yicVar.a) {
            iL = yicVar.o.l() - yicVar.b;
        }
        return iL;
    }

    public int D(int i, bj5 bj5Var, int i2) {
        Object obj = (aj5) this.a;
        a aVar = (a) obj;
        ej5 ej5Var = (ej5) bj5Var;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) obj;
        int iX = a.x(flexboxLayoutManager.f(), flexboxLayoutManager.o, flexboxLayoutManager.m, aVar.I() + aVar.L() + ((ViewGroup.MarginLayoutParams) ej5Var).topMargin + ((ViewGroup.MarginLayoutParams) ej5Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) ej5Var).height);
        int size = View.MeasureSpec.getSize(iX);
        int i3 = ej5Var.A0;
        if (size > i3) {
            return View.MeasureSpec.makeMeasureSpec(i3, View.MeasureSpec.getMode(iX));
        }
        int i4 = ej5Var.y0;
        return size < i4 ? View.MeasureSpec.makeMeasureSpec(i4, View.MeasureSpec.getMode(iX)) : iX;
    }

    public int E(int i, bj5 bj5Var, int i2) {
        Object obj = (aj5) this.a;
        a aVar = (a) obj;
        ej5 ej5Var = (ej5) bj5Var;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) obj;
        int iX = a.x(flexboxLayoutManager.e(), flexboxLayoutManager.n, flexboxLayoutManager.l, aVar.K() + aVar.J() + ((ViewGroup.MarginLayoutParams) ej5Var).leftMargin + ((ViewGroup.MarginLayoutParams) ej5Var).rightMargin + i2, ((ViewGroup.MarginLayoutParams) ej5Var).width);
        int size = View.MeasureSpec.getSize(iX);
        int i3 = ej5Var.z0;
        if (size > i3) {
            return View.MeasureSpec.makeMeasureSpec(i3, View.MeasureSpec.getMode(iX));
        }
        int i4 = ej5Var.x0;
        return size < i4 ? View.MeasureSpec.makeMeasureSpec(i4, View.MeasureSpec.getMode(iX)) : iX;
    }

    public Object F(Continuation continuation) {
        return xs7.U(((n3a) ((pae) ((t97) this.o).getValue())).b(), new bxc(this, null), continuation);
    }

    public void G(View view, cj5 cj5Var, int i, int i2, int i3, int i4) {
        bj5 bj5Var = (bj5) view.getLayoutParams();
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) ((aj5) this.a);
        int i5 = flexboxLayoutManager.r;
        ej5 ej5Var = (ej5) bj5Var;
        int i6 = ej5Var.Z;
        if (i6 != -1) {
            i5 = i6;
        }
        int i7 = cj5Var.c;
        if (i5 != 0) {
            if (i5 == 1) {
                if (flexboxLayoutManager.q != 2) {
                    int i8 = i2 + i7;
                    int measuredHeight = i8 - view.getMeasuredHeight();
                    int i9 = ((ViewGroup.MarginLayoutParams) ej5Var).bottomMargin;
                    view.layout(i, measuredHeight - i9, i3, i8 - i9);
                    return;
                }
                view.layout(i, view.getMeasuredHeight() + (i2 - i7) + ((ViewGroup.MarginLayoutParams) ej5Var).topMargin, i3, view.getMeasuredHeight() + (i4 - i7) + ((ViewGroup.MarginLayoutParams) ej5Var).topMargin);
                return;
            }
            if (i5 == 2) {
                int measuredHeight2 = (((i7 - view.getMeasuredHeight()) + ((ViewGroup.MarginLayoutParams) ej5Var).topMargin) - ((ViewGroup.MarginLayoutParams) ej5Var).bottomMargin) / 2;
                if (flexboxLayoutManager.q != 2) {
                    int i10 = i2 + measuredHeight2;
                    view.layout(i, i10, i3, view.getMeasuredHeight() + i10);
                    return;
                } else {
                    int i11 = i2 - measuredHeight2;
                    view.layout(i, i11, i3, view.getMeasuredHeight() + i11);
                    return;
                }
            }
            if (i5 == 3) {
                if (flexboxLayoutManager.q != 2) {
                    int iMax = Math.max(cj5Var.h - view.getBaseline(), ((ViewGroup.MarginLayoutParams) ej5Var).topMargin);
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (cj5Var.h - view.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) ej5Var).bottomMargin);
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (i5 != 4) {
                return;
            }
        }
        if (flexboxLayoutManager.q != 2) {
            int i12 = ((ViewGroup.MarginLayoutParams) ej5Var).topMargin;
            view.layout(i, i2 + i12, i3, i4 + i12);
        } else {
            int i13 = ((ViewGroup.MarginLayoutParams) ej5Var).bottomMargin;
            view.layout(i, i2 - i13, i3, i4 - i13);
        }
    }

    public void H(View view, cj5 cj5Var, boolean z, int i, int i2, int i3, int i4) {
        bj5 bj5Var = (bj5) view.getLayoutParams();
        int i5 = ((FlexboxLayoutManager) ((aj5) this.a)).r;
        ej5 ej5Var = (ej5) bj5Var;
        int i6 = ej5Var.Z;
        if (i6 != -1) {
            i5 = i6;
        }
        int i7 = cj5Var.c;
        if (i5 != 0) {
            if (i5 == 1) {
                if (!z) {
                    view.layout(((i + i7) - view.getMeasuredWidth()) - ((ViewGroup.MarginLayoutParams) ej5Var).rightMargin, i2, ((i3 + i7) - view.getMeasuredWidth()) - ((ViewGroup.MarginLayoutParams) ej5Var).rightMargin, i4);
                    return;
                }
                view.layout(view.getMeasuredWidth() + (i - i7) + ((ViewGroup.MarginLayoutParams) ej5Var).leftMargin, i2, view.getMeasuredWidth() + (i3 - i7) + ((ViewGroup.MarginLayoutParams) ej5Var).leftMargin, i4);
                return;
            }
            if (i5 == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i7 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z) {
                    view.layout(i - marginStart, i2, i3 - marginStart, i4);
                    return;
                } else {
                    view.layout(i + marginStart, i2, i3 + marginStart, i4);
                    return;
                }
            }
            if (i5 != 3 && i5 != 4) {
                return;
            }
        }
        if (z) {
            int i8 = ((ViewGroup.MarginLayoutParams) ej5Var).rightMargin;
            view.layout(i - i8, i2, i3 - i8, i4);
        } else {
            int i9 = ((ViewGroup.MarginLayoutParams) ej5Var).leftMargin;
            view.layout(i + i9, i2, i3 + i9, i4);
        }
    }

    public void I(lr6 lr6Var) throws Exception {
        gt0.i();
        if (((s4b) this.a) == null) {
            Objects.toString(lr6Var);
            lr6Var.close();
            return;
        }
        s9e s9eVarE = lr6Var.getImageInfo().e();
        if (((Integer) s9eVarE.a.get(((s4b) this.a).g)) == null) {
            lr6Var.close();
            return;
        }
        gt0.i();
        ia0 ia0Var = (ia0) this.c;
        Objects.requireNonNull(ia0Var);
        ia0Var.a.accept(new ja0((s4b) this.a, lr6Var));
        s4b s4bVar = (s4b) this.a;
        this.a = null;
        int i = s4bVar.j;
        xac xacVar = s4bVar.f;
        if (i != -1 && i != 100) {
            s4bVar.j = 100;
            xacVar.getClass();
            gt0.i();
            if (!xacVar.g) {
                fb0 fb0Var = xacVar.a;
                fb0Var.getClass();
                fb0Var.b.execute(new aae(fb0Var));
            }
        }
        xacVar.getClass();
        gt0.i();
        if (xacVar.g) {
            return;
        }
        if (!xacVar.h) {
            gt0.i();
            if (!xacVar.g && !xacVar.h) {
                xacVar.h = true;
                lv1 lv1Var = xacVar.a.c;
            }
        }
        xacVar.e.b(null);
    }

    public void J(s4b s4bVar) {
        gt0.i();
        e07.p("only one capture stage is supported.", s4bVar.h.size() == 1);
        e07.p("Too many acquire images. Close image to be able to process next.", C() > 0);
        this.a = s4bVar;
        ct0.a(s4bVar.i, new b2b(this, 10, s4bVar), pa2.j());
    }

    public void K(eb0 eb0Var) {
        boolean z;
        gt0.i();
        s4b s4bVar = (s4b) this.a;
        if (s4bVar != null) {
            if (s4bVar.a == eb0Var.a) {
                xac xacVar = s4bVar.f;
                xacVar.getClass();
                gt0.i();
                if (xacVar.g) {
                    return;
                }
                fb0 fb0Var = xacVar.a;
                fb0Var.getClass();
                gt0.i();
                int i = fb0Var.a;
                if (i > 0) {
                    z = true;
                    fb0Var.a = i - 1;
                } else {
                    z = false;
                }
                ImageCaptureException imageCaptureException = eb0Var.b;
                if (!z) {
                    gt0.i();
                    fb0Var.getClass();
                    fb0Var.b.execute(new sbc(fb0Var, 27, imageCaptureException));
                }
                xacVar.a();
                xacVar.e.d(imageCaptureException);
                if (z) {
                    z9e z9eVar = xacVar.b;
                    z9eVar.getClass();
                    gt0.i();
                    z9eVar.a.addFirst(fb0Var);
                    z9eVar.c();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L(int r27, int r28, defpackage.cj5 r29, int r30, int r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j54.L(int, int, cj5, int, int, boolean):void");
    }

    public void M(View view, int i, int i2) {
        bj5 bj5Var = (bj5) view.getLayoutParams();
        int i3 = i - ((ViewGroup.MarginLayoutParams) ((ej5) bj5Var)).leftMargin;
        ej5 ej5Var = (ej5) bj5Var;
        int i4 = i3 - ((ViewGroup.MarginLayoutParams) ej5Var).rightMargin;
        aj5 aj5Var = (aj5) this.a;
        int iMin = Math.min(Math.max(i4 - ((FlexboxLayoutManager) aj5Var).Y0(view), ej5Var.x0), ej5Var.z0);
        long[] jArr = (long[]) this.X;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i2] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        P(view, i2, iMakeMeasureSpec2, iMakeMeasureSpec);
        ((FlexboxLayoutManager) aj5Var).k1(view, i2);
    }

    public void N(View view, int i, int i2) {
        bj5 bj5Var = (bj5) view.getLayoutParams();
        int i3 = i - ((ViewGroup.MarginLayoutParams) ((ej5) bj5Var)).topMargin;
        ej5 ej5Var = (ej5) bj5Var;
        int i4 = i3 - ((ViewGroup.MarginLayoutParams) ej5Var).bottomMargin;
        aj5 aj5Var = (aj5) this.a;
        int iMin = Math.min(Math.max(i4 - ((FlexboxLayoutManager) aj5Var).Y0(view), ej5Var.y0), ej5Var.A0);
        long[] jArr = (long[]) this.X;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i2] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        P(view, i2, iMakeMeasureSpec, iMakeMeasureSpec2);
        ((FlexboxLayoutManager) aj5Var).k1(view, i2);
    }

    public void O(int i) {
        View viewZ0;
        int i2;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) ((aj5) this.a);
        if (i >= flexboxLayoutManager.y.b()) {
            return;
        }
        int i3 = flexboxLayoutManager.p;
        if (flexboxLayoutManager.r != 4) {
            for (cj5 cj5Var : flexboxLayoutManager.v) {
                Iterator it = cj5Var.j.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    View viewZ02 = flexboxLayoutManager.Z0(num.intValue());
                    if (i3 == 0 || i3 == 1) {
                        N(viewZ02, cj5Var.c, num.intValue());
                    } else {
                        if (i3 != 2 && i3 != 3) {
                            throw new IllegalArgumentException(wn6.h(i3, "Invalid flex direction: "));
                        }
                        M(viewZ02, cj5Var.c, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = (int[]) this.c;
        List list = flexboxLayoutManager.v;
        int size = list.size();
        for (int i4 = iArr != null ? iArr[i] : 0; i4 < size; i4++) {
            cj5 cj5Var2 = (cj5) list.get(i4);
            int i5 = cj5Var2.d;
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = cj5Var2.k + i6;
                if (i6 < flexboxLayoutManager.y.b() && (viewZ0 = flexboxLayoutManager.Z0(i7)) != null && viewZ0.getVisibility() != 8 && ((i2 = ((ej5) ((bj5) viewZ0.getLayoutParams())).Z) == -1 || i2 == 4)) {
                    if (i3 == 0 || i3 == 1) {
                        N(viewZ0, cj5Var2.c, i7);
                    } else {
                        if (i3 != 2 && i3 != 3) {
                            throw new IllegalArgumentException(wn6.h(i3, "Invalid flex direction: "));
                        }
                        M(viewZ0, cj5Var2.c, i7);
                    }
                }
            }
        }
    }

    public void P(View view, int i, int i2, int i3) {
        long[] jArr = (long[]) this.o;
        if (jArr != null) {
            jArr[i] = (i2 & 4294967295L) | (i3 << 32);
        }
        long[] jArr2 = (long[]) this.X;
        if (jArr2 != null) {
            jArr2[i] = (view.getMeasuredWidth() & 4294967295L) | (view.getMeasuredHeight() << 32);
        }
    }

    @Override // defpackage.lg
    public qe4 a(View view) {
        return new qe4(view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setInterpolator(f()).setDuration(200L).withStartAction(new mg(view, 1)));
    }

    @Override // defpackage.lg
    public long b() {
        return 200L;
    }

    @Override // defpackage.lg
    public qe4 c(View view) {
        return new qe4(view.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setInterpolator(n()).setDuration(200L).withEndAction(new mg(view, 3)));
    }

    @Override // defpackage.lg
    public Interpolator d() {
        if (((o85) this.b) == null) {
            this.b = new o85(1);
        }
        return (o85) this.b;
    }

    @Override // defpackage.lg
    public qe4 e(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, -1.0f, 1, 0.0f);
        translateAnimation.setInterpolator(d());
        translateAnimation.setDuration(200L);
        translateAnimation.setAnimationListener(new ng(2, view));
        view.startAnimation(translateAnimation);
        return new qe4(translateAnimation);
    }

    @Override // defpackage.lg
    public Interpolator f() {
        if (((OvershootInterpolator) this.X) == null) {
            this.X = new OvershootInterpolator();
        }
        return (OvershootInterpolator) this.X;
    }

    @Override // defpackage.lg
    public qe4 g(View view) {
        return new qe4(view.animate().alpha(0.0f).setInterpolator(n()).setDuration(200L).withEndAction(new mg(view, 2)));
    }

    @Override // defpackage.h1e, defpackage.g1e
    public int h(long j) {
        long[] jArr = (long[]) this.b;
        int iB = oze.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.lg
    public long i() {
        return 150L;
    }

    @Override // defpackage.lg
    public qe4 j(View view) {
        return new qe4(view.animate().alpha(1.0f).setInterpolator(d()).setDuration(200L).withStartAction(new mg(view, 0)));
    }

    @Override // defpackage.h1e, defpackage.g1e
    public long k(int i) {
        return ((long[]) this.b)[i];
    }

    @Override // defpackage.lg
    public qe4 l(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setInterpolator(d());
        translateAnimation.setDuration(200L);
        translateAnimation.setAnimationListener(new ng(0, view));
        view.startAnimation(translateAnimation);
        return new qe4(translateAnimation);
    }

    @Override // defpackage.lg
    public Interpolator m() {
        if (((LinearInterpolator) this.a) == null) {
            this.a = new LinearInterpolator();
        }
        return (LinearInterpolator) this.a;
    }

    @Override // defpackage.lg
    public Interpolator n() {
        if (((o85) this.c) == null) {
            this.c = new o85(0);
        }
        return (o85) this.c;
    }

    @Override // defpackage.lg
    public qe4 o(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setInterpolator(n());
        translateAnimation.setDuration(200L);
        translateAnimation.setAnimationListener(new ng(1, view));
        view.startAnimation(translateAnimation);
        return new qe4(translateAnimation);
    }

    @Override // defpackage.lg
    public Interpolator p() {
        if (((p85) this.o) == null) {
            this.o = new p85();
        }
        return (p85) this.o;
    }

    @Override // defpackage.h1e, defpackage.g1e
    public List q(long j) {
        use useVar = (use) this.a;
        useVar.getClass();
        ArrayList arrayList = new ArrayList();
        useVar.g(j, useVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        useVar.i(j, false, useVar.h, treeMap);
        Map map = (Map) this.c;
        Map map2 = (Map) this.o;
        useVar.h(j, map, map2, useVar.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) ((Map) this.X).get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                xse xseVar = (xse) map2.get(pair.first);
                xseVar.getClass();
                arrayList2.add(new uw3(null, null, null, bitmapDecodeByteArray, xseVar.c, 0, xseVar.e, xseVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, xseVar.f, xseVar.g, false, -16777216, xseVar.j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            xse xseVar2 = (xse) map2.get(entry.getKey());
            xseVar2.getClass();
            sw3 sw3Var = (sw3) entry.getValue();
            CharSequence charSequence = sw3Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (ie4 ie4Var : (ie4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ie4.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(ie4Var), spannableStringBuilder.getSpanEnd(ie4Var), (CharSequence) "");
            }
            for (int i = 0; i < spannableStringBuilder.length(); i++) {
                if (spannableStringBuilder.charAt(i) == ' ') {
                    int i2 = i + 1;
                    int i3 = i2;
                    while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                        i3++;
                    }
                    int i4 = i3 - i2;
                    if (i4 > 0) {
                        spannableStringBuilder.delete(i, i4 + i);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                if (spannableStringBuilder.charAt(i5) == '\n') {
                    int i6 = i5 + 1;
                    if (spannableStringBuilder.charAt(i6) == ' ') {
                        spannableStringBuilder.delete(i6, i5 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == '\n') {
                        spannableStringBuilder.delete(i7, i8);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            sw3Var.e = xseVar2.c;
            sw3Var.f = xseVar2.d;
            sw3Var.g = xseVar2.e;
            sw3Var.h = xseVar2.b;
            sw3Var.l = xseVar2.f;
            sw3Var.k = xseVar2.i;
            sw3Var.j = xseVar2.h;
            sw3Var.p = xseVar2.j;
            arrayList2.add(sw3Var.a());
        }
        return arrayList2;
    }

    @Override // defpackage.lg
    public qe4 r(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 0.0f, 1, -1.0f);
        translateAnimation.setInterpolator(n());
        translateAnimation.setDuration(200L);
        translateAnimation.setAnimationListener(new ng(3, view));
        view.startAnimation(translateAnimation);
        return new qe4(translateAnimation);
    }

    public void s(List list, cj5 cj5Var, int i, int i2) {
        cj5Var.i = i2;
        ((aj5) this.a).getClass();
        cj5Var.l = i;
        list.add(cj5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0249 A[PHI: r21
  0x0249: PHI (r21v12 int) = (r21v5 int), (r21v5 int), (r21v6 int), (r21v5 int) binds: [B:97:0x0247, B:102:0x0255, B:134:0x032a, B:107:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t(defpackage.ea6 r26, int r27, int r28, int r29, int r30, int r31, java.util.List r32) {
        /*
            Method dump skipped, instructions count: 1184
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j54.t(ea6, int, int, int, int, int, java.util.List):void");
    }

    @Override // defpackage.h1e, defpackage.g1e
    public int u() {
        return ((long[]) this.b).length;
    }

    public void v(View view, int i) {
        boolean z;
        bj5 bj5Var = (bj5) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        ej5 ej5Var = (ej5) bj5Var;
        int i2 = ej5Var.x0;
        boolean z2 = true;
        if (measuredWidth >= i2 && measuredWidth <= (i2 = ej5Var.z0)) {
            z = false;
        } else {
            measuredWidth = i2;
            z = true;
        }
        int i3 = ej5Var.y0;
        if (measuredHeight < i3) {
            measuredHeight = i3;
        } else {
            int i4 = ej5Var.A0;
            if (measuredHeight > i4) {
                measuredHeight = i4;
            } else {
                z2 = z;
            }
        }
        if (z2) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            P(view, i, iMakeMeasureSpec, iMakeMeasureSpec2);
            ((FlexboxLayoutManager) ((aj5) this.a)).k1(view, i);
        }
    }

    public void w(int i, List list) {
        int i2 = ((int[]) this.c)[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
        }
        int[] iArr = (int[]) this.c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = (long[]) this.o;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    public void x(int i, int i2, int i3) {
        int size;
        int iJ;
        int iK;
        Object obj = (aj5) this.a;
        int iB = ((FlexboxLayoutManager) obj).y.b();
        boolean[] zArr = (boolean[]) this.b;
        if (zArr == null) {
            this.b = new boolean[Math.max(iB, 10)];
        } else if (zArr.length < iB) {
            this.b = new boolean[Math.max(zArr.length * 2, iB)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i3 >= ((FlexboxLayoutManager) obj).y.b()) {
            return;
        }
        int i4 = ((FlexboxLayoutManager) obj).p;
        int i5 = ((FlexboxLayoutManager) obj).p;
        if (i5 == 0 || i5 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int iA1 = ((FlexboxLayoutManager) obj).a1();
            if (mode != 1073741824) {
                size = Math.min(iA1, size);
            }
            iJ = ((a) obj).J();
            iK = ((a) obj).K();
        } else {
            if (i5 != 2 && i5 != 3) {
                throw new IllegalArgumentException(wn6.h(i4, "Invalid flex direction: "));
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = ((FlexboxLayoutManager) obj).a1();
            }
            iJ = ((a) obj).L();
            iK = ((a) obj).I();
        }
        int i6 = iK + iJ;
        int[] iArr = (int[]) this.c;
        List list = ((FlexboxLayoutManager) obj).v;
        int size2 = list.size();
        for (int i7 = iArr != null ? iArr[i3] : 0; i7 < size2; i7++) {
            cj5 cj5Var = (cj5) list.get(i7);
            int i8 = cj5Var.a;
            if (i8 < size && cj5Var.m) {
                B(i, i2, cj5Var, size, i6, false);
            } else if (i8 > size && cj5Var.n) {
                L(i, i2, cj5Var, size, i6, false);
            }
        }
    }

    public void y(int i) {
        int[] iArr = (int[]) this.c;
        if (iArr == null) {
            this.c = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            this.c = Arrays.copyOf((int[]) this.c, Math.max(iArr.length * 2, i));
        }
    }

    public void z(int i) {
        long[] jArr = (long[]) this.o;
        if (jArr == null) {
            this.o = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.o = Arrays.copyOf((long[]) this.o, Math.max(jArr.length * 2, i));
        }
    }

    public /* synthetic */ j54(t97 t97Var, t97 t97Var2, t97 t97Var3, int i) {
        this(t97Var, t97Var2, (i & 4) != 0 ? null : t97Var3, qw4.a);
    }

    public j54(use useVar, HashMap map, HashMap map2, HashMap map3) {
        this.a = useVar;
        this.o = map2;
        this.X = map3;
        this.c = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        useVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.b = jArr;
    }
}
