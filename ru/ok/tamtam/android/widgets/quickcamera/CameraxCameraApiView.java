package ru.ok.tamtam.android.widgets.quickcamera;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import defpackage.a6c;
import defpackage.c9;
import defpackage.d8;
import defpackage.e07;
import defpackage.ew0;
import defpackage.f4b;
import defpackage.fcc;
import defpackage.gkb;
import defpackage.gt0;
import defpackage.gvf;
import defpackage.h3b;
import defpackage.iu1;
import defpackage.ju1;
import defpackage.jv1;
import defpackage.k3b;
import defpackage.kq3;
import defpackage.kv1;
import defpackage.l;
import defpackage.lv1;
import defpackage.ma0;
import defpackage.nb7;
import defpackage.ns1;
import defpackage.os1;
import defpackage.qb7;
import defpackage.rb7;
import defpackage.re5;
import defpackage.rt1;
import defpackage.s7f;
import defpackage.udd;
import defpackage.v2b;
import defpackage.wu1;
import defpackage.y5c;
import defpackage.z3d;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lru/ok/tamtam/android/widgets/quickcamera/CameraxCameraApiView;", "Landroid/widget/FrameLayout;", "Los1;", "", "getStatusBarHeight", "()I", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "Lgkb;", "sizeSelector", "Ljue;", "setPictureSize", "(Lgkb;)V", "Ls7f;", "videoQuality", "setVideoQuality", "(Ls7f;)V", "Lju1;", "cameraListener", "setCameraListener", "(Lju1;)V", "", "flash", "setFlash", "(Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class CameraxCameraApiView extends FrameLayout implements os1 {
    public static final /* synthetic */ int y0 = 0;
    public final Executor a;
    public final k3b b;
    public final rb7 c;
    public final iu1 o;
    public ju1 w0;
    public a6c x0;

    public CameraxCameraApiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
    }

    private final int getStatusBarHeight() {
        WindowInsets rootWindowInsets;
        Insets insets;
        Window window;
        Context context = getContext();
        View decorView = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (window = activity.getWindow()) != null) {
            decorView = window.getDecorView();
        }
        if (Build.VERSION.SDK_INT < 30) {
            Rect rect = new Rect();
            if (decorView != null) {
                decorView.getWindowVisibleDisplayFrame(rect);
            }
            return rect.top;
        }
        if (decorView == null || (rootWindowInsets = decorView.getRootWindowInsets()) == null || (insets = rootWindowInsets.getInsets(1)) == null) {
            return 0;
        }
        return insets.top;
    }

    @Override // defpackage.os1
    public final void a(File file) {
        udd.q(CameraxCameraApiView.class.getName(), "startRecordVideo");
        if (d8.d(getContext(), "android.permission.RECORD_AUDIO") != 0) {
            udd.T(CameraxCameraApiView.class.getName(), "No permission to record audio", new Object[0]);
            return;
        }
        re5 re5VarH = new c9(file).h();
        jv1 jv1Var = new jv1(0, this);
        rb7 rb7Var = this.c;
        rb7Var.getClass();
        gt0.i();
        e07.p("Camera not initialized.", rb7Var.i());
        gt0.i();
        boolean z = false;
        e07.p("VideoCapture disabled.", (rb7Var.b & 4) != 0);
        gt0.i();
        a6c a6cVar = rb7Var.g;
        if (a6cVar != null && !a6cVar.a.get()) {
            z = true;
        }
        e07.p("Recording video. Only one recording can be active at a time.", !z);
        Context context = rb7Var.B;
        rt1 rt1Var = new rt1(rb7Var, kq3.a(context), jv1Var);
        ew0 ew0Var = new ew0(context, (y5c) rb7Var.f.L(), re5VarH);
        if (z3d.k(context, "android.permission.RECORD_AUDIO") == -1) {
            throw new SecurityException("Attempted to start recording with audio, but application does not have RECORD_AUDIO permission granted.");
        }
        ew0Var.x();
        a6c a6cVarU = ew0Var.u(this.a, rt1Var);
        rb7Var.h.put(rt1Var, a6cVarU);
        rb7Var.g = a6cVarU;
        this.x0 = a6cVarU;
    }

    @Override // defpackage.os1
    public final void b() {
        try {
            this.c.l(1);
        } catch (IllegalStateException e) {
            udd.s(CameraxCameraApiView.class.getName(), "failed to enable photo-mode", e);
            ju1 ju1Var = this.w0;
            if (ju1Var != null) {
                ((gvf) ju1Var).i(new CameraExceptionImpl(e));
            }
        }
    }

    @Override // defpackage.os1
    public final void c() {
        udd.q(CameraxCameraApiView.class.getName(), "destroyCamera");
        rb7 rb7Var = this.c;
        rb7Var.getClass();
        gt0.i();
        rb7Var.E = null;
        rb7Var.m = null;
        f4b f4bVar = rb7Var.n;
        if (f4bVar != null) {
            f4bVar.a.f();
        }
        this.o.b.d(nb7.ON_DESTROY);
    }

    @Override // defpackage.os1
    public final void d(ExecutorService executorService) {
        udd.q(CameraxCameraApiView.class.getName(), "takePicture");
        lv1 lv1Var = new lv1(0, this);
        rb7 rb7Var = this.c;
        rb7Var.getClass();
        gt0.i();
        e07.p("Camera not initialized.", rb7Var.i());
        gt0.i();
        e07.p("ImageCapture disabled.", (rb7Var.b & 1) != 0);
        gt0.i();
        if (rb7Var.d.H() == 3 && (rb7Var.f() == null || rb7Var.f().b == null)) {
            throw new IllegalStateException("No window set in PreviewView despite setting FLASH_MODE_SCREEN");
        }
        rb7Var.d.J(executorService, lv1Var);
    }

    @Override // defpackage.os1
    public final void e() {
        iu1 iu1Var = this.o;
        rb7 rb7Var = this.c;
        udd.q(CameraxCameraApiView.class.getName(), "startPreviewCamera");
        try {
            rb7Var.getClass();
            gt0.i();
            rb7Var.E = iu1Var;
            rb7Var.q(null);
            iu1Var.b.d(nb7.ON_RESUME);
        } catch (IllegalStateException e) {
            udd.s(CameraxCameraApiView.class.getName(), "failed to bind camera controller, start preview aborted", e);
            rb7Var.getClass();
            gt0.i();
            rb7Var.E = null;
            rb7Var.m = null;
            f4b f4bVar = rb7Var.n;
            if (f4bVar != null) {
                f4bVar.a.f();
            }
            ju1 ju1Var = this.w0;
            if (ju1Var != null) {
                ((gvf) ju1Var).i(new CameraExceptionImpl(e));
            }
        }
    }

    @Override // defpackage.os1
    public final void f(boolean z) {
        this.c.k(z ? wu1.b : wu1.c);
    }

    @Override // defpackage.os1
    public final void g() {
        udd.q(CameraxCameraApiView.class.getName(), "stopRecordVideo");
        a6c a6cVar = this.x0;
        if (a6cVar != null) {
            a6cVar.close();
        }
        this.x0 = null;
    }

    @Override // android.view.View, defpackage.os1
    public View getRootView() {
        return this;
    }

    @Override // defpackage.os1
    public final void h() {
        udd.q(CameraxCameraApiView.class.getName(), "stopPreviewCamera");
        this.o.b.d(nb7.ON_STOP);
    }

    @Override // defpackage.os1
    public final void i() {
        this.c.l(4);
    }

    @Override // defpackage.os1
    public final boolean j() {
        rb7 rb7Var = this.c;
        rb7Var.getClass();
        gt0.i();
        qb7 qb7Var = rb7Var.m;
        fcc fccVar = qb7Var == null ? null : qb7Var.c.G0;
        return fccVar != null && fccVar.a.g() == 0;
    }

    @Override // defpackage.os1
    public void setCameraListener(ju1 cameraListener) {
        this.w0 = cameraListener;
    }

    @Override // defpackage.os1
    public void setFlash(String flash) {
        int iOrdinal = ns1.valueOf(flash).ordinal();
        int i = 2;
        if (iOrdinal != 0) {
            int i2 = 1;
            if (iOrdinal != 1) {
                i2 = 0;
                if (iOrdinal != 2 && iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            i = i2;
        }
        this.c.m(i);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        this.b.setOnClickListener(l);
    }

    public void setPictureSize(gkb sizeSelector) {
    }

    public void setVideoQuality(s7f videoQuality) {
        int iOrdinal = videoQuality.ordinal();
        rb7 rb7Var = this.c;
        switch (iOrdinal) {
            case 0:
                rb7Var.n(v2b.i(ma0.h));
                return;
            case 1:
                rb7Var.n(v2b.i(ma0.i));
                return;
            case 2:
                rb7Var.n(v2b.i(ma0.h));
                return;
            case 3:
                rb7Var.n(v2b.i(ma0.d));
                return;
            case 4:
                rb7Var.n(v2b.i(ma0.e));
                return;
            case 5:
                rb7Var.n(v2b.i(ma0.f));
                return;
            case 6:
                rb7Var.n(v2b.i(ma0.g));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public CameraxCameraApiView(Context context, AttributeSet attributeSet, int i) {
        super(context, (i & 2) != 0 ? null : attributeSet, 0, 0);
        this.a = kq3.a(context);
        k3b k3bVar = new k3b(context);
        this.b = k3bVar;
        rb7 rb7Var = new rb7(context);
        this.c = rb7Var;
        iu1 iu1Var = new iu1();
        this.o = iu1Var;
        k3bVar.setKeepScreenOn(true);
        addView(k3bVar, new FrameLayout.LayoutParams(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels + getStatusBarHeight()));
        k3bVar.getPreviewStreamState().e(iu1Var, new kv1(0, new l(18, this)));
        k3bVar.setImplementationMode(h3b.COMPATIBLE);
        rb7Var.k(wu1.c);
        rb7Var.l(1);
        k3bVar.getViewPort();
        gt0.i();
        rb7Var.t = true;
        k3bVar.setController(rb7Var);
    }
}
