package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Pair;
import android.view.Choreographer;
import android.view.ViewParent;
import android.widget.ScrollView;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.media3.common.util.GlUtil$GlException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import one.me.chats.picker.AbstractPickerScreen;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class otf implements v2a, i36, lta, h96, ru4, aj6, vze, cf8, ho4, aga, kl0 {
    public Object a;
    public Object b;

    public /* synthetic */ otf(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static fz0 M(JSONObject jSONObject) {
        ge1 ge1VarB = ge1.b(jSONObject.optString("initiatorId"));
        if (ge1VarB == null) {
            return null;
        }
        return new fz0(ge1VarB, jSONObject.has("movieId") ? Long.valueOf(jSONObject.optLong("movieId")) : null);
    }

    @Override // defpackage.cf8
    public void A(int i, se8 se8Var, i78 i78Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new hf8(this, pairH, i78Var, 0));
        }
    }

    @Override // defpackage.ho4
    public void B(int i, se8 se8Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new if8(this, pairH, 3));
        }
    }

    @Override // defpackage.ho4
    public void C(int i, se8 se8Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new if8(this, pairH, 1));
        }
    }

    @Override // defpackage.ho4
    public void D(int i, se8 se8Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new if8(this, pairH, 2));
        }
    }

    @Override // defpackage.cf8
    public void E(int i, se8 se8Var, i78 i78Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new hf8(this, pairH, i78Var, 1));
        }
    }

    public Bitmap F(Uri uri, boolean z) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = (ContentResolver) this.a;
        ParcelFileDescriptor parcelFileDescriptor = null;
        bitmapDecodeFile = null;
        Bitmap bitmapDecodeFile = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
        } catch (IOException e) {
            e = e;
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th) {
            th = th;
            ete.n(parcelFileDescriptor);
            throw th;
        }
        try {
            try {
                FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                int i = at7.z0;
                int iE = new v25(fileDescriptor).e(1, "Orientation");
                parcelFileDescriptorOpenFileDescriptor.close();
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = contentResolver.openFileDescriptor(uri, "r");
                Point pointQ = at7.q(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor(), iE);
                parcelFileDescriptorOpenFileDescriptor2.close();
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (z) {
                    options.inMutable = true;
                }
                options.inSampleSize = at7.v(pointQ, 2048, 2048);
                parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                parcelFileDescriptorOpenFileDescriptor.close();
                int iW = at7.w(iE);
                if (iW == 0) {
                    ete.n(parcelFileDescriptorOpenFileDescriptor);
                    return bitmapDecodeFileDescriptor;
                }
                Matrix matrix = new Matrix();
                matrix.setRotate(iW);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFileDescriptor, 0, 0, bitmapDecodeFileDescriptor.getWidth(), bitmapDecodeFileDescriptor.getHeight(), matrix, true);
                bitmapDecodeFileDescriptor.recycle();
                ete.n(parcelFileDescriptorOpenFileDescriptor);
                return bitmapCreateBitmap;
            } catch (Throwable th2) {
                th = th2;
                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                ete.n(parcelFileDescriptor);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            if (!(e instanceof FileNotFoundException)) {
                udd.s("otf", "getBitmapFromPath: failed to get bitmap", e);
                ete.n(parcelFileDescriptorOpenFileDescriptor);
                return null;
            }
            String string = uri.toString();
            try {
                if (new File(string).exists()) {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    if (z) {
                        options2.inMutable = true;
                    }
                    bitmapDecodeFile = BitmapFactory.decodeFile(string, options2);
                } else {
                    udd.R("otf", null, "file by path %s not exists", Arrays.copyOf(new Object[]{string}, 1));
                }
            } catch (Throwable th3) {
                udd.S("otf", "getBitmapFromExternalStorage fail", th3);
            }
            ete.n(parcelFileDescriptorOpenFileDescriptor);
            return bitmapDecodeFile;
        }
    }

    public LinkedHashSet G() {
        LinkedHashSet linkedHashSet;
        synchronized (this.a) {
            linkedHashSet = new LinkedHashSet(((LinkedHashMap) this.b).values());
        }
        return linkedHashSet;
    }

    public Pair H(int i, se8 se8Var) {
        se8 se8VarA;
        nf8 nf8Var = (nf8) this.a;
        se8 se8Var2 = null;
        if (se8Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= nf8Var.c.size()) {
                    se8VarA = null;
                    break;
                }
                if (((se8) nf8Var.c.get(i2)).d == se8Var.d) {
                    Object obj = nf8Var.b;
                    int i3 = uza.n;
                    se8VarA = se8Var.a(Pair.create(obj, se8Var.a));
                    break;
                }
                i2++;
            }
            if (se8VarA == null) {
                return null;
            }
            se8Var2 = se8VarA;
        }
        return Pair.create(Integer.valueOf(i + nf8Var.d), se8Var2);
    }

    public synchronized Map I() {
        try {
            if (((Map) this.b) == null) {
                this.b = Collections.unmodifiableMap(new HashMap((HashMap) this.a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.b;
    }

    public void J(JSONObject jSONObject) {
        fv6 fv6Var;
        e3 e3Var = (e3) this.b;
        e3Var.getClass();
        try {
            fv6Var = new fv6(x87.J(jSONObject), jSONObject.getString("message"), jSONObject.getBoolean("direct"));
        } catch (JSONException e) {
            ((xwb) e3Var.a).logException("ChatParser", "Can't parse chat message", e);
            fv6Var = null;
        }
        if (fv6Var == null) {
            return;
        }
        ((na2) this.a).onNewMessage(fv6Var);
    }

    public void K(zd2 zd2Var) {
        synchronized (this.a) {
            try {
                zd2Var.getClass();
                for (String str : new LinkedHashSet((ArrayList) zd2Var.g)) {
                    ((LinkedHashMap) this.b).put(str, zd2Var.e(str));
                }
            } catch (CameraUnavailableException e) {
                throw new InitializationException(e);
            }
        }
    }

    public void L(hhd hhdVar) {
        ((vb9) this.a).i(hhdVar);
        boolean z = hhdVar instanceof zfa;
        b4d b4dVar = (b4d) this.b;
        if (z) {
            b4dVar.j((zfa) hhdVar);
        } else if (hhdVar instanceof xfa) {
            b4dVar.k(((xfa) hhdVar).e);
        }
    }

    public bpe N(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.a;
            if (i2 >= iArr.length) {
                ez3.A("Unmatched track of type: " + i);
                return new qh4();
            }
            if (i == iArr[i2]) {
                return ((wjc[]) this.b)[i2];
            }
            i2++;
        }
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        ((lr1) this.b).B0.remove((ww1) this.a);
        int iT = hr1.t(((lr1) this.b).W0);
        if (iT != 1 && iT != 4) {
            if (iT != 5 && (iT != 6 || ((lr1) this.b).z0 == 0)) {
                return;
            } else {
                ((lr1) this.b).toString();
            }
        }
        if (((lr1) this.b).B0.isEmpty()) {
            lr1 lr1Var = (lr1) this.b;
            if (lr1Var.y0 != null) {
                lr1Var.toString();
                ((lr1) this.b).y0.close();
                ((lr1) this.b).y0 = null;
            }
        }
    }

    @Override // defpackage.aj6
    public kja b() {
        return new nu7(((aj6) this.a).b(), (List) this.b);
    }

    @Override // defpackage.kl0
    public void c() {
        byte[] bArr = oze.f;
        ija ijaVar = (ija) this.b;
        ijaVar.getClass();
        ijaVar.E(bArr.length, bArr);
    }

    @Override // defpackage.lta
    public pj5 d(long j) {
        Object next;
        Iterator it = ((Set) ((AtomicReference) ((j54) this.a).X).get()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((zta) next).a == j) {
                break;
            }
        }
        zta ztaVar = (zta) next;
        return ztaVar == null ? fw4.a : ez3.P(new ik5(ez3.P(new zi1(((ok3) ((t97) this.b).getValue()).a(), 26), new yn3(ztaVar, j, null)), 2), new zn3(j, null));
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
    }

    @Override // defpackage.v2a
    public void f() {
        ViewParent parent = ((x2a) this.b).getParent();
        ScrollView scrollView = parent instanceof ScrollView ? (ScrollView) parent : null;
        if (scrollView != null) {
            scrollView.post(new b(1, scrollView));
        }
    }

    @Override // defpackage.cf8
    public void g(int i, se8 se8Var, yi7 yi7Var, i78 i78Var, IOException iOException, boolean z) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new xe8(this, pairH, yi7Var, i78Var, iOException, z, 2));
        }
    }

    @Override // defpackage.ru4
    public Object h() {
        return (vue) this.a;
    }

    @Override // defpackage.vze
    public int i(Object obj) {
        ev3 ev3Var = (ev3) obj;
        if (((lr7) this.b).w0) {
            return ev3Var.f;
        }
        return ((vze) this.a).i(ev3Var.b.e0());
    }

    @Override // defpackage.h96
    public EGLContext j(EGLDisplay eGLDisplay, int i, int[] iArr) throws GlUtil$GlException {
        EGLContext eGLContextL = gt0.l((EGLContext) this.a, eGLDisplay, i, iArr);
        ((ArrayList) this.b).add(eGLContextL);
        return eGLContextL;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011c A[EDGE_INSN: B:64:0x011c->B:50:0x011c BREAK  A[LOOP:1: B:36:0x00e3->B:49:0x010b], SYNTHETIC] */
    @Override // defpackage.kl0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.il0 k(defpackage.r74 r17, long r18) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.otf.k(r74, long):il0");
    }

    @Override // defpackage.h96
    public EGLSurface l(EGLDisplay eGLDisplay, Object obj, int i, boolean z) throws GlUtil$GlException {
        int[] iArr;
        int[] iArr2 = gt0.f;
        if (i == 3 || i == 10) {
            iArr = gt0.b;
        } else {
            if (i != 7 && i != 6) {
                throw new IllegalArgumentException(wn6.h(i, "Unsupported color transfer: "));
            }
            iArr = gt0.c;
            if (!z) {
                if (i == 6) {
                    if (oze.a < 33 || !gt0.B("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        throw new GlUtil$GlException("BT.2020 PQ OpenGL output isn't supported.");
                    }
                    iArr2 = gt0.d;
                } else {
                    if (!gt0.B("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        throw new GlUtil$GlException("BT.2020 HLG OpenGL output isn't supported.");
                    }
                    iArr2 = gt0.e;
                }
            }
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, gt0.y(eGLDisplay, iArr), obj, iArr2, 0);
        gt0.f("Error creating a new EGL surface");
        return eGLSurfaceEglCreateWindowSurface;
    }

    @Override // defpackage.aj6
    public kja m(ui6 ui6Var, mi6 mi6Var) {
        return new nu7(((aj6) this.a).m(ui6Var, mi6Var), (List) this.b);
    }

    @Override // defpackage.ru4
    public boolean n(CharSequence charSequence, int i, int i2, hte hteVar) {
        if ((hteVar.c & 4) > 0) {
            return true;
        }
        if (((vue) this.a) == null) {
            this.a = new vue(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((qr4) this.b).getClass();
        ((vue) this.a).setSpan(new ite(hteVar), i, i2, 33);
        return true;
    }

    @Override // defpackage.h96
    public p96 o(int i, int i2, int i3) throws GlUtil$GlException {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        gt0.g();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        gt0.g();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        gt0.g();
        return new p96(i, iArr[0], i2, i3);
    }

    @Override // defpackage.h96
    public EGLSurface p(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return gt0.m(eGLContext, eGLDisplay);
    }

    @Override // defpackage.v2a
    public void q(long j) {
        ((AbstractPickerScreen) this.a).u0().q(j, null);
    }

    @Override // defpackage.cf8
    public void r(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new jf8(this, pairH, yi7Var, i78Var, 0));
        }
    }

    @Override // defpackage.ho4
    public void s(int i, se8 se8Var, Exception exc) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new px4(this, pairH, exc, 19));
        }
    }

    @Override // defpackage.cf8
    public void t(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new jf8(this, pairH, yi7Var, i78Var, 2));
        }
    }

    @Override // defpackage.ho4
    public void u(int i, se8 se8Var, int i2) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new wg1(this, pairH, i2, 14));
        }
    }

    @Override // defpackage.h96
    public void v(EGLDisplay eGLDisplay) throws GlUtil$GlException {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.b;
            if (i >= arrayList.size()) {
                return;
            }
            gt0.r((EGLContext) arrayList.get(i), eGLDisplay);
            i++;
        }
    }

    public void w() {
        this.a = null;
        this.b = null;
    }

    @Override // defpackage.cf8
    public void x(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new jf8(this, pairH, yi7Var, i78Var, 1));
        }
    }

    @Override // defpackage.ho4
    public void y(int i, se8 se8Var) {
        Pair pairH = H(i, se8Var);
        if (pairH != null) {
            ((h8e) ((zd6) ((pf8) this.b).k)).d(new if8(this, pairH, 0));
        }
    }

    public void z(l24 l24Var) {
        synchronized (l24Var) {
        }
        Handler handler = (Handler) this.a;
        if (handler != null) {
            handler.post(new x50(this, l24Var, 1));
        }
    }

    public /* synthetic */ otf(Object obj, Object obj2, boolean z) {
        this.b = obj;
        this.a = obj2;
    }

    public otf(int i) {
        switch (i) {
            case 9:
                this.a = new Object();
                this.b = new LinkedHashMap();
                new HashSet();
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                this.a = EGL14.EGL_NO_CONTEXT;
                this.b = new ArrayList();
                break;
            case 19:
                this.a = new HashMap();
                break;
            case 25:
                this.a = new vb9();
                this.b = new b4d();
                L(aga.R);
                break;
            case 28:
                this.a = new pq3(vhc.f, new hge(whc.h), Integer.valueOf(phc.D0), (Integer) null, 20);
                this.b = new pq3(vhc.b, new hge(whc.e), Integer.valueOf(zhc.t), (Integer) null, 20);
                break;
            default:
                this.a = Choreographer.getInstance();
                this.b = Looper.myLooper();
                break;
        }
    }
}
