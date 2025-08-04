package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.util.TypedValue;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public abstract class wx3 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final lq6 e = new lq6("drawable", ".drawable");
    public static final Object f = new Object();
    public static boolean g = true;
    public static final /* synthetic */ int h = 0;

    public static final int A(vga vgaVar) {
        int iOrdinal = vgaVar.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void B(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) arrayList.get(i);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static void C(Set set, kh0 kh0Var, boolean z) {
        udd.q("wx3", "event: " + kh0Var.getClass().getName() + " postponed");
        if (z) {
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                kh0 kh0Var2 = (kh0) it.next();
                if (kh0Var2.getClass().equals(kh0Var.getClass())) {
                    arrayList.add(kh0Var2);
                }
            }
            set.removeAll(arrayList);
        }
        set.add(kh0Var);
    }

    public static final byte[] D(Set set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    hf3 hf3Var = (hf3) it.next();
                    objectOutputStream.writeUTF(hf3Var.a.toString());
                    objectOutputStream.writeBoolean(hf3Var.b);
                }
                urd.l(objectOutputStream, null);
                urd.l(byteArrayOutputStream, null);
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } finally {
        }
    }

    public static final void E(eje ejeVar, long j) {
        if (ejeVar instanceof fje) {
            fje fjeVar = (fje) ejeVar;
            synchronized (fjeVar) {
                if (j != 0) {
                    if (fjeVar.a == null) {
                        fjeVar.a = Long.valueOf(TimeUnit.NANOSECONDS.toMillis(j));
                        fjeVar.b = Long.valueOf(SystemClock.elapsedRealtime());
                    }
                }
            }
        }
    }

    public static void F(j0b j0bVar, long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException();
        }
        while (j > 0) {
            long jSkip = j0bVar.skip(j);
            if (jSkip <= 0) {
                if (j0bVar.read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j -= jSkip;
        }
    }

    public static final int G(ctf ctfVar) {
        int iOrdinal = ctfVar.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal == 2) {
            return 2;
        }
        if (iOrdinal == 3) {
            return 3;
        }
        if (iOrdinal == 4) {
            return 4;
        }
        if (iOrdinal == 5) {
            return 5;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void H(Object obj) {
        if (obj instanceof kcc) {
            throw ((kcc) obj).a;
        }
    }

    public static final void I(bve bveVar) {
        bveVar.c(z24.class, new w8d(3));
    }

    public static void J(g0 g0Var) throws Throwable {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        n4 n4Var = new n4(1);
        n4 n4Var2 = new n4(1);
        g0Var.m(new vz3(n4Var, countDownLatch, n4Var2), new mh4(5));
        countDownLatch.await();
        Object obj = n4Var2.a;
        if (obj != null) {
            throw ((Throwable) obj);
        }
    }

    public static float K() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    public static final int a(he0 he0Var) {
        int iOrdinal = he0Var.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LinkedHashSet b(byte[] bArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i = objectInputStream.readInt();
                    for (int i2 = 0; i2 < i; i2++) {
                        linkedHashSet.add(new hf3(Uri.parse(objectInputStream.readUTF()), objectInputStream.readBoolean()));
                    }
                    urd.l(objectInputStream, null);
                } finally {
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            urd.l(byteArrayInputStream, null);
            return linkedHashSet;
        } finally {
        }
    }

    public static int d(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static final rn1 e(pj5 pj5Var, pc7 pc7Var, ob7 ob7Var) {
        return ez3.h(new kk5(pc7Var, ob7Var, pj5Var, null));
    }

    public static lg7 f(i26 i26Var, i26 i26Var2) {
        fj0 fj0Var = fj0.a;
        fj0 fj0Var2 = fj0.X;
        lg7 lg7VarC = hwf.c();
        Iterator it = new nv7(ij0.a).iterator();
        while (true) {
            ListIterator listIterator = ((zcc) it).b;
            if (!listIterator.hasPrevious()) {
                return hwf.a(lg7VarC);
            }
            fj0 fj0Var3 = (fj0) listIterator.previous();
            if (fj0Var3.compareTo(fj0Var) >= 0 && fj0Var3.compareTo(fj0Var2) <= 0) {
                Object obj = ej0.b;
                String str = (String) i26Var2.invoke(fj0Var3, obj);
                if (str != null) {
                    lg7VarC.add(str);
                }
                Object obj2 = ej0.a;
                String str2 = (String) i26Var2.invoke(fj0Var3, obj2);
                if (str2 != null) {
                    lg7VarC.add(str2);
                }
                String str3 = (String) i26Var.invoke(fj0Var3, obj);
                if (str3 != null) {
                    lg7VarC.add(str3);
                }
                String str4 = (String) i26Var.invoke(fj0Var3, obj2);
                if (str4 != null) {
                    lg7VarC.add(str4);
                }
            }
        }
    }

    public static final lg7 g(fj0 fj0Var, fj0 fj0Var2, u16 u16Var) {
        String str;
        lg7 lg7VarC = hwf.c();
        Iterator it = new nv7(ij0.a).iterator();
        while (true) {
            ListIterator listIterator = ((zcc) it).b;
            if (!listIterator.hasPrevious()) {
                return hwf.a(lg7VarC);
            }
            fj0 fj0Var3 = (fj0) listIterator.previous();
            if (fj0Var3.compareTo(fj0Var) >= 0 && fj0Var3.compareTo(fj0Var2) <= 0 && (str = (String) u16Var.invoke(fj0Var3)) != null) {
                lg7VarC.add(str);
            }
        }
    }

    public static ColorStateList h(Context context, ydc ydcVar, int i) {
        int resourceId;
        ColorStateList colorStateListR;
        TypedArray typedArray = (TypedArray) ydcVar.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListR = d8.r(context, resourceId)) == null) ? ydcVar.w(i) : colorStateListR;
    }

    public static ColorStateList i(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateListR;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListR = d8.r(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListR;
    }

    public static int j(Context context, TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable k(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable drawableN;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawableN = am7.n(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawableN;
    }

    public static int l() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        int[] iArr = new int[2];
        EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0);
        if (iArr2[0] == 0) {
            return 0;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344}, 0);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
        int[] iArr3 = new int[1];
        GLES20.glGetIntegerv(3379, iArr3, 0);
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        EGL14.eglTerminate(eGLDisplayEglGetDisplay);
        return iArr3[0];
    }

    public static final int m(Layout layout) {
        if (layout != null) {
            return layout.getHeight();
        }
        return 0;
    }

    public static final int n(Layout layout) {
        if (layout != null) {
            return layout.getLineCount() > 0 ? (int) layout.getLineMax(0) : layout.getWidth();
        }
        return 0;
    }

    public static sgd o(Throwable th) {
        sgd sgdVar = new sgd();
        th.getClass();
        sgdVar.j(th, null);
        return sgdVar;
    }

    public static int p(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return j33.b(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static final he0 q(int i) {
        if (i == 0) {
            return he0.a;
        }
        if (i == 1) {
            return he0.b;
        }
        throw new IllegalArgumentException(rf0.f(i, "Could not convert ", " to BackoffPolicy"));
    }

    public static final int r(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                return 3;
            }
            i2 = 4;
            if (i != 3) {
                if (i == 4) {
                    return 5;
                }
                if (Build.VERSION.SDK_INT < 30 || i != 5) {
                    throw new IllegalArgumentException(rf0.f(i, "Could not convert ", " to NetworkType"));
                }
                return 6;
            }
        }
        return i2;
    }

    public static final vga s(int i) {
        if (i == 0) {
            return vga.a;
        }
        if (i == 1) {
            return vga.b;
        }
        throw new IllegalArgumentException(rf0.f(i, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    public static final ctf t(int i) {
        if (i == 0) {
            return ctf.a;
        }
        if (i == 1) {
            return ctf.b;
        }
        if (i == 2) {
            return ctf.c;
        }
        if (i == 3) {
            return ctf.o;
        }
        if (i == 4) {
            return ctf.X;
        }
        if (i == 5) {
            return ctf.Y;
        }
        throw new IllegalArgumentException(rf0.f(i, "Could not convert ", " to State"));
    }

    public static boolean u(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static int v(int i, int i2, int i3) throws IOException {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        throw new IOException(me4.g("PROTOCOL_ERROR padding ", i3, i, " > remaining length "));
    }

    public static float w(int i) {
        float f2 = i / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final int x(int i) {
        int iT = hr1.t(i);
        if (iT == 0) {
            return 0;
        }
        if (iT == 1) {
            return 1;
        }
        if (iT == 2) {
            return 2;
        }
        if (iT == 3) {
            return 3;
        }
        if (iT == 4) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 6) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + us8.u(i) + " to int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0377 A[EXC_TOP_SPLITTER, PHI: r9
  0x0377: PHI (r9v14 int) = (r9v3 int), (r9v4 int), (r9v5 int), (r9v15 int) binds: [B:232:0x0375, B:215:0x0331, B:211:0x031f, B:40:0x008d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.ra3 y(defpackage.ws8 r18) {
        /*
            Method dump skipped, instructions count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx3.y(ws8):ra3");
    }

    public static void z(Bundle bundle, Set set) {
        List list;
        udd.n("wx3", "onCreate");
        if (!bundle.containsKey("ru.ok.tamtam.extra.EXTRA_UNHANDLED_EVENTS") || (list = (List) bundle.get("ru.ok.tamtam.extra.EXTRA_UNHANDLED_EVENTS")) == null) {
            return;
        }
        set.clear();
        set.addAll(list);
    }

    public abstract void c();
}
