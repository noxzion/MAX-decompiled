package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.media3.common.util.GlUtil$GlException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class k96 implements ns9, bw9 {
    public Object X;
    public Object Y;
    public int a;
    public boolean b;
    public Object c;
    public Object o;

    public k96(Class cls, int i) {
        this.a = i;
        this.o = cls;
        this.X = new Rect();
        this.c = new ArrayList();
        this.Y = new WeakReference(null);
    }

    public static final void a(ucf ucfVar, View view, ViewTreeObserver viewTreeObserver) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(ucfVar);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(ucfVar);
        }
    }

    public static void e(int i, int i2, String str) throws GlUtil$GlException {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        gt0.h(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        gt0.g();
    }

    @Override // defpackage.bw9
    public void b() {
        boolean z = this.b;
        yv1 yv1Var = (yv1) this.c;
        if (z) {
            if (yv1Var.isActive()) {
                yv1Var.resumeWith(this.X);
                return;
            }
            return;
        }
        int i = this.a;
        if (i == 2) {
            yv1Var.resumeWith(this.Y);
        } else if (yv1Var.isActive()) {
            yv1Var.resumeWith(new kcc(new NoSuchElementException("No value received via onNext for ".concat(us8.t(i)))));
        }
    }

    @Override // defpackage.bw9
    public void c(Object obj) {
        int i = this.a;
        int iT = hr1.t(i);
        yv1 yv1Var = (yv1) this.c;
        if (iT == 0 || iT == 1) {
            if (this.b) {
                return;
            }
            this.b = true;
            yv1Var.resumeWith(obj);
            xi4 xi4Var = (xi4) this.o;
            (xi4Var != null ? xi4Var : null).f();
            return;
        }
        if (iT != 2 && iT != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (i != 4 || !this.b) {
            this.X = obj;
            this.b = true;
        } else {
            if (yv1Var.isActive()) {
                yv1Var.resumeWith(new kcc(new IllegalArgumentException("More than one onNext value for ".concat(us8.t(i)))));
            }
            xi4 xi4Var2 = (xi4) this.o;
            (xi4Var2 != null ? xi4Var2 : null).f();
        }
    }

    @Override // defpackage.bw9
    public void d(xi4 xi4Var) {
        this.o = xi4Var;
        ((yv1) this.c).d(new ty0(11, xi4Var));
    }

    public s16 f(rr3 rr3Var) {
        View view;
        View view2 = rr3Var.getView();
        rr3 targetController = rr3Var.getTargetController();
        View view3 = targetController != null ? targetController.getView() : null;
        if (view2 != null) {
            view = view2;
        } else {
            if (view3 == null) {
                return new fs5(6);
            }
            view = view3;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        ucf ucfVar = new ucf(this, view3, view);
        viewTreeObserver.addOnPreDrawListener(ucfVar);
        rr3Var.addLifecycleListener(new tcf(this, viewTreeObserver, ucfVar, view));
        if (!view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new scf(view, viewTreeObserver, ucfVar, view, 0));
        } else if (view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new scf(view, viewTreeObserver, ucfVar, view, 1));
        } else {
            a(ucfVar, view, viewTreeObserver);
        }
        return new kcf(ucfVar, view, viewTreeObserver);
    }

    @Override // defpackage.ns9
    public void g(Executor executor, ls9 ls9Var) {
        krd krdVar;
        synchronized (this.o) {
            k(ls9Var);
            krdVar = new krd((AtomicReference) this.X, executor, ls9Var);
            ((HashMap) this.c).put(ls9Var, krdVar);
            ((CopyOnWriteArraySet) this.Y).add(krdVar);
        }
        krdVar.a(0);
    }

    public void h() throws GlUtil$GlException {
        for (i96 i96Var : (i96[]) this.o) {
            FloatBuffer floatBuffer = i96Var.b;
            oyb.h(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(i96Var.a, i96Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(i96Var.a);
            gt0.g();
        }
        for (j96 j96Var : (j96[]) this.X) {
            boolean z = this.b;
            int[] iArr = j96Var.d;
            int i = j96Var.a;
            int i2 = j96Var.b;
            if (i2 != 5124) {
                float[] fArr = j96Var.c;
                if (i2 == 5126) {
                    GLES20.glUniform1fv(i, 1, fArr, 0);
                    gt0.g();
                } else if (i2 == 35678 || i2 == 35815 || i2 == 36198) {
                    if (j96Var.e == 0) {
                        throw new IllegalStateException("No call to setSamplerTexId() before bind.");
                    }
                    GLES20.glActiveTexture(j96Var.f + 33984);
                    gt0.g();
                    gt0.e(i2 == 35678 ? 3553 : 36197, j96Var.e, (i2 != 35678 || z) ? 9728 : 9729);
                    GLES20.glUniform1i(i, j96Var.f);
                    gt0.g();
                } else {
                    switch (i2) {
                        case 35664:
                            GLES20.glUniform2fv(i, 1, fArr, 0);
                            gt0.g();
                            break;
                        case 35665:
                            GLES20.glUniform3fv(i, 1, fArr, 0);
                            gt0.g();
                            break;
                        case 35666:
                            GLES20.glUniform4fv(i, 1, fArr, 0);
                            gt0.g();
                            break;
                        case 35667:
                            GLES20.glUniform2iv(i, 1, iArr, 0);
                            gt0.g();
                            break;
                        case 35668:
                            GLES20.glUniform3iv(i, 1, iArr, 0);
                            gt0.g();
                            break;
                        case 35669:
                            GLES20.glUniform4iv(i, 1, iArr, 0);
                            gt0.g();
                            break;
                        default:
                            switch (i2) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i, 1, false, fArr, 0);
                                    gt0.g();
                                    break;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i, 1, false, fArr, 0);
                                    gt0.g();
                                    break;
                                default:
                                    throw new IllegalStateException(wn6.h(i2, "Unexpected uniform type: "));
                            }
                    }
                }
            } else {
                GLES20.glUniform1iv(i, 1, iArr, 0);
                gt0.g();
            }
        }
    }

    public int i() {
        int i;
        synchronized (this.o) {
            i = this.a;
            this.a = i + 1;
        }
        return i;
    }

    public void j() {
        ArrayList arrayList;
        synchronized (this.o) {
            try {
                this.b = true;
                arrayList = new ArrayList(((yr) this.X).values());
                ((yr) this.X).clear();
                if (((Runnable) this.c) != null) {
                    Handler handler = (Handler) this.Y;
                    handler.getClass();
                    handler.post((Runnable) this.c);
                    this.c = null;
                    this.Y = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((lyc) it.next()).n();
        }
    }

    public void k(ls9 ls9Var) {
        krd krdVar = (krd) ((HashMap) this.c).remove(ls9Var);
        if (krdVar != null) {
            krdVar.c.set(false);
            ((CopyOnWriteArraySet) this.Y).remove(krdVar);
        }
    }

    public void l() {
        synchronized (this.o) {
            try {
                Iterator it = new HashSet(((HashMap) this.c).keySet()).iterator();
                while (it.hasNext()) {
                    k((ls9) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ns9
    public ch7 m() {
        Object obj = ((AtomicReference) this.X).get();
        return obj instanceof ta0 ? new as6(1, ((ta0) obj).a) : ct0.w(obj);
    }

    public void n(float[] fArr) {
        i96 i96Var = (i96) ((HashMap) this.c).get("aFramePosition");
        i96Var.getClass();
        i96Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        i96Var.c = 4;
    }

    public void o(String str, float f) {
        j96 j96Var = (j96) ((HashMap) this.Y).get(str);
        j96Var.getClass();
        j96Var.c[0] = f;
    }

    @Override // defpackage.bw9
    public void onError(Throwable th) {
        ((yv1) this.c).resumeWith(new kcc(th));
    }

    public void p(String str, float[] fArr) {
        j96 j96Var = (j96) ((HashMap) this.Y).get(str);
        j96Var.getClass();
        System.arraycopy(fArr, 0, j96Var.c, 0, fArr.length);
    }

    public void q(float[] fArr) {
        j96 j96Var = (j96) ((HashMap) this.Y).get("uRgbMatrix");
        if (j96Var == null) {
            return;
        }
        System.arraycopy(fArr, 0, j96Var.c, 0, fArr.length);
    }

    @Override // defpackage.ns9
    public void r(ls9 ls9Var) {
        synchronized (this.o) {
            k(ls9Var);
        }
    }

    public void s(int i, Object obj) {
        synchronized (this.o) {
            try {
                lyc lycVar = (lyc) ((yr) this.X).remove(Integer.valueOf(i));
                if (lycVar != null) {
                    if (lycVar.x0.getClass() == obj.getClass()) {
                        lycVar.l(obj);
                    } else {
                        ez3.j0("Type mismatch, expected " + lycVar.x0.getClass() + ", but was " + obj.getClass());
                    }
                }
                if (((Runnable) this.c) != null && ((yr) this.X).isEmpty()) {
                    j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t(int i, String str) {
        j96 j96Var = (j96) ((HashMap) this.Y).get(str);
        j96Var.getClass();
        j96Var.d[0] = i;
    }

    public void u(int i, int i2, String str) {
        j96 j96Var = (j96) ((HashMap) this.Y).get(str);
        j96Var.getClass();
        j96Var.e = i;
        j96Var.f = i2;
    }

    public void v(Object obj) {
        Iterator it;
        int i;
        synchronized (this.o) {
            try {
                if (Objects.equals(((AtomicReference) this.X).getAndSet(obj), obj)) {
                    return;
                }
                int i2 = this.a + 1;
                this.a = i2;
                if (this.b) {
                    return;
                }
                this.b = true;
                Iterator it2 = ((CopyOnWriteArraySet) this.Y).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ((krd) it2.next()).a(i2);
                    } else {
                        synchronized (this.o) {
                            try {
                                if (this.a == i2) {
                                    this.b = false;
                                    return;
                                } else {
                                    it = ((CopyOnWriteArraySet) this.Y).iterator();
                                    i = this.a;
                                }
                            } finally {
                            }
                        }
                        it2 = it;
                        i2 = i;
                    }
                }
            } finally {
            }
        }
    }

    public void w() throws GlUtil$GlException {
        GLES20.glUseProgram(this.a);
        gt0.g();
    }

    public k96() {
        this.o = new Object();
        this.X = new yr();
    }

    public k96(Context context, String str, String str2) throws IOException, GlUtil$GlException {
        byte[] bArr;
        byte[] bArr2;
        String strQ = oze.Q(context, str);
        String strQ2 = oze.Q(context, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.a = iGlCreateProgram;
        gt0.g();
        e(iGlCreateProgram, 35633, strQ);
        e(iGlCreateProgram, 35632, strQ2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int i = 0;
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        int i2 = 1;
        gt0.h("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(iGlCreateProgram);
        this.c = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.o = new i96[iArr2[0]];
        int i3 = 0;
        while (i3 < iArr2[0]) {
            int i4 = this.a;
            int[] iArr3 = new int[i2];
            GLES20.glGetProgramiv(i4, 35722, iArr3, 0);
            int i5 = iArr3[0];
            byte[] bArr3 = new byte[i5];
            GLES20.glGetActiveAttrib(i4, i3, i5, new int[i2], 0, new int[i2], 0, new int[i2], 0, bArr3, 0);
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    bArr2 = bArr3;
                    i6 = i5;
                    break;
                } else {
                    bArr2 = bArr3;
                    if (bArr2[i6] == 0) {
                        break;
                    }
                    i6++;
                    bArr3 = bArr2;
                }
            }
            String str3 = new String(bArr2, 0, i6);
            i96 i96Var = new i96(str3, GLES20.glGetAttribLocation(i4, str3));
            ((i96[]) this.o)[i3] = i96Var;
            ((HashMap) this.c).put(str3, i96Var);
            i3++;
            i2 = 1;
        }
        this.Y = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.X = new j96[iArr4[0]];
        for (int i7 = 0; i7 < iArr4[i]; i7++) {
            int i8 = this.a;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i8, 35719, iArr5, i);
            int[] iArr6 = new int[1];
            int i9 = iArr5[i];
            byte[] bArr4 = new byte[i9];
            GLES20.glGetActiveUniform(i8, i7, i9, new int[1], 0, new int[1], 0, iArr6, 0, bArr4, 0);
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    bArr = bArr4;
                    i10 = i9;
                    break;
                } else {
                    bArr = bArr4;
                    if (bArr[i10] == 0) {
                        break;
                    }
                    i10++;
                    bArr4 = bArr;
                }
            }
            i = 0;
            String str4 = new String(bArr, 0, i10);
            j96 j96Var = new j96(str4, GLES20.glGetUniformLocation(i8, str4), iArr6[0]);
            ((j96[]) this.X)[i7] = j96Var;
            ((HashMap) this.Y).put(str4, j96Var);
        }
        gt0.g();
    }

    public k96(Object obj) {
        this.o = new Object();
        this.a = 0;
        this.b = false;
        this.c = new HashMap();
        this.Y = new CopyOnWriteArraySet();
        this.X = new AtomicReference(obj);
    }
}
