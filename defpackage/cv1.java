package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.video.internal.encoder.EncodeException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class cv1 implements rf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cv1(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.rf3
    public final void accept(Object obj) {
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                ((Surface) obj3).release();
                ((SurfaceTexture) obj2).release();
                break;
            case 1:
                bb4 bb4Var = (bb4) obj3;
                bb4Var.getClass();
                q4e q4eVar = (q4e) obj2;
                q4eVar.close();
                Surface surface = (Surface) bb4Var.w0.remove(q4eVar);
                if (surface != null) {
                    vj4 vj4Var = bb4Var.a;
                    w36.d((AtomicBoolean) vj4Var.c, true);
                    w36.c((Thread) vj4Var.e);
                    vj4Var.s(surface, true);
                    break;
                }
                break;
            case 2:
                pp4 pp4Var = (pp4) obj3;
                pp4Var.getClass();
                q4e q4eVar2 = (q4e) obj2;
                q4eVar2.close();
                Surface surface2 = (Surface) pp4Var.w0.remove(q4eVar2);
                if (surface2 != null) {
                    np4 np4Var = pp4Var.a;
                    w36.d((AtomicBoolean) np4Var.c, true);
                    w36.c((Thread) np4Var.e);
                    np4Var.s(surface2, true);
                    break;
                }
                break;
            case 3:
                fm7 fm7Var = (fm7) obj;
                be9 be9Var = (be9) obj3;
                be9Var.getClass();
                fm7Var.f = ((Boolean) obj2).booleanValue();
                be9Var.Y.getClass();
                udd.r("mm7", "background permissions is not supported yet");
                fm7Var.g = false;
                break;
            default:
                Throwable th = (Throwable) obj;
                y5c y5cVar = (y5c) obj3;
                if (y5cVar.W == null) {
                    if (th instanceof EncodeException) {
                        y5cVar.f0 = 5;
                    } else {
                        y5cVar.f0 = 6;
                    }
                    y5cVar.W = th;
                    y5cVar.H();
                    ((sn1) obj2).b(null);
                    break;
                }
                break;
        }
    }
}
