package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class k3b extends FrameLayout {
    public final l3b A0;
    public final xvf B0;
    public fu1 C0;
    public MotionEvent D0;
    public final g3b E0;
    public final s41 F0;
    public final ea6 G0;
    public h3b a;
    public io9 b;
    public final vnc c;
    public final f3b o;
    public boolean w0;
    public final vb9 x0;
    public final AtomicReference y0;
    public st1 z0;

    public k3b(Context context) {
        super(context, null, 0, 0);
        this.a = h3b.PERFORMANCE;
        f3b f3bVar = new f3b();
        f3bVar.h = i3b.FILL_CENTER;
        this.o = f3bVar;
        this.w0 = true;
        this.x0 = new vb9(j3b.a);
        this.y0 = new AtomicReference();
        this.A0 = new l3b(f3bVar);
        this.E0 = new g3b(this);
        this.F0 = new s41(4, this);
        this.G0 = new ea6(23, this);
        gt0.i();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, bwb.PreviewView, 0, 0);
        int[] iArr = bwb.PreviewView;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(this, context, iArr, null, typedArrayObtainStyledAttributes, 0, 0);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(bwb.PreviewView_scaleType, f3bVar.h.a);
            for (i3b i3bVar : i3b.values()) {
                if (i3bVar.a == integer) {
                    setScaleType(i3bVar);
                    int integer2 = typedArrayObtainStyledAttributes.getInteger(bwb.PreviewView_implementationMode, 0);
                    for (h3b h3bVar : h3b.values()) {
                        if (h3bVar.a == integer2) {
                            setImplementationMode(h3bVar);
                            typedArrayObtainStyledAttributes.recycle();
                            this.B0 = new xvf(context, new ss8(20, this));
                            if (getBackground() == null) {
                                setBackgroundColor(hq3.a(getContext(), R.color.black));
                            }
                            vnc vncVar = new vnc(context, null, 0, 0);
                            vncVar.setBackgroundColor(-1);
                            vncVar.setAlpha(0.0f);
                            vncVar.setElevation(Float.MAX_VALUE);
                            this.c = vncVar;
                            vncVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean c(y4e y4eVar, h3b h3bVar) {
        boolean zEquals = y4eVar.e.p().j().equals("androidx.camera.camera2.legacy");
        boolean z = (yf4.a.j(SurfaceViewStretchedQuirk.class) == null && yf4.a.j(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (zEquals || z) {
            return true;
        }
        int iOrdinal = h3bVar.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + h3bVar);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private aq6 getScreenFlashInternal() {
        return this.c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i;
    }

    private void setScreenFlashUiInfo(aq6 aq6Var) {
        st1 st1Var = this.z0;
        if (st1Var == null) {
            return;
        }
        snc sncVar = snc.a;
        tnc tncVar = new tnc(sncVar, aq6Var);
        tnc tncVarF = st1Var.f();
        st1Var.C.put(sncVar, tncVar);
        tnc tncVarF2 = st1Var.f();
        if (tncVarF2 == null || tncVarF2.equals(tncVarF)) {
            return;
        }
        tnc tncVarF3 = st1Var.f();
        if (tncVarF3 == null) {
            bq6 bq6Var = st1Var.d;
            qt1 qt1Var = st1.D;
            bq6Var.getClass();
            wnc wncVar = new wnc(qt1Var);
            bq6Var.u = wncVar;
            bq6Var.d().g(wncVar);
            return;
        }
        bq6 bq6Var2 = st1Var.d;
        bq6Var2.getClass();
        wnc wncVar2 = new wnc(tncVarF3.b);
        bq6Var2.u = wncVar2;
        bq6Var2.d().g(wncVar2);
        tncVarF3.a.name();
    }

    public final void a(boolean z) {
        gt0.i();
        ybf viewPort = getViewPort();
        if (this.z0 == null || viewPort == null || !isAttachedToWindow()) {
            return;
        }
        try {
            this.z0.a(getSurfaceProvider(), viewPort);
        } catch (IllegalStateException e) {
            if (!z) {
                throw e;
            }
            e.toString();
        }
    }

    public final void b() {
        Rect rect;
        Display display;
        fu1 fu1Var;
        gt0.i();
        if (this.b != null) {
            if (this.w0 && (display = getDisplay()) != null && (fu1Var = this.C0) != null) {
                int iL = fu1Var.l(display.getRotation());
                int rotation = display.getRotation();
                f3b f3bVar = this.o;
                if (f3bVar.g) {
                    f3bVar.c = iL;
                    f3bVar.e = rotation;
                }
            }
            this.b.m();
        }
        l3b l3bVar = this.A0;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        l3bVar.getClass();
        gt0.i();
        synchronized (l3bVar) {
            try {
                if (size.getWidth() == 0 || size.getHeight() == 0 || (rect = l3bVar.c) == null) {
                    l3bVar.d = null;
                } else {
                    l3bVar.d = l3bVar.b.a(size, layoutDirection, rect);
                }
            } finally {
            }
        }
        st1 st1Var = this.z0;
        if (st1Var != null) {
            getSensorToViewTransform();
            st1Var.getClass();
            gt0.i();
        }
    }

    public Bitmap getBitmap() {
        Bitmap bitmapG;
        gt0.i();
        io9 io9Var = this.b;
        if (io9Var == null || (bitmapG = io9Var.g()) == null) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) io9Var.c;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        f3b f3bVar = (f3b) io9Var.d;
        if (!f3bVar.f()) {
            return bitmapG;
        }
        Matrix matrixD = f3bVar.d();
        RectF rectFE = f3bVar.e(size, layoutDirection);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmapG.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixD);
        matrix.postScale(rectFE.width() / f3bVar.a.getWidth(), rectFE.height() / f3bVar.a.getHeight());
        matrix.postTranslate(rectFE.left, rectFE.top);
        canvas.drawBitmap(bitmapG, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public st1 getController() {
        gt0.i();
        return this.z0;
    }

    public h3b getImplementationMode() {
        gt0.i();
        return this.a;
    }

    public q39 getMeteringPointFactory() {
        gt0.i();
        return this.A0;
    }

    public lha getOutputTransform() {
        Matrix matrixC;
        f3b f3bVar = this.o;
        gt0.i();
        try {
            matrixC = f3bVar.c(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixC = null;
        }
        Rect rect = f3bVar.b;
        if (matrixC == null || rect == null) {
            return null;
        }
        RectF rectF = hqe.a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(hqe.a, rectF2, Matrix.ScaleToFit.FILL);
        matrixC.preConcat(matrix);
        if (this.b instanceof jhe) {
            matrixC.postConcat(getMatrix());
        } else {
            getMatrix().isIdentity();
        }
        new Size(rect.width(), rect.height());
        return new lha();
    }

    public yh7 getPreviewStreamState() {
        return this.x0;
    }

    public i3b getScaleType() {
        gt0.i();
        return this.o.h;
    }

    public aq6 getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        gt0.i();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        f3b f3bVar = this.o;
        if (!f3bVar.f()) {
            return null;
        }
        Matrix matrix = new Matrix(f3bVar.d);
        matrix.postConcat(f3bVar.c(size, layoutDirection));
        return matrix;
    }

    public a3b getSurfaceProvider() {
        gt0.i();
        return this.G0;
    }

    public ybf getViewPort() {
        gt0.i();
        if (getDisplay() == null) {
            return null;
        }
        int rotation = getDisplay().getRotation();
        gt0.i();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Rational rational = new Rational(getWidth(), getHeight());
        int viewPortScaleType = getViewPortScaleType();
        int layoutDirection = getLayoutDirection();
        ybf ybfVar = new ybf();
        ybfVar.a = viewPortScaleType;
        ybfVar.b = rational;
        ybfVar.c = rotation;
        ybfVar.d = layoutDirection;
        return ybfVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.E0, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.F0);
        io9 io9Var = this.b;
        if (io9Var != null) {
            io9Var.j();
        }
        a(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.F0);
        io9 io9Var = this.b;
        if (io9Var != null) {
            io9Var.k();
        }
        st1 st1Var = this.z0;
        if (st1Var != null) {
            st1Var.b();
        }
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.E0);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3b.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.z0 != null) {
            MotionEvent motionEvent = this.D0;
            float x = motionEvent != null ? motionEvent.getX() : getWidth() / 2.0f;
            MotionEvent motionEvent2 = this.D0;
            float y = motionEvent2 != null ? motionEvent2.getY() : getHeight() / 2.0f;
            st1 st1Var = this.z0;
            if (st1Var.h() && st1Var.t) {
                st1Var.w.i(1);
                l3b l3bVar = this.A0;
                p39 p39VarA = l3bVar.a(x, y, 0.16666667f);
                p39 p39VarA2 = l3bVar.a(x, y, 0.25f);
                ws4 ws4Var = new ws4(p39VarA);
                ws4Var.b(p39VarA2, 2);
                ct0.a(((ot1) st1Var.m.c.F0.d).h(new ws4(ws4Var)), new x3a(7, st1Var), pa2.j());
            }
        }
        this.D0 = null;
        return super.performClick();
    }

    public void setController(st1 st1Var) {
        gt0.i();
        st1 st1Var2 = this.z0;
        if (st1Var2 != null && st1Var2 != st1Var) {
            st1Var2.b();
            setScreenFlashUiInfo(null);
        }
        this.z0 = st1Var;
        a(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(h3b h3bVar) {
        gt0.i();
        this.a = h3bVar;
    }

    public void setScaleType(i3b i3bVar) {
        gt0.i();
        this.o.h = i3bVar;
        b();
        a(false);
    }

    public void setScreenFlashOverlayColor(int i) {
        this.c.setBackgroundColor(i);
    }

    public void setScreenFlashWindow(Window window) {
        gt0.i();
        this.c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }
}
