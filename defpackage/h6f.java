package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.sdk.camerax.vms.processor.VideoMessageProcessorException;

/* loaded from: classes2.dex */
public final class h6f implements r4e {
    public int A0;
    public boolean B0;
    public final vd6 X;
    public final CopyOnWriteArraySet Y;
    public final LinkedHashMap Z;
    public final String a;
    public final AtomicBoolean b;
    public final e6f c;
    public final Handler o;
    public final float[] w0;
    public final float[] x0;
    public s6f y0;
    public boolean z0;

    public h6f(Size size) {
        zq4 zq4Var = zq4.d;
        String name = h6f.class.getName();
        this.a = name;
        this.b = new AtomicBoolean();
        this.Y = new CopyOnWriteArraySet();
        this.Z = new LinkedHashMap();
        this.w0 = new float[16];
        this.x0 = new float[16];
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "init, preview=" + size + ", dr=" + zq4Var + ", stencil=" + ((String) null) + ", isStencilRecyclable=true", null);
        }
        e07.r(zq4Var);
        e6f e6fVar = new e6f(this, size, zq4Var);
        this.c = e6fVar;
        e6fVar.start();
        Handler handler = new Handler(e6fVar.getLooper());
        this.o = handler;
        Throwable th = (Throwable) e6fVar.o.get();
        if (th == null) {
            this.X = new vd6(handler);
            return;
        }
        release();
        if (!(th instanceof VideoMessageProcessorException)) {
            throw new VideoMessageProcessorException("Failed to create video message processor", th);
        }
    }

    public static final void d(h6f h6fVar, Size size, zq4 zq4Var) {
        String str = h6fVar.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "initRendererOnGl, previewSize=" + size + ", dynamicRange=" + zq4Var, null);
        }
        h6fVar.e();
        if (!(!h6fVar.z0)) {
            throw new IllegalStateException("GL is already RELEASED!".toString());
        }
        s6f s6fVar = h6fVar.y0;
        if (s6fVar == null) {
            h6fVar.y0 = new s6f(size, zq4Var);
        } else {
            throw new IllegalStateException(("Renderer already created, " + s6fVar).toString());
        }
    }

    @Override // defpackage.r4e
    public final void a(y4e y4eVar) {
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "onInputSurface, request=" + y4eVar, null);
        }
        if (this.b.get()) {
            y4eVar.d();
            return;
        }
        zq4 zq4Var = y4eVar.c;
        e07.r(zq4Var);
        if (this.o.post(new zbe(this, 12, new k61(y4eVar, this, zq4Var, 14)))) {
            return;
        }
        udd.s(this.a, "postToGl, failed to post 'onInputSurface' to the GL thread!", null);
        y4eVar.d();
    }

    @Override // defpackage.r4e
    public final void c(q4e q4eVar) {
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "onOutputSurface, surfaceOutput=" + q4eVar + ", size=" + q4eVar.o, null);
        }
        if (this.b.get()) {
            q4eVar.close();
            return;
        }
        nya nyaVar = new nya(q4eVar, 27, this);
        e78 e78Var = new e78(0, q4eVar, q4e.class, "close", "close()V", 0, 15);
        if (this.o.post(new zbe(this, 12, nyaVar))) {
            return;
        }
        udd.s(this.a, "postToGl, failed to post 'onOutputSurface' to the GL thread!", null);
        e78Var.invoke();
    }

    public final void e() {
        Thread threadCurrentThread = Thread.currentThread();
        e6f e6fVar = this.c;
        if (hhd.f(threadCurrentThread, e6fVar)) {
            return;
        }
        throw new IllegalStateException(("Illegal thread=" + threadCurrentThread + ", expected=" + e6fVar).toString());
    }

    public final void f() {
        String str = this.a;
        udd.T(str, "maybeReleaseGl", new Object[0]);
        e();
        if (this.z0 && this.A0 == 0) {
            LinkedHashMap linkedHashMap = this.Z;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                q4e q4eVar = (q4e) entry.getKey();
                udd.T(str, "close surface output=" + q4eVar + ", surface=" + ((Surface) entry.getValue()), new Object[0]);
                q4eVar.close();
            }
            linkedHashMap.clear();
            s6f s6fVar = this.y0;
            if (s6fVar != null) {
                s6fVar.q();
            }
            this.y0 = null;
            this.c.quitSafely();
        }
    }

    public final void g(final Bitmap bitmap, final boolean z) {
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "setStencil, " + fja.B(bitmap) + ", recycle_after_consume=" + z, null);
        }
        if (this.o.post(new zbe(this, 12, new s16() { // from class: c6f
            @Override // defpackage.s16
            public final Object invoke() {
                h6f h6fVar = this.a;
                Bitmap bitmap2 = bitmap;
                boolean z2 = z;
                s6f s6fVar = h6fVar.y0;
                if (s6fVar == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                String str2 = s6fVar.p;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, str2, "setStencilBitmap, " + (bitmap2 != null ? fja.B(bitmap2) : null) + ", recycle_after_consume=" + z2, null);
                }
                msd msdVar = s6fVar.q;
                if (msdVar == null) {
                    msdVar = new msd(s6fVar.o);
                    s6fVar.q = msdVar;
                }
                String str3 = msdVar.d;
                fn6 fn6Var3 = udd.e;
                if (fn6Var3 != null && fn6Var3.c()) {
                    fn6Var3.d(tn7.X, str3, "setBitmap, " + (bitmap2 != null ? fja.B(bitmap2) : null) + ", recycle_after_consume=" + z2, null);
                }
                if (bitmap2 != null) {
                    msdVar.e.setStencilBitmap(bitmap2, z2);
                }
                return jue.a;
            }
        }))) {
            return;
        }
        udd.s(this.a, wn6.i("postToGl, failed to post '", "setStencil", "' to the GL thread!"), null);
    }

    @Override // defpackage.r4e
    public final void release() {
        String str = this.a;
        udd.T(str, "release", new Object[0]);
        this.Y.clear();
        if (this.b.getAndSet(true)) {
            return;
        }
        if (this.o.post(new zbe(this, 12, new q6e(8, this)))) {
            return;
        }
        udd.s(str, "postToGl, failed to post '' to the GL thread!", null);
    }
}
