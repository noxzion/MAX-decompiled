package defpackage;

import android.opengl.EGLSurface;
import org.webrtc.RendererCommon;
import ru.ok.android.webrtc.opengl.CallVideoFrameDrawer$CallVideoFrameDrawerError;

/* loaded from: classes2.dex */
public final class sxf extends b97 implements u16 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ tc1 b;
    public final /* synthetic */ sc1 c;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sxf(sc1 sc1Var, Object obj, tc1 tc1Var) {
        super(1);
        this.c = sc1Var;
        this.o = obj;
        this.b = tc1Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        xwb xwbVar;
        switch (this.a) {
            case 0:
                sc1 sc1Var = this.c;
                um1 um1Var = (um1) sc1Var;
                um1Var.getClass();
                um1Var.k = (RendererCommon.GlDrawer) this.o;
                long jNanoTime = System.nanoTime();
                vm1 vm1Var = um1Var.l;
                vm1Var.g = jNanoTime;
                vm1Var.f = 0;
                vm1Var.h = 0L;
                vm1Var.i = 0L;
                vm1Var.c.set(0);
                vm1Var.d.set(0);
                tc1 tc1Var = um1Var.g;
                if (tc1Var == null || (xwbVar = tc1Var.a) == null) {
                    throw new CallVideoFrameDrawer$CallVideoFrameDrawerError("Render is missing inside onInitialize() callback");
                }
                xwbVar.log(um1Var.j, "Instance " + um1Var.b + " initialized. Total count is " + um1.m.incrementAndGet());
                this.b.i.add(sc1Var);
                return jue.a;
            default:
                s16 s16Var = (s16) this.o;
                rc1 rc1Var = (rc1) obj;
                try {
                    tc1 tc1Var2 = this.b;
                    sc1 sc1Var2 = this.c;
                    tc1Var2.getClass();
                    EGLSurface eGLSurface = sc1Var2.a;
                    sc1Var2.a = null;
                    rc1Var.e(eGLSurface);
                    return jue.a;
                } finally {
                    if (s16Var != null) {
                        s16Var.invoke();
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sxf(tc1 tc1Var, sc1 sc1Var, s16 s16Var) {
        super(1);
        this.b = tc1Var;
        this.c = sc1Var;
        this.o = s16Var;
    }
}
