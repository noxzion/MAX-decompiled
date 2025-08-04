package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final class jn0 extends v2 {
    public final h96 X;
    public final boolean Y;
    public q9c Z;
    public final LinkedBlockingQueue o;
    public p96 w0;
    public int x0;
    public boolean y0;
    public boolean z0;

    public jn0(h96 h96Var, ew0 ew0Var, boolean z) {
        super(ew0Var);
        this.X = h96Var;
        this.o = new LinkedBlockingQueue();
        this.Y = z;
    }

    public final void A() {
        if (this.o.isEmpty() || this.x0 == 0) {
            return;
        }
        in0 in0Var = (in0) this.o.element();
        bz5 bz5Var = in0Var.b;
        dke dkeVar = in0Var.c;
        oyb.k(dkeVar.hasNext());
        long next = dkeVar.next() + in0Var.b.e;
        if (!this.z0) {
            this.z0 = true;
            Bitmap bitmap = in0Var.a;
            try {
                p96 p96Var = this.w0;
                if (p96Var != null) {
                    p96Var.a();
                }
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                gt0.g();
                int i = iArr[0];
                gt0.d(bitmap.getWidth(), bitmap.getHeight());
                gt0.e(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                gt0.g();
                this.w0 = new p96(i, -1, bz5Var.b, bz5Var.c);
                if (oze.a >= 34 && bitmap.hasGainmap()) {
                    q9c q9cVar = this.Z;
                    q9cVar.getClass();
                    Gainmap gainmap = bitmap.getGainmap();
                    gainmap.getClass();
                    ((na4) q9cVar).l(fn0.d(gainmap));
                }
                if (this.Y) {
                    q9c q9cVar2 = this.Z;
                    q9cVar2.getClass();
                    na4 na4Var = (na4) q9cVar2;
                    oyb.k(na4Var.a.b == 1);
                    na4Var.t = true;
                    na4Var.u = false;
                }
            } catch (GlUtil$GlException e) {
                throw VideoFrameProcessingException.a(e);
            }
        }
        this.x0--;
        Object obj = this.Z;
        obj.getClass();
        h96 h96Var = this.X;
        p96 p96Var2 = this.w0;
        p96Var2.getClass();
        ((lh0) obj).a(h96Var, p96Var2, next);
        int i2 = bz5Var.b;
        LinkedHashMap linkedHashMap = b24.a;
        synchronized (b24.class) {
        }
        if (in0Var.c.hasNext()) {
            return;
        }
        this.z0 = false;
        ((in0) this.o.remove()).a.recycle();
        if (this.o.isEmpty() && this.y0) {
            Object obj2 = this.Z;
            obj2.getClass();
            ((lh0) obj2).c();
            b24.a();
            this.y0 = false;
        }
    }

    @Override // defpackage.v2
    public final void h() throws VideoFrameProcessingException {
        this.o.clear();
        this.z0 = false;
        this.y0 = false;
        this.x0 = 0;
        p96 p96Var = this.w0;
        if (p96Var != null) {
            try {
                p96Var.a();
                this.w0 = null;
            } catch (GlUtil$GlException e) {
                throw VideoFrameProcessingException.a(e);
            }
        }
        super.h();
    }

    @Override // defpackage.m96
    public final void i() {
        ((ew0) this.a).v(new hn0(this, 1));
    }

    @Override // defpackage.v2
    public final int l() {
        return 0;
    }

    @Override // defpackage.v2
    public final void q(final Bitmap bitmap, final bz5 bz5Var, final dke dkeVar) {
        ((ew0) this.a).v(new i4f() { // from class: gn0
            @Override // defpackage.i4f
            public final void run() {
                jn0 jn0Var = this.a;
                jn0Var.getClass();
                dke dkeVar2 = dkeVar;
                oyb.c("Bitmap queued but no timestamps provided.", dkeVar2.hasNext());
                jn0Var.o.add(new in0(bitmap, bz5Var, dkeVar2));
                jn0Var.A();
                jn0Var.y0 = false;
            }
        });
    }

    @Override // defpackage.v2, defpackage.lf9
    public final void release() {
        ((ew0) this.a).v(new hn0(this, 2));
    }

    @Override // defpackage.v2
    public final void y(na4 na4Var) {
        this.x0 = 0;
        this.Z = na4Var;
    }

    @Override // defpackage.v2
    public final void z() {
        ((ew0) this.a).v(new hn0(this, 0));
    }
}
