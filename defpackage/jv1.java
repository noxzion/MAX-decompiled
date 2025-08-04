package defpackage;

import android.net.Uri;
import android.view.Surface;
import android.widget.SeekBar;
import java.io.File;
import java.util.Map;
import java.util.Set;
import ru.ok.tamtam.android.widgets.quickcamera.CameraExceptionImpl;
import ru.ok.tamtam.android.widgets.quickcamera.CameraxCameraApiView;

/* loaded from: classes2.dex */
public final /* synthetic */ class jv1 implements rf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jv1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.rf3
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                f8f f8fVar = (f8f) obj;
                int i = CameraxCameraApiView.y0;
                if (f8fVar instanceof a8f) {
                    a8f a8fVar = (a8f) f8fVar;
                    boolean z = a8fVar.c != 0;
                    CameraxCameraApiView cameraxCameraApiView = (CameraxCameraApiView) this.b;
                    if (z) {
                        udd.q(CameraxCameraApiView.class.getName(), "onCameraError");
                        ju1 ju1Var = cameraxCameraApiView.w0;
                        if (ju1Var != null) {
                            ((gvf) ju1Var).i(new CameraExceptionImpl(a8fVar.d));
                            break;
                        }
                    } else {
                        udd.q(CameraxCameraApiView.class.getName(), "onVideoTaken");
                        ju1 ju1Var2 = cameraxCameraApiView.w0;
                        if (ju1Var2 != null) {
                            File file = a8fVar.a.b.c;
                            ykb ykbVar = ((vkb) ((gvf) ju1Var2).b).o;
                            if (ykbVar == null) {
                                ykbVar = null;
                            }
                            taf.n(ykbVar, ((n3a) ykbVar.w0).b(), null, new xkb(ykbVar, file, null), 2);
                            break;
                        }
                    }
                }
                break;
            case 1:
                fm7 fm7Var = (fm7) obj;
                fm7Var.d = ((be9) this.b).G0.c;
                fm7Var.b = false;
                break;
            case 2:
                fm7 fm7Var2 = (fm7) obj;
                fm7Var2.b = ((Boolean) this.b).booleanValue();
                fm7Var2.a = true;
                break;
            case 3:
                ((fm7) obj).e = (gm7) this.b;
                break;
            case 4:
                ((kf9) obj).m1(((SeekBar) this.b).getProgress());
                break;
            case 5:
                af9 af9Var = (af9) obj;
                int checkedChipId = ((ef9) this.b).w0.getCheckedChipId();
                gm7 gm7Var = checkedChipId == yqb.layout_send_location__duration_20m ? gm7.c : checkedChipId == yqb.layout_send_location__duration_1h ? gm7.o : checkedChipId == yqb.layout_send_location__duration_3h ? gm7.X : checkedChipId == yqb.layout_send_location__duration_24h ? gm7.Y : checkedChipId == yqb.layout_send_location__duration_no_limit ? gm7.Z : gm7.X;
                af9Var.getClass();
                for (be9 be9Var : (Set) af9Var.a) {
                    be9Var.getClass();
                    be9Var.b2(new jv1(3, gm7Var));
                }
                break;
            case 6:
                ((y5c) this.b).J = (Uri) obj;
                break;
            case 7:
                cb0 cb0Var = (cb0) obj;
                for (Map.Entry entry : ((Map) this.b).entrySet()) {
                    int i2 = cb0Var.b - ((ba0) entry.getKey()).f;
                    if (((ba0) entry.getKey()).g) {
                        i2 = -i2;
                    }
                    int i3 = hqe.i(i2);
                    o4e o4eVar = (o4e) entry.getValue();
                    o4eVar.getClass();
                    gt0.I(new as0(o4eVar, i3, -1, 5));
                }
                break;
            case 8:
                xz xzVar = (xz) this.b;
                if (xzVar != null) {
                    xzVar.h();
                    break;
                }
                break;
            case 9:
                ((sn1) this.b).b((bb0) obj);
                break;
            case 10:
                bb0 bb0Var = (bb0) obj;
                vj4 vj4Var = (vj4) this.b;
                vj4Var.getClass();
                bb0Var.b.hashCode();
                Surface surface = (Surface) vj4Var.g;
                Surface surface2 = bb0Var.b;
                if (surface2 == surface) {
                    vj4Var.g = null;
                    ((sn1) vj4Var.n).b((xx4) vj4Var.f);
                    vj4Var.e();
                    break;
                } else {
                    surface2.release();
                    break;
                }
            default:
                r6f r6fVar = (r6f) this.b;
                f8f f8fVar2 = (f8f) obj;
                if (f8fVar2 instanceof a8f) {
                    a8f a8fVar2 = (a8f) f8fVar2;
                    if (a8fVar2.c != 0) {
                        String name = r6f.class.getName();
                        Throwable th = a8fVar2.d;
                        udd.s(name, rf0.h("onCameraError: ", th != null ? th.getLocalizedMessage() : null), a8fVar2.d);
                        a73 a73Var = r6fVar.E0;
                        if (a73Var != null) {
                            Throwable runtimeException = a8fVar2.d;
                            if (runtimeException == null) {
                                Throwable th2 = a8fVar2.d;
                                runtimeException = new RuntimeException(th2 != null ? th2.getLocalizedMessage() : null);
                            }
                            a73Var.makeCompleting$kotlinx_coroutines_core(new r73(runtimeException, false));
                            break;
                        }
                    } else {
                        String name2 = r6f.class.getName();
                        fn6 fn6Var = udd.e;
                        if (fn6Var != null && fn6Var.c()) {
                            fn6Var.d(tn7.X, name2, "onVideoTaken", null);
                        }
                        a73 a73Var2 = r6fVar.E0;
                        if (a73Var2 != null) {
                            a73Var2.makeCompleting$kotlinx_coroutines_core(a8fVar2.b.a);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
