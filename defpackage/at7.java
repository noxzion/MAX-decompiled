package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ServiceConfigurationError;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.apache.http.HttpHost;
import ru.ok.android.externcalls.TracerLibraryManifest;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public abstract class at7 {
    public static volatile u3d A0;
    public static final duf X;
    public static duf Y;
    public static volatile vd6 b;
    public static volatile String o;
    public static hnc w0;
    public static boolean x0;
    public static q0a y0;
    public static final /* synthetic */ int z0 = 0;
    public final /* synthetic */ int a;
    public static final Object c = new Object();
    public static final int[] Z = new int[2];

    static {
        Object obj = null;
        X = new duf(obj, obj, obj);
    }

    public /* synthetic */ at7(int i) {
        this.a = i;
    }

    public static void A(View view, boolean z) {
        if (view != null) {
            view.setVisibility(z ? 8 : 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String B(android.content.Context r7) {
        /*
            java.lang.String r0 = "tracer"
            r1 = 0
            android.content.SharedPreferences r1 = r7.getSharedPreferences(r0, r1)
            java.lang.String r2 = "device_id"
            r3 = 0
            java.lang.String r4 = r1.getString(r2, r3)
            if (r4 != 0) goto L13
            java.lang.String r5 = "00000000-0000-0000-0000-000000000000"
            goto L14
        L13:
            r5 = r4
        L14:
            java.io.File r7 = r7.getFilesDir()     // Catch: java.io.IOException -> L7b
            java.io.File r7 = defpackage.ng5.N(r7, r0)     // Catch: java.io.IOException -> L7b
            defpackage.h2g.t(r7)     // Catch: java.io.IOException -> L7b
            java.lang.String r0 = "device_id.txt"
            java.io.File r7 = defpackage.ng5.N(r7, r0)
            boolean r0 = r7.exists()
            if (r0 != 0) goto L2d
        L2b:
            r0 = r3
            goto L3f
        L2d:
            java.lang.String r0 = defpackage.ng5.M(r7)     // Catch: java.io.IOException -> L2b
            java.lang.CharSequence r0 = defpackage.h0e.B0(r0)     // Catch: java.io.IOException -> L2b
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L2b
            int r6 = r0.length()     // Catch: java.io.IOException -> L2b
            if (r6 <= 0) goto L2b
        L3f:
            if (r0 == 0) goto L42
            return r0
        L42:
            if (r4 != 0) goto L4d
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            goto L4e
        L4d:
            r0 = r4
        L4e:
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L7b
            r6.<init>(r7)     // Catch: java.io.IOException -> L7b
            java.nio.charset.Charset r7 = defpackage.e22.a     // Catch: java.lang.Throwable -> L74
            byte[] r7 = r0.getBytes(r7)     // Catch: java.lang.Throwable -> L74
            r6.write(r7)     // Catch: java.lang.Throwable -> L74
            java.io.FileDescriptor r7 = r6.getFD()     // Catch: java.lang.Throwable -> L74
            r7.sync()     // Catch: java.lang.Throwable -> L74
            defpackage.urd.l(r6, r3)     // Catch: java.io.IOException -> L7b
            if (r4 == 0) goto L73
            android.content.SharedPreferences$Editor r7 = r1.edit()
            android.content.SharedPreferences$Editor r7 = r7.remove(r2)
            r7.apply()
        L73:
            return r0
        L74:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L76
        L76:
            r0 = move-exception
            defpackage.urd.l(r6, r7)     // Catch: java.io.IOException -> L7b
            throw r0     // Catch: java.io.IOException -> L7b
        L7b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.B(android.content.Context):java.lang.String");
    }

    public static void C(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.getMarginEnd() != i) {
            marginLayoutParams.setMarginEnd(i);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void D(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.getMarginStart() != i) {
            marginLayoutParams.setMarginStart(i);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void E(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static final int F(String str) {
        int length = str.length();
        if (length == 2) {
            StringBuilder sb = new StringBuilder("#");
            for (int i = 0; i < 8; i++) {
                sb.append(str.charAt(1));
            }
            return Color.parseColor(sb.toString());
        }
        if (length != 4) {
            if (length == 7 || length == 9) {
                return Color.parseColor(str);
            }
            return 0;
        }
        return Color.parseColor("#" + str.charAt(1) + str.charAt(1) + str.charAt(2) + str.charAt(2) + str.charAt(3) + str.charAt(3));
    }

    public static final boe G(String str) {
        Set setP = p();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((u3d) setP).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hhd.f(((boe) next).namespace(), str)) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() > 1) {
            StringBuilder sbM = hr1.m("More then one manifest found for ", str, ": ");
            sbM.append(o23.c0(arrayList, null, null, null, x51.B0, 31));
            throw new IllegalStateException(sbM.toString().toString());
        }
        if (arrayList.size() == 1) {
            return (boe) arrayList.get(0);
        }
        try {
            String str2 = str + ".TracerLibraryManifest";
            boe boeVar = (boe) Class.forName(str2).newInstance();
            if (hhd.f(boeVar.namespace(), str)) {
                return boeVar;
            }
            throw new IllegalStateException(("Unexpected " + str2 + ".namespace()").toString());
        } catch (Throwable th) {
            NoSuchElementException noSuchElementException = new NoSuchElementException("No manifest found for ".concat(str));
            noSuchElementException.initCause(th);
            throw noSuchElementException;
        }
    }

    public static void H(xzc xzcVar, String str) {
        int iW = w(new v25(str).e(1, "Orientation"));
        if (iW == 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(iW);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, null);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
        bitmapDecodeFile.recycle();
        O(str, bitmapCreateBitmap, xzcVar);
        bitmapCreateBitmap.recycle();
    }

    public static boolean I(xzc xzcVar, String str, String str2) {
        vqc vqcVar = (vqc) xzcVar;
        vqcVar.getClass();
        long j = 1920;
        return J(str, str2, (int) vqcVar.o(PmsKey.f44imagewidth, j), (int) vqcVar.o(PmsKey.f41imageheight, j), (int) (vqcVar.g.getFloat(PmsKey.f42imagequality.name(), 0.8f) * 100));
    }

    public static boolean J(String str, String str2, int i, int i2, int i3) {
        Point pointR = r(str, false);
        int i4 = pointR.x;
        int i5 = pointR.y;
        if (i4 > i5) {
            i2 = i;
            i = i2;
        }
        if (i4 <= i && i5 <= i2) {
            return false;
        }
        int iE = new v25(str).e(1, "Orientation");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = v(pointR, i, i2);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        try {
            M(str2, bitmapDecodeFile, i3);
            v25 v25Var = new v25(str2);
            v25Var.F("Orientation", String.valueOf(iE));
            v25Var.B();
            return true;
        } finally {
            if (bitmapDecodeFile != null) {
                bitmapDecodeFile.recycle();
            }
        }
    }

    public static Bitmap K(int i, int i2, Bitmap bitmap) {
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        return (height < i || height > i2 || width < i || width > i2) ? (height < i || width < i) ? Bitmap.createScaledBitmap(bitmap, i, i, false) : Bitmap.createScaledBitmap(bitmap, i2, i2, false) : bitmap;
    }

    public static void L(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            Q(runnable, 0L);
        }
    }

    public static void M(String str, Bitmap bitmap, int i) throws Throwable {
        N(str, bitmap, i, Bitmap.CompressFormat.JPEG);
    }

    public static void N(String str, Bitmap bitmap, int i, Bitmap.CompressFormat compressFormat) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                try {
                    bitmap.compress(compressFormat, i, fileOutputStream2);
                    udd.p("at7", "save bitmap success! %s", str);
                    ete.n(fileOutputStream2);
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    udd.s("at7", "save bitmap failure!", e);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    ete.n(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public static void O(String str, Bitmap bitmap, xzc xzcVar) {
        try {
            vqc vqcVar = (vqc) xzcVar;
            vqcVar.getClass();
            M(str, bitmap, (int) (vqcVar.g.getFloat(PmsKey.f42imagequality.name(), 0.8f) * 100));
        } catch (IOException unused) {
        }
    }

    public static Bitmap P(int i, int i2, Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Matrix matrix = new Matrix();
        matrix.setScale(i / bitmap.getWidth(), i2 / bitmap.getHeight(), 0.0f, 0.0f);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setMatrix(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(2));
        return bitmapCreateBitmap;
    }

    public static xi4 Q(Runnable runnable, long j) {
        return de.a().c(runnable, j, TimeUnit.MILLISECONDS);
    }

    public static void R(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(m4b.h(15, i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    public static void S(ViewGroup viewGroup) {
        viewGroup.setEnabled(false);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                if (childAt instanceof Spinner) {
                    Spinner spinner = (Spinner) childAt;
                    if (spinner.getSelectedView() != null) {
                        spinner.getSelectedView().setEnabled(false);
                    }
                } else if (childAt instanceof ViewGroup) {
                    S((ViewGroup) childAt);
                }
                childAt.setEnabled(false);
            }
        }
    }

    public static vn1 T(List list, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ct0.A(((xc4) it.next()).c()));
        }
        return hwf.f(new xz(hwf.f(new b52(ct0.K(arrayList), scheduledExecutorService, MultiFileUploader.UPLOAD_NEXT_INTERVAL, 7)), executor, list, 6));
    }

    public static Bitmap U(Context context, int i) {
        Drawable drawableB = gq3.b(context, i);
        if (drawableB != null) {
            um4.h(drawableB, ColorStateList.valueOf(-16745729));
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableB.getIntrinsicWidth(), drawableB.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableB.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableB.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static final String V(String str) {
        return (str == null || str.length() == 0) ? "" : h0e.B0(h0e.k0(str, "https://max.ru/joincall/")).toString();
    }

    public static final String W(String str) {
        return (str == null || str.length() == 0) ? "" : rf0.h("https://max.ru/joincall/", str);
    }

    public static jg8 X(Object obj) {
        return new jg8(obj.getClass().getSimpleName());
    }

    public static final void Y(kxc kxcVar, Object obj) {
        Object objN = kxcVar.n(obj);
        if (!(objN instanceof l12)) {
        } else {
            Object obj2 = ((m12) xs7.M(bw4.a, new o12(kxcVar, obj, null))).a;
        }
    }

    public static int a(int i, double d) {
        return (Double.hashCode(d) + i) * 31;
    }

    public static final LinkedHashMap b(AttributeSet attributeSet) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            linkedHashMap.put(attributeSet.getAttributeName(i), Integer.valueOf(i));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(defpackage.d5b r4, defpackage.s16 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof defpackage.x4b
            if (r0 == 0) goto L13
            r0 = r6
            x4b r0 = (defpackage.x4b) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            x4b r0 = new x4b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            s16 r5 = r0.o
            defpackage.wx3.H(r6)     // Catch: java.lang.Throwable -> L29
            goto L66
        L29:
            r4 = move-exception
            goto L6c
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r6)
            xhd r6 = defpackage.xhd.c
            hu3 r2 = r0.b
            fu3 r6 = r2.get(r6)
            if (r6 != r4) goto L70
            r0.getClass()     // Catch: java.lang.Throwable -> L29
            r0.o = r5     // Catch: java.lang.Throwable -> L29
            r0.Y = r3     // Catch: java.lang.Throwable -> L29
            zv1 r6 = new zv1     // Catch: java.lang.Throwable -> L29
            kotlin.coroutines.Continuation r0 = defpackage.urd.y(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.n()     // Catch: java.lang.Throwable -> L29
            ty0 r0 = new ty0     // Catch: java.lang.Throwable -> L29
            r2 = 9
            r0.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29
            a5b r4 = (defpackage.a5b) r4     // Catch: java.lang.Throwable -> L29
            r4.k(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.m()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L66
            return r1
        L66:
            r5.invoke()
            jue r4 = defpackage.jue.a
            return r4
        L6c:
            r5.invoke()
            throw r4
        L70:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.d(d5b, s16, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void e(View view, int i) {
        if (view.getPaddingBottom() != i) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
        }
    }

    public static void f(View view, int i) {
        WeakHashMap weakHashMap = eaf.a;
        if (view.getPaddingEnd() != i) {
            view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), i, view.getPaddingBottom());
        }
    }

    public static void g(View view, int i) {
        WeakHashMap weakHashMap = eaf.a;
        if (view.getPaddingStart() != i) {
            view.setPaddingRelative(i, view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
        }
    }

    public static void h(View view, int i) {
        if (view.getPaddingTop() != i) {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public static c97 i(View view, j6 j6Var) {
        nu9 nu9VarN = new n73(7, view).t(300L, TimeUnit.MILLISECONDS).n(de.a());
        c97 c97Var = new c97(new ric(j6Var), new lpa(17), z3d.i);
        nu9VarN.a(c97Var);
        return c97Var;
    }

    public static void j(Rect rect, View view) {
        int[] iArr = Z;
        view.getLocationInWindow(iArr);
        int i = iArr[1];
        Rect rect2 = i < rect.top ? new Rect(0, rect.top - i, view.getWidth(), view.getHeight()) : null;
        if (view.getHeight() + i > rect.bottom) {
            int height = view.getHeight() - ((view.getHeight() + i) - rect.bottom);
            if (rect2 == null) {
                rect2 = new Rect(0, 0, view.getWidth(), height);
            } else {
                rect2.bottom = height;
            }
        }
        if (rect2 != null) {
            view.setClipBounds(rect2);
        } else {
            view.setClipBounds(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008e A[PHI: r18
  0x008e: PHI (r18v3 boolean) = (r18v1 boolean), (r18v1 boolean), (r18v4 boolean) binds: [B:45:0x009e, B:50:0x00ae, B:41:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a6 A[LOOP:0: B:79:0x01a0->B:81:0x01a6, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.c9e k(android.content.Context r21) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.k(android.content.Context):c9e");
    }

    public static boolean o(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static final Set p() {
        u3d u3dVar = A0;
        if (u3dVar != null) {
            return u3dVar;
        }
        u3d u3dVar2 = new u3d();
        try {
            Iterator it = Arrays.asList(new TracerLibraryManifest(), new ru.ok.android.externcalls.sdk.audio.TracerLibraryManifest(), new wne()).iterator();
            while (it.hasNext()) {
                u3dVar2.add(it.next());
            }
            A0 = u3dVar2;
            return z3d.h(u3dVar2);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static Point q(FileDescriptor fileDescriptor, int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        Point point = new Point(options.outWidth, options.outHeight);
        return (i == 6 || i == 8) ? new Point(point.y, point.x) : point;
    }

    public static Point r(String str, boolean z) {
        int iE;
        if (z) {
            try {
                iE = new v25(str).e(1, "Orientation");
            } catch (IOException unused) {
            }
        } else {
            iE = 1;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        Point point = new Point(options.outWidth, options.outHeight);
        return (iE == 6 || iE == 8) ? new Point(point.y, point.x) : point;
    }

    public static int[] s(int i, int i2, int i3, int i4) {
        float f = i4;
        float f2 = i3;
        int i5 = (int) ((f / f2) * i);
        if (i5 > i2) {
            i = (int) ((f2 / f) * i2);
        } else {
            i2 = i5;
        }
        Size size = new Size(i, i2);
        return new int[]{size.getWidth(), size.getHeight()};
    }

    public static final String t(Context context) {
        String str = o;
        if (str != null) {
            return str;
        }
        synchronized (c) {
            String str2 = o;
            if (str2 != null) {
                return str2;
            }
            String strB = B(context.getApplicationContext());
            o = strB;
            return strB;
        }
    }

    public static final Uri u(Cursor cursor, int i) {
        Object kccVar;
        try {
            kccVar = cursor.getString(i);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = null;
        }
        String str = (String) kccVar;
        if (str != null && str.length() != 0) {
            try {
                if (lp.o(str)) {
                    return x(str);
                }
                return null;
            } catch (Throwable th2) {
                udd.S("LocalMediaRepository:Cursor:getUri", "Failure Uri.fromFile(File(" + str + "))", th2);
            }
        }
        return null;
    }

    public static int v(Point point, int i, int i2) {
        int i3 = 1;
        while (true) {
            if (point.x / i3 <= i && point.y / i3 <= i2) {
                return i3;
            }
            i3 *= 2;
        }
    }

    public static int w(int i) {
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    public static Uri x(String str) {
        String strY = y(str);
        if (TextUtils.isEmpty(strY)) {
            return null;
        }
        return Uri.parse(strY);
    }

    public static String y(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Pattern pattern = ehe.a;
        return (str.regionMatches(true, 0, "file:", 0, 5) || str.regionMatches(true, 0, HttpHost.DEFAULT_SCHEME_NAME, 0, 4) || str.regionMatches(true, 0, "content", 0, 7) || str.regionMatches(true, 0, "android.resource:/", 0, 18) || str.regionMatches(true, 0, "res:/", 0, 5)) ? str : "file:".concat(str);
    }

    public static final void z(nl0 nl0Var) {
        if (nl0Var.a()) {
            ((View) nl0Var.getValue()).setVisibility(8);
        }
    }

    public a39 l(f39 f39Var) {
        ByteBuffer byteBuffer = f39Var.X;
        byteBuffer.getClass();
        oyb.d(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return m(f39Var, byteBuffer);
    }

    public abstract a39 m(f39 f39Var, ByteBuffer byteBuffer);

    public abstract Object n();

    public String toString() {
        switch (this.a) {
            case 10:
                return n().toString();
            default:
                return super.toString();
        }
    }
}
