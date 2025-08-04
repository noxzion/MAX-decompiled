package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.camera.core.ProcessingException;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.transformer.ExportException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class ydc implements l13, nw9, ms7, tqe, z4f {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object o;

    public /* synthetic */ ydc(int i, boolean z) {
        this.a = i;
    }

    public static ydc D(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new ydc(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static z64 u(w58 w58Var) {
        h84 h84Var = new h84();
        h84Var.b = null;
        Uri uri = w58Var.b;
        String string = uri == null ? null : uri.toString();
        boolean z = w58Var.f;
        e06 e06Var = new e06();
        oyb.d((z && TextUtils.isEmpty(string)) ? false : true);
        e06Var.b = h84Var;
        e06Var.c = string;
        e06Var.a = z;
        e06Var.o = new HashMap();
        rue rueVarG = w58Var.c.entrySet().iterator();
        while (rueVarG.hasNext()) {
            Map.Entry entry = (Map.Entry) rueVarG.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) e06Var.o)) {
                ((HashMap) e06Var.o).put(str, str2);
            }
        }
        HashMap map = new HashMap();
        UUID uuid = yu0.a;
        mk9 mk9Var = new mk9(9);
        UUID uuid2 = w58Var.a;
        uuid2.getClass();
        boolean z2 = w58Var.d;
        boolean z3 = w58Var.e;
        int[] iArrH = xie.H(w58Var.g);
        int length = iArrH.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArrH[i];
            oyb.d(i2 == 2 || i2 == 1);
        }
        z64 z64Var = new z64(uuid2, e06Var, map, z2, (int[]) iArrH.clone(), z3, mk9Var, 300000L);
        byte[] bArr = w58Var.h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        oyb.k(z64Var.m.isEmpty());
        z64Var.v = 0;
        z64Var.w = bArrCopyOf;
        return z64Var;
    }

    public Typeface A(int i, int i2, eo eoVar) {
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.o) == null) {
            this.o = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.o;
        ThreadLocal threadLocal = ubc.a;
        Context context = (Context) this.b;
        if (context.isRestricted()) {
            return null;
        }
        return ubc.b(context, resourceId, typedValue, i2, eoVar, true, false);
    }

    public String B(int i) {
        udd.p("ydc", "getVcfByPhoneContactId: phoneContactId %d", Integer.valueOf(i));
        try {
            String str = (String) xie.u((Context) this.b, Collections.singletonList(Integer.valueOf(i)), (g15) this.o).get(i);
            if (!r1g.p(str)) {
                return str;
            }
            udd.t("ydc", "getVcfByPhoneContactId: vCard is empty for phoneContactId %d", Integer.valueOf(i));
            return null;
        } catch (Exception e) {
            Locale locale = Locale.ENGLISH;
            udd.s("ydc", "getVcfByPhoneContactId: exception for phoneContactId " + i, e);
            return null;
        }
    }

    public long C(ni3 ni3Var) {
        do3 do3VarX = x();
        long j = ni3Var.a;
        ij3 ij3Var = new ij3(0L, j, 0, 0, ni3Var);
        ConcurrentHashMap concurrentHashMap = ((l16) ((r7e) this.o).getValue()).a;
        aec aecVar = do3VarX.a;
        aecVar.b();
        aecVar.c();
        try {
            long jD = do3VarX.b.D(ij3Var);
            aecVar.r();
            aecVar.l();
            if (ni3Var.j == 0 || !ni3Var.a()) {
                Object obj = concurrentHashMap.get(Long.valueOf(j));
                List list = ni3Var.f;
                if (!(obj == null ? false : obj.equals(Integer.valueOf(list.hashCode())))) {
                    concurrentHashMap.remove(Long.valueOf(j));
                    p7c p7cVar = o16.a;
                    m16 m16VarB = o16.b(list);
                    if (m16VarB != null) {
                        String strC = ehe.c(ni3Var.p);
                        if (r1g.p(strC)) {
                            strC = "";
                        }
                        String strK = gsc.k(strC);
                        m16 m16Var = m16VarB.c;
                        do3VarX.b(strK, m16VarB.a, m16VarB.b, m16Var != null ? m16Var.a : null, m16Var != null ? m16Var.b : null, j);
                        concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(list.hashCode()));
                        udd.q(do3.class.getName(), "update_fts_title_contacts2 for #" + j);
                    }
                }
            }
            return jD;
        } catch (Throwable th) {
            aecVar.l();
            throw th;
        }
    }

    public void E() {
        ((TypedArray) this.c).recycle();
    }

    @Override // defpackage.z4f
    public void F(long j) {
    }

    public void G(Iterable iterable) {
        synchronized (this.o) {
            try {
                for (oe3 oe3Var : (oe3[]) this.c) {
                    if (oe3Var.e != null) {
                        oe3Var.e = null;
                        oe3Var.d(null, oe3Var.d);
                    }
                }
                for (oe3 oe3Var2 : (oe3[]) this.c) {
                    oe3Var2.c(iterable);
                }
                for (oe3 oe3Var3 : (oe3[]) this.c) {
                    if (oe3Var3.e != this) {
                        oe3Var3.e = this;
                        oe3Var3.d(this, oe3Var3.d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void H() {
        synchronized (this.o) {
            for (oe3 oe3Var : (oe3[]) this.c) {
                ArrayList arrayList = oe3Var.b;
                if (!arrayList.isEmpty()) {
                    arrayList.clear();
                    oe3Var.a.n(oe3Var);
                }
            }
        }
    }

    public void I(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.b = str;
    }

    public rp4 J(ab0 ab0Var) {
        o4e o4eVar;
        Rect rectH;
        gt0.i();
        this.o = new rp4();
        Iterator it = ab0Var.b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            o4eVar = ab0Var.a;
            if (zHasNext) {
                ba0 ba0Var = (ba0) it.next();
                rp4 rp4Var = (rp4) this.o;
                Rect rect = ba0Var.d;
                Matrix matrix = new Matrix(o4eVar.b);
                RectF rectF = new RectF(rect);
                RectF rectF2 = hqe.a;
                float f = 0;
                Size size = ba0Var.e;
                RectF rectF3 = new RectF(f, f, size.getWidth(), size.getHeight());
                int i = ba0Var.f;
                boolean z = ba0Var.g;
                Matrix matrixA = hqe.a(rectF, rectF3, i, z);
                matrix.postConcat(matrixA);
                e07.k(hqe.d(hqe.g(hqe.e(rect), i), false, size));
                if (ba0Var.h) {
                    Rect rect2 = ba0Var.d;
                    Rect rect3 = o4eVar.d;
                    e07.j("Output crop rect " + rect2 + " must contain input crop rect " + rect3, rect2.contains(rect3));
                    rectH = new Rect();
                    RectF rectF4 = new RectF(rect3);
                    matrixA.mapRect(rectF4);
                    rectF4.round(rectH);
                } else {
                    rectH = hqe.h(size);
                }
                uwb uwbVarA = o4eVar.g.a();
                uwbVarA.b = size;
                rp4Var.put(ba0Var, new o4e(ba0Var.b, ba0Var.c, uwbVarA.i(), matrix, false, rectH, o4eVar.i - i, -1, o4eVar.e != z));
            } else {
                try {
                    break;
                } catch (ProcessingException unused) {
                }
            }
        }
        ((r4e) this.b).a(o4eVar.d((hu1) this.c, true));
        for (Map.Entry entry : ((rp4) this.o).entrySet()) {
            t(o4eVar, entry);
            ((o4e) entry.getValue()).a(new ncd(this, o4eVar, entry, 5));
        }
        jv1 jv1Var = new jv1(7, (rp4) this.o);
        o4eVar.getClass();
        o4eVar.o.add(jv1Var);
        return (rp4) this.o;
    }

    @Override // defpackage.a5f
    public void a() {
        ((tqe) this.b).a();
    }

    @Override // defpackage.ms7
    public void b(String str, List list) {
        ((xra) this.b).q().h = null;
        boolean zF = hhd.f(str, (String) this.c);
        yv1 yv1Var = (yv1) this.o;
        if (zF) {
            yv1Var.resumeWith(list);
            return;
        }
        CancellationException cancellationException = new CancellationException("Nothing found");
        cancellationException.initCause(null);
        yv1Var.resumeWith(new kcc(cancellationException));
    }

    @Override // defpackage.z4f
    public void c(VideoFrameProcessingException videoFrameProcessingException) {
        ((nf3) this.c).accept(new ExportException("Video frame processing error", videoFrameProcessingException, 5001));
    }

    @Override // defpackage.l13
    public boolean d() {
        return ((l13) this.b).d();
    }

    @Override // defpackage.nw9
    public void e() {
        ((t55) this.b).e();
        ((te4) this.c).e = true;
    }

    @Override // defpackage.l13
    public w54 f(xu5 xu5Var) {
        w54 w54VarF = ((l13) this.b).f(xu5Var);
        this.c = w54VarF.b();
        return w54VarF;
    }

    @Override // defpackage.tqe
    public ob6 h(int i) {
        return ((tqe) this.b).h(i);
    }

    @Override // defpackage.z4f
    public void i(long j) {
        ((n8f) this.o).i = j;
        try {
            ((n8f) this.o).f.b();
        } catch (ExportException e) {
            ((nf3) this.c).accept(e);
        }
    }

    @Override // defpackage.l13
    public boolean j() {
        return ((l13) this.b).j();
    }

    @Override // defpackage.a5f
    public boolean k() {
        return ((tqe) this.b).k();
    }

    @Override // defpackage.a5f
    public void l(p4e p4eVar) {
        ((tqe) this.b).l(p4eVar);
    }

    @Override // defpackage.nw9
    public void m(hl hlVar) {
        ((ql6) this.o).e = hlVar;
    }

    @Override // defpackage.l13
    public w54 n(xu5 xu5Var) {
        w54 w54VarN = ((l13) this.b).n(xu5Var);
        this.o = w54VarN.b();
        return w54VarN;
    }

    @Override // defpackage.z4f
    public void o(int i, int i2) {
        p4e p4eVarA;
        try {
            p4eVarA = ((n8f) this.o).f.a(i, i2);
        } catch (ExportException e) {
            ((nf3) this.c).accept(e);
            p4eVarA = null;
        }
        l(p4eVarA);
    }

    public void p() {
        ObjectAnimator objectAnimator = (ObjectAnimator) this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.b;
        if (view.getAlpha() < 1.0f) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 1.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator((AccelerateDecelerateInterpolator) this.o);
            objectAnimatorOfFloat.start();
            this.c = objectAnimatorOfFloat;
        }
    }

    public boolean q(String str) {
        oe3 oe3Var;
        boolean z;
        synchronized (this.o) {
            try {
                oe3[] oe3VarArr = (oe3[]) this.c;
                int length = oe3VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        oe3Var = oe3VarArr[i];
                        Object obj = oe3Var.d;
                        if (obj != null && oe3Var.b(obj) && oe3Var.c.contains(str)) {
                            break;
                        }
                        i++;
                    } else {
                        oe3Var = null;
                        break;
                    }
                }
                if (oe3Var != null) {
                    a24.B().t(vsf.a, "Work " + str + " constrained by " + oe3Var.getClass().getSimpleName());
                }
                z = oe3Var == null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public hb0 r() {
        String strConcat = ((String) this.b) == null ? " backendName" : "";
        if (((t3b) this.o) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new hb0((String) this.b, (byte[]) this.c, (t3b) this.o);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    @Override // defpackage.a5f
    public void release() {
        switch (this.a) {
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((r4e) this.b).release();
                gt0.I(new pzb(21, this));
                break;
            default:
                ((tqe) this.b).release();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public b9 s(Intent intent) throws Throwable {
        InputStream inputStreamOpenInputStream;
        Uri uri;
        InputStream inputStream = null;
        strF = null;
        String strF = null;
        if (r1g.p(intent.getAction())) {
            return null;
        }
        boolean zEquals = "android.intent.action.SEND".equals(intent.getAction());
        ?? r3 = 4;
        Context context = (Context) this.b;
        g15 g15Var = (g15) this.c;
        bf5 bf5Var = (bf5) this.o;
        if (!zEquals) {
            if (!"android.intent.action.SEND_MULTIPLE".equals(intent.getAction())) {
                throw new IllegalStateException("shouldn't be here");
            }
            b9 b9Var = new b9();
            int iS = vx3.s(intent);
            b9Var.b = iS;
            if (iS == 1) {
                b9Var.o = vx3.u(intent, context, g15Var, bf5Var);
            } else if (iS == 2) {
                b9Var.X = vx3.u(intent, context, g15Var, bf5Var);
            } else if (iS == 4) {
                b9Var.Y = vx3.u(intent, context, g15Var, bf5Var);
            }
            if (b9Var.b != 0 && intent.hasExtra("android.intent.extra.TEXT")) {
                b9Var.c = vx3.w(intent);
            }
            return b9Var;
        }
        b9 b9Var2 = new b9();
        int iS2 = vx3.s(intent);
        b9Var2.b = iS2;
        if (iS2 == 0) {
            b9Var2.c = vx3.w(intent);
        } else if (iS2 == 1) {
            b9Var2.o = vx3.v(intent, context, g15Var, bf5Var);
        } else if (iS2 == 2) {
            b9Var2.X = vx3.v(intent, context, g15Var, bf5Var);
        } else if (iS2 == 4) {
            b9Var2.Y = vx3.v(intent, context, g15Var, bf5Var);
        } else if (iS2 == 5) {
            try {
                try {
                    uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
                } catch (Exception e) {
                    e = e;
                    inputStreamOpenInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    ete.o(inputStream);
                    throw th;
                }
                if (js.y(uri, context, g15Var)) {
                    b9Var2.Z = strF;
                } else {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    try {
                        strF = ete.F(inputStreamOpenInputStream);
                        r3 = inputStreamOpenInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        udd.s("vx3", "handleVcardIntent failed, e: " + e, null);
                        r3 = inputStreamOpenInputStream;
                        ete.o(r3);
                        b9Var2.Z = strF;
                        if (b9Var2.b != 0) {
                            b9Var2.c = vx3.w(intent);
                        }
                        return b9Var2;
                    }
                    ete.o(r3);
                    b9Var2.Z = strF;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = r3;
                ete.o(inputStream);
                throw th;
            }
        }
        if (b9Var2.b != 0 && intent.hasExtra("android.intent.extra.TEXT")) {
            b9Var2.c = vx3.w(intent);
        }
        return b9Var2;
    }

    public void t(o4e o4eVar, Map.Entry entry) {
        o4e o4eVar2 = (o4e) entry.getValue();
        ya0 ya0Var = null;
        ya0 ya0Var2 = new ya0(o4eVar.g.a, ((ba0) entry.getKey()).d, o4eVar.c ? (hu1) this.c : null, ((ba0) entry.getKey()).f, ((ba0) entry.getKey()).g);
        int i = ((ba0) entry.getKey()).c;
        o4eVar2.getClass();
        gt0.i();
        o4eVar2.b();
        e07.p("Consumer can only be linked once.", !o4eVar2.j);
        o4eVar2.j = true;
        n4e n4eVar = o4eVar2.l;
        ct0.a(ct0.N(n4eVar.c(), new m4e(o4eVar2, n4eVar, i, ya0Var2, ya0Var), pa2.A()), new v2b(this, 9, o4eVar2), pa2.A());
    }

    public no4 v(l68 l68Var) {
        z64 z64Var;
        l68Var.b.getClass();
        w58 w58Var = l68Var.b.c;
        if (w58Var == null) {
            return no4.a;
        }
        synchronized (this.b) {
            try {
                if (!w58Var.equals((w58) this.c)) {
                    this.c = w58Var;
                    this.o = u(w58Var);
                }
                z64Var = (z64) this.o;
                z64Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z64Var;
    }

    public ColorStateList w(int i) {
        int resourceId;
        ColorStateList colorStateListR;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListR = d8.r((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListR;
    }

    public do3 x() {
        return (do3) ((r7e) this.c).getValue();
    }

    public Drawable y(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : am7.n((Context) this.b, resourceId);
    }

    public Drawable z(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.c).hasValue(i) || (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) == 0) {
            return null;
        }
        gn gnVarA = gn.a();
        Context context = (Context) this.b;
        synchronized (gnVarA) {
            drawableE = gnVarA.a.e(resourceId, context, true);
        }
        return drawableE;
    }

    public /* synthetic */ ydc(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    public ydc(int i) {
        this.a = i;
        switch (i) {
            case 6:
                this.b = new Object();
                break;
            case 9:
                this.b = new wwc(15);
                this.c = new wwc(15);
                this.o = qw4.a;
                break;
            default:
                this.b = new v4b(0);
                this.c = new r7e(new ke(14, this));
                break;
        }
    }

    public ydc(f9f f9fVar) {
        this.a = 8;
        this.b = f9fVar;
        this.o = new AccelerateDecelerateInterpolator();
    }

    public ydc(bec becVar) {
        this.a = 0;
        this.b = becVar;
        this.c = new r7e(new u5b(8, this));
        this.o = new r7e(yr3.B0);
    }

    public ydc(List list) {
        this.a = 10;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof m02) {
                arrayList.add(obj);
            }
        }
        this.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
        this.c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        this.o = arrayList3;
    }

    public ydc(l13 l13Var) {
        this.a = 4;
        this.b = l13Var;
    }

    public ydc(Context context, TypedArray typedArray) {
        this.a = 16;
        this.b = context;
        this.c = typedArray;
    }

    public ydc(j8e j8eVar, usf usfVar) {
        this.a = 18;
        dk0 dk0Var = new dk0((cf3) j8eVar.a, 0);
        dk0 dk0Var2 = new dk0((ek0) j8eVar.b, 1);
        dk0 dk0Var3 = new dk0((cf3) j8eVar.o, 4);
        cf3 cf3Var = (cf3) j8eVar.c;
        oe3[] oe3VarArr = {dk0Var, dk0Var2, dk0Var3, new dk0(cf3Var, 2), new dk0(cf3Var, 3), new th9(cf3Var), new sh9(cf3Var)};
        this.b = usfVar;
        this.c = oe3VarArr;
        this.o = new Object();
    }

    public ydc(Context context) {
        this.a = 13;
        this.b = new Object();
        this.o = new HashMap();
        this.c = new sfc(this, context);
    }

    public ydc(byte[] bArr, ch7 ch7Var) {
        this.a = 3;
        this.b = bArr;
        this.c = null;
        this.o = ch7Var;
    }

    public ydc(Uri uri, ch7 ch7Var) {
        this.a = 3;
        this.b = null;
        this.c = uri;
        this.o = ch7Var;
    }

    public ydc(hu1 hu1Var, r4e r4eVar) {
        this.a = 15;
        this.c = hu1Var;
        this.b = r4eVar;
    }

    public ydc(n8f n8fVar, Context context, sqe sqeVar, z23 z23Var, xle xleVar, pv0 pv0Var, lk9 lk9Var, List list) {
        this.a = 17;
        this.o = n8fVar;
        this.c = xleVar;
        this.b = sqeVar.b(context, z23Var, pv0Var, this, lk9Var, list, n8fVar.h);
    }
}
